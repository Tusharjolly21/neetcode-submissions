class MyHashMap {
    int[] hashArray;

    public MyHashMap() {
        hashArray = new int[1000001];
        Arrays.fill(hashArray, -1);
    }
    
    public void put(int key, int value) {
        hashArray[key] = value;
    }
    
    public int get(int key) {
        return hashArray[key];
    }
    
    public void remove(int key) {
        hashArray[key] = -1;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */