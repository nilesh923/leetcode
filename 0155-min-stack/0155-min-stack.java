class Node{
    int val;
    int min;
    public Node(int v,int t){
        val = v;
        min = t;
    }

}
class MinStack {
    Stack<Node> stk;
    //Stack<Integer> minstk;


    public MinStack() {
        stk = new Stack<Node>();
       // minstk = new Stack<>();
    }
    
    public void push(int value) {
        if(stk.isEmpty()){
        stk.push(new Node(value,value));
        return;
        }
        Node ndetop = stk.peek();
        int minn =  ndetop.min;
        if(minn<value){
            stk.push(new Node(value,minn));
        }else{
            stk.push(new Node(value,value));
        }
    }
    
    public void pop() {
        stk.pop();
    }
    
    public int top() {
        if(!stk.isEmpty()){
            Node ndetpp =stk.peek();
            return ndetpp.val;
        }
    return -1;
    }
    
    public int getMin() {
        if(!stk.isEmpty()){
            Node ndetopo = stk.peek();
            return ndetopo.min;
        }
    return -1;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */