package units;

import branches.ArmyBranch;

public abstract class Unit { // подразделения армии (рота, батальон, полк, дивизия)
    protected ArmyBranch armyBranch;
    protected String unitType;

    public Unit(ArmyBranch armyBranch, String unitType) {
        this.armyBranch = armyBranch;
        this.unitType = unitType;
    }

    public void setArmyBranch(ArmyBranch armyBranch) {
        this.armyBranch = armyBranch;

    }

    public abstract void organize();
}
