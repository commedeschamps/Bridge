package units;

import branches.ArmyBranch;

public class Company extends Unit { // это Рота
    public Company(ArmyBranch armyBranch) {
        super(armyBranch, "Company");
    }
    @Override
    public void organize() {
        armyBranch.assignUnit(unitType);
    }
}
