/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */

public class FlashDrive extends Storage {

    public FlashDrive(String name, double totalCapacity) {
        super(name, totalCapacity);
    }

    @Override
    public double getAvailableCapacity() {
        return getTotalCapacity() - getUsedCapacity();
    }

    @Override
    public boolean store(double amount) {
        if (amount <= 0 || amount > getAvailableCapacity()) {
            return false;
        }

        return super.store(amount);
    }

    @Override
    public boolean remove(double amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            return false;
        }

        return super.remove(amount);
    }

    @Override
    public void displaySpecifications() {
        System.out.println("Device Name: " + getName());
        System.out.println("Type: " + getType());
        System.out.println("Total Capacity: " + getTotalCapacity() + " GB");
        System.out.println("Used Capacity: " + getUsedCapacity() + " GB");
        System.out.println("Available Capacity: " + getAvailableCapacity() + " GB");
    }
    
    @Override
    public void readData() {
        System.out.println("Reading data from Flash Drive...");
        System.out.println("Flash Drive read speed: 150 MB/s");
    }

    @Override
    public void writeData() {
        System.out.println("Writing data to Flash Drive...");
        System.out.println("Flash Drive write speed: 100 MB/s");
    }
    @Override
    public String getType() {
        return "Flash Drive";
    }
}

