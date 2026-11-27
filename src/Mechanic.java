public class Mechanic {
    private final int id;
    private String firstName;
    private String lastName;
    private String specialization;
    private int experience;

    public Mechanic( int id, String firstName, String lastName, String specialization, int experience ){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.experience = experience;
    }
    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperienceYears() {
        return experience;
    }

    public void setExperience(int experience) throws IllegalAccessException {
        if (experience < 0 ){
            throw new IllegalAccessException("Work experience cannot be negative.");
        }
        this.experience = experience;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }
    @Override
    public String toString(){
        return "Mechanic #" + id + " Name: " + firstName + " " + lastName + " Specialization: " + specialization + " Experience: " + experience;
    }
}
