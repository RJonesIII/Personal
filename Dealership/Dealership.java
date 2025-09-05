package main.Dealership;

import java.util.LinkedList;
import java.util.Random;

public class Dealership {
    private Random RNG = new Random();
    private String name;
    private LinkedList<Car> inventory;
    private int strikes;
    private int stars;
    private LinkedList<Customer> queue;
    private int money;
    private int score;

    public Dealership(String name) {
        this.name = name;
        this.inventory = new LinkedList<Car>();
        this.strikes = 0;
        this.stars = 3;
        this.queue = new LinkedList<Customer>();
        this.money = 30000;
    }

    public String toString() {
        return ("Dealership Stats: \n=================== \nName: " 
        + name + "\nMoney: $" 
        + money + "\nStars: "
        + stars + "\nRecieved Strikes: "
        + strikes + "\nTotal Score: "
        + score);
    }

    // Sell car mmethod
    public String sellCar(int index) {
        // Removes the car based on the selected index
        Car car = inventory.remove(index);
        // Removes the first person in the queue
        queue.remove(0);
        // Gives the player his money for the sale
        money += car.getPrice();

        return ("Car successfully sold");
    }

    // Finance car method
    public String financeCar(int index) {
        // For this method, I want it to give money over time instead of a lump sum
        // so instead of getting fully paid like you would when you sell a car, you'll
        // get a percentage of the bread over a certain amount of time until you get the 
        // full amount, this gives a risk because you might run out of money

        return ("Hasn't been set up yet.... try again later :/");
    }

    // Add a strike
    public String addStrike() {
        strikes++;
        if(strikes%3==0) {
            removeStar();
        }
        return ("That's a strike, be careful");
    }


    // Remove a star
    public String removeStar() {
        stars--;
        return ("You lost a star, do better player! >:[");
    }

    // Create a car, uses random values to create the stats, will make this private in the future
    public Car createCar() {
        int year = RNG.nextInt(27)+1999;
        // Creates a Colors array so now a random value can choose a random of each
        Colors[] coloropts = Colors.values();
        Colors color = coloropts[RNG.nextInt(coloropts.length)];
        // Creates a CarType array and uses a RNG to pick a cartype out of the array
        CarType[] types = CarType.values();
        CarType type = types[RNG.nextInt(types.length)];
        
        int price = RNG.nextInt(45000) + 5000;
        int reccomendedCredit = RNG.nextInt(700)+200;

        Car car = new Car(year, color, type, price, reccomendedCredit);
        return car;

        // I'll make the half the price of the car come out of the account of the dealership,
        // but if it can't afford it, then it'll use a nested function inside of this one and 
        // assign it and it'll basically keep looping until it can afford it and hopefully that doesn't
        // create an infinite loop, but I'll make it to where if your money is less than 2500 you lose or
        // you can't get anymore cars
    }


    // Add a car method
    public String addCar() {
        Car car = this.createCar();

    }
    
    // New Customer method

    // Kick Out Customer method

    // Reroll Inventory Method

    // Buy star method
    public String buyStar() {
        // Star price is put here so it can be changed at will
        int star_price = 20000;

        // You're not allowed to have more than five stars, but you get a good job
        if(stars == 5) {
            return ("You already have five stars, Keep up the good work!");
        }

        // If you can't afford to buy a star, you get and error message
        if(money < star_price) {
            return ("Not enough money,star not bought");
        }else {
            // Star price is taken away, star is added and completion message
            money -= star_price;
            stars += 1;
            return ("Star bought, you have " + stars + " stars!");
        }
    }

    // Change color Method
    public String changePaint(int index, Colors color) {
        // Removes the car from the inventory and puts it in a variable
        // Paint price is selected here so it can be changed at will
        Car car = inventory.remove(index);
        int paint_price = 5000;

        if(paint_price > money) {
            // If the player doesn't have enough money, this message will send and nothing else happens
            return ("You can't afford to buy paint.");
        }else {
            // Takes the money based on the price, changes the color
            money -= paint_price;
            car.setColor(color);

            // Puts the car back into the inventory
            inventory.add(index, car);
            
            // Returns this message
            return ("Car has been resprayed.");
        }

    }





    public static void main(String[] args) {
        Dealership RJs = new Dealership("RICKY'S RYDES");
        System.out.println(RJs);

        for(int i = 0; i < 5; i++) {
            Car car = RJs.createCar();
            System.out.println(car);
        }

        //System.out.println("4"*4);
    }
}
