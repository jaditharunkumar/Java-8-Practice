package com.java8features01;

import java.util.Arrays;
import java.util.List;


//2. Reference to an instance method of a particular object
public class Demo1 {
	public void display(String name) {
		System.out.println("Hello " + name);
	}

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Rohith", "Rahul", "Kiran");

		Demo1 d = new Demo1();

		names.forEach(d::display);
	}
}
