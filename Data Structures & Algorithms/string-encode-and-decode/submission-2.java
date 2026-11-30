class Solution {

    public String encode(List<String> strs) {
        final StringBuilder ans = new StringBuilder();
        for(String str: strs) {
            ans.append(str.length()) // "0@"
            .append("@")
            .append(str);
        }
        return ans.toString();
    }

    public List<String> decode(String str) { // "0@"
        List<String> res = new ArrayList<>();
        int ind = 0;
        int num = 0;
        while(ind < str.length()) {
            int[] nums = getNumbers(str, ind);       // 
            // int count = countDigits(num) + 1;   //
            ind = nums[0] + nums[1];
            res.add(str.substring(nums[1], ind));
            // ind += count + num;
            // if(ind <= 1) {
            //     return res;
            // }
        }
        return res;
    }

    private int[] getNumbers(final String str, final int startInd) {
        int num = 0;
        for(int i = startInd; i < str.length(); i++) {
            char c = str.charAt(i);
            if(!Character.isDigit(c)) {
                return new int[]{num, i + 1};
            }
            num = num * 10 + (c - '0');
        }
        return new int[]{num, str.length()};
    }


    // private int countDigits(int n) {
    //     int res = 0;
    //     while(n > 0) {
    //         res++;
    //         n /= 10;
    //     }
    //     return res;
    // }
}


// ["Hello","World"]
// "1Hello2World"