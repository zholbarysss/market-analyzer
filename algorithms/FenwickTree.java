package algorithms;
public class FenwickTree {
    private double[] arr;
    private double[] BIT;
    private int n;
    public FenwickTree(double[] arr){
        this.arr=arr.clone();
        n=arr.length;
        BIT=new double[n+1];
        for(int i=0;i<n;i++){
            add(i+1,arr[i]);
        }
    }
    private int lowbit(int i){
        return i&(-i);
    }
    private void add(int i,double delta){
        while(i<=n){
            BIT[i]+=delta;
            i+=lowbit(i);
        }
    }
    public double prefixSum(int i){
        double sum=0;
        while(i>0){
            sum+=BIT[i];
            i-=lowbit(i);
        }
        return sum;
    }
    public double rangeSum(int l,int r){
        return prefixSum(r+1)-prefixSum(l);
    }
    public void update(int i,double value){
        double delta=value-arr[i];
        arr[i]=value;
        add(i+1,delta);
    }
}