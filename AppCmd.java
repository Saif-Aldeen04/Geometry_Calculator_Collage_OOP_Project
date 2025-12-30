package CollageProject;

public class AppCmd {

    static int numberOfShapes;
    static double sumOfArea = 0;

        public static void main(String[] args){
            numberOfShapes =Integer.parseInt(args[0]);

            if ((numberOfShapes < 2) && (args.length % 2 != 0)){
                System.out.println("Number of shapes should be at least 2");
                return;
            }

            for (int i = 2; i < args.length; i +=2){
                if (Double.parseDouble(args[i]) < 0){
                    System.out.println("There is not long with minus");
                    return;
                }
            }

            for (int i = 1; i < args.length-1; i += 2){
                if(args[i].toLowerCase().equals("circle")){

                    Circle circle1 = new Circle();
                    circle1.setRadius(Double.parseDouble(args[i+1]));
                    sumOfArea += circle1.getArea();

                }else if(args[i].toLowerCase().equals("cube")){

                    Cube cube1 = new Cube();
                    cube1.setSide(Double.parseDouble(args[i+1]));
                    sumOfArea += cube1.getArea();

                }else{

                    System.out.println("Invalid shape!");
                    return;
                }
            }
            System.out.println("The total area is: "+sumOfArea);
        }
}
