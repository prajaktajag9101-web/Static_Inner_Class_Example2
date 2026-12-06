public class Laptop {
    private String ownerName;
    private String serialNo;
    static private String companyName = "HP";
    static private int  price = 75000;

    Laptop(){
        this.ownerName = "Prajakta";
        this.serialNo = "HP-2026-001";
    }

    static class Battery{
        String capacity;
        int bachupHours;

        Battery(){
            this.capacity = "56Wh";
            this.bachupHours = 8;
        }

        void display(){
            System.out.println("\n Company Name : " + companyName + "\n Price : " + price +
                    "\n Capacity : " + capacity + "\n BackUp Hours : " + bachupHours);
        }
    }
}
