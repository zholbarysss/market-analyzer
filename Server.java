import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import algorithms.*;
public class Server {
    private static double[] prices;
    private static double[] original;
    private static SegmentTree st;
    private static void load(String symbol)throws Exception{
        if(!Arrays.asList("AAPL","MSFT","NVDA","TSLA","GOOGL").contains(symbol)){
            throw new IllegalArgumentException("Invalid symbol");
        }
        prices=DataLoader.load(symbol);
        if(prices.length==0){
            throw new IllegalArgumentException("Empty dataset");
        }
        original=prices.clone();
        st=new SegmentTree(prices);
    }
    private static void send(HttpExchange e,int status,String type,String text)throws Exception{
        byte[] bytes=text.getBytes(StandardCharsets.UTF_8);
        e.getResponseHeaders().set("Content-Type",type+"; charset=UTF-8");
        e.sendResponseHeaders(status,bytes.length);
        e.getResponseBody().write(bytes);
        e.close();
    }
    private static String param(HttpExchange e,String key){
        String query=e.getRequestURI().getQuery();
        if(query!=null){
            for(String part:query.split("&")){
                String[] pair=part.split("=",2);
                if(pair.length==2&&pair[0].equals(key)){
                    return pair[1];
                }
            }
        }
        throw new IllegalArgumentException("Missing parameter: "+key);
    }
    private static String dataset(){
        StringBuilder dates=new StringBuilder("[");
        for(int i=0;i<DataLoader.dates.length;i++){
            if(i>0)dates.append(",");
            dates.append("\"").append(DataLoader.dates[i]).append("\"");
        }
        dates.append("]");
        return "{\"prices\":"+Arrays.toString(prices)+",\"dates\":"+dates+"}";
    }
    public static void main(String[] args)throws Exception{
        load("AAPL");
        HttpServer server=HttpServer.create(new InetSocketAddress("localhost",8080),0);
        server.createContext("/",e->{
            try{
                String path=e.getRequestURI().getPath();
                String response;
                switch(path){
                    case "/api/data":
                        load(param(e,"symbol"));
                        response=dataset();
                        break;
                    case "/api/analyze":
                        int l=Integer.parseInt(param(e,"l"));
                        int r=Integer.parseInt(param(e,"r"));
                        if(l<0||r>=prices.length||l>r){
                            throw new IllegalArgumentException("Invalid range");
                        }
                        response="{\"sum\":"+st.rangeSum(l,r)
                            +",\"min\":"+st.rangeMin(l,r)
                            +",\"max\":"+st.rangeMax(l,r)
                            +",\"average\":"+st.rangeAverage(l,r)
                            +",\"profit\":"+st.rangeProfit(l,r)+"}";
                        break;
                    case "/api/benchmark":
                        response=Arrays.toString(Benchmark.run(prices));
                        break;
                    case "/api/update":
                        int i=Integer.parseInt(param(e,"i"));
                        double value=Double.parseDouble(param(e,"value"));
                        if(i<0||i>=prices.length||!Double.isFinite(value)||value<=0){
                            throw new IllegalArgumentException("Invalid update");
                        }
                        prices[i]=value;
                        st.update(i,value);
                        response=dataset();
                        break;
                    case "/api/reset":
                        prices=original.clone();
                        st=new SegmentTree(prices);
                        response=dataset();
                        break;
                    case "/":
                    case "/index.html":
                        send(e,200,"text/html",Files.readString(Path.of("frontend/index.html")));
                        return;
                    case "/style.css":
                        send(e,200,"text/css",Files.readString(Path.of("frontend/style.css")));
                        return;
                    case "/script.js":
                        send(e,200,"application/javascript",Files.readString(Path.of("frontend/script.js")));
                        return;
                    default:
                        send(e,404,"text/plain","Not found");
                        return;
                }
                send(e,200,"application/json",response);
            }catch(Exception ex){
                try{
                    send(e,400,"text/plain",String.valueOf(ex.getMessage()));
                }catch(Exception ignored){
                    e.close();
                }
            }
        });
        server.start();
        System.out.println("Server running at http://localhost:8080");
    }
}