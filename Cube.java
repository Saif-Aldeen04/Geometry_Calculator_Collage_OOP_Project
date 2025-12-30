package CollageProject;

public class Cube extends ThreeDShape{

    private double side;

        Cube(){
        }

        Cube(double s){
            side = s;
        }

        Cube(String c,double s){
            setColor(c);
            side = s;
        }

        public double getSide() {
            return side;
        }

        public void setSide(double s){
            side = s;
        }

        public double getArea() {
            return side * side * 6;
        }

        public double getPerimeter() {
            return side * 12;
        }

        public double getVolume() {
            return side * side * side;
        }

        public String toString(){
            return "This is cube with radius "+getSide()+"\nArea: "+getArea()+"\nPerimeter: "+getPerimeter()+
                    "\nVolume: "+getVolume();
        }

        public String howToDraw(){
            return "The Cube";
        }

        public String getName(){
            return "Cube";
        }
}
