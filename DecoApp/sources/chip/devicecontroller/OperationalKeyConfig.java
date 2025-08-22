package chip.devicecontroller;

import javax.annotation.Nullable;

public final class OperationalKeyConfig {
    @Nullable
    private final byte[] intermediateCertificate;
    private final byte[] ipkEpochKey;
    private final KeypairDelegate keypairDelegate;
    private final byte[] nodeOperationalCertificate;
    private final byte[] trustedRootCertificate;

    public OperationalKeyConfig(KeypairDelegate keypairDelegate2, byte[] bArr, @Nullable byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.keypairDelegate = keypairDelegate2;
        this.trustedRootCertificate = (byte[]) bArr.clone();
        this.intermediateCertificate = bArr2 == null ? null : (byte[]) bArr2.clone();
        this.nodeOperationalCertificate = (byte[]) bArr3.clone();
        this.ipkEpochKey = (byte[]) bArr4.clone();
    }

    @Nullable
    public byte[] getIntermediateCertificate() {
        byte[] bArr = this.intermediateCertificate;
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public byte[] getIpkEpochKey() {
        return (byte[]) this.ipkEpochKey.clone();
    }

    public KeypairDelegate getKeypairDelegate() {
        return this.keypairDelegate;
    }

    public byte[] getNodeOperationalCertificate() {
        return (byte[]) this.nodeOperationalCertificate.clone();
    }

    public byte[] getTrustedRootCertificate() {
        return (byte[]) this.trustedRootCertificate.clone();
    }
}
