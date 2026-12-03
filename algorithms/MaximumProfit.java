package algorithms;
public class MaximumProfit {
    public static double bruteForce(double[] arr,int l,int r){
        double profit=0;
        for(int i=l;i<=r;i++){
            for(int j=i+1;j<=r;j++){
                profit=Math.max(profit,arr[j]-arr[i]);
            }
        }
        return profit;
    }
    public static double linear(double[] arr,int l,int r){
        double minPrice=arr[l];
        double profit=0;
        for(int i=l+1;i<=r;i++){
            profit=Math.max(profit,arr[i]-minPrice);
            minPrice=Math.min(minPrice,arr[i]);
        }
        return profit;
    }
}