package ecops.Main;

import com.klu.ecops.cart.Cart;
import com.klu.exception.*;
import com.klu.io.com.Catalog;   // CSV-based Catalog (UNCHANGED)
import com.klu.invoice.InvoiceBuilder;
import com.klu.Payment.*;
import com.klu.discount.BlackFridayPromo;
import com.klu.discount.DiscountPolicy;
import com.klu.discount.FestivalPromo;
import com.klu.discount.NoDiscount;
import com.klu.ecops.service.Calculation;
import com.klu.ecops.model.*;
import java.util.*;

public class MainApp {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // 🔹 Products loaded automatically from CSV via Catalog
        Map<String, Item> catalog = Catalog.getDefault();

        Customer customer = new Customer("C001", "Sravya", "sravya@example.com");
        Cart cart = new Cart(UUID.randomUUID().toString());

        // 🔹 DISPLAY ALL PRODUCTS IMMEDIATELY (NO INPUT)
        showCatalog(catalog);

        while (true) {

            System.out.println("\n===== E-COMMERCE ORDER SYSTEM =====");
            System.out.println("1. Add to Cart");
            System.out.println("2. View Cart");
            System.out.println("3. Reduce Item Quantity");
            System.out.println("4. Remove Item");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int ch = readInt();

            try {

                // 1️⃣ ADD TO CART (ONLY ID + QUANTITY)
                if (ch == 1) {

                    System.out.print("Enter Item ID: ");
                    String id = sc.nextLine().trim();

                    Item it = catalog.get(id);
                    if (it == null) {
                        System.out.println("❌ Invalid Item ID.");
                        continue;
                    }

                    System.out.print("Enter Quantity: ");
                    int qty = readInt();

                    cart.addItem(it, qty);
                    System.out.println("✅ Item added to cart.");
                }

                // 2️⃣ VIEW CART
                else if (ch == 2) {
                    if (cart.isEmpty()) {
                        System.out.println("🛒 Cart is empty.");
                    } else {
                        System.out.println("\n--- CART ITEMS ---");
                        cart.getItems().forEach(System.out::println);
                        System.out.println("Subtotal: ₹" +
                                String.format("%.2f", cart.getSubtotal()));
                    }
                }

                // 3️⃣ REDUCE QUANTITY
                else if (ch == 3) {
                    if (cart.isEmpty()) {
                        System.out.println("🛒 Cart is empty.");
                        continue;
                    }

                    cart.getItems().forEach(System.out::println);

                    System.out.print("Enter Item ID to reduce: ");
                    String id = sc.nextLine().trim();

                    OrderItem oi = cart.findItemById(id);
                    if (oi == null) {
                        System.out.println("❌ Item not found in cart.");
                        continue;
                    }

                    System.out.print("Reduce quantity by: ");
                    int r = readInt();

                    if (r <= 0 || r >= oi.getQuantity()) {
                        System.out.println("❌ Invalid quantity.");
                    } else {
                        cart.reduceQuantity(id, r);
                        System.out.println("✅ Quantity reduced.");
                    }
                }

                // 4️⃣ REMOVE ITEM
                else if (ch == 4) {
                    if (cart.isEmpty()) {
                        System.out.println("🛒 Cart is empty.");
                        continue;
                    }

                    cart.getItems().forEach(System.out::println);

                    System.out.print("Enter Item ID to remove: ");
                    String id = sc.nextLine().trim();

                    if (cart.removeItemById(id))
                        System.out.println("✅ Item removed.");
                    else
                        System.out.println("❌ Item not found.");
                }

                // 5️⃣ CHECKOUT
                else if (ch == 5) {

                    if (cart.isEmpty()) {
                        System.out.println("🛒 Cart is empty.");
                        continue;
                    }

                    DiscountPolicy discount = chooseDiscount();
                    Calculation calc = new Calculation(discount, 0.18);
                    Calculation.Result res =
                            calc.compute(cart.getSubtotal());

                    System.out.println("\n--- ORDER SUMMARY ---");
                    cart.getItems().forEach(System.out::println);
                    System.out.println(res.summary());

                    System.out.print("Proceed to payment? (YES/NO): ");
                    String ans = sc.nextLine().trim().toUpperCase();

                    if (!ans.equals("YES")) continue;

                    Payment payment = choosePayment();
                    if (payment.pay(res.finalAmount)) {
                        System.out.println("✅ Paid via " + payment.name());
                        String invoice = InvoiceBuilder.build(
                                cart, res, customer.displayDetails());
                        System.out.println("\n" + invoice);
                        break;
                    } else {
                        System.out.println("❌ Payment failed.");
                    }
                }

                // 6️⃣ EXIT
                else if (ch == 6) {
                    System.out.println("👋 Bye!");
                    break;
                }

                else {
                    System.out.println("❌ Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // 🔹 AUTO DISPLAY PRODUCTS (ID, NAME, PRICE, STOCK)
    private static void showCatalog(Map<String, Item> catalog) {
        System.out.println("===== AVAILABLE PRODUCTS =====");
        System.out.printf("%-6s %-15s %-10s %-10s%n",
                "ID", "NAME", "PRICE", "STOCK");
        System.out.println("-------------------------------------------");

        for (Item i : catalog.values()) {
            System.out.printf("%-6s %-15s ₹%-9.2f %-10d%n",
                    i.getId(), i.getName(), i.getPrice(), i.getStock());
        }
    }

    private static DiscountPolicy chooseDiscount() {
        System.out.print("Coupon? (NONE/FEST/BLACK): ");
        String code = sc.nextLine().trim().toUpperCase();

        switch (code) {
            case "FEST": return new FestivalPromo();
            case "BLACK": return new BlackFridayPromo();
            default: return new NoDiscount();
        }
    }

    private static Payment choosePayment() {
        System.out.print("Payment (UPI/CASH/CARD): ");
        return PaymentFactory.getPayment(sc.nextLine().trim());
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter number: ");
            }
        }
    }
}
