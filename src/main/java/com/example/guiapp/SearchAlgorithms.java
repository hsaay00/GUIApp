import java.util.ArrayList;

public class SearchAlgorithms {

    public ArrayList<Medicine> searchByName(ArrayList<Medicine> medicines, String search) {
        ArrayList<Medicine> results = new ArrayList<>();

        for (Medicine medicine : medicines) {

            if (medicine.getName().toLowerCase().contains(search.toLowerCase())) {
                results.add(medicine);
            }
            else if (medicine.getBrand().toLowerCase().contains(search.toLowerCase())){
                results.add(medicine);
            }
        }

        return results;
    }

    public ArrayList<Medicine> searchByIngredient(ArrayList<Medicine> medicines, String ingredient){

        ArrayList<Medicine> results = new ArrayList<>();

        for (Medicine medicine : medicines){
            if (medicine.getActiveIngredient().equalsIgnoreCase(ingredient)){
                results.add(medicine);
            }
        }

        return results;
    }
}
