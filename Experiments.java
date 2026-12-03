import algorithms.*;
import java.util.Arrays;
import java.util.Random;
public class Experiments {
    @SuppressWarnings("unused")
    private static volatile double result;
    public static void main(String[] args)throws Exception{
        double[] prices=DataLoader.load("NVDA");
        updateBenchmark(prices);
        profitBenchmark(prices);
        sizeBenchmark(prices);
    }
    public static void updateBenchmark(double[] arr){
        BruteForce bf=new BruteForce(arr);
        PrefixSum ps=new PrefixSum(arr);
        FenwickTree ft=new FenwickTree(arr);
        SegmentTree st=new SegmentTree(arr);
        int count=10000;
        int[] indexes=new int[count];
        double[] values=new double[count];
        Random random=new Random(42);
        for(int i=0;i<count;i++){
            indexes[i]=random.nextInt(arr.length);
            values[i]=100+random.nextDouble()*100;
        }
        String[] names={"Brute Force","Prefix Sum","Fenwick Tree","Segment Tree"};
        System.out.println("\n=== POINT UPDATE BENCHMARK ===");
        for(int a=0;a<4;a++){
            double[] times=new double[5];
            for(int round=-2;round<5;round++){
                long start=System.nanoTime();
                for(int i=0;i<count;i++){
                    switch(a){
                        case 0:bf.update(indexes[i],values[i]);break;
                        case 1:ps.update(indexes[i],values[i]);break;
                        case 2:ft.update(indexes[i],values[i]);break;
                        case 3:st.update(indexes[i],values[i]);break;
                    }
                }
                long end=System.nanoTime();
                if(round>=0){
                    times[round]=(end-start)/1000000.0;
                }
            }
            Arrays.sort(times);
            System.out.printf("%s: %.4f ms%n",names[a],times[2]);
        }
    }
    public static void profitBenchmark(double[] arr){
        SegmentTree st=new SegmentTree(arr);
        String[] names={"Brute Force","Linear","Segment Tree"};
        int count=100;
        System.out.println("\n=== MAXIMUM PROFIT BENCHMARK ===");
        for(int a=0;a<3;a++){
            double[] times=new double[5];
            for(int round=-2;round<5;round++){
                double sum=0;
                long start=System.nanoTime();
                for(int i=0;i<count;i++){
                    switch(a){
                        case 0:sum+=MaximumProfit.bruteForce(arr,0,arr.length-1);break;
                        case 1:sum+=MaximumProfit.linear(arr,0,arr.length-1);break;
                        case 2:sum+=st.rangeProfit(0,arr.length-1);break;
                    }
                }
                long end=System.nanoTime();
                result=sum;
                if(round>=0){
                    times[round]=(end-start)/1000000.0;
                }
            }
            Arrays.sort(times);
            System.out.printf("%s: %.4f ms%n",names[a],times[2]);
        }
    }
    public static void sizeBenchmark(double[] arr){
        int[] sizes={100,500,1000,2000,arr.length};
        System.out.println("\n=== DATASET SIZE COMPARISON ===");
        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n",
            "Size","Brute Force","Prefix Sum","Fenwick Tree","Segment Tree");
        for(int size:sizes){
            if(size>arr.length){
                continue;
            }
            double[] data=Arrays.copyOf(arr,size);
            double[] times=Benchmark.run(data);
            System.out.printf("%-10d %-15.4f %-15.4f %-15.4f %-15.4f%n",
                size,times[0],times[1],times[2],times[3]);
        }
    }
}