package geometry;

import java.awt.Graphics;

public class Donut extends Circle {
	private int innerRadius;

	public Donut() {

	}

	public Donut(Point center, int radius, int innerRadius) {
		super(center, radius);
		this.innerRadius = innerRadius;
	}

	public Donut(Point center, int radius, int innerRadius, boolean selected) {
		this(center, radius, innerRadius);
		this.selected = selected;
	}
	
	@Override
	public void draw(Graphics q) {
		super.draw(q);
		q.drawOval(center.getX() - innerRadius,center.getY() - innerRadius, innerRadius * 2, innerRadius * 2);
	}

	@Override
	public double area() {
		return super.area() - innerRadius * innerRadius * Math.PI;
	}

	
	public boolean contains(int x, int y) {
		Point click = new Point(x, y);
		return contains(click) && center.distance(click) >= innerRadius;
	}


	public boolean contains(Point p) {
		return contains(p.getX(), p.getY());
	}

	@Override
	public String toString() {
		return super.toString() + ", innerRadius: " + innerRadius;
	}

	@Override
	public boolean equals(Object o) {
		if (o instanceof Donut) {
			Donut temp = (Donut) o;
			if (center.equals(temp.getCenter()) && radius == temp.getRadius() && innerRadius == temp.getInnerRadius()) {
				return true;
			}
		}
		return false;
	}

	public int getInnerRadius() {
		return innerRadius;
	}

	public void setInnerRadius(int innerRadius) {
		this.innerRadius = innerRadius;
	}
//	
//	@Override
//	public void moveTo(int x, int y) {
//		this.x=x;
//		this.y = y;
//		
//	}
	
	@Override
	public void moveBy(int byX, int byY) {
		//TODO Auto-generated method stub
	}
}


