package abstractClassShape.services;

import abstractClassShape.models.*;
import java.util.Scanner;

public class ShapeArray{
	
	public static void main(String[] args) {
		
		Scanner scr = new Scanner(System.in);
		double radius = 0.0;
		double height = 0.0;
		
		System.out.println("To create a sphere, please enter a value for the radius.");
		radius = scr.nextDouble();
		Sphere sphere = new Sphere(radius);
		
		System.out.println("To create a cylinder, please first enter a value for the radius.");
		radius = scr.nextDouble();
		System.out.println("Next, please enter a value for the height.");
		height = scr.nextDouble();
		Cylinder cylinder = new Cylinder(radius, height);
		
		System.out.println("To create a cone, please first enter a value for the radius.");
		radius = scr.nextDouble();
		System.out.println("Next, please enter a value for the height.");
		height = scr.nextDouble();
		Cone cone = new Cone(radius, height);
		
		
		Shape[] shapeArray = {
			sphere,
			cylinder,
			cone
		};
		
		for (Shape shape : shapeArray) {
			
			System.out.println(shape.toString());
			
			System.out.println("-----------------------------");
		}
		
		scr.close();
	}
}