/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fawrytask1.Entity;

import engine.Engine;

/**
 *
 * @author anegm
 */
public class Cars 
{
    
    private int speedcar = 0;
    private Engine engine;
    
    public Cars (Engine engine) 
    {
        this.engine = engine;
    }
    
    public void start() {
        speedcar = 0;
        engine.updateSpeed(speedcar);
        System.out.println("Car started");
    }
    
    public void stop() {
        if (speedcar == 0) 
        {
            System.out.println("Car stopped");
        } 
        else 
        {
            System.out.println("Can't stop car speed not zero");
        }
    }
    
    
    public void accelerate() {
        if (speedcar < 200) {
            speedcar += 20;
            engine.updateSpeed(speedcar);
            engine.Increase();
            System.out.println("Car speed: " + speedcar);
        }
    }
    
    public void brake() 
    {
        if (speedcar > 0) 
        {
            speedcar -= 20;
            engine.updateSpeed(speedcar);
            engine.Decrease();
            System.out.println("Car speed: " + speedcar);
        }
    }
    
    public void selectEngine (Engine engine) {
        this.engine = engine;
        System.out.println("Engine Selected");
    }
    
    
}
