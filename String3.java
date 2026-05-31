    // String methods 

public class String3 {
    public static void main(String[] args) {
        String str1 = "  Hello java! ";
        String str2 = " java";
        String str3 = "Java";

        System.out.println(str1.concat(str2));                    // string concatenation
        System.out.println(str2.trim().equals(str3));            // checking 2 strings are equal (trim str2)
        System.out.println(str2.trim().equalsIgnoreCase(str3));  // ignore case

        // substring -- return characters from start to end index (end exclusive)
        String sub = str1.substring(2, 7); // "Hello"
        System.out.println(sub);

        // indexOf -- return starting index of char or substring
        System.out.println(str1.indexOf("java"));

        // trim -- remove leading/trailing whitespace
        System.out.println(str1.trim());

        // startsWith() -- check if str3 starts with "J"
        System.out.println(str3.startsWith("J"));
    }
}