import java.util.ArrayList;
import java.util.HashMap;

public class MedicineGraph {

    HashMap< Medicine, ArrayList<Medicine>> graph;

   public MedicineGraph(){
       graph = new HashMap<>();
    }

    public void addMedicine (Medicine medicine){
       graph.put(medicine, new ArrayList<>());

    }

    public void addEdge(Medicine med1, Medicine med2){
       graph.get(med1).add(med2);
       graph.get(med2).add(med1);

    }

    public boolean checkEdge(Medicine med1, Medicine med2){
       return graph.get(med1).contains(med2);

    }

    public ArrayList<Medicine> findRelatedMedicines(Medicine medicine){
       return graph.get(medicine);

    }
}
