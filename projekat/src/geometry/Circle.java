package geometry;

import java.awt.Graphics;

public class Circle extends Shape {
	
	private int radius;
	private Point center;
	 
	
	public Circle() {
		
	}
	
	public Circle(Point center, int radius) {
		this.center = center;
		this.radius = radius;
	}
	
	public Circle(Point center, int radius, boolean selected) {
		this(center,radius);
		this.selected = selected;
	}
	
	public double area() {
		return radius * radius * Math.PI;
	}
	
	public double circumference() {
		return 2 * radius * Math.PI;
	}
	

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}

	public Point getCenter() {
		return center;
	}

	public void setCenter(Point center) {
		this.center = center;
	}

	@Override
	public void draw(Graphics g) {
		g.drawOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);
		
		

		
		
	}

	

	

}
