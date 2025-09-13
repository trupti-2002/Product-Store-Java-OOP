import java.util.Scanner;

public class ProductStore {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Select Product Type:");
    System.out.println("1. Digital Product");
    System.out.println("2. Physical Product");

    int choice = Integer.parseInt(sc.nextLine());

    System.out.print("Enter Digital Product Name :");
    String name = sc.nextLine();

    System.out.print("Enter product Price :");
    double price = Double.parseDouble(sc.nextLine());

    System.out.print("Enter Product Category :");
    String Categoty = sc.nextLine();

    Product p = null;

    switch (choice) {

      case 1: {
        System.out.print("Enter Product License Key :");
        String licenseKey = sc.nextLine();

        p = new DigitalProduct(name, price, Categoty, licenseKey);

        System.out.print("Enter the discount % on final bill :");
        double percentage = Double.parseDouble(sc.nextLine());

        System.out.println("----------------------------");
        System.out.println("Digital Product :");

        System.out.println(p);
        p.applyDiscount(percentage);
        System.out.println("Tax RS:" + p.calculateTax());

      }

        break;

      case 2: {
        System.out.print("Enter Product Weight :");
        double productWeight = Double.parseDouble(sc.nextLine());

        p = new PhysicalProduct(name, price, Categoty, productWeight);

        System.out.print("Enter the discount % on final bill :");
        double percentage = Double.parseDouble(sc.nextLine());

        System.out.println("----------------------------");
        System.out.println("Physical Product:");

        System.out.println(p);
        p.applyDiscount(percentage);
        System.out.println("Tax RS:" + p.calculateTax());

        PhysicalProduct p1 = (PhysicalProduct) p;
        System.out.println("Shipping Cost RS :" + p1.calculateShippingCost());
      }

        break;

      default: {
        System.err.println("Invalid input!!");
      }
    }
    sc.close();
  }

}
