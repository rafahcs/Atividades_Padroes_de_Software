package Game;

public class CreatorUnitA extends CreatorUnit{
	public IUnit createUnit() {
		return new UnitA();
	}
}
