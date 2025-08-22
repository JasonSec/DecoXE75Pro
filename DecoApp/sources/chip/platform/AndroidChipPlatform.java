package chip.platform;

public final class AndroidChipPlatform {
    private BleManager mBleManager = null;

    public AndroidChipPlatform(BleManager bleManager, KeyValueStoreManager keyValueStoreManager, ConfigurationManager configurationManager, ServiceResolver serviceResolver, ServiceBrowser serviceBrowser, ChipMdnsCallback chipMdnsCallback, DiagnosticDataProvider diagnosticDataProvider) {
        setBLEManager(bleManager);
        setKeyValueStoreManager(keyValueStoreManager);
        setConfigurationManager(configurationManager);
        setDnssdDelegates(serviceResolver, serviceBrowser, chipMdnsCallback);
        setDiagnosticDataProviderManager(diagnosticDataProvider);
        initChipStack();
    }

    private native void initChipStack();

    private native void nativeSetBLEManager(BleManager bleManager);

    private native void nativeSetDnssdDelegates(ServiceResolver serviceResolver, ServiceBrowser serviceBrowser, ChipMdnsCallback chipMdnsCallback);

    private void setBLEManager(BleManager bleManager) {
        if (bleManager != null) {
            this.mBleManager = bleManager;
            bleManager.setAndroidChipPlatform(this);
            nativeSetBLEManager(bleManager);
        }
    }

    private native void setConfigurationManager(ConfigurationManager configurationManager);

    private native void setDiagnosticDataProviderManager(DiagnosticDataProvider diagnosticDataProvider);

    private void setDnssdDelegates(ServiceResolver serviceResolver, ServiceBrowser serviceBrowser, ChipMdnsCallback chipMdnsCallback) {
        if (serviceResolver != null) {
            nativeSetDnssdDelegates(serviceResolver, serviceBrowser, chipMdnsCallback);
        }
    }

    private native void setKeyValueStoreManager(KeyValueStoreManager keyValueStoreManager);

    public BleManager getBLEManager() {
        return this.mBleManager;
    }

    public native void handleConnectionError(int i10);

    public native void handleIndicationReceived(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3);

    public native void handleSubscribeComplete(int i10, byte[] bArr, byte[] bArr2, boolean z10);

    public native void handleUnsubscribeComplete(int i10, byte[] bArr, byte[] bArr2, boolean z10);

    public native void handleWriteConfirmation(int i10, byte[] bArr, byte[] bArr2, boolean z10);

    public native boolean updateCommissionableDataProviderData(String str, String str2, int i10, long j10, int i11);
}
