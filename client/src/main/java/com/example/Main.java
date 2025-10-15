package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 3000);
            System.out.println("Connected.");

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            Scanner tastiera = new Scanner(System.in);

            String messaggio = in.readLine();
            System.out.println(messaggio);

            out.println("ciccioserver 0.9");

            System.out.println("inserisci il primo numero");
            String n1 = tastiera.nextLine();
            out.println(n1);

            System.out.println("inserisci il secondo numero");
            String n2 = tastiera.nextLine();
            out.println(n2);

            System.out.println("inserisci l'operazione (1=+,2=-,3=*,4=/)");
            String operazione = tastiera.nextLine();
            out.println(operazione);

            String risposta = in.readLine();
            System.out.println("il risultato è ==> " + risposta);

            s.close();
            tastiera.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
