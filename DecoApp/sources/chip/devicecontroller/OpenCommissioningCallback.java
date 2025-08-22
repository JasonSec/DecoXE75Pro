package chip.devicecontroller;

public interface OpenCommissioningCallback {
    void onError(int i10, long j10);

    void onSuccess(long j10, String str, String str2);
}
