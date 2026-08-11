import java.util.ArrayList;

public class CategoryTree {

    private class Node {
        String categoryName;
        ArrayList<Medicine> medicineList;
        ArrayList<Node> categoryNodes;

        Node(String categoryName) {
            this.categoryName = this.categoryName;
            medicineList = new ArrayList<>();
            categoryNodes = new ArrayList<>();
        }
    }

    private Node root;

    public CategoryTree() {
        root = new Node("Medicine");

        addCategory("Cold & Flu");
        addCategory("Pain & Fever");
        addCategory("Allergy");

    }

    public void addCategory(String categoryName) {

        Node categoryNode = new Node(categoryName);

        root.categoryNodes.add(categoryNode);
    }

    private Node findCategory(String categoryName) {

        for (Node categoryNode : root.categoryNodes) {
            if (categoryNode.categoryName.equalsIgnoreCase(categoryName)) {
                return categoryNode;

            }

        }
        return null;
    }

    public void addMedicineToCategory(String categoryName, Medicine medicine) {

        Node categoryNode = findCategory(categoryName);

        if (categoryNode != null) {
            categoryNode.medicineList.add(medicine);
        }
    }

    public ArrayList<Medicine> getMedicinesByCategory(String categoryName) {

        Node categoryNode = findCategory(categoryName);

        if (categoryNode != null) {
            return categoryNode.medicineList;
        }

        return new ArrayList<>();
    }

}



