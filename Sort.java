import java.util.Arrays;

public class Sort {

    public static String sortString(String str) {
        
        char[] chars = str.toCharArray();

        Arrays.sort(chars);

        return new String(chars);
    }

    public static void main(String[] args) {
        System.out.println(sortString("Baku"));     
        System.out.println(sortString("dcba"));     
        System.out.println(sortString("hello"));    
    }
}
