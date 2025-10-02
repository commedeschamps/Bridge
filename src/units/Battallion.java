package units;

import branches.ArmyBranch;

public class Battallion extends Unit { // это батальон
    public Battallion(ArmyBranch armyBranch) {
        super(armyBranch, "Battalion");
    }
    @Override
    public void organize() {
        armyBranch.assignUnit(unitType);
    }
}
