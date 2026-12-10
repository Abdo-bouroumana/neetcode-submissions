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

// I will do a BFS
// after visiting a node, I will create a clone of it, then add to hashMap where the key is the node value and value is the node ref

class Solution {
    public Node bfs(Node node){
        if(node == null) return null;
        Map<Integer, Node> nodesMap = new HashMap<>(); 
        Queue<Node> queue = new ArrayDeque<>();
        Node head = new Node(node.val);
        queue.offer(node);
        nodesMap.put(head.val, head);
        while(!queue.isEmpty()){
            Node nod = queue.poll();
            for(Node n : nod.neighbors){
                if(nodesMap.containsKey(n.val)){
                    nodesMap.get(nod.val).neighbors.add(nodesMap.get(n.val));
                }else{
                    Node clone = new Node(n.val);
                    nodesMap.get(nod.val).neighbors.add(clone);
                    nodesMap.put(n.val, clone);
                    queue.offer(n);
                }

            }
        }
        return head;
    }
    public Node cloneGraph(Node node) {
        return bfs(node);
    }
}