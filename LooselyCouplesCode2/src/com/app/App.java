package com.app;

import com.bean.Car;
import com.bean.DiselEngine;
import com.bean.PetrolEngine;

public class App {
	
	public static void main(String args[]) {
		
		
		DiselEngine diselEngine=new DiselEngine();
		
		Car swift=new Car(diselEngine);
		
		PetrolEngine  petrolengine=new PetrolEngine();
		
		Car swift2 =new Car(petrolengine);
		
	}

}
