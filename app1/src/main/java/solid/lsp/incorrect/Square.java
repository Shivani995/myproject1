package solid.lsp.incorrect;

public class Square extends Rectangle {
    public void setHeight(float height){
        this.height=height;
        this.width=height;
    }
    public void setWidth(float width){
        this.width=width;
        this.height=width;
    }
    public static void main(String[] args) {
        Rectangle rectangle=new Rectangle();
        rectangle.setHeight(25);
        rectangle.setWidth(12);
        System.out.println("read of rectangle "+rectangle.area());
        Rectangle square=new Rectangle();
        square.setHeight(6);
        square.setWidth(7);
        System.out.println("read of square "+square.area());
    }
}
