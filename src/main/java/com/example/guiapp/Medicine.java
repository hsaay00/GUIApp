public class Medicine {

    private String name;
    private String brand;
    private String activeIngredient;
    private String category;
    private double price;


    public Medicine(String name, String brand, String activeIngredient, String category, double price){
        this.name = name;
        this.brand = brand;
        this.activeIngredient = activeIngredient;
        this.category = category;
        this.price = price;
    }

    public String getName (){
        return name;
    }

    public String getBrand (){
        return brand;
    }

    public String getActiveIngredient() {
        return activeIngredient;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }
}
