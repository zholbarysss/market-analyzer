package algorithms;

public class BruteForce {
    private double[] arr;

    public BruteForce(double[] arr){
        this.arr=arr.clone();
    }

    public double rangeSum(int l,int r){
        double sum=0;
        for(int i=l;i<=r;i++){
            sum+=arr[i];
        }
        return sum;
    }

    public void update(int i,double value){
        arr[i]=value;
    }
}