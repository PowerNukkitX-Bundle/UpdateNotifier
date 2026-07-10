package org.powernukkitx.updatenotifier.tasks;

import org.powernukkitx.PowerNukkitX;
import org.powernukkitx.Server;
import org.powernukkitx.scheduler.AsyncTask;
import org.powernukkitx.updatenotifier.UpdateNotifier;
import org.powernukkitx.updatenotifier.config.Configuration;
import org.jetbrains.annotations.NotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UpdateCheckTask extends AsyncTask {

    private static final Pattern SHA_PATTERN =
            Pattern.compile("\"sha\"\\s*:\\s*\"([a-f0-9]{40})\"");

    @Override
    public void onRun() {
        try (BufferedReader reader = getBufferedReader()) {
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            Matcher matcher = SHA_PATTERN.matcher(response);
            if (!matcher.find()) {
                setResult(null);
                return;
            }

            String sha = matcher.group(1);
            setResult("git-" + sha.substring(0, 7));
        } catch (Exception ignored) {
            setResult(null);
        }
    }

    @Override
    public void onCompletion(Server server) {
        var result = getResult();
        if (result == null) return;

        Configuration configuration = UpdateNotifier.getConfiguration();

        if (result.toString().equals(PowerNukkitX.GIT_COMMIT)){
            server.getLogger().debug("There is no update available.");
        } else {
            server.getLogger().info(configuration.getNotifyMessage().replace("%repositoryUrl%", "https://github.com/"+configuration.getRepositoryUrl()+"/releases"));
        }
    }

    private @NotNull BufferedReader getBufferedReader() throws URISyntaxException, IOException {
        String repositoryUrl = UpdateNotifier.getConfiguration().getRepositoryUrl();
        String apiUrl = "https://api.github.com/repos/"+repositoryUrl+"/commits/master";

        URL url = new URI(apiUrl).toURL();
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Accept", "application/vnd.github.v3+json");

        return new BufferedReader(new InputStreamReader(connection.getInputStream()));
    }
}
