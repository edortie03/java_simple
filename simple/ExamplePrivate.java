class Exam {
    private String name;

    public Exam(String name){
        this.name = name;
    }
    private void Clear() {
        System.out.println("The String is: " + name);
    }
    public void Clean(){
        Clear();
    }
}
public class ExamplePrivate{
    public static void main (String[] args){
        Exam exa = new Exam("Toka");
        exa.Clean();
    }
}