
class TimeMap {

    private Map<String, ArrayList<Pair<Integer, String>>> theMap;

    public TimeMap() {
        theMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Pair<Integer, String> pair = new Pair<Integer, String>(timestamp, value);
        if(theMap.containsKey(key)) theMap.get(key).add(pair);
        else theMap.put(key, new ArrayList<>(List.of(pair)));
    }
    
    public String get(String key, int timestamp) {
        List<Pair<Integer, String>> values = theMap.get(key);
        if(values == null) return "";
        int lo = 0;
        int hi = values.size() - 1;
        while(lo < hi){
            int mid = (lo + hi + 1)/2;
            Pair<Integer, String> midPair = values.get(mid);
            if(midPair.getKey() == timestamp) return midPair.getValue();
            else if(midPair.getKey() < timestamp) lo = mid;
            else hi = mid - 1;
        }
        if(values.get(lo).getKey() <= timestamp) return values.get(lo).getValue();
        else return "";
    }
}
