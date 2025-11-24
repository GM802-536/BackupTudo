package com.semanticsquare.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class IODemo {
    public static void readFromStandardInput() {
        /*System.out.println("\nInside readFromStandardInput: ");
        String data;

        System.out.println("Enter \"start\" to continue (Using BuufferedReader): ");

        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in, "UTF-8"))) {
            while ((data = br.readLine()) != null && !data.equals("start")) {
                System.out.println("Did not enter \"start\". Try again.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Correct! ");*/

        System.out.println("Enter start to continue: ");
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {

        }

    }

    public static void main(String[] args) {
        readFromStandardInput();
    }
}
