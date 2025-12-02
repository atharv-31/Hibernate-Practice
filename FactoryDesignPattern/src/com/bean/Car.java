package com.bean;

public class Car {
private Engine engine;

public Car(Engine e) {
	this.engine=engine;
}

public void start() {
	engine.engineStart();
	System.out.println("Car startes");
}
}
