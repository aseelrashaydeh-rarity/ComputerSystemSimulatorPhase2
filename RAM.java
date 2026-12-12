/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */

public class RAM {

    private double totalCapacity;
    private double usedMemory;

    public RAM(double totalCapacity) {
        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("Invalid RAM capacity!");
        }

        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getUsedMemory() {
        return usedMemory;
    }

    public double getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean setTotalCapacity(double totalCapacity) {
        if (totalCapacity <= 0 || totalCapacity < usedMemory) {
            return false;
        }

        this.totalCapacity = totalCapacity;
        return true;
    }

    public void displayMemoryInfo() {
        System.out.println("Total Memory: " + totalCapacity + " GB");
        System.out.println("Used Memory: " + usedMemory + " GB");
        System.out.println("Available Memory: " + getAvailableMemory() + " GB");
    }

    public boolean allocateMemory(double amount) {
        if (amount <= 0 || amount > getAvailableMemory()) {
            return false;
        }

        usedMemory += amount;
        return true;
    }

    public boolean releaseMemory(double amount) {
        if (amount <= 0 || amount > usedMemory) {
            return false;
        }

        usedMemory -= amount;
        return true;
    }
}

