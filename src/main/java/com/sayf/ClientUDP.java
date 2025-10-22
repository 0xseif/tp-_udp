package com.sayf;
import java.io.*;
import java.net.*;
import java.util.Scanner;



public class ClientUDP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez l'adresse IP du serveur: ");

        String host = scanner.nextLine();
        System.out.print("Entrez le port du serveur: ");
        int port = scanner.nextInt();
        scanner.nextLine();
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName(host);
            
            Voiture v = new Voiture("Diesel", "BMW");
            v.setCarburant(150);

            
            // Serialize the object to bytes
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(v);
            byte[] data = baos.toByteArray();
            
            DatagramPacket sendPacket = new DatagramPacket(data, data.length, address, port);
            socket.send(sendPacket);
            System.out.println("Objet Voiture envoyé au serveur.");
            
            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);
            
            String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Réponse du serveur: " + response);
            
        } catch (IOException e) {
            System.err.println("Erreur de communication: " + e.getMessage());
        }
    }
}