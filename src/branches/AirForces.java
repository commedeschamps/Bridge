package branches;

public class AirForces implements ArmyBranch {
    @Override
    public void assignUnit(String unitType) {
        System.out.println(unitType + " is deployed to the Air Forces branch.");
    }
}
