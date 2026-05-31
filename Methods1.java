        // Methods 
// to return value anywhere and using and getting outputs

class Computer
{
    public void playMusic()   // void has no return statements
    {
        System.out.println("Music playing...");
    }
    public String getMePen(int cost)  //public methods are used to acess anywhere
    {
        return "pen";
    }
}


public class Methods1 {
    public static void main(String[] args) {
        // To acess (idea) or class we need to create object
        Computer obj =new Computer();
        obj.playMusic();
        obj.getMePen(4);   // wont get output due to string
        String str=obj.getMePen(5);
        System.out.println(str);
    }
    
}
