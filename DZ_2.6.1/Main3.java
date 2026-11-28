class Person {
    private int age;
    private String name;

    public Person(String name, int age) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String work() {
        return "None";
    }

    @Override
    public String toString() {
        return "(" + name + ", " + age + ")";
    }
}

class Employee extends Person {
    private String company;

    public Employee(String name, int age, String company) {
        super(name, age);
        this.company = company;
    }

    @Override
    public String work() {
        return "Manager";
    }

    @Override
    public String toString() {
        return "(" + getName() + ", " + getAge() + ", " + company + ")";
    }
}
