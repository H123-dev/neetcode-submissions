class LRUCache {
    HashMap<Integer,Integer> cacheMap;
    LinkedHashSet<Integer> lastUsed;
    int length;
    public LRUCache(int capacity) {
        this.cacheMap = new HashMap<>();
        this.lastUsed = new LinkedHashSet<>();
        this.length = capacity;
    }
    
    public int get(int key) {
        int v = cacheMap.getOrDefault(key, -1);
        if(v!=-1)
            lastUsed.addFirst(key);
        return v;
    }
    
    public void put(int key, int value) {
        if(!(this.cacheMap.containsKey(key) || this.cacheMap.keySet().size()<this.length)) {
            int leastUsed = this.lastUsed.removeLast();
            this.cacheMap.remove(leastUsed);
        }
        this.cacheMap.put(key,value);
        this.lastUsed.addFirst(key);
    }
}
