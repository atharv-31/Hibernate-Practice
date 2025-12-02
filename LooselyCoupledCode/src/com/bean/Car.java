package com.bean;

public class Car {
  
	private Engine engine;
	
//	public Car () {
//		engine =new DiselEngine();
//	}
	
	//Loosely  Couple
		public Car(Engine e) {
			this.setEngine(engine);
		}
		
		
		void start() {
			getEngine().engineStart();
			
			System.out.println("Car Satrt");
		}
	
	public Engine getEngine() {
		return engine;
	}


	public void setEngine(Engine engine) {
		this.engine = engine;
	}


	
	
	
	
}
