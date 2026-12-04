public class Brewtiful {
    public static void main(String[] args) {
        Coffee order1 = new BlackCoffee();
        print(order1);

        Coffee order2 = new Milk(new BlackCoffee());
        print(order2);

        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        print(order3);
    }

    private static void print(Coffee coffee) {
        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Cost: PHP " + String.format("%.2f", coffee.getCost()));
        System.out.println("----------------------");
    }
}
