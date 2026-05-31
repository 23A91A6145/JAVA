    // Strings 
// used to store text datatype values 


public class String1 {
    public static void main(String[] args) {
        String name = new String("Chery");
        System.out.println(name);
        System.out.println(name.hashCode()); // used for storage purposes in heap addresses
        // to add we use concations
        System.out.println("Hello " + name);
    }
}
