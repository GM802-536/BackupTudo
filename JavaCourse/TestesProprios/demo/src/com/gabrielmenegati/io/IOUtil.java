package com.gabrielmenegati.io;

import java.io.*;

public class IOUtil {
    private static Integer fileCount =0;

    public static String read(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return sb.toString();
    }

    public static void write(String webPageContent) {
        try(BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(
                       "C:\\Users\\User\\Desktop\\JavaCourse\\TestesProprios\\demo\\pages\\" + fileCount.toString() + ".html"), "UTF-8"));){

            writer.write(webPageContent);
            fileCount++;

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
