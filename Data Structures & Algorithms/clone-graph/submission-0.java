/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null){
            return node;
        }
        HashMap<Node, Node> map = new HashMap<>();
        Queue<Node> q = new ArrayDeque<>();
        map.put(node, new Node(node.val));
        q.offer(node);
        while(!q.isEmpty()){
            Node temp = q.poll();
            for(Node each : temp.neighbors){
                if(!map.containsKey(each)){
                    map.put(each, new Node(each.val));
                    q.offer(each);
                }
                map.get(temp).neighbors.add(map.get(each));
            }
        }
        return map.get(node);
    }
}