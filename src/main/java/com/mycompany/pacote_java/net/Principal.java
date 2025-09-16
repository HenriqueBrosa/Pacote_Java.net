/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pacote_java.net;

/**
 *
 * @author 10724263295
 */
import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
                
        try {
            
            Scanner entrada = new Scanner(System.in);

            System.out.print("Digite o endereço: ");
            String endereco = entrada.nextLine();

            System.out.print("Digite a porta: ");
            int porta = entrada.nextInt();

            Socket sock = new Socket(endereco, porta);
            PrintWriter out = new PrintWriter(sock.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(sock.getInputStream()));

            out.println("GET / HTTP/1.0");
            out.println(); // fim do cabeçalho HTTP

            String linha;
            while ((linha = in.readLine()) != null) {
                System.out.println("echo: " + linha);
            }
           
            sock.close();
        } catch (IOException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }
}
