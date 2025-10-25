/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clien2;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;


/**
 *
 * @author HP
 */
public class Clien2 {

    public static void main(String[] args)throws Exception {
        
        //Connexion au serveu
        Socket socket=new Socket("localhost",5000);
        System.out.println("le clien connecte...");
        //recupérer les flux
          DataInputStream in = new DataInputStream(socket.getInputStream());
           DataOutputStream out = new DataOutputStream(socket.getOutputStream());
           
           //Envoyer Clien ID
         int ClienId=2;
         out.writeInt(ClienId);
        
        //siser 3 nombre 
        Scanner read = new Scanner(System.in);
         System.out.println("entre le premier nombre :   ");
        int nombre1=read.nextInt();
          System.out.println("Entrez 1 pour addition, 2 pour la soustraction, 3 pour la multiplication, 4 pour la division");
        int OperationNumber=read.nextInt();
           System.out.println("entre le deuxieme nombre  ");
        int nombre2=read.nextInt();
        
        
        
         //Envoyer 3 nombres (0 à 255)
          out.writeInt(nombre1);
          out.writeInt(OperationNumber);
          out.writeInt(nombre2);
          String Operation=" ";
          //pour bien affichage 
          switch(OperationNumber){
              case 1:Operation=" + ";
              break;
              
              case 2:Operation=" - ";
              break;
              
              case 3:Operation=" * ";
              break;
              
              case 4:Operation=" / ";
              break;
              
              default:Operation="inconu";
          }
        System.out.println("Envoyer : "+nombre1+" "+Operation+" "+nombre2);
        //Lire la resulta envoyée par le serveur (1 octet)
        int result=in.readInt();
        System.out.println("result recue "+result);
        
         //Fermer
        socket.close();
        
    }
}
