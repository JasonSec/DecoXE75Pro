package chip.devicecontroller;

public enum ChipCommandType {
    OFF(0),
    ON(1),
    TOGGLE(2),
    LEVEL(3);
    
    private int value;

    private ChipCommandType(int i10) {
        this.value = i10;
    }

    public int getValue() {
        return this.value;
    }
}
