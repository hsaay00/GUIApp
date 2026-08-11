import java.util.ArrayList;

public class RecommendationAlgorithm {

    public ArrayList<Medicine> findAlt(Medicine medicine, ArrayList<Medicine> medicines){

        ArrayList<Medicine> alt = new ArrayList<>();

        for (Medicine otherMedicine : medicines){

            if (otherMedicine.getActiveIngredient().equalsIgnoreCase(medicine.getActiveIngredient())){

                if (otherMedicine.getCategory().equalsIgnoreCase(medicine.getCategory())){

                    if (otherMedicine.getPrice() < medicine.getPrice()) {
                        alt.add(otherMedicine);
                    }
                }
            }
        }

        return alt;
    }
}
