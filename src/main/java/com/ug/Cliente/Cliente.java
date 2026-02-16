package com.ug.Cliente;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Cliente {

    public static String IP_SERVIDOR = "192.168.1.7";
    public static int PUERTO = 1234;

    public static double operar(double num1, double num2, char op) throws Exception {

        Socket sock = new Socket(IP_SERVIDOR, PUERTO);

        InputStream in = sock.getInputStream();
        OutputStream out = sock.getOutputStream();

        // Enviar datos al servidor
        DataOutputStream dos = new DataOutputStream(out);
        dos.writeDouble(num1);
        dos.writeDouble(num2);
        dos.writeChar(op);

        // Leer la respuesta
        DataInputStream dis = new DataInputStream(in);
        double respuesta = dis.readDouble();

        sock.close();
        return respuesta;
    }

    public static void main(String[] args) throws Exception {
        System.out.println(
                "Respuesta Recibida: " + Cliente.operar(800000.02, 3001.5, '+')
        );
    }
}
