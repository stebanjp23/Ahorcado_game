package com.mycompany.ahorcado;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.ArrayList;


public class Cliente implements Runnable {
    private Socket socket;
    private String palabra;
    private int intentos;
    private ArrayList<String> mapa;

    public Cliente(Socket socket, String palabra, int intentos) {
        this.socket = socket;
        this.palabra = palabra;
        this.intentos = intentos;
    }
    
    @Override
    public void run() {

       try(DataInputStream dip = new DataInputStream(socket.getInputStream()); DataOutputStream dop = new DataOutputStream(socket.getOutputStream()) ) {
           for (int i = 0; i < palabra.length(); i++) {
               mapa.add("_");
           }
       } catch (Exception e) {
       }
    }

    
}
