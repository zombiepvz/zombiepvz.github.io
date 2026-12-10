import java.util.Hashtable;

public class test {
    public static void main(String[] args) {
        Hashtable<String, String> ht = new Hashtable<>();
        ht.put("USA", "Washington DC");
        ht.put("France", "Paris");
        ht.put("Japan", "Tokyo");

        System.out.println("Hashtable contents: " + ht);
    }
}
// Output: Hashtable contents: {USA=Washington DC, Japan=Tokyo, France=Paris} (Order may vary)