package codility;

public class githubCodility {

    /**
     * We have a small bridge, that carries a maximum weight U at a single time
     * Line of N cars waiting to cross the bridge, weight of cars are given as an array WEIGHT
     *    weight of nth car is WEIGHT[n]
     *
     * At most 2 cars can be on the bridge at the same time, as one car leaves the bridge another car enters
     *     Although this can lead to a situation where the 2 different car weight exceeds the weight of the bridge
     *     When a driver turns back, all cars behind them move one position closer to the bridge. Driver turning back removed
     *
     *      Find the minimum number of drivers so that the bridge will not be overloaded
     *
     *
     * @param args
     */
    public static int solution(int U, int[] weight) {
        // Implement your solution here
        int minDrivers = 0;
        int[] bridge = new int[2];
        int carsAllowedInBridge = 0;
        int bridgeWeight = 0;

        for(int i = 0; i < weight.length; i++){

            //when bridge reaches 0, let car pass through
            if(carsAllowedInBridge == 2){
                bridge[0] = bridge[1]; //Let a car pass through
                carsAllowedInBridge--;
            }

           //check car weight before entering bridge
            int currentWeight = bridgeWeight + weight[i];

            if(currentWeight <= U){
                bridge[carsAllowedInBridge] = weight[i]; // car enters bridge
                bridgeWeight  += weight[i]; //calculate the weight of the bridge

                minDrivers++;
            }

            carsAllowedInBridge++; //decrease the allowed cars in bridge
        }

        return minDrivers;
    }

    public static void main(String[] args) {

    }
}
