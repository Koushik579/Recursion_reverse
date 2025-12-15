package recursion_4;

/**
 *
 * @author Koushik
 */
public class Recursion_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Recursion_4 obj = new Recursion_4();
       String rev = obj.reverse("Hello");
        System.out.println("Reversed " + rev);
    }
    public String reverse(String str)
    {
        if(str.equals(""))
        {
            return "";
        }
        return (str.charAt(str.length()-1)+reverse((str.substring(0,str.length()-1))));
    }

    
}
