class University {

    String universityName;
    String location;

    // Constructor
    University(String universityName, String location) {
        this.universityName = universityName;
        this.location = location;
    }

    // Inner Class
    class Department {
        String deptName;
        String hodName;

        Department(String deptName, String hodName) {
            this.deptName = deptName;
            this.hodName = hodName;
        }

        void displayDetails() {
            // Accessing outer class variables
            System.out.println("University Name: " + universityName);
            System.out.println("Location: " + location);
            System.out.println("Department Name: " + deptName);
            System.out.println("HOD Name: " + hodName);
        }
    }

    // Method to create inner class object
    void createDepartment(String deptName, String hodName) {
        Department dept = new Department(deptName, hodName);
        dept.displayDetails();
    }

    public static void main(String[] args) {
        University uni = new University("ABC University", "Delhi");
        uni.createDepartment("Computer Science", "Dr. Sharma");
    }
}
