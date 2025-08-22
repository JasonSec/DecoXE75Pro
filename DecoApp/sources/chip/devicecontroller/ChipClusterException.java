package chip.devicecontroller;

public class ChipClusterException extends Exception {
    private static final long serialVersionUID = 1;
    public int errorCode;

    public ChipClusterException() {
    }

    public ChipClusterException(int i10) {
        super(String.format("CHIP cluster error: %d", new Object[]{Integer.valueOf(i10)}));
        this.errorCode = i10;
    }
}
