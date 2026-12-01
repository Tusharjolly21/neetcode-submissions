class MyHashSet {
    boolean[] hashArray;

    public MyHashSet() {
        hashArray = new boolean[1000001];
    }
    
    public void add(int key) {
        if(hashArray[key]==false){
            hashArray[key] = true;
        }
    }
    
    public void remove(int key) {
        if(hashArray[key]==true){
            hashArray[key] = false;
        }
    }
    
    public boolean contains(int key) {
            return hashArray[key];
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */