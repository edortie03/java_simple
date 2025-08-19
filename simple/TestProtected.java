class Hostel {
    protected String name;
    public Hostel(String name){
        this.name = name;
    }
    protected void Mabibo(){
        System.out.println(name);
    }
}
class Room extends Hostel{
    public Room(String name){
        super(name);
    }
    public void Makongo(){
        System.out.println(name + " is good.");
        Mabibo();
    }
}
public class TestProtected{
    public static void main(String[] args){
        Room rom = new Room("ARU");
        rom.Makongo();
    }
}