package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fast battleship: its annual maintenance cost is a base cost, plus the costs of its weapons,
 * plus the cost of its engines, which depends on its maximal speed.
 */
public abstract class myAbstractFastBattleship extends myAbstractBattleship {

    private int baseCost;
    private int engineCostPerSpeed;

    public myAbstractFastBattleship(String name,
                                    int commissionYear,
                                    float maximalSpeed,
                                    Set<? extends CrewMember> crewMembers,
                                    List<Weapon> weapon,
                                    int baseCost,
                                    int engineCostPerSpeed){
        super(name, commissionYear, maximalSpeed, crewMembers, weapon);
        this.baseCost = baseCost;
        this.engineCostPerSpeed = engineCostPerSpeed;
    }

    @Override
    public int getAnnualMaintenanceCost(){
        int enginesCost = (int) (this.engineCostPerSpeed * getMaximalSpeed());
        return this.baseCost + help_getWeaponsCost() + enginesCost;
    }
}
