public class Part {
    private final int id;
    private String name;
    private String arcleNumber;
    private double price;
    private int quantity;

    public Part(int id, String name, String arcleNumbert, double price, int quantity){
        this.id = id;
        this.name = name;
        this.arcleNumber = arcleNumbert;
        this.price = price;
        this.quantity= quantity;
    }

    public int getId() {
        return id;
    }
    public String getName(){
        return name;
    }
    public String getArcleNumber(){
        return arcleNumber;
    }
    public double getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setArcleNumber(String arcleNumber){
        this.arcleNumber = arcleNumber;
    }
    public void setPrice(double price){
        if(price < 0){
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }
    public void setQuantity(int quantity){
        if (quantity < 0 ){
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    public double getTotalPrice(){
        return price*quantity;
    }
    public int increaseQuantity(int amout){
        if (amout < 0){
            throw new IllegalArgumentException("No no no.");
        }
        return quantity + amout;
    }
    public int decreaseQuantity(int amout){
        if (quantity < amout){
            throw new IllegalArgumentException("There are not enough parts in stock for this action.");
        }
        return  quantity - amout;
    }

}
