// if car can reach the target with less or same number of jumpes as the car in Front of her, so they will arrive in the same fleet


class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Map<Integer, Integer> positionsIndexes = new HashMap<>();
        for(int i = 0; i < n; i++){
            positionsIndexes.put(position[i], i);
        }

        Arrays.sort(position);
        int countFleets = 1;
        int toCatch = position[n - 1];

        for(int i = n - 2; i >= 0; i--){
            double jumpes1 = (double)(target - toCatch)/speed[positionsIndexes.get(toCatch)];
            double jumpes2 = (double)(target - position[i])/speed[positionsIndexes.get(position[i])];
            if(jumpes2 > jumpes1) {
                countFleets++;
                toCatch = position[i];
            }
        }

        return countFleets;
    }
}
