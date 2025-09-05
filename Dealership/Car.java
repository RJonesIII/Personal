package main.Dealership;

public class Car {
    private int year;
    private Colors color;
    private CarType type;
    private int price;
    private int recommendedCredit;

    //protected Map<Colors>; Need a way to identify colors by numbers or something, maps or their own enum codes
    //is what I'm currently thinking but I'm not really sure how to implement it

    public Car(int year, Colors color, CarType type, int price, int recommendedCredit) {
        this.year = year;
        this.color = color;
        this.type = type;
        this.price = price;
        this.recommendedCredit = recommendedCredit;
    } 

    public int getYear() {
        return year;
    }

    public Colors getColor() {
        return color;
    }

    public void setColor(Colors color) {
        this.color = color;
    }

    public CarType getCarType() {
        return type;
    }

    public int getRecommendedCredit() {
        return recommendedCredit;
    }

    public int getPrice() {
        return price;
    }

    public String toString() {
        return (color + " " + year + " " + type + " | Recommeded Credit Score: " + recommendedCredit + " | Price: " + price);
    }

    




    public static void main(String[] args) {
        Car car1 = new Car(2024, Colors.BLUE, CarType.SEDAN, 14000, 650);
        Car car2 = new Car(1999, Colors.BLACK, CarType.SUV, 2000, 350);
        //System.out.println(car1);
        System.out.println(car2);
        car2.setColor(Colors.RED);
        System.out.println(car2);
        
    }
    
}
