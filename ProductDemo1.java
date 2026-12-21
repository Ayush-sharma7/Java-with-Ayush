import java.util.*;

class Product1 {
    private String productId;
    private String productName;

    Product1(String productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public void displayDetails() {
        System.out.println(productId + " - " + productName);
    }
}

class Electronics extends Product1 {
    private int warrantyMonths;

    Electronics(String productId, String productName, int warrantyMonths) {
        super(productId, productName);
        setWarrantyMonths(warrantyMonths);
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) {
            this.warrantyMonths = 0;
        } else {
            this.warrantyMonths = warrantyMonths;
        }
    }

    @Override
    public void displayDetails() {
        System.out.println(getProductId() + " - " + getProductName() + " (Warranty: " + warrantyMonths + " months)");
    }
}

public class ProductDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        sc.nextLine(); // consume newline after n

        ArrayList<Electronics> eList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String pid = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            int month = Integer.parseInt(sc.nextLine().trim());

            Electronics e1 = new Electronics(pid, name, month);
            eList.add(e1);
        }

        for (Electronics e : eList) {
            e.displayDetails();
        }

        sc.close();
    }
}
