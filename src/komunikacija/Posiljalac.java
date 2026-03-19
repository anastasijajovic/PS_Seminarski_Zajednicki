/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Korisnik
 */

import java.io.ObjectOutputStream;
import java.net.Socket;

public class Posiljalac {
    private ObjectOutputStream out;

    public Posiljalac(Socket socket) {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void posalji(Object obj) {
        try {
            out.reset();
            out.writeObject(obj);
            out.flush();  // važno da se podaci odmah pošalju
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}