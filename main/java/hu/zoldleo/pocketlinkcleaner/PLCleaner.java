package hu.zoldleo.pocketlinkcleaner;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

public class PLCleaner extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent cleaned = new Intent(getIntent());
        cleaned.setComponent(null);
        cleaned.putExtra(Intent.EXTRA_TEXT, clean(cleaned.getStringExtra(Intent.EXTRA_TEXT)));
        startActivity(Intent.createChooser(cleaned, cleaned.getStringExtra(Intent.EXTRA_TITLE)));
        finish();
        System.exit(0);
    }

    public static String clean(String link) {
        URL url;
        try {
            URLConnection connection = new URL(link).openConnection();
            Thread thread = new Thread(() -> {try {connection.getInputStream();} catch (IOException ignored) {}});
            thread.start();
            thread.join();
            url = connection.getURL();
        } catch (IOException | InterruptedException ignored) {
            return link;
        }

        if (url.getHost().contains("youtube.com"))
            return cleanLinkFromFlag(
                cleanLinkFromFlag(
                cleanLinkFromFlag(
                cleanLinkFromFlag(
                cleanLinkFromFlag(url.toExternalForm(), //
                    "si="), // source identifier
                    "is="), // same as "si="
                    "feature="), // not sure but removable
                    "pp="), // search term + unknown
                    "ab_channel="); // not sure but removable

        if (url.getHost().contains("tiktok.com"))
            return cleanLinkFromFlag(cleanLinkFromFlag(url.toExternalForm(), "_r="), "_t=");

        if (url.getHost().contains("x.com"))
            return cleanLinkFromFlag(cleanLinkFromFlag(url.toExternalForm(), "a="), "s=");

        if (url.getHost().contains("instagram.com")) {
            int index = url.toExternalForm().indexOf('?');
            if (index != -1)
                return url.toExternalForm().substring(0, index);
        }
        return url.toExternalForm();
    }

    private static String cleanLinkFromFlag(String url, String flag) {
        int tracker = url.indexOf(flag);
        if (tracker == -1)
            return url;
        int next = url.indexOf('&', tracker);
        if (next == -1)
            return url.substring(0, tracker - 1);
        return url.substring(0, tracker) + url.substring(next + 1);
    }
}