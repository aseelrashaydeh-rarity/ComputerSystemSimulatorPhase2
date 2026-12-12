/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */


import java.util.ArrayList;

public class Computer {

    private String model;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean isPoweredOn;
    private ArrayList<Connectable> peripherals;

    public Computer(String model, CPU cpu, RAM ram, Storage storage) {

        if (model == null || model.trim().isEmpty()
                || cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("Invalid computer specifications!");
        }

        this.model = model;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.isPoweredOn = false;
        this.peripherals = new ArrayList<>();
    }

    public void powerOn() {
        isPoweredOn = true;
        System.out.println("Computer is now ON.");
    }

    public void shutDown() {
        isPoweredOn = false;
        System.out.println("Computer is now OFF.");
    }

    public void displayPowerStatus() {
        if (isPoweredOn) {
            System.out.println("Computer is ON.");
        } else {
            System.out.println("Computer is OFF.");
        }
    }

    public void displaySpecifications() {
        System.out.println("Computer Model: " + model);

        System.out.println("\nCPU Specifications:");
        cpu.displaySpecifications();

        System.out.println("\nRAM Specifications:");
        ram.displayMemoryInfo();

        System.out.println("\nStorage Specifications:");
        storage.displaySpecifications();
    }

    // Hardware Upgrades

    public boolean replaceStorage(Storage newStorage) {

        if (isPoweredOn) {
            System.out.println("Cannot replace storage! Computer must be OFF.");
            return false;
        }

        if (newStorage == null) {
            System.out.println("Invalid storage!");
            return false;
        }

        storage = newStorage;
        System.out.println("Storage replaced successfully.");
        return true;
    }

    public boolean upgradeRAM(RAM newRAM) {

        if (isPoweredOn) {
            System.out.println("Cannot upgrade RAM! Computer must be OFF.");
            return false;
        }

        if (newRAM == null) {
            System.out.println("Invalid RAM!");
            return false;
        }

        if (newRAM.getTotalCapacity() <= ram.getTotalCapacity()) {
            System.out.println("New RAM must have a higher capacity!");
            return false;
        }

        ram = newRAM;
        System.out.println("RAM upgraded successfully.");
        return true;
    }

    public boolean replaceCPU(CPU newCPU) {

        if (isPoweredOn) {
            System.out.println("Cannot replace CPU! Computer must be OFF.");
            return false;
        }

        if (newCPU == null) {
            System.out.println("Invalid CPU!");
            return false;
        }

        cpu = newCPU;
        System.out.println("CPU replaced successfully.");
        return true;
    }

    // Runtime Polymorphism

    public void readFromStorage() {
        storage.readData();
    }

    public void writeToStorage() {
        storage.writeData();
    }

    // Peripheral Devices

    public void connectPeripheral(Connectable device) {

        if (device == null) {
            System.out.println("Invalid peripheral device!");
            return;
        }

        if (peripherals.contains(device)) {
            System.out.println("Device is already connected!");
            return;
        }

        device.connect();
        peripherals.add(device);
    }

    public void disconnectPeripheral(Connectable device) {

        if (device == null || !peripherals.contains(device)) {
            System.out.println("Device is not connected!");
            return;
        }

        device.disconnect();
        peripherals.remove(device);
    }

    public void displayConnectedDevices() {

        if (peripherals.isEmpty()) {
            System.out.println("No peripheral devices connected.");
            return;
        }

        System.out.println("Connected Peripheral Devices:");

        for (Connectable device : peripherals) {
            System.out.println("- " + device.getName());
        }
    }

    // Getters

    public String getModel() {
        return model;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return isPoweredOn;
    }
}


