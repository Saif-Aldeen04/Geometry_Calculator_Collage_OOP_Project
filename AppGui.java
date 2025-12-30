package CollageProject;

import javax.swing.JOptionPane;

public class AppGui {

    static int numberOfShapes;
    static double sumOfArea = 0;

    public static void main(String[] args){

        String input = JOptionPane.showInputDialog("Enter number of shapes, shapes and values"+'\n'+"Example: 2 Cricle 20 Cube 15");
        String[] parts =input.split(" ");

        numberOfShapes = Integer.parseInt(parts[0]);

        if ((numberOfShapes < 2) && (args.length % 2 != 0)){
            JOptionPane.showMessageDialog(null, "Number of shapes should be at least 2",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (int i = 2; i < parts.length; i +=2){
            if (Double.parseDouble(parts[i]) < 0){
                JOptionPane.showMessageDialog(null, "There is not long with minus",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        for (int i = 1; i < parts.length-1; i += 2){
            if(parts[i].toLowerCase().equals("circle")){

                Circle circle1 = new Circle();
                circle1.setRadius(Double.parseDouble(parts[i+1]));
                sumOfArea += circle1.getArea();

            }else if(parts[i].toLowerCase().equals("cube")){

                Cube cube1 = new Cube();
                cube1.setSide(Double.parseDouble(parts[i+1]));
                sumOfArea += cube1.getArea();

            }else{

                JOptionPane.showMessageDialog(null, "Invalid shape!",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "The total area is: "+sumOfArea,
                "Total area", JOptionPane.PLAIN_MESSAGE);
    }
}
