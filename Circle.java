package CollageProject;

public class Circle extends Shape{

    private double radius;

        Circle(){
        }

        Circle(double r){
            radius = r;
        }

        Circle(String c,double r){
            radius = r;
            setColor(c);
        }

        public double getRadius(){
            return radius;
        }

        public void setRadius(double r){
            radius = r;
        }

        public double getArea(){
            return radius * radius * Math.PI;
        }

        public double getPerimeter(){
            return 2 * radius * Math.PI;
        }

        public String toString(){
            return "This is circle with radius "+getRadius()+"\nArea: "+getArea()+"\nPerimeter: "+getPerimeter();
        }

        @Override
        public String howToDraw(){
            return "The Circle";
        }

        public String getName(){
            return "Circle";
        }
}
