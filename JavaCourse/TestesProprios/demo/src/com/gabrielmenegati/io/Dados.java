package com.gabrielmenegati.io;

import java.io.*;
import java.util.Arrays;

public class Dados {
    String fileName = "Urls.txt";

    public static String[] getUrlsFromFile(String fileName) {
        try(BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileName), "UTF-8"))){

            String line;
            StringBuilder content = new StringBuilder();
            while ((line = br.readLine()) != null) {
                content.append(line).append(" ");
            }
            System.out.println("URLs: " + content.toString());
            return content.toString().split(" ");

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
