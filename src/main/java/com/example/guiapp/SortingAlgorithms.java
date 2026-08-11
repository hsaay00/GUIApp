import java.util.Comparator;

public class SortingAlgorithms implements Comparator<Medicine> {

    @Override
    public  int compare(Medicine med1, Medicine med2){

        if (med1.getPrice() < med2.getPrice()){
            return -1;
        } else if (med1.getPrice() == med2.getPrice()){
            return 0;
        }

        return 1;
    }

    public int compareByName(Medicine med1, Medicine med2){
        return med1.getName().compareToIgnoreCase(med2.getName());

    }

}
