package chip.platform;

public interface BleCallback {
    void onCloseBleComplete(int i10);

    void onNotifyChipConnectionClosed(int i10);
}
