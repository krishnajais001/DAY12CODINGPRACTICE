abstract class Shape{
    abstract public double  perimeter();
    abstract public double area();
}

// Cicle
class Circle extends Shape{
  double radius;
    Circle(double r){
        radius = r;
    }
    
    @Override
    public double perimeter(){
        return (2*Math.PI*radius);
    }

    @Override
    public double area(){
        return (Math.PI*radius*radius);
    }
}
// Rectangle
class Rectangle extends Shape{
    double length;
    double breadth;

    Rectangle(double l , double b){
       length=l;
       breadth=b;
    }

    @Override
    public double perimeter(){
        return 2*(length+breadth);
    }

    @Override
    public double area(){
        return (length*breadth);
    }
}

class stuChall {
    public static void main(String[] args) {
        Shape cir=new Circle(10);
        Shape Rec=new Rectangle(10,20);
        
        System.out.println("Perimeter of Circle : "+cir.perimeter());

        System.out.println("Area of Circle : "+cir.area());

        System.out.println("Perimeter of Rectangle : "+Rec.perimeter());

        System.out.println("Area of Rectangle : "+Rec.area());
    }
}
