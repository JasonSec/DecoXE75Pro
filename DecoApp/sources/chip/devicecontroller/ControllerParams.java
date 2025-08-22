package chip.devicecontroller;

import java.util.List;
import javax.annotation.Nullable;

public final class ControllerParams {
    private static final int LEGACY_GLOBAL_CHIP_PORT = 5540;
    private final long adminSubject;
    private final boolean attemptNetworkScanThread;
    private final boolean attemptNetworkScanWiFi;
    private final int caseFailsafeTimerSeconds;
    private final int controllerVendorId;
    private final long fabricId;
    private final int failsafeTimerSeconds;
    @Nullable
    private final byte[] intermediateCertificate;
    @Nullable
    private final byte[] ipk;
    @Nullable
    private final KeypairDelegate keypairDelegate;
    @Nullable
    private final byte[] operationalCertificate;
    private List<byte[]> paaList;
    @Nullable
    private final byte[] rootCertificate;
    private final boolean skipCommissioningComplete;
    private final boolean skipDAC;
    private final int udpListenPort;

    public static class Builder {
        /* access modifiers changed from: private */
        public long adminSubject;
        /* access modifiers changed from: private */
        public boolean attemptNetworkScanThread;
        /* access modifiers changed from: private */
        public boolean attemptNetworkScanWiFi;
        /* access modifiers changed from: private */
        public int caseFailsafeTimerSeconds;
        /* access modifiers changed from: private */
        public int controllerVendorId;
        /* access modifiers changed from: private */
        public long fabricId;
        /* access modifiers changed from: private */
        public int failsafeTimerSeconds;
        /* access modifiers changed from: private */
        @Nullable
        public byte[] intermediateCertificate;
        /* access modifiers changed from: private */
        @Nullable
        public byte[] ipk;
        /* access modifiers changed from: private */
        @Nullable
        public KeypairDelegate keypairDelegate;
        /* access modifiers changed from: private */
        @Nullable
        public byte[] operationalCertificate;
        /* access modifiers changed from: private */
        public List<byte[]> paaList;
        /* access modifiers changed from: private */
        @Nullable
        public byte[] rootCertificate;
        /* access modifiers changed from: private */
        public boolean skipCommissioningComplete;
        /* access modifiers changed from: private */
        public boolean skipDAC;
        /* access modifiers changed from: private */
        public int udpListenPort;

        private Builder() {
            this.fabricId = 1;
            this.udpListenPort = 5541;
            this.controllerVendorId = 65535;
            this.failsafeTimerSeconds = 30;
            this.caseFailsafeTimerSeconds = 0;
            this.attemptNetworkScanWiFi = false;
            this.attemptNetworkScanThread = false;
            this.skipCommissioningComplete = false;
            this.keypairDelegate = null;
            this.rootCertificate = null;
            this.intermediateCertificate = null;
            this.operationalCertificate = null;
            this.ipk = null;
            this.adminSubject = 0;
            this.skipDAC = false;
            this.paaList = null;
        }

        public ControllerParams build() {
            return new ControllerParams(this);
        }

        public Builder setAdminSubject(long j10) {
            this.adminSubject = j10;
            return this;
        }

        public Builder setAttemptNetworkScanThread(boolean z10) {
            this.attemptNetworkScanThread = z10;
            return this;
        }

        public Builder setAttemptNetworkScanWiFi(boolean z10) {
            this.attemptNetworkScanWiFi = z10;
            return this;
        }

        public Builder setCASEFailsafeTimerSeconds(int i10) {
            if (i10 < 1 || i10 > 900) {
                throw new IllegalArgumentException("failsafeTimerSeconds must be between 0 and 900");
            }
            this.caseFailsafeTimerSeconds = i10;
            return this;
        }

        public Builder setControllerVendorId(int i10) {
            this.controllerVendorId = i10;
            return this;
        }

        public Builder setFabricId(long j10) {
            if (j10 >= 1) {
                this.fabricId = j10;
                return this;
            }
            throw new IllegalArgumentException("fabricId must be > 0");
        }

        public Builder setFailsafeTimerSeconds(int i10) {
            if (i10 < 1 || i10 > 900) {
                throw new IllegalArgumentException("failsafeTimerSeconds must be between 0 and 900");
            }
            this.failsafeTimerSeconds = i10;
            return this;
        }

