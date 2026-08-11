import java.util.HashMap;

public class MedicineHashTable {

    private HashMap<String, Medicine> medicineLookup;

    public MedicineHashTable(){
        medicineLookup = new HashMap<>();
    }

    public void addMedicine(Medicine medicine){
        medicineLookup.put(medicine.getName(), medicine);
    }

    public Medicine findMedicine(String name){
        return medicineLookup.get(name);
    }

}
