import java.util.ArrayList;

public class MedicineDatabase {

    private ArrayList<Medicine> medicines;

    public MedicineDatabase(){
        medicines = new ArrayList<>();
        loadMedicines();
    }

    private void loadMedicines() {

        // Cold & Cough section

        addMedicine(new Medicine(
                "Adult Maximum Strength Cough + Chest Congestion DM",
                "Robitussin",
                "Dextromethorphan HBr + Guaifenesin",
                "Cold & Cough",
                15.00));

        addMedicine(new Medicine(
                "Cough + Congestion Relief Maximum Strength",
                "Walgreens",
                "Dextromethorphan HBr + Guaifenesin",
                "Cold & Cough",
                12.99));

        addMedicine(new Medicine(
                "Non Drowsy Tussin DM Cough & Chest Congestion",
                "CVS",
                "Dextromethorphan HBr + Guaifenesin",
                "Cold & Cough",
                10.29));

        addMedicine(new Medicine(
                "Tussin DM Cough Syrup",
                "Equate",
                "Dextromethorphan HBr + Guaifenesin",
                "Cold & Cough",
                4.88));


        addMedicine(new Medicine(
                "Mucinex 12HR Cough & Chest Congestion",
                "Mucinex",
                "Guaifenesin 600 mg + Dextromethorphan HBr 30 mg",
                "Cold & Cough",
                19.99));

        addMedicine(new Medicine(
                "Mucus Relief DM",
                "Walgreens",
                "Guaifenesin 600 mg + Dextromethorphan HBr 30 mg",
                "Cold & Cough",
                17.99));


        addMedicine(new Medicine(
                "Mucus Relief DM",
                "Equate",
                "Guaifenesin 600 mg + Dextromethorphan HBr 30 mg",
                "Cold & Cough",
                6.37));


        // Pain & Fever

        addMedicine(new Medicine(
                "Extra Strength",
                "Tylenol",
                "Acetaminophen 500 mg",
                "Pain & Fever",
                14.00));

        addMedicine(new Medicine(
                "Extra Strength Pain Relief Tablets",
                "Walgreens",
                "Acetaminophen 500 mg",
                "Pain & Fever",
                9.99));

        addMedicine(new Medicine(
                "Extra Strength Acetaminophen",
                "CVS",
                "Acetaminophen 500 mg",
                "Pain & Fever",
                9.49));

        addMedicine(new Medicine(
                "Extra Strength Pain Reliever Acetaminophen Caplets",
                "Equate",
                "Acetaminophen 500 mg",
                "Pain & Fever",
                2.27));

        addMedicine(new Medicine(
                "Pain Reliever and Fever Reducer",
                "Advil",
                "Ibuprofen 200mg",
                "Pain & Fever",
                12.00));

        addMedicine(new Medicine(
                "Ibuprofen 200 mg Tablets",
                "Walgreens",
                "Ibuprofen 200mg",
                "Pain & Fever",
                9.99));

        addMedicine(new Medicine(
                "Ibuprofen Pain Reliever & Fever Reducer ",
                "CVS",
                "Ibuprofen 200mg",
                "Pain & Fever",
                8.99));

        addMedicine(new Medicine(
                "Ibuprofen Tablets, 200 mg",
                "Equate",
                "Ibuprofen 200mg",
                "Pain & Fever",
                2.21));


    }


    public void addMedicine(Medicine medicine){
        medicines.add(medicine);
    }

    public void removeMedicine(Medicine medicine){
        medicines.remove(medicine);
    }

    public ArrayList<Medicine> getAllMedicines() {
        return medicines;
    }

}



