package com.sayf;

import java.io.*;
import java.net.*;

public class ServeurUDP {
    public static void main(String[] args) {
        final int PORT = 5000;

        try (DatagramSocket serverSocket = new DatagramSocket(PORT)) {
            InetAddress serverAddress = InetAddress.getLocalHost();
            System.out.println("Serveur UDP démarré sur l'adresse " + serverAddress.getHostAddress() + " et le port " + PORT);

            while (true) {
                // Préparer le buffer pour recevoir les données
                byte[] receiveData = new byte[1024];
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);

                // Recevoir le paquet
                serverSocket.receive(receivePacket);

                // Désérialiser l'objet Voiture reçu
                ByteArrayInputStream bais = new ByteArrayInputStream(receiveData);
                ObjectInputStream ois = new ObjectInputStream(bais);
                Voiture voitureRecue = (Voiture) ois.readObject();

                // Afficher les informations de la voiture reçue
                System.out.println("Carburant avant : " + voitureRecue.getCarburant());

                // Mettre à jour la quantité de carburant
                voitureRecue.setCarburant(50); // Exemple : on ajoute 50L de carburant

                // Envoyer un accusé de réception
                String ack = "Carburant mis à jour : " + voitureRecue.getCarburant() + "L";
                byte[] sendData = ack.getBytes();

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();
                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);
                serverSocket.send(sendPacket);

                System.out.println("Réponse envoyée au client");
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
