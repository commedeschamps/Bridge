package branches;

public class Marines implements ArmyBranch {
    @Override
    public void assignUnit(String unitType) {
        System.out.println(unitType + " is deployed to the Marines branch.");
    }
}
