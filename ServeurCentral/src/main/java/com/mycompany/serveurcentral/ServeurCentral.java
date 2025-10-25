/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.serveurcentral;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author HP
 */


public class ServeurCentral {
     public static boolean Allumer = true;
     
    public static void main(String[] args) throws Exception {
       
        
        //cree le serveur en port 5000
        ServerSocket serveur = new ServerSocket(5000);
        System.out.println("Le serveur est en attente...");
          
        
        //Tread pour Fermer Le Serveur
           new Thread(() -> {
                Scanner sc = new Scanner(System.in);
                while (Allumer) {
                    System.out.print("️Entrez 1 pour fermer le serveur : ");
                    int val = sc.nextInt();
                    if (val == 1) {
                        Allumer = false;
                        try {
                            serveur.close(); // إغلاق ServerSocket لإيقاف accept()
                        } catch (IOException e) { }
                        System.out.println(" Le serveur va s arrêter...");
                        break;
                    }
                }
            }).start();
           
           
           
        //bocle infiner cree tread pour tout clien 
        while (Allumer) {
            
            try{
            Socket socket = serveur.accept();
            System.out.println("Nouveau Client connecte");

            // cree un objet TreadServer pour tout clien 
            ClientHandler handler = new ClientHandler(socket);
            new Thread(handler).start(); //commencer  en  tread 
            }catch(IOException e){
                  if (Allumer) {
            System.out.println("️ Erreur d acceptation : " + e.getMessage());
        } else {
            System.out.println(" Le serveur a ete arrete correctement.");
        }
                
            }
            
             
            }
        }
    }

         
         
   class ClientHandler implements Runnable {
       public  Socket socket;

    // Constructor du l'objet 
    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

   
    public void run() {
        try { //tester le code 
            
            
            // Lire et Envoyer les donner 
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            
         
            
            
            //Lire les variable est L'opperation 
            int ClienId = in.readInt();
            System.out.println("Bonjour Clien "+ClienId+" dans G8S1 ISIL Serveur");
            int nombre1 = in.readInt();
            int operation = in.readInt();
            int nombre2 = in.readInt();
            int resultat = 0;//pour stocker la résultat

            switch (operation) {
                case 1: resultat = nombre1 + nombre2; break;
                case 2: resultat = nombre1 - nombre2; break;
                case 3: resultat = nombre1 * nombre2; break;
                case 4:
                    //pour eviter  le cas non défini
                    if (nombre2 != 0) resultat = nombre1 / nombre2;
                    else {
                         System.out.println("Erreur: Division par zero");
                        socket.close();
                        return;
                    }
                    break;
                default:
                    System.out.println("Operation inconnue");
                    socket.close();
                    return;
            }

            out.writeInt(resultat);
            System.out.println("Resultat envoye au client "+ClienId+" : " + resultat);
            
           
           
           
                
            

            socket.close();

        } catch (IOException e) {
            System.out.println("Problem dans le reseau ou la connexion ");
            e.printStackTrace(); // affichage du problem dans le console 
        }
    }
}
   

