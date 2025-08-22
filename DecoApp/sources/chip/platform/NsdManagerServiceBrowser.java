package chip.platform;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;

public class NsdManagerServiceBrowser implements ServiceBrowser {
    private static final long BROWSE_SERVICE_TIMEOUT = 5000;
    /* access modifiers changed from: private */
    public static final String TAG = "NsdManagerServiceBrowser";
    private HashMap<Long, NsdManagerDiscovery> callbackMap;
    private Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private WifiManager.MulticastLock multicastLock;
    private final NsdManager nsdManager;

    public class NsdManagerDiscovery implements NsdManager.DiscoveryListener {
        private long callbackHandle;
        private long contextHandle;
        private ArrayList<String> serviceNameList = new ArrayList<>();
        private String serviceType;

        public NsdManagerDiscovery(String str, long j10, long j11) {
            this.serviceType = str;
            this.callbackHandle = j10;
            this.contextHandle = j11;
        }

        public void handleServiceBrowse(ChipMdnsCallback chipMdnsCallback) {
            ArrayList<String> arrayList = this.serviceNameList;
            chipMdnsCallback.handleServiceBrowse((String[]) arrayList.toArray(new String[arrayList.size()]), this.serviceType, this.callbackHandle, this.contextHandle);
        }

        public void onDiscoveryStarted(String str) {
            String access$000 = NsdManagerServiceBrowser.TAG;
            Log.i(access$000, "Started service '" + str + "'");
        }

        public void onDiscoveryStopped(String str) {
            String access$000 = NsdManagerServiceBrowser.TAG;
            Log.w(access$000, "Succeed to stop discovery service '" + str);
        }

        public void onServiceFound(NsdServiceInfo nsdServiceInfo) {
            String access$000 = NsdManagerServiceBrowser.TAG;
            Log.i(access$000, "Found service '" + nsdServiceInfo.getServiceName() + "'");
            this.serviceNameList.add(nsdServiceInfo.getServiceName());
        }

        public void onServiceLost(NsdServiceInfo nsdServiceInfo) {
            String access$000 = NsdManagerServiceBrowser.TAG;
            Log.i(access$000, "Lost service '" + this.serviceType + "'");
        }

        public void onStartDiscoveryFailed(String str, int i10) {
            String access$000 = NsdManagerServiceBrowser.TAG;
            Log.w(access$000, "Failed to start discovery service '" + str + "': " + i10);
        }

        public void onStopDiscoveryFailed(String str, int i10) {
            String access$000 = NsdManagerServiceBrowser.TAG;
            Log.w(access$000, "Failed to stop discovery service '" + str + "': " + i10);
        }
    }

    public NsdManagerServiceBrowser(Context context) {
        this.nsdManager = (NsdManager) context.getSystemService("servicediscovery");
        WifiManager.MulticastLock createMulticastLock = ((WifiManager) context.getSystemService("wifi")).createMulticastLock("chipBrowseMulticastLock");
        this.multicastLock = createMulticastLock;
        createMulticastLock.setReferenceCounted(true);
        this.callbackMap = new HashMap<>();
    }

    public void browse(String str, final long j10, long j11, final ChipMdnsCallback chipMdnsCallback) {
        AnonymousClass1 r02 = new Runnable() {
            public void run() {
                NsdManagerServiceBrowser.this.stopDiscover(j10, chipMdnsCallback);
            }
        };
        startDiscover(str, j10, j11, chipMdnsCallback);
        this.mainThreadHandler.postDelayed(r02, 5000);
    }

    public void startDiscover(String str, long j10, long j11, ChipMdnsCallback chipMdnsCallback) {
        if (this.callbackMap.containsKey(Long.valueOf(j10))) {
            Log.d(TAG, "Invalid callbackHandle");
            return;
        }
        NsdManagerDiscovery nsdManagerDiscovery = new NsdManagerDiscovery(str, j10, j11);
        this.multicastLock.acquire();
        String str2 = TAG;
        Log.d(str2, "Starting service discovering for '" + str + "'");
        this.nsdManager.discoverServices(str, 1, nsdManagerDiscovery);
        this.callbackMap.put(Long.valueOf(j10), nsdManagerDiscovery);
    }

    public void stopDiscover(long j10, ChipMdnsCallback chipMdnsCallback) {
        if (!this.callbackMap.containsKey(Long.valueOf(j10))) {
            Log.d(TAG, "Invalid callbackHandle");
            return;
        }
        NsdManagerDiscovery remove = this.callbackMap.remove(Long.valueOf(j10));
        if (this.multicastLock.isHeld()) {
            this.multicastLock.release();
        }
        this.nsdManager.stopServiceDiscovery(remove);
        remove.handleServiceBrowse(chipMdnsCallback);
    }
}
