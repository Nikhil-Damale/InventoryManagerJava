import java.util.*;
public class InventoryManager {
	// Task 1: Use a Map to store product SKUs and their stock quantities.
	private Map<String,Integer>productStock=new HashMap<>();
	
	// Task 2: Use a Set to store the unique names of product categories.
	private Set<String>categories=new HashSet<>();
	
	 // Task 3: Use a List to maintain a chronological log of sales.
	private List<String> salesHistory=new ArrayList<>();
	
	
	// Task 1: Use a Map to store product SKUs and their stock quantities.
    public void addProductStock(String sku, int quantity) {
        productStock.put(sku, productStock.getOrDefault(sku, 0)+quantity);
    }
    public int getProductStock(String sku) {
        return productStock.getOrDefault(sku, 0);
    }

    // Task 2: Use a Set to store the unique names of product categories.
    public void addCategory(String categoryName) {
    	categories.add(categoryName);
    }

    public Set<String> getAvailableCategories() {
        // TODO: Return the set of all unique product categories.
        return categories;
    }

    // Task 3: Use a List to maintain a chronological log of sales.
    public void recordSale(String sku) {
        salesHistory.add(sku);
    }

    public List<String> getSalesHistory() {
        
        return salesHistory;
    }
    public static void main(String[] args) {
    	InventoryManager manager = new InventoryManager();
    	
    	manager.addProductStock("SKU001", 10);
    	manager.addProductStock("SKU001", 5);
    	
    	System.out.println("Stock SKU001:"+manager.getProductStock("SKU001"));
    	
    	manager.addCategory("Electronics");
    	manager.addCategory("Clothing");
    	manager.addCategory("Electronics");
    	System.out.println("Categories:"+manager.getAvailableCategories());
    	
    	manager.recordSale("SKU001");
    	manager.recordSale("SKU002");
    	manager.recordSale("SKU001");
    	System.out.println("Sales History:"+manager.getSalesHistory());
    }
}

