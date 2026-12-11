class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<ArrayList<Integer>, ArrayList<String>> anagramGroups = new HashMap<>();
        for(String s : strs){
            ArrayList<Integer> strFreq = new ArrayList<>(Collections.nCopies(26, 0));
            for(char c : s.toCharArray()){
                int i = c - 'a';
                strFreq.set(i, strFreq.get(i) + 1);
            }
            if(anagramGroups.containsKey(strFreq)){
                anagramGroups.get(strFreq).add(s);
            }else{
                anagramGroups.put(strFreq, new ArrayList(List.of(s)));
            }
        }

        List<List<String>> result = new ArrayList<>();
        for(List<String> arr : anagramGroups.values()){
            result.add(arr);
        }
        return result;
    }
}
