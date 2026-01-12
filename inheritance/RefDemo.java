class RefDemo { 
public static void main(String[] args) {
    BoxWeight weightbox = new BoxWeight(3, 5, 7);
    Box plainbox = new Box();
    double vol;
    vol = weightbox.volume();
    System.out.println("Volume of weightbox is " + weightbox.weight);
    System.out.println("Weightbox is " + weightbox.weight );
    System.out.println();
    //assign BoxWeight reference to Box reference
    plainbox = weightbox;
    vol = plainbox.volume();
    System.out.println("volume of plainbox is " + weightbox.weight);
    System.out.println("volume of plainbox is " + weightbox.weight);

}
}