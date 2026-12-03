import algorithms.BruteForce;
import algorithms.PrefixSum;
import algorithms.FenwickTree;
import algorithms.SegmentTree;
import algorithms.MaximumProfit;
public class Main {
    public static void main(String[] args){
        double[] prices={100,120,110,150,130};
        BruteForce bf=new BruteForce(prices);
        PrefixSum ps=new PrefixSum(prices);
        FenwickTree ft=new FenwickTree(prices);
        SegmentTree st=new SegmentTree(prices);
        int l=1;
        int r=3;
        System.out.println("=== RANGE SUM ===");
        System.out.println("Brute Force: "+bf.rangeSum(l,r));
        System.out.println("Prefix Sum: "+ps.rangeSum(l,r));
        System.out.println("Fenwick Tree: "+ft.rangeSum(l,r));
        System.out.println("Segment Tree: "+st.rangeSum(l,r));
        System.out.println("=== MARKET ANALYSIS ===");
        System.out.println("Minimum: "+st.rangeMin(l,r));
        System.out.println("Maximum: "+st.rangeMax(l,r));
        System.out.println("Average: "+st.rangeAverage(l,r));
        System.out.println("=== MAXIMUM PROFIT ===");
        System.out.println("Brute Force: "+MaximumProfit.bruteForce(prices,l,r));
        System.out.println("Linear: "+MaximumProfit.linear(prices,l,r));
        System.out.println("Segment Tree: "+st.rangeProfit(l,r));
        System.out.println("=== AFTER UPDATE ===");
        prices[2]=140;
        bf.update(2,140);
        ps.update(2,140);
        ft.update(2,140);
        st.update(2,140);
        System.out.println("Brute Force: "+bf.rangeSum(l,r));
        System.out.println("Prefix Sum: "+ps.rangeSum(l,r));
        System.out.println("Fenwick Tree: "+ft.rangeSum(l,r));
        System.out.println("Segment Tree: "+st.rangeSum(l,r));
        System.out.println("Minimum: "+st.rangeMin(l,r));
        System.out.println("Maximum: "+st.rangeMax(l,r));
        System.out.println("Average: "+st.rangeAverage(l,r));
        System.out.println("Profit Brute Force: "+MaximumProfit.bruteForce(prices,l,r));
        System.out.println("Profit Linear: "+MaximumProfit.linear(prices,l,r));
        System.out.println("Profit Segment Tree: "+st.rangeProfit(l,r));
    }
}