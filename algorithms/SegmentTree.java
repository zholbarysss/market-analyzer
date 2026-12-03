package algorithms;
public class SegmentTree {
    private double[] tree;
    private double[] minTree;
    private double[] maxTree;
    private double[] profitTree;
    private int n;
    public SegmentTree(double[] arr){
        n=arr.length;
        tree=new double[4*n];
        minTree=new double[4*n];
        maxTree=new double[4*n];
        profitTree=new double[4*n];
        build(arr,1,0,n-1);
    }
    private void build(double[] arr,int v,int tl,int tr){
        if(tl==tr){
            tree[v]=arr[tl];
            minTree[v]=arr[tl];
            maxTree[v]=arr[tl];
            profitTree[v]=0;
            return;
        }
        int tm=(tl+tr)/2;
        build(arr,2*v,tl,tm);
        build(arr,2*v+1,tm+1,tr);
        merge(v);
    }
    private void merge(int v){
        tree[v]=tree[2*v]+tree[2*v+1];
        minTree[v]=Math.min(minTree[2*v],minTree[2*v+1]);
        maxTree[v]=Math.max(maxTree[2*v],maxTree[2*v+1]);
        profitTree[v]=Math.max(
            Math.max(profitTree[2*v],profitTree[2*v+1]),
            maxTree[2*v+1]-minTree[2*v]
        );
    }
    private double query(int v,int tl,int tr,int l,int r){
        if(l>r){
            return 0;
        }
        if(l==tl&&r==tr){
            return tree[v];
        }
        int tm=(tl+tr)/2;
        return query(2*v,tl,tm,l,Math.min(r,tm))
             +query(2*v+1,tm+1,tr,Math.max(l,tm+1),r);
    }
    private double queryMin(int v,int tl,int tr,int l,int r){
        if(l>r){
            return Double.POSITIVE_INFINITY;
        }
        if(l==tl&&r==tr){
            return minTree[v];
        }
        int tm=(tl+tr)/2;
        return Math.min(
            queryMin(2*v,tl,tm,l,Math.min(r,tm)),
            queryMin(2*v+1,tm+1,tr,Math.max(l,tm+1),r)
        );
    }
    private double queryMax(int v,int tl,int tr,int l,int r){
        if(l>r){
            return Double.NEGATIVE_INFINITY;
        }
        if(l==tl&&r==tr){
            return maxTree[v];
        }
        int tm=(tl+tr)/2;
        return Math.max(
            queryMax(2*v,tl,tm,l,Math.min(r,tm)),
            queryMax(2*v+1,tm+1,tr,Math.max(l,tm+1),r)
        );
    }
    private double[] queryProfit(int v,int tl,int tr,int l,int r){
        if(l==tl&&r==tr){
            return new double[]{minTree[v],maxTree[v],profitTree[v]};
        }
        int tm=(tl+tr)/2;
        if(r<=tm){
            return queryProfit(2*v,tl,tm,l,r);
        }
        if(l>tm){
            return queryProfit(2*v+1,tm+1,tr,l,r);
        }
        double[] left=queryProfit(2*v,tl,tm,l,tm);
        double[] right=queryProfit(2*v+1,tm+1,tr,tm+1,r);
        double min=Math.min(left[0],right[0]);
        double max=Math.max(left[1],right[1]);
        double profit=Math.max(
            Math.max(left[2],right[2]),
            right[1]-left[0]
        );
        return new double[]{min,max,profit};
    }
    public double rangeSum(int l,int r){
        return query(1,0,n-1,l,r);
    }
    public double rangeMin(int l,int r){
        return queryMin(1,0,n-1,l,r);
    }
    public double rangeMax(int l,int r){
        return queryMax(1,0,n-1,l,r);
    }
    public double rangeAverage(int l,int r){
        return rangeSum(l,r)/(r-l+1);
    }
    public double rangeProfit(int l,int r){
        return queryProfit(1,0,n-1,l,r)[2];
    }
    private void update(int v,int tl,int tr,int i,double value){
        if(tl==tr){
            tree[v]=value;
            minTree[v]=value;
            maxTree[v]=value;
            profitTree[v]=0;
            return;
        }
        int tm=(tl+tr)/2;
        if(i<=tm){
            update(2*v,tl,tm,i,value);
        }else{
            update(2*v+1,tm+1,tr,i,value);
        }
        merge(v);
    }
    public void update(int i,double value){
        update(1,0,n-1,i,value);
    }
}