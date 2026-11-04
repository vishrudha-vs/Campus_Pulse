abstract class Participant {

    private String name;
    private String email;
    private String phone;
    private String institution;
    private String department;
    private String year;
    private String designation;

    public Participant(String name, String email, String phone,
                       String institution, String department,
                       String year, String designation) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.institution = institution;
        this.department = department;
        this.year = year;
        this.designation = designation;
    }

    public abstract String getCategory();

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getInstitution() {
        return institution;
    }

    public String getDepartment() {
        return department;
    }

    public String getYear() {
        return year;
    }

    public String getDesignation() {
        return designation;
    }
}


// REC STUDENT

class RECStudent extends Participant {

    public RECStudent(String n, String e, String p,
                      String d, String y) {

        super(n, e, p, "Rajalakshmi Engineering College",
              d, y, "");
    }

    @Override
    public String getCategory() {
        return "REC Student";
    }
}


// REC FACULTY

class RECStaff extends Participant {

    public RECStaff(String n, String e, String p,
                    String d, String designation) {

        super(n, e, p, "Rajalakshmi Engineering College",
              d, "", designation);
    }

    @Override
    public String getCategory() {
        return "REC Faculty/Staff";
    }
}


// OTHER COLLEGE STUDENT

class OtherCollegeStudent extends Participant {

    public OtherCollegeStudent(String n, String e, String p,
                               String college, String d, String y) {

        super(n, e, p, college, d, y, "");
    }

    @Override
    public String getCategory() {
        return "Other College Student";
    }
}


// PROFESSIONAL

class Professional extends Participant {

    public Professional(String n, String e, String p,
                        String company, String designation) {

        super(n, e, p, company, "", "", designation);
    }

    @Override
    public String getCategory() {
        return "Other Sector/Professional";
    }
}


// GENERAL AUDIENCE

class Audience extends Participant {

    public Audience(String n, String e, String p) {

        super(n, e, p, "", "", "", "");
    }

    @Override
    public String getCategory() {
        return "General Audience";
    }
}