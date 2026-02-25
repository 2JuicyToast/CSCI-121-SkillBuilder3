/**
 * This class defines how power pills behave in
 * a game. The purpose of a power pill is to simply
 * provide a character with power.
 *
 * @author (You)
 * @version (0.1)
 */
public class PowerPill {

    // 1. static field
    public static int DEFAULT_POWER = 10;

    // instance variables
    private int power;
    private String name;

    // 4. constructor: name only, uses DEFAULT_POWER
    /**
     * Initializes this power pill to a default power value
     * and sets the name of the pill to name.
     * @param name the name of this power pill.
     */
    public PowerPill(String name) {
        this.name = name;
        this.power = DEFAULT_POWER;
    }

    // 5. constructor: name + power
    /**
     * Initializes this power pill to the value of power
     * and sets the name of the pill to name.
     * @param name the name of this power pill
     * @param power the power level of this power pill.
     */
    public PowerPill(String name, int power) {
        this.name = name;
        this.power = power;
    }

    // 6. accessor methods
    /**
     * Returns the name of this power pill.
     * @return the name of this power pill
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the power level of this power pill.
     * @return the power level of this power pill
     */
    public int getPower() {
        return power;
    }

    // 7. mutator methods
    /**
     * Sets the name of this power pill to the given value.
     * @param name the new name for this power pill
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the power level of this power pill to the given value.
     * @param power the new power level for this power pill
     */
    public void setPower(int power) {
        this.power = power;
    }

    // 8. toString method
    /**
     * Returns a string representation of this power pill.
     * @return a string in the format: PowerPill <name> = <power>
     */
    @Override
    public String toString() {
        return "PowerPill " + name + " = " + power;
    }
}