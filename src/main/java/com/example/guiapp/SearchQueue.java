import java.util.LinkedList;
import java.util.Queue;

public class SearchQueue {

    private Queue<String> searchRequests;

    public SearchQueue (){
        searchRequests = new LinkedList<>();
    }

    public void addSearch(String search){
        searchRequests.offer(search);
    }
    public String processSearch(){
        return searchRequests.peek();
    }

    public void removeSearch(){
        searchRequests.poll();
    }

}
