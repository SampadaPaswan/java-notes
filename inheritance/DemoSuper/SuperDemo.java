class Box {
    double width;
    double height;
    double depth;
    double volume() {
        return width * height * depth;
    }

    Box (Box ob) {
        width = ob.width;
        height = ob.height;
        depth = ob.depth;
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
        double weight ;
         BoxWeight(BoxWeight ob) { 
            super(ob);
            weight = ob.weight;

         }
         BoxWeight(double w, double h, double d, double m) { 
            super(w, h, d);
            weight = m;
         }

         BoxWeight() {
            super();
            weight = -1;
         }
         BoxWeight(double len, double m) {
            super(len);
            weight = m;
         }

    }
