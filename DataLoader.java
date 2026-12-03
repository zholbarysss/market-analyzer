import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public class DataLoader {
    public static String[] dates;
    public static double[] load(String symbol)throws Exception{
        List<String> lines=Files.readAllLines(
            Path.of("data",symbol+".csv")
        );
        ArrayList<Double> prices=new ArrayList<>();
        ArrayList<String> dateList=new ArrayList<>();
        for(int i=1;i<lines.size();i++){
            String[] parts=lines.get(i).split(",");
            dateList.add(parts[0]);
            prices.add(Double.parseDouble(parts[1]));
        }
        dates=dateList.toArray(new String[0]);
        double[] arr=new double[prices.size()];
        for(int i=0;i<arr.length;i++){
            arr[i]=prices.get(i);
        }
        return arr;
    }
}