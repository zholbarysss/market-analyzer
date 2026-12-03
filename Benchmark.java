import algorithms.*;
import java.util.Random;
import java.util.Arrays;
public class Benchmark {
    @SuppressWarnings("unused")
    private static volatile double result;
    public static double[] run(double[] arr){
        BruteForce bf=new BruteForce(arr);
        PrefixSum ps=new PrefixSum(arr);
        FenwickTree ft=new FenwickTree(arr);
        SegmentTree st=new SegmentTree(arr);
        int count=10000;
        int[] left=new int[count];
        int[] right=new int[count];
        Random random=new Random(42);
        for(int i=0;i<count;i++){
            int a=random.nextInt(arr.length);
            int b=random.nextInt(arr.length);
            left[i]=Math.min(a,b);
            right[i]=Math.max(a,b);
        }
        double[] times=new double[4];
        for(int algorithm=0;algorithm<4;algorithm++){
            double[] runs=new double[5];
            for(int round=-2;round<5;round++){
                double sum=0;
                long start=System.nanoTime();
                for(int i=0;i<count;i++){
                    int l=left[i];
                    int r=right[i];
                    switch(algorithm){
                        case 0:sum+=bf.rangeSum(l,r);break;
                        case 1:sum+=ps.rangeSum(l,r);break;
                        case 2:sum+=ft.rangeSum(l,r);break;
                        case 3:sum+=st.rangeSum(l,r);break;
                    }
                }
                long end=System.nanoTime();
                result=sum;
                if(round>=0){
                    runs[round]=(end-start)/1000000.0;
                }
            }
            Arrays.sort(runs);
            times[algorithm]=runs[2];
        }
        return times;
    }
}