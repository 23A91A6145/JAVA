        // Encapsulation 
// Hide the internal details of your classes, exposing only what is necessary to the outside world.


class Human
{
    private int age =21; // this is only acessed in same class
    private String name="cherry";
        // we can acess these using methods 
    public int getAge()
    {
        return age;
    }
    public String getName()
    {
        return name;
    }

}
public class Encapsulation1 {
    public static void main(String[] args) {
        Human obj = new Human();
        // obj.age=11;
        // obj.name="naveen";
        // System.out.println(obj.name);

        // acessing private variables and printing out
        System.out.println(obj.getName() + " : " + obj.getAge());
    }
}
