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
}
