package CollageProject;

abstract public class Shape implements Drawable{

    private java.util.Date dateCreated = new java.util.Date();
    @SuppressWarnings("unused")
    private String color;

        public java.util.Date getDateCreated() {
            return dateCreated;
        }

        abstract public double getArea();

        abstract public double getPerimeter();

        Shape() {
        }

        Shape(String color) {
            this.color = color;
        }

        public void setColor(String c) {
            color = c;
        }
        abstract public String getName();
}
