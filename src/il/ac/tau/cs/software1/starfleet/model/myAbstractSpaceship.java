package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {

    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private static final int BASE_FIRE_POWER = 10;
    private Set<? extends CrewMember> crewMembers;
 

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    // The name of the ship. It is unique: no two ships have the same name
	@Override
	public String getName() {
		return this.name;
	}

	// The year in which the ship was commissioned, in Earth years (for example, 2371)
	@Override
	public int getCommissionYear() {
		return this.commissionYear;
	}

	// The maximal speed of the ship, between 0 and 10
	@Override
	public float getMaximalSpeed() {
		return this.maximalSpeed;
	}

	// The fire power of the ship: every ship has a built-in fire power of 10,
	// and a battleship also has the fire power of the weapons that are installed on it
	@Override
	public int getFirePower() {
		return BASE_FIRE_POWER;
	}

	// The crew members of the ship
	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		return this.crewMembers;
	}

	// Two ships are equal if and only if they have the same name
	@Override
	public boolean equals(Object other) {
		if (!(other instanceof myAbstractSpaceship)) {
			return false;
		}
		return this.name.equals(((myAbstractSpaceship) other).getName());
	}

	@Override
	public int hashCode() {
		return this.name.hashCode();
	}

	// The lines that are common to all the ships. A class that has more lines adds them after these
	@Override
	public String toString() {
		return getClass().getSimpleName()
				+ "\n\tName=" + getName()
				+ "\n\tCommissionYear=" + getCommissionYear()
				+ "\n\tMaximalSpeed=" + getMaximalSpeed()
				+ "\n\tFirePower=" + getFirePower()
				+ "\n\tCrewMembers=" + getCrewMembers().size()
				+ "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
	}
}
