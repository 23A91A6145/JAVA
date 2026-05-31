

        // User inputs 
// Taking inputs from user, while at the compilation, to take dynamic values

import java.util.Scanner; // import java.util.* -- both are same

class Scanner1 {
    public static void main(String[] args) {
        // Scanner sc = new Scanner();
        Scanner sc = new Scanner(System.in); 
        System.out.println("what your's name");
        String name = sc.nextLine();  // to scan strings data
        System.out.println("hello "+name);
        sc.close();  // close the scanner at the end
    }
}
