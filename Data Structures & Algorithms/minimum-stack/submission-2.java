class MinStack {

    private List<Integer> stack;
    int size;
    Integer min;
    int minIndx;

    public MinStack() {
        stack = new ArrayList<>();
        size = 0;
        setMinToMax();
    }
    
    public void push(int val) {
        stack.add(val);
        size++;
        if(min >= val) {
            min = val;
            minIndx = size - 1;
        }
    }
    
    public void pop() {
        if(size <= 1) {
            setMinToMax();
        }
        size--;
        stack.remove(size);
        if(minIndx == size && size > 0) {
            min = stack.get(0);
            for(int i = 1; i < size; i++) {
                if(min >= stack.get(i)) {
                    min = stack.get(i);
                    minIndx = i;
                }
            }
        }
    }
    
    public int top() {
        return stack.get(size - 1);
    }
    
    public int getMin() {
        return min;
    }

    public void setMinToMax() {
        min = Integer.MAX_VALUE;
    }
}
