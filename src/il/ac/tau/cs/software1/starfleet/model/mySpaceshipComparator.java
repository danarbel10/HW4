package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;

public class mySpaceshipComparator implements Comparator<Spaceship> {
    
    @Override
    public int compare(Spaceship s1, Spaceship s2){

        int s1_firePower = s1.getFirePower();
        int s2_firePower = s2.getFirePower();

        int s1_commissionYear = s1.getCommissionYear();
        int s2_commissionYear = s2.getCommissionYear();

        if (s1_firePower != s2_firePower){
            return Integer.compare(s1_firePower, s2_firePower) * (-1);
        }
        if (s1_commissionYear != s2_commissionYear){
            return Integer.compare(s1_commissionYear, s2_commissionYear) * (-1);
        }

        return s1.getName().compareTo(s2.getName());


    }
}
