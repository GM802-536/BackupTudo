package com.gabrielmenegati.io;

import java.io.IOException;
import java.net.*;

public class HttpConnect {
    public static String download(String sourceUrl) throws URISyntaxException, MalformedURLException {
        URL url = new URI(sourceUrl).toURL();

        try {
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            int responseCode = con.getResponseCode();
            if(responseCode < 500) {
                System.out.println("Download complete.");
                return IOUtil.read(con.getInputStream());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
