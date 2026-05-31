// Methods 
// to return value anywhere and using and getting outputs

class Computer2 {
    public void playMusic() {
        System.out.println("Music playing...");
    }

    public String getMePen(int cost) {  //public methods are used to access anywhere
        if (cost > 10)
            return "pen";
        else
            return "Nothing";    // Added missing semicolon
    }
}

public class Methods2 {
    public static void main(String[] args) {
        // To access (idea) or class we need to create object
        Computer2 obj = new Computer2();
        obj.playMusic();
        String str = obj.getMePen(7);
        System.out.println(str);
    }
}