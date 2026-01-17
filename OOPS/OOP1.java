public class OOP1 {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.setColor("Pink");
        System.out.println(p1.getColor());

    }

}

class Pen {
   private String color;
   private int tip;

    String getColor(){
        return this.color;
    }

    void setColor(String newColor) {
        this.color = newColor;
    }

    int getTip(){
        return this.tip;
    }

    void setTip(int newTip) {
        this.tip = newTip;
    }

}
