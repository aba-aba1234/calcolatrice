package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MioThread extends Thread {
    Socket s;

    public MioThread(Socket socket) {
        this.s = socket;
    }

    public void run() {
        try {
            do {
                int risultato = 0;
                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                out.println("BenveServer 1.0");

                String versione = in.readLine();

                String num1 = in.readLine();
                int n1 = Integer.parseInt(num1);

                String num2 = in.readLine();
                int n2 = Integer.parseInt(num2);

                String op = in.readLine();
                int operazione = Integer.parseInt(op);

                if (operazione == 1) {
                    risultato = n1 + n2;
                }
                if (operazione == 2) {
                    risultato = n1 - n2;
                }
                if (operazione == 3) {
                    risultato = n1 * n2;
                }
                if (operazione == 4) {
                    risultato = n1 / n2;
                }

                out.println(risultato);
            } while (true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
