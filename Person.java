package gymmanagement;
public abstract class Person {
    private String name;
    private int    age;
    private String phone;
    protected String email;
    public static int totalPersons = 0;
    public Person(String name, int age, String phone) {
        this.name  = name;            
        this.age   = age;
        this.phone = phone;
        this.email = "N/A";
        totalPersons++;               
    }
    public Person(String name, int age, String phone, String email) {
        this(name, age, phone);     
        this.email = email;
    }
    public abstract String getDetails();
    public String getName()          { return name; }
    public void   setName(String n)  { this.name = n; }
    public int    getAge()           { return age; }
    public void   setAge(int a)      { this.age = a; }
    public String getPhone()         { return phone; }
    public void   setPhone(String p) { this.phone = p; }
    public String getEmail()         { return email; }
    public void   setEmail(String e) { this.email = e; }
    public static int getTotalPersons() {
        return totalPersons;
    }
    @Override
    public String toString() {
        return "Name: " + name.toUpperCase() +
               " | Age: " + age +
               " | Phone: " + phone;
    }
    @Override
    @SuppressWarnings("deprecation")
    protected void finalize() throws Throwable {
        System.out.println("  [GC] finalize() called for Person: " + name);
        super.finalize();
    }
}
