package solid.lsp.correct;

import solid.lsp.incorrect.Rectangle;

public class Square implements Shape{
    private float side;
    @Override
    public float area(){
        return side*side;
    }
    public float getSide(){
        return side;
    }

    public void setSide(float side) {
        this.side = side;
    }

    public static void main(String[] args) {
        Rectangle rectangle=new Rectangle();
        rectangle.setWidth(10);
        rectangle.setHeight(12);
        System.out.println("Area of Rectangle"+rectangle.area());
       Square square=new Square();
        square.setSide(10);

        System.out.println("Area of Square "+square.area());

    }
}

