class pair<u,v>{
    u first;
    v second;
    public pair(u f,v s){
        first=f;
        second = s;
    }
}
class Bucket{
    List<pair<Integer,Integer>> list;
    public Bucket(){
        list = new LinkedList<pair<Integer,Integer>>();
    }
    public void put(int key,int value){
        for(pair<Integer,Integer> p:list){
            if(p.first == key){
                p.second= value;
               // break;
               return;
               
            }
        }
    list.addFirst(new pair<Integer,Integer>(key,value));
    }
    public int get(int key){
        for(pair<Integer,Integer> p:list){
            if(p.first == key){
                return p.second;
            }
        }
    return -1;
    }
    public void remove(int key){
        for(pair<Integer,Integer> p:list){
            if(p.first == key){
                list.remove(p);
                return;
            }
        }
    }
}
class MyHashMap {
    Bucket[] buckets;
    int keyRange =769;


    public MyHashMap() {
        this.buckets= new Bucket[keyRange];
        for(int i=0;i<keyRange;i++){
            this.buckets[i]= new Bucket();
        }
    }
    public int getIndex(int key){
        return key % keyRange;
    }
    
    public void put(int key, int value) {
        int bucketidx = this.getIndex(key);
        this.buckets[bucketidx].put(key,value);
        
    }
    
    public int get(int key) {
        int bucketidx = this.getIndex(key);
        return this.buckets[bucketidx].get(key);
        
    }
    
    public void remove(int key) {
        int bucketidx = this.getIndex(key);
        this.buckets[bucketidx].remove(key);
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */