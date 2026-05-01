package com.util;

import com.bean.Engine;
import com.bean.PetrolEngine;
import com.bean.DiselEngine;
import com.bean.ElectricEngine;

public class EngineFactory {
	
	public static Engine getEngine(String type) {
		switch (type.toLowerCase()) {
		case  "petrol" : return new PetrolEngine();
		case "disel" : return new DiselEngine();
		case "electric" : return new ElectricEngine();
		
		default :
			throw new IllegalArgumentException("This engine is not availabel");
		}
		
	}

}
