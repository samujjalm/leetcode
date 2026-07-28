package day10;

public class MultiplyStrings {
    public static String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0"; // otherwise the leading-zero trim below would yield ""
        }

        // Grade-school multiplication. The key positional fact: digit i of num1 times
        // digit j of num2 always lands in result slots i+j (carry) and i+j+1 (units),
        // so no separate shifting or row-summing is needed.
        int[] product = new int[num1.length() + num2.length()];
        for (int i = num1.length() - 1; i >= 0; i--) {
            for (int j = num2.length() - 1; j >= 0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int sum = mul + product[i + j + 1]; // include what is already there
                product[i + j + 1] = sum % 10;
                product[i + j] += sum / 10;         // += because carries accumulate
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int digit : product) {
            // Skip only LEADING zeros; once digits start, zeros are significant.
            if (sb.length() > 0 || digit != 0) {
                sb.append(digit);
            }
        }
        return sb.toString();
    }
}
