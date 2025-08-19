class Mikono {
    String g;
    int e;
Mikono (String g, int e){
    this.g = g;
    this.e = e;
 }
}
public class Hands {
    public static void Update (Mikono m){
        m.g = "hello";
        m.e = 20;
        }
    public static void main (String[] args) {
        Mikono myMikono = new Mikono("kubwa", 30);
        System.out.println("Before update: " + myMikono.g + " " + myMikono.e);
        Update(myMikono);
        System.out.println("After update: " + myMikono.g + " " + myMikono.e);
    
    }
}