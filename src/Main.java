import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Product drink1 = new Product(1, "Water", Category.DRINK, 1.50);
        Product drink2 = new Product(2, "Wine", Category.DRINK, 3);
        Product mainCourse1 = new Product(3, "Spaghetti bolognese", Category.MAINCOURSE, 6.5);
        Product mainCourse2 = new Product(4, "Penne Arrabbiata", Category.MAINCOURSE, 5);
        Product salad1 = new Product(5, "Caprese Salad", Category.SALAD, 4);
        Product salad2 = new Product(6, "Caesar Salad", Category.SALAD, 4.5);
        Product dessert1 = new Product(7, "Gelato", Category.DESSERT, 3);
        Product dessert2 = new Product(8, "Tiramisu", Category.DESSERT, 4);
        Waiter waiter1 = new Waiter(1, "Alban", "2000 - 05 - 11", "Morning Shift");
        Waiter waiter2 = new Waiter(2, "Ana", "2000 - 06 - 25", "Late Shift");
        Waiter waiter3 = new Waiter(3, "Alban", "1997 - 05 - 11", "Middle Shift");
        Order order1 = new Order(waiter1);
        order1.addProduct(mainCourse1);
        order1.addProduct(dessert2);
        order1.addProduct(drink2);
        order1.calcTotal();
        Order order2 = new Order(waiter2);
        order2.addProduct(salad1);
        order2.addProduct(mainCourse2);
        order2.addProduct(dessert1);
        order2.addProduct(drink1);
        order2.addProduct(drink2);
        order2.calcTotal();
        System.out.println(order1);
        System.out.println("Waiter: " + order1.getWaiter().getEmer());
        for (int i = 0; i < order1.getProducts().size(); i++) {
            Product p = order1.getProducts().get(i);
            System.out.println(p.getEmer() + " - " + p.getCmim() + " €");
        }
        System.out.println("Total: " + order1.getTotal() + " €");
        System.out.println();

        System.out.println("Order 2");
        System.out.println("Waiter: " + order2.getWaiter().getEmer());
        for (int i = 0; i < order2.getProducts().size(); i++) {
            Product p = order2.getProducts().get(i);
            System.out.println(p.getEmer() + " - " + p.getCmim() + " €");
        }
        System.out.println("Total: " + order2.getTotal()+ " €");
    }
}