class Humaen {
    String name;
    int age; 
Humaen (String name, int age) {
    this.name = name;
    this.age = age;
}
public class Hot{
    public static void before(Humaen h){
        h.name = "clean";
        h.age = 10;
    } 
    public static void main(String[] args){
        Humaen hum = new Humaen("dirty", 045);
        System.out.println("Before update: " + hum.name +" " + hum.age);

        before(hum);
        System.out.println("After update: " + hum.name + " " + hum.age);
    }
}
}