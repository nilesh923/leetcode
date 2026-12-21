class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
    Set<String> set = new HashSet<>();
    Set<String> result = new HashSet<>();
    for(int i=0;i<s.length()-9 ;i++){
        if(set.contains(s.substring(i,i+10))){
            result.add(s.substring(i,i+10));
        }
        set.add(s.substring(i,i+10));
    }
    return new ArrayList<>(result);
    }
}