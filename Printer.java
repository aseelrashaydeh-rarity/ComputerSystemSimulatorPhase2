/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */

public class Printer extends Peripherals implements Connectable {

    public Printer(String name) {
        super(name);
    }

    @Override
    public void connect() {
        System.out.println("Printer connected.");
    }

    @Override
    public void disconnect() {
        System.out.println("Printer disconnected.");
    }
}

