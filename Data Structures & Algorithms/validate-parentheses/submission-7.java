class Solution {
    public boolean isValid(String s) {

        if ((s.length() & 1) == 1) {
            return false;
        }

        Stack<Character> bucket = new Stack<>();
        // char[] PO = new char[]{'(', '{', '['};
        // char[] PC = new char[]{')', '}', ']'};

        Map<Character, Character> PAIR = Map.of(
            '(', ')',
            '{', '}',
            '[', ']'
        );

        
        for(char c: s.toCharArray()) {
            if(PAIR.containsKey(c)) {
                bucket.push(c);
            }
            else {
                if(bucket.empty()) {
                    return false;
                }
                Character tc = bucket.pop();
                Character m = PAIR.get(tc);
                // System.out.println(c);
                // System.out.println(tc);
                // System.out.println(m);
                if(m == null || !m.equals(c)) {
                    return false;
                }
            }
        }

        return bucket.empty();
    }
}

// ([{}

// ([{