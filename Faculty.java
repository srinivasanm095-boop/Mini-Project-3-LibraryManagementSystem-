
public class Faculty extends LibraryMember {

    private String department;
    private String designation;

    public Faculty(int id, String name, String contact,
        String department, String designation) {
        super(id, name, contact);
        this.department = department;
        this.designation = designation;
    }

    @Override
    public void displayMemberDetails() {
        System.out.println("\nFACULTY DETAILS");
        displayBasicDetails();
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
    }
}
