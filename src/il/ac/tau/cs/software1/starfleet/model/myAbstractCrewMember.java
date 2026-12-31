package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember {
    private int age;
    private int yearsInService;
    private String name;

    public myAbstractCrewMember(int age, int yearsInService, String name) {
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getAge() {
        return this.age;
    }

    @Override
    public int getYearsInService() {
        return this.yearsInService;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof myAbstractCrewMember)) {
            return false;
        }
        return this.name.equals(((myAbstractCrewMember) other).getName());
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}
