package com.app;

import com.bean.Car;
import com.bean.ElectricEngine;
import com.bean.Engine;
import com.util.EngineFactory;

public class App {
public static void main(String args[]) {
	
	Engine electricEngine=EngineFactory.getEngine("electric");
	
	Car car=new Car(electricEngine);
	car.start();

	Car car1=new Car(EngineFactory.getEngine("petrol")); 
	
	car1.start();
}
}
