class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] ch = hamsters.toCharArray();
        int ans = 0;
        //base case
        if (("H" + hamsters + "H").contains("HHH")) {
            return -1;
        }

        if (ch[0] == 'H' && ch[1] == '.') {
            ch[1] = '#';
            ans++;
        }
        if (ch[n - 1] == 'H' && ch[n - 2] == '.') {
            ch[n - 2] = '#';
            ans++;
        }

        for (int i = 1; i < n - 1; i++) {

            if (ch[i] == 'H') {
                if (ch[i - 1] == '.' && ch[i + 1] == '.') {
                    ch[i + 1] = '#';
                    ans++;
                } else if (ch[i - 1] == '.' && ch[i + 1] == 'H') {
                    ch[i - 1] = '#';
                    ans++;
                } else if (ch[i - 1] == 'H' && ch[i + 1] == '.') {
                    ch[i + 1] = '#';
                    ans++;
                }
            }
        }
        return ans;

    }
}