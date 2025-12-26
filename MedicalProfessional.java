class MedicalProfessional extends Person {
    private int staffId;
    private String name;
    private String specialization;

    public MedicalProfessional(int staffId, String name,int age, String specialization) {
        super(age);
        this.staffId = staffId;
        this.name = name;
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Doctor ID: " + staffId +
                ", Name: " + name +
                ", Age: " + age +
                ", Specialization: " + specialization;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;

        MedicalProfessional other = (MedicalProfessional) o;
        return this.staffId == other.staffId;
    }
    @Override
    public int hashCode() {
        return staffId;
    }

    public int getStaffId() {
        return staffId;
    }
    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void displayInfo() {
        System.out.println("Doctor ID: " + staffId);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
    }
}
