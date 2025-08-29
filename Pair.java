/**
 * TODO: ทำให้คลาสนี้เป็น Generic <K, V> ที่สามารถเก็บอ็อบเจกต์ได้ 2 ชนิด
 */
public class Pair <K,V>{ 
    
    private final V Value ;
    private final K key ;
    
    
    public Pair(K key,V value){
    this.key=key;
    this.Value=value; 
    }
    public V getValue(){
       return this.Value;
    }
    public K getKey(){
     return this.key;
    }
}