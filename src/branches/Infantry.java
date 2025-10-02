package branches;

public class Infantry implements ArmyBranch {
    @Override
    public void assignUnit(String unitType) {
        System.out.println(unitType + " is deployed to the Infantry branch.");
    }
}
