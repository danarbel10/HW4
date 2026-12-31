package il.ac.tau.cs.software1.starfleet.model;
import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship{

    private List<Weapon> weapon;

    public myAbstractBattleship(String name,
                                int commissionYear,
                                float maximalSpeed,
                                Set<? extends CrewMember> crewMembers,
                                List<Weapon> weapon){
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapon = weapon;
    }

    public List<Weapon> getWeapon(){
        return this.weapon;
    }

    protected int help_getWeaponsCost(){
        int sum = 0;
        for(Weapon item : this.weapon){
            sum += item.getAnnualMaintenanceCost();
        }
        return sum;
    }

    protected int help_getWeaponsFirePower(){
        int sum = 0;
        for(Weapon item : this.weapon){
            sum += item.getFirePower();
        }
        return sum;
    }

    @Override
    public int getFirePower(){
        return super.getFirePower() + help_getWeaponsFirePower();
    }

    @Override
    public String toString(){
        return super.toString() + "\n\tWeaponArray=" + this.weapon;
    }

}