        public Builder setIntermediateCertificate(byte[] bArr) {
            this.intermediateCertificate = bArr;
            return this;
        }

        public Builder setIpk(byte[] bArr) {
            this.ipk = bArr;
            return this;
        }

        public Builder setKeypairDelegate(KeypairDelegate keypairDelegate2) {
            this.keypairDelegate = keypairDelegate2;
            return this;
        }

        public Builder setOperationalCertificate(byte[] bArr) {
            this.operationalCertificate = bArr;
            return this;
        }

        public Builder setPaaList(List<byte[]> list) {
            this.paaList = list;
            return this;
        }

        public Builder setRootCertificate(byte[] bArr) {
            this.rootCertificate = bArr;
            return this;
        }

        public Builder setSkipCommissioningComplete(boolean z10) {
            this.skipCommissioningComplete = z10;
            return this;
        }

        public Builder setSkipDAC(boolean z10) {
            this.skipDAC = z10;
            return this;
        }

        public Builder setUdpListenPort(int i10) {
            if (i10 >= 0) {
                this.udpListenPort = i10;
                return this;
            }
            throw new IllegalArgumentException("udpListenPort must be >= 0");
        }
    }

    private ControllerParams(Builder builder) {
        this.paaList = null;
        this.fabricId = builder.fabricId;
        this.udpListenPort = builder.udpListenPort;
        this.controllerVendorId = builder.controllerVendorId;
        this.failsafeTimerSeconds = builder.failsafeTimerSeconds;
        this.caseFailsafeTimerSeconds = builder.caseFailsafeTimerSeconds;
        this.attemptNetworkScanWiFi = builder.attemptNetworkScanWiFi;
        this.attemptNetworkScanThread = builder.attemptNetworkScanThread;
        this.skipCommissioningComplete = builder.skipCommissioningComplete;
        this.keypairDelegate = builder.keypairDelegate;
        this.rootCertificate = builder.rootCertificate;
        this.intermediateCertificate = builder.intermediateCertificate;
        this.operationalCertificate = builder.operationalCertificate;
        this.ipk = builder.ipk;
        this.adminSubject = builder.adminSubject;
        this.skipDAC = builder.skipDAC;
        this.paaList = builder.paaList;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static Builder newBuilder(OperationalKeyConfig operationalKeyConfig) {
        return newBuilder().setKeypairDelegate(operationalKeyConfig.getKeypairDelegate()).setRootCertificate(operationalKeyConfig.getTrustedRootCertificate()).setIntermediateCertificate(operationalKeyConfig.getIntermediateCertificate()).setOperationalCertificate(operationalKeyConfig.getNodeOperationalCertificate()).setIpk(operationalKeyConfig.getIpkEpochKey());
    }

    public long getAdminSubject() {
        return this.adminSubject;
    }

    public boolean getAttemptNetworkScanThread() {
        return this.attemptNetworkScanThread;
    }

    public boolean getAttemptNetworkScanWiFi() {
        return this.attemptNetworkScanWiFi;
    }

    public int getCASEFailsafeTimerSeconds() {
        return this.caseFailsafeTimerSeconds;
    }

    public int getControllerVendorId() {
        return this.controllerVendorId;
    }

    public long getFabricId() {
        return this.fabricId;
    }

    public int getFailsafeTimerSeconds() {
        return this.failsafeTimerSeconds;
    }

    public byte[] getIntermediateCertificate() {
        return this.intermediateCertificate;
    }

    public byte[] getIpk() {
        return this.ipk;
    }

    public KeypairDelegate getKeypairDelegate() {
        return this.keypairDelegate;
    }

    public byte[] getOperationalCertificate() {
        return this.operationalCertificate;
    }

    public List<byte[]> getPaaList() {
        return this.paaList;
    }

    public byte[] getRootCertificate() {
        return this.rootCertificate;
    }

    public boolean getSkipCommissioningComplete() {
        return this.skipCommissioningComplete;
    }

    public boolean getSkipDAC() {
        return this.skipDAC;
    }

    public int getUdpListenPort() {
        return this.udpListenPort;
    }
}
