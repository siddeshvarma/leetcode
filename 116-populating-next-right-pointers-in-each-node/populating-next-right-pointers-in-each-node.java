/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
       // ArrayList<ArrayList<Integer>>arr=new ArrayList<>();
        Queue<Node>q=new LinkedList<>();
        if(root==null)return root;
        q.offer(root);
        while(!q.isEmpty() ){
            int size=q.size();
           // ArrayList<Integer>temp=new ArrayList<>();
            Node prev=q.peek();
            for(int i=0;i<size;i++){
                Node num=q.poll();
                prev.next=num;
                prev=num;
                if(num.left!=null){
                    q.offer(num.left);
                }
                if(num.right!=null){
                    q.offer(num.right);
                }
                //temp.add(num.val);
            }
            prev.next=null;
            //arr.add(temp);
        }return root;
    }
}