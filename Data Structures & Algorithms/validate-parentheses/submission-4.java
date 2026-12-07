class Solution {

    private static final Map<Character, Character> BRACKET_PAIRS = Map.of(
        '(', ')',
        '{', '}',
        '[', ']'
    );

    public boolean isValid(String s) {
        if ((s.length() & 1) == 1) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            Character expectedClosing = BRACKET_PAIRS.get(current);

            if (expectedClosing != null) {
                stack.push(current);
            } else if (stack.isEmpty() || BRACKET_PAIRS.get(stack.pop()) != current) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}