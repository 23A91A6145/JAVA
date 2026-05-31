        // Strings 
// string methods and strings are directly immutable    

public class String2 {
    public static void main(String[] args) {
        String name = "May i go!";  // new String("ram")
        
        // String methods examples
        System.out.println("Character at index 5: " + name.charAt(5));  // prints 'g'
        System.out.println("Length: " + name.length());                 // prints length
        System.out.println("Uppercase: " + name.toUpperCase());     // converts to uppercase
        System.out.println("Substring: " + name.substring(0, 3)); // prints "May"
    }
}