package com.bean;

public class Car {
	
	private DiselEngine engine;
	private PetrolEngine engine2;
	
	
	public Car() {
		engine=new DiselEngine();
		engine2=new PetrolEngine();
	}
	
	public void start() {
		engine.engineStart();
		engine2.engineStart();
		System.out.println("Car Starts");
	}

}
