
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class LRUCache {
    HashMap<Integer,Integer> cacheMap;
    DoubleListNodeSet lastUsed;
    int length;
    public LRUCache(int capacity) {
        this.cacheMap = new HashMap<>();
        this.lastUsed = new DoubleListNodeSet();
        this.length = capacity;
    }
    
    public int get(int key) {
        int v = cacheMap.getOrDefault(key, -1);
        if(v!=-1)
            lastUsed.addLast(key);
        return v;
    }
    
    public void put(int key, int value) {
        if(!(this.cacheMap.containsKey(key) || this.cacheMap.keySet().size()<this.length)) {
            int leastUsed = this.lastUsed.removeFirst();
            this.cacheMap.remove(leastUsed);
        }
        this.cacheMap.put(key,value);
        this.lastUsed.addLast(key);
    }
}

public class DoubleListNodeSet {
    ListNode first;
    ListNode last;
    Map<Integer,ListNode> nodeMap;
    public DoubleListNodeSet () {
        this.first = new ListNode(-100);//dummy node
        this.last = first;
        this.nodeMap = new HashMap<>();
    }

    private void removeAny (int val) {
        //going in assuming the contains check was alr done
        ListNode prevNode = this.nodeMap.get(val);
        prevNode.next = prevNode.next.next;

        //update the nodeMap
        this.nodeMap.remove(val);
        if(prevNode.next!=null) {
            this.nodeMap.put(prevNode.next.val,prevNode);
        }

        //incase last gets removed reset its pointer
        if(this.last.val == val)
            this.last = prevNode;
    }

    public int removeFirst () {
        if(this.first.next==null)
            return -1;
        int firstVal = this.first.next.val;
        removeAny(firstVal);
        return firstVal;
    }

    public void addLast(int val) {
        ListNode currNode = new ListNode(val);
        if(nodeMap.containsKey(val)) {
            removeAny(val);
        }
        ListNode prevNode = this.last;
        this.nodeMap.put(val,prevNode);
        this.last.next = currNode;
        this.last = currNode;
    }
}


