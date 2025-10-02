package branches;

public class TankForces implements ArmyBranch {
    @Override
    public void assignUnit(String unitType) {
        System.out.println(unitType + " is deployed to the Tank Forces branch.");
    }
}
