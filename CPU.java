/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */

public class CPU {

    private String model;
    private int numberOfCores;
    private double clockSpeed;
    private int accumulatorRegister;
    private int programCounter;

    public CPU(String model, int numberOfCores,
            double clockSpeed, int accumulatorRegister,
            int programCounter) {

        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid CPU model!");
        }

        if (numberOfCores <= 0) {
            throw new IllegalArgumentException("Invalid number of cores!");
        }

        if (clockSpeed <= 0) {
            throw new IllegalArgumentException("Invalid clock speed!");
        }

        this.model = model;
        this.numberOfCores = numberOfCores;
        this.clockSpeed = clockSpeed;
        this.accumulatorRegister = accumulatorRegister;
        this.programCounter = programCounter;
    }

    public String getModel() {
        return model;
    }

    public int getNumberOfCores() {
        return numberOfCores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulatorRegister() {
        return accumulatorRegister;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void setModel(String model) {
        if (model != null && !model.trim().isEmpty()) {
            this.model = model;
        }
    }

    public void setNumberOfCores(int numberOfCores) {
        if (numberOfCores > 0) {
            this.numberOfCores = numberOfCores;
        }
    }

    public void setClockSpeed(double clockSpeed) {
        if (clockSpeed > 0) {
            this.clockSpeed = clockSpeed;
        }
    }

    public void setAccumulatorRegister(int accumulatorRegister) {
        this.accumulatorRegister = accumulatorRegister;
    }

    public void setProgramCounter(int programCounter) {
        this.programCounter = programCounter;
    }

    public void displaySpecifications() {

        System.out.println("The Model: " + model);
        System.out.println("The number of cores: " + numberOfCores);
        System.out.println("Clock speed: " + clockSpeed);

    }

    public void resetRegisters() {
        accumulatorRegister = 0;
        programCounter = 0;
    }
}

