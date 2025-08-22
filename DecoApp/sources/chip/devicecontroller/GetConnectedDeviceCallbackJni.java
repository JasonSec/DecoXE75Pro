package chip.devicecontroller;

public class GetConnectedDeviceCallbackJni {
    private long callbackHandle;
    private GetConnectedDeviceCallback wrappedCallback;

    public interface GetConnectedDeviceCallback {
        void onConnectionFailure(long j10, Exception exc);

        void onDeviceConnected(long j10);
    }

    public GetConnectedDeviceCallbackJni(GetConnectedDeviceCallback getConnectedDeviceCallback) {
        this.wrappedCallback = getConnectedDeviceCallback;
        this.callbackHandle = newCallback(getConnectedDeviceCallback);
    }

    private native void deleteCallback(long j10);

    private native long newCallback(GetConnectedDeviceCallback getConnectedDeviceCallback);

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        super.finalize();
        long j10 = this.callbackHandle;
        if (j10 != 0) {
            deleteCallback(j10);
            this.callbackHandle = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public long getCallbackHandle() {
        return this.callbackHandle;
    }
}
