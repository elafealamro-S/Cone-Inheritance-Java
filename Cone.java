/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emma
 */
public class Cone extends Circle{
    private double height;

    public Cone() {
    }

    public Cone(double radius, double height) {
        super(radius);
        this.height = height;
    }

    public Cone(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
    
    public double getVolume(){
    
        return(1.0/3.0) * super.getArea()*height;
    }
    @Override
    public double getArea(){
    
    return super.getArea()+ Math.PI* super.getRadius()* Math.sqrt(Math.pow(super.getRadius(), 2)+Math.pow(height, 2));
    }
    
    /**
     *
     * @return
     */
    @Override
    public String toString(){
    
        return "base radius =" + super.getRadius() + ",color" + super.getColor()+ ",height" + this.height + ",Volume" + this.getVolume() + ",Surface Area:" + this.getArea();
        
    }
    
    
    
    
    
}

