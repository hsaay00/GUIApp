import java.util.Stack;

public class MedicineStack {

    private Stack<Medicine> recentlyViewed;

    public MedicineStack(){
        recentlyViewed = new Stack<>();
    }

    public void addMedicine(Medicine medicine){
        recentlyViewed.push(medicine);
    }

    public Medicine removeMedicine(){
        return recentlyViewed.pop();
    }

    public Medicine getRecentMedicine() {
        return recentlyViewed.peek();
    }
}

