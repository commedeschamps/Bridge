package units;

import branches.ArmyBranch;

public class Division extends Unit { // это дивизия
    public Division(ArmyBranch armyBranch){
        super(armyBranch, "Division");
    }
    @Override
    public void organize() {
        armyBranch.assignUnit(unitType);
    }
}
