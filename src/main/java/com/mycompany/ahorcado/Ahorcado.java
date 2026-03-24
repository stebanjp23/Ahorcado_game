/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ahorcado;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

/**
 *
 * @author alumne
 */
public class Ahorcado {

    public static void main(String[] args){
        String palabra_adivinar;
        int intentos;
        

        System.out.println("..........................");
        System.out.println("Servidor: Juego Ahorcado");
        System.out.println("..........................");

        try {
            ServerSocket serverSocket = new ServerSocket(500);
            while (true) {
                 Socket sk = serverSocket.accept();
                 palabra_adivinar = Obtener_palabra();
                 intentos = Obtener_intentos(palabra_adivinar);

                 new Thread(new Cliente(sk, palabra_adivinar, intentos)).start();

                
            }
        } catch (IOException e) {
        }
        
        
    }

    public static String Obtener_palabra() {
        String palabra = "";
        Random r = new Random();
        int aleatorio = 0;
        String[] palabras_list = null;

        try {
            File palabrasTXT = new File("Texto/palabrasSubidas.txt");
            FileReader rd = new FileReader(palabrasTXT);
            BufferedReader br = new BufferedReader(rd);

            String line;
            while ((line = br.readLine()) != null) { 
                palabras_list = line.split(" ");
                int num_p = Integer.parseInt(palabras_list[0].trim());
                aleatorio = r.nextInt(1,num_p);
            }

            palabra = palabras_list[aleatorio];


            br.close();


        } catch (IOException | NumberFormatException e) {
            System.out.println(e.toString());
        }

        return palabra;
        
        
    }
    
    public static int Obtener_intentos(String palabra){
        
       return (palabra.length()) + Math.abs(palabra.length() * 2 / 4);
        
    }
}
