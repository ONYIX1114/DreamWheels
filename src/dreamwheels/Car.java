package dreamwheels;

public class Car implements Methods{
    private int id;
    private String brand;
    private String model; 
    private String type;
    private String fuel;
    private int year;
    private int seats;
    private double price;

    public Car(int id, String brand, String model, String type, String fuel, int year, int seats, double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.type = type; 
        this.fuel = fuel;
        this.year = year;
        this.seats = seats;
        this.price = price;
    }

    @Override
    public int getId()      
    { return id; } 
    @Override
    public String getBrand() 
    { return brand; }
    @Override
    public String getModel() 
    { return model; }
    @Override                                    
    public String getType()  
    { return type; }
    @Override
    public String getFuel()  
    { return fuel; }
    @Override
    public int getYear()     
    { return year; }
    @Override
    public int getSeats()    
    { return seats; }
    @Override
    public double getPrice() 
    { return price; }

    
    public void getInfo() {
        System.out.println("  +-------------------------------------------+");
        System.out.printf ("  |  %-40s |%n", brand + " " + model);
        System.out.println("  +-------------------------------------------+");
        System.out.printf ("  |  Car ID         : %-24d|%n", id);
        System.out.printf ("  |  Body Type      : %-24s|%n", type);
        System.out.printf ("  |  Fuel           : %-24s|%n", fuel);
        System.out.printf ("  |  Year           : %-24d|%n", year);
        System.out.printf ("  |  Seats          : %-24d|%n", seats);
        System.out.printf ("  |  Warranty       : 4 Years(Service)        |%n");
        System.out.printf ("  |  Off Road Price : $%-23.0f|%n", price);
        System.out.printf ("  |  On Road Price  : $%-23.0f|%n", (price + 1598));
        System.out.println("  +-------------------------------------------+");
    }

    
    public static void showTableHeader() {  
        System.out.println("  +----+------------+--------------+-----------+----------+------+-------+----------+");
        System.out.println("  | ID | Brand      | Model        | Type      | Fuel     | Year | Seats | Price    |");
        System.out.println("  +----+------------+--------------+-----------+----------+------+-------+----------+");
    }

    public void showTableRow() {
        System.out.printf("  | %-2d | %-10s | %-12s | %-9s | %-8s | %-4d | %-5d | $%,-7.0f |%n",
            id, brand, model, type, fuel, year, seats, price);
    }

    public static void showTableFooter() {
        System.out.println("  +----+------------+--------------+-----------+----------+------+-------+----------+");
    }
}
interface Methods{
    public int getId();
    public String getBrand();
    public String getModel();
    public String getType();
    public String getFuel();
    public int getYear();
    public int getSeats();
    public double getPrice();
}