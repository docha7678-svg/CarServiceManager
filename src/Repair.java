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
    RepairStatus status = RepairStatus.CREATED;
    LocalDate repairDate;
    Scanner scan  = new Scanner(System.in);

    public Repair(int id, Car car, Mechanic mechanic, String descriptiuon, double laborCost, RepairStatus status, LocalDate repairDate){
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
        this.repairDate = repairDate;
        this.status = status;
    }

    public void addPart(Part part){
        parts.add(part);
    }

    public void removePart(int partId){
        System.out.println("Please, enter id of part: ");
        try{
            int idCheck = Integer.parseInt(scan.nextLine());
            Iterator<Part> it = parts.iterator();
            while (it.hasNext()){
                Part part1 = it.next();
                if(part1.getId() == idCheck){
                    it.remove();
                    System.out.println("Part removed.");
                    return;
                }
            }
            System.out.println("PART WHITH ID " + idCheck + " not found.");
        } catch (NumberFormatException e){
            System.out.println("Id must be a whole number.");
        }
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

    @Override
    public String toString(){
        return "========== Repair #" + id + " ==========\n" + "Car: " + car.getBrand() + " " + car.getModel() + "\n" + "Mechanic: " + mechanic.getFullName() + "\n" + "Description: " + description + "\n" + "Repair date: " + repairDate + "\n" + "Status: " + status + "\n" + "Number of parts in list: " + parts.size() + "\n" + "Labor cost: " + laborCost + " PLN\n" + "Parts cost: " + getPartCost() + " PLN\n" + "Total cost: " + getTotalCost() + " PLN\n" + "================================";
    }
}

