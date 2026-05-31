    // String buffer 
// used to operate on immutable data of strings 
// sb is also threads safe

public class Stringbuffer1 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("charan");

        // methods 
        System.out.println(sb.capacity()); // returns more -- it stors extra storage
        System.out.println(sb.length());

        sb.append("reddy");
        sb.delete(2,4); 
        sb.insert(6, "kumar");
        System.out.println(sb);

    }
}
