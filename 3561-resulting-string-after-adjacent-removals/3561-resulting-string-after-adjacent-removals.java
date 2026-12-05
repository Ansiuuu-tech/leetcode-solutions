class Solution {

    public String resultingString(String s) {
        int n = 0;
        char ch[] = new char[100000];
        for (char c : s.toCharArray()) {
            if (n > 0 && (Math.abs(ch[n - 1] - c) == 1 || Math.abs(ch[n - 1] - c) == 25))
                n--;

            else
                ch[n++] = c;
        }

        return new String(ch, 0, n);
    }
}