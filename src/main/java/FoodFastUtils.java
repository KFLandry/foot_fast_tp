import java.time.Year;

public class FoodFastUtils {

    public static String deliveryPlanner(int n){
        String result = "";

        if (n % 2 == 0) {
            result =  "FizzBuzz";
        }
        if (n % 3 == 0) {
            result = "Fizz";
        }
        if (n % 5 == 0)
            result = "Buzz";

        return result.isEmpty() ? Integer.toString(n) : result;
    }

    public static boolean isLeapYear(int year){
          return  Year.isLeap(year);
    }

    public static String anonymize(String text) {
        if (text.length() <= 2) {
            return text;
        }
        String[] chars = text.split("");
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < text.length() - 1; i++) {
            sb.append(chars[(text.length() - i)]);
        }
        return sb.toString();
    }

    public int sumUpTo(int n){
       int result = 0;
       for (int i = 1; i <= n; i++){
           result += i;
       }
       return  result;
    }
}
