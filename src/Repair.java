import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;

public class Repair {
    private final int id;
    private Car car;
    private Mechanic mechanic;
    private String descriptiuon;
    private double laborCost;
    ArrayList<Part> parts = new ArrayList<>();
    RepairStatus status;
    LocalDate repairDate;
    Scanner scan  = new Scanner(System.in);

    public Repair(int id, Car car, Mechanic mechanic, String descriptiuon, double laborCost, RepairStatus status, LocalDate repairDate){
        this.id = id;
        this.car = car;
        this.mechanic = mechanic;
        this.descriptiuon = descriptiuon;
        this.laborCost = laborCost;
        this.status = status;
        this.repairDate = repairDate;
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
}

