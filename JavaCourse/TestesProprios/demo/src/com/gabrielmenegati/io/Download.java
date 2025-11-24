package com.gabrielmenegati.io;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.http.HttpClient;

public class Download {
    public static void downloadWebLink(){
        String[] urls = Dados.getUrlsFromFile("Urls.txt");
        for (String url : urls) {
            try {
                String webPageContent= HttpConnect.download(url);
                IOUtil.write(webPageContent);
            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        downloadWebLink();
    }
}
