package com.bean;

public class Car  {
   
    private Engine engine;
    
    //Constructor injection
    public Car(Engine engine) {
    	this.engine=engine;
    }
    
    public void start() {
    	engine.engineStart();
    	System.out.println("Car starts:");
    }
}

