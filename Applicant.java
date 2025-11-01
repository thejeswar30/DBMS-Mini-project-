public class Applicant {
    private String name;
    private String dob;
    private String passportType;
    private String status;

    public Applicant(String name, String dob, String passportType, String status) {
        this.name = name;
        this.dob = dob;
        this.passportType = passportType;
        this.status = status;
    }

    public String getName() { return name; }
    public String getDob() { return dob; }
    public String getPassportType() { return passportType; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return name + "," + dob + "," + passportType + "," + status;
    }
}