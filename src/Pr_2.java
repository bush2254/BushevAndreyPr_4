import java.util.HashMap;
import java.util.ArrayList;
public class Pr_2 {
    public static void main(String[] args) {
        HashMap<String, ArrayList<Integer>> stateHolidays = new HashMap<>();
        ArrayList<Integer> January = new ArrayList<>();
        January.add(1);
        January.add(7);
        ArrayList<Integer> February = new ArrayList<>();
        February.add(23);
        ArrayList<Integer> March = new ArrayList<>();
        March.add(8);
        ArrayList<Integer> May = new ArrayList<>();
        May.add(1);
        May.add(9);
        ArrayList<Integer> June = new ArrayList<>();
        June.add(12);
        ArrayList<Integer> November = new ArrayList<>();
        November.add(4);
        stateHolidays.put("Январь",January);
        stateHolidays.put("Февраль",February);
        stateHolidays.put("Март",March);
        stateHolidays.put("Май",May);
        stateHolidays.put("Июнь",June);
        stateHolidays.put("Ноябрь",November);

        System.out.println(stateHolidays);
    }
}