class Solution {
    public int reverse(int x) {
        String str = Integer.toString(x);
        boolean isneg = str.startsWith("-");
        if (isneg) {
            str = str.substring(1);
        }
        String reverse = new StringBuilder(str).reverse().toString();
        if (isneg) {
            reverse = "-" + reverse;
        }
        try {
            return Integer.parseInt(reverse);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

}