package it.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String host = "10.22.9.7";
        int port = 3000;  

        try (
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in)
        ) {
            String version = in.readLine();
            System.out.println("Versione server: " + version);
            
            while (true) {  
                System.out.println("Scegli operazione: 1=+, 2=-, 3=*, 4=/, 0=esci");
                String op = scanner.nextLine();
                
                if (op.equals("0")) {
                    System.out.println("Uscita... Chiudendo il client.");
                    out.println(op);
                    break;  
                }
                
                System.out.print("Inserisci primo numero: ");
                String num1 = scanner.nextLine();
                
                System.out.print("Inserisci secondo numero: ");
                String num2 = scanner.nextLine();
                
                out.println(op);
                out.println(num1);
                out.println(num2);
                
                String risposta = in.readLine();
                System.out.println(risposta);
            }
            
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
