/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */


public abstract class Storage {

    private String name;
    private double totalCapacity;
    private double usedCapacity;

    public Storage(String name, double totalCapacity) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid storage name!");
        }

        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("Invalid storage capacity!");
        }

        this.name = name;
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    public String getName() {
        return name;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getUsedCapacity() {
        return usedCapacity;
    }

    public double getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public boolean store(double amount) {
        if (amount <= 0 || amount > getAvailableCapacity()) {
            return false;
        }

        usedCapacity += amount;
        return true;
    }

    public boolean remove(double amount) {
        if (amount <= 0 || amount > usedCapacity) {
            return false;
        }

        usedCapacity -= amount;
        return true;
    }

    public void displaySpecifications() {
        System.out.println("Device Name: " + name);
        System.out.println("Type: " + getType());
        System.out.println("Total Capacity: " + totalCapacity + " GB");
        System.out.println("Used Capacity: " + usedCapacity + " GB");
        System.out.println("Available Capacity: " + getAvailableCapacity() + " GB");
    }
    
    public abstract void readData();

    public abstract void writeData();

    public abstract String getType();
}

