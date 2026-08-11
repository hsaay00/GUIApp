import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        MedicineDatabase database = new MedicineDatabase();


        SearchAlgorithms search = new SearchAlgorithms();


        Scanner input = new Scanner(System.in);


        SortingAlgorithms sorting = new SortingAlgorithms();


        RecommendationAlgorithm recommendation = new RecommendationAlgorithm();


        System.out.print("Enter medicine or brand: ");
        String searchInput = input.nextLine();


        // Search the database
        ArrayList<Medicine> results = search.searchByName(database.getAllMedicines(), searchInput);

        // Sort the results by price (lowest to highest)
        results.sort(sorting);

        System.out.println();
        System.out.println("_________Search Results__________");
        System.out.println();

        if (results.isEmpty()) {

            System.out.println("No medicine found.");

        } else {

            // Display search results
            int number = 1;

            for (Medicine medicine : results) {

                System.out.println();

                System.out.println(number + "Brand: " + medicine.getBrand());
                System.out.println("Product: " + medicine.getName());
                System.out.println("Active Ingredient: " + medicine.getActiveIngredient());
                System.out.println("Price: $ " + medicine.getPrice());

                number++;

            }

            //Ask user to choose a product
            System.out.println();
            System.out.println("Choose a product number: ");
            int choice = input.nextInt();

            // Get the product the user selected
            Medicine selectedMedicine = results.get(choice - 1);

            ArrayList<Medicine> alternatives = recommendation.findAlt(selectedMedicine, database.getAllMedicines());

            alternatives.sort(sorting);

            System.out.println();
            System.out.println("__________Lower Cost Alternatives___________");

            if (alternatives.isEmpty()) {
                System.out.println("No lower cost alternative found.");
            } else {

                for (Medicine medicine : alternatives) {
                    System.out.println();
                    System.out.println("Brand: " + medicine.getBrand());
                    System.out.println("Product: " + medicine.getName());
                    System.out.println("Price: $ " + medicine.getPrice());
                }
            }

            input.close();

        }

    }

}








