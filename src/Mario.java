import java.awt.*;

public class Mario {
    String name;
    Image image;
    int xpos;
    int ypos;
    double dx;
    double dy;
    int width;
    int height;
    Rectangle hitbox;

    public Mario(){
        hitbox = new Rectangle(xpos,ypos,width,height);
        //the convention for making a rectangle
    }

    public Mario(int xposInput, int yposInput, double dxInput,
                 double dyInput, int widthInput, int heightInput){
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;

        hitbox = new Rectangle(xpos,ypos,width,height);
    }
    /*
    public void move(char key) {
        if (key == 'w') { // move forward
            ypos = ypos + speed;
        } else if (key == 's') {
            ypos = ypos - speed;
        } // move backward
        else if (key == 'd') {
            xpos = xpos + speed;
        } else if (key == 'a') {
            xpos = xpos - speed;
        }
    }*/
    public static void main(String[] args) {

    }
}

//a double is a decimal
