package chip.devicecontroller;

public interface DeviceAttestationDelegate {
    void onDeviceAttestationCompleted(long j10, AttestationInfo attestationInfo, int i10);
}
