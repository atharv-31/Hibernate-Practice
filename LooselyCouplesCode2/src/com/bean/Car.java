package com.bean;

public class Car {
	
	private Engine engine;
	
//	public Car() {
//		engine=new DiselEngine();
//	}
	
	public Car(Engine engine) {
		this.setEngine(engine);
	}

	
	void start() {
		
		getEngine().engineStart();
		System.out.println("Car starts");
	}
	
	public Engine getEngine() {
		return engine;
	}
	
	public void setEngine(Engine engine) {
		this.engine=engine;
	}
}
