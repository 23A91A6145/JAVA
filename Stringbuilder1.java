    // String builder 
// it is faster than string buffer but not threads safe
// all methoda are similar to string buffer for to change or modify immutable data

public class Stringbuilder1 {
    public static void main(String[] args) {
        StringBuilder sb =new StringBuilder("Raju");

        // methods 
        System.out.println(sb.capacity()); // returns more -- it stors extra storage
        System.out.println(sb.length());

        sb.append("reddy");
        sb.delete(2,4); 
        sb.insert(6, "kumar");
        System.out.println(sb);

    }
}
