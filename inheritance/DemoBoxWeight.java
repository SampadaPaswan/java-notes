
class Box {
    double width;
    double height;
    double depth;
    double volume() {
        return width * height * depth;
    }
    Box(double w, double h, double d){
        width=w;
        height=h;
        depth=d;
    }

    Box() {
        width = -1;
        height = -1;
        depth = -1;
    }





}

    class BoxWeight extends Box {
        double weight;//weight of box
        //constructor for BoxWeight
 

BoxWeight(double w, double h, double d){
    width=w;
    height=h;
    depth=d;
    weight= m;
}
    }







class DemoBoxWeight {
    public static void main(String[] args) {
        BoxWeight mybox1  = new BoxWeight(10, 20, 15, 34, 3);
        BoxWeight mybox2 = new BoxWeight(2, 3, 4, 0.076);
        double vol;
         vol = mybox1.volume();
         System.out.println("volume of mybox2 is " + vol);
         System.out.println("Weight of mybox2 is " + mybox2.weight);
    }
}