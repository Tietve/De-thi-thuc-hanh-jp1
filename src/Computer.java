public class Computer {
    private int number;
    private String manufacturer;
    private int year;
    private double price;


    public Computer() {
        this.number = 0;
        this.manufacturer = "Unknown";
        this.year = 2000;
        this.price = 0.0;
    }


    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (number > 0) {
            this.number = number;
        }
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0) {   // kiểm tra hợp lệ
            this.year = year;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    
    public void displayInfo() {
        System.out.println("ID: " + number);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Year: " + year);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}
