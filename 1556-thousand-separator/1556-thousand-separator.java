class Solution {
    public String thousandSeparator(int n) {
        String s = String.valueOf(n);
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i));

            if ((s.length() - i - 1) % 3 == 0 && i != s.length() - 1) {
                sb.append(".");
            }
        }

        return sb.toString();
    }
}