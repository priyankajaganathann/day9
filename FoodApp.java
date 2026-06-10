package day9;


    interface FoodOrder {
    void placeOrder();
}

class Pizza implements FoodOrder {
    public void placeOrder() {
        System.out.println("Pizza Ordered");
    }
}

class Burger implements FoodOrder {
    public void placeOrder() {
        System.out.println("Burger Ordered");
    }
}

class Beverage implements FoodOrder {
    public void placeOrder() {
        System.out.println("Beverage Ordered");
    }
}

public class FoodApp {
    public static void main(String[] args) {
        FoodOrder[] orders = {
            new Pizza(),
            new Burger(),
            new Beverage()
        };

        for(FoodOrder f : orders) {
            f.placeOrder();
        }
    }
}


