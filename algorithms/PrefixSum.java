package algorithms;
public class PrefixSum {
    private double[] arr;
    private double[] prefix;
    public PrefixSum(double[] arr){
        this.arr=arr.clone();
        prefix=new double[arr.length+1];
        build();
    }
    private void build(){
        for(int i=0;i<arr.length;i++){
            prefix[i+1]=prefix[i]+arr[i];
        }
    }
    public double rangeSum(int l,int r){
        return prefix[r+1]-prefix[l];
    }
    public void update(int i,double value){
        arr[i]=value;
        build();
    }
}