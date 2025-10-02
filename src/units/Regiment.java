package units;

import branches.ArmyBranch;

public class Regiment extends Unit { // это полк
    public Regiment(ArmyBranch armyBranch) {
        super(armyBranch, "Regiment");
    }
    @Override
    public void organize() {
        armyBranch.assignUnit(unitType);
    }
}
