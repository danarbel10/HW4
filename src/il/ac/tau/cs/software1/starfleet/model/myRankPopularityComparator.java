package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;
import java.util.Map;

/*
 * Compares pairs of a rank and the number of officers who have it: first by the number of
 * officers, and then by the rank, both in ascending order.
 */
public class myRankPopularityComparator implements Comparator<Map.Entry<OfficerRank, Integer>> {

    @Override
    public int compare(Map.Entry<OfficerRank, Integer> e1, Map.Entry<OfficerRank, Integer> e2){
        int countComparison = e1.getValue().compareTo(e2.getValue());
        if (countComparison != 0){
            return countComparison;
        }
        return e1.getKey().compareTo(e2.getKey());
    }
}
