package com.app;

import com.bean.Car;
import com.bean.ElectricEngine;
import com.util.EngineFactory;
import com.bean.Engine;

public class App {

	public static void main(String[] args) {
		
		Engine electricEngine=(ElectricEngine) EngineFactory.getEngine("electric");
	    
	     Car car=new Car(electricEngine);
	     
	     Car car1=new Car( EngineFactory.getEngine("petrol"));
	}
}
