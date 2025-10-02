import branches.AirForces;
import branches.Infantry;
import branches.Marines;
import branches.TankForces;
import branches.ArmyBranch;
import units.*;

public class Demo {
    public static void main(String[] args) {
        ArmyBranch infantry = new Infantry();
        ArmyBranch tankForces = new TankForces();
        ArmyBranch airForces = new AirForces();
        ArmyBranch marines = new Marines();

        Unit infantryCompany = new Company(infantry);
        infantryCompany.organize();

        Unit tankBattalion = new Battallion(tankForces);
        tankBattalion.organize();

        Unit airForceRegiment = new Regiment(airForces);
        airForceRegiment.organize();

        Unit marinesDivision = new Division(marines);
        marinesDivision.organize();
    }
}