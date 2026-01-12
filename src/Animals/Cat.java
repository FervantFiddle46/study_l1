package Animals;

public class Cat {

    private String type;
    private String name;
    private String color;
    private int age;


    public static int catCounter = 0;

    private static void counterImplement(){
        catCounter++;
    }

    public Cat(String type, String name, String color, int age){
        this.type = type;
        this.name = name;
        this.color = color;
        this.age = age;
        counterImplement();
    }

    public Cat(String type, String name, String color){
        new Cat(type, name, color, age: 0);
    }

    public void setName(String value) {
        type = value;
    }

    public String getName(){
        return name;
    }

    public void sayMeow() {
        System.out.println(this.name + " say: 'MEOW!'");
    }

    public String getColor() {
        return color;
    }

    public int getAge() {
        return age;
    }

    public String getType() {
        return type;
    }
}
