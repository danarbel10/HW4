package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends myAbstractSpaceship {

	private int cargoCapacity;
	private int passengerCapacity;
	private static final int INITIAL_COST = 3000;
	private static final int COST_PER_MEGATON = 5;
	private static final int COST_PER_PASSENGER = 3;

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}


	@Override
	public int getAnnualMaintenanceCost() {
		int cost = INITIAL_COST;

		cost += COST_PER_MEGATON * this.cargoCapacity;
		cost += COST_PER_PASSENGER * this.passengerCapacity;
		return cost;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return this.cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return this.passengerCapacity;
	}

	@Override
	public String toString() {
		return super.toString()
				+ "\n\tCargoCapacity=" + this.cargoCapacity
				+ "\n\tPassengerCapacity=" + this.passengerCapacity;
	}
}
