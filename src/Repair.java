import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;

public class Repair {
    private final int id;
    private final Car car;
    private Mechanic mechanic;
    private String description;
    private double laborCost;
    private ArrayList<Part> parts = new ArrayList<>();
    private RepairStatus status = RepairStatus.CREATED;
    private LocalDate repairDate = LocalDate.now();
    Scanner scan  = new Scanner(System.in);

    public Repair(int id, Car car, Mechanic mechanic, String descriptiuon, double laborCost){
        if (laborCost < 0){
            throw new IllegalArgumentException("The cost cannot be negative.");
        }
        if(car == null){
            throw new IllegalArgumentException("The car cannot be null.");
        }
        this.id = id;
        this.car = car;
        this.mechanic = mechanic;
        this.description = descriptiuon;
        this.laborCost = laborCost;
    }

    public void addPart(Part part){
        if (part == null){
            throw new IllegalArgumentException("Part cannot be null.");
        }
        parts.add(part);
    }

    public void removePart(int partId){
            Iterator<Part> it = parts.iterator();
            while (it.hasNext()){
                Part part1 = it.next();
                if(part1.getId() ==partId){
                    it.remove();
                    System.out.println("Part removed.");
                    return;
                }
            }
            System.out.println("PART WHITH ID " + partId + " not found.");
    }

    public double getPartCost(){
        double total =0;
        for (Part part : parts){
            total +=part.getTotalPrice();
        }
        return total;
    }

    public double getTotalCost(){
        return getPartCost() + laborCost;
    }

    public void changeStatus(RepairStatus status){
        if (status == null){
            throw new IllegalArgumentException("Status cannot be null.");
        }
        this.status = status;
    }

    public void changeTime(LocalDate repairDate){
        if(repairDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Repair date cannot be in the past.");
        }
        this.repairDate = repairDate;
    }

    @Override
    public String toString(){
        return "========== Repair #" + id + " ==========\n" + "Car: " + car.getBrand() + " " + car.getModel() + "\n" + "Mechanic: " + mechanic.getFullName() + "\n" + "Description: " + description + "\n" + "Repair date: " + repairDate + "\n" + "Status: " + status + "\n" + "Number of parts in list: " + parts.size() + "\n" + "Labor cost: " + laborCost + " PLN\n" + "Parts cost: " + getPartCost() + " PLN\n" + "Total cost: " + getTotalCost() + " PLN\n" + "================================";
    }
}

