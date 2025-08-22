package chip.platform;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class NsdManagerServiceResolver implements ServiceResolver {
    private static final long RESOLVE_SERVICE_TIMEOUT = 30000;
    /* access modifiers changed from: private */
    public static final String TAG = "NsdManagerServiceResolver";
    private final CopyOnWriteArrayList<String> mMFServiceName;
    /* access modifiers changed from: private */
    public Handler mainThreadHandler;
    /* access modifiers changed from: private */
    public WifiManager.MulticastLock multicastLock;
    private final NsdManager nsdManager;
    /* access modifiers changed from: private */
    @Nullable
    public final NsdManagerResolverAvailState nsdManagerResolverAvailState;
    private List<NsdManager.RegistrationListener> registrationListeners;

    public static class NsdManagerResolverAvailState {
        private static final String TAG = "NsdManagerResolverAvailState";
        private boolean busy = false;
        private Condition condition;
        private Lock lock;

        public NsdManagerResolverAvailState() {
            ReentrantLock reentrantLock = new ReentrantLock();
            this.lock = reentrantLock;
            this.condition = reentrantLock.newCondition();
        }

        public void acquireResolver() {
            this.lock.lock();
            while (this.busy) {
                try {
                    Log.d(TAG, "Found NsdManager Resolver busy, waiting");
                    this.condition.await();
                } catch (InterruptedException e10) {
                    String str = TAG;
                    Log.e(str, "Failure while waiting for condition: " + e10);
                } catch (Throwable th2) {
                    this.lock.unlock();
                    throw th2;
                }
            }
            Log.d(TAG, "Found NsdManager Resolver free, using it and marking it as busy");
            this.busy = true;
            this.lock.unlock();
        }

        public void signalFree() {
            this.lock.lock();
            try {
                Log.d(TAG, "Signaling NsdManager Resolver as free");
                this.busy = false;
                this.condition.signal();
            } finally {
                this.lock.unlock();
            }
        }
    }

    public NsdManagerServiceResolver(Context context) {
        this(context, (NsdManagerResolverAvailState) null);
    }

    public NsdManagerServiceResolver(Context context, @Nullable NsdManagerResolverAvailState nsdManagerResolverAvailState2) {
        this.registrationListeners = new ArrayList();
        this.mMFServiceName = new CopyOnWriteArrayList<>();
        this.nsdManager = (NsdManager) context.getSystemService("servicediscovery");
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
        WifiManager.MulticastLock createMulticastLock = ((WifiManager) context.getSystemService("wifi")).createMulticastLock("chipMulticastLock");
        this.multicastLock = createMulticastLock;
        createMulticastLock.setReferenceCounted(true);
        this.nsdManagerResolverAvailState = nsdManagerResolverAvailState2;
    }

    public void publish(String str, String str2, String str3, int i10, String[] strArr, byte[][] bArr, String[] strArr2) {
        if (!str.contains("-") || !this.mMFServiceName.contains(str)) {
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceName(str);
            StringBuilder sb2 = new StringBuilder(str3);
            for (String append : strArr2) {
                sb2.append(AppInfo.f17638o);
                sb2.append(append);
            }
            nsdServiceInfo.setServiceType(sb2.toString());
            nsdServiceInfo.setPort(i10);
            Log.i(TAG, "publish serviceName=" + str + " type=" + sb2.toString() + " port=" + i10);
            int min = Math.min(bArr.length, strArr.length);
            for (int i11 = 0; i11 < min; i11++) {
                String str4 = new String(bArr[i11]);
                nsdServiceInfo.setAttribute(strArr[i11], str4);
                Log.i(TAG, "     " + strArr[i11] + "=" + str4);
            }
            AnonymousClass3 r82 = new NsdManager.RegistrationListener() {
                public void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i10) {
                    String access$000 = NsdManagerServiceResolver.TAG;
                    Log.w(access$000, "service " + nsdServiceInfo.getServiceName() + " onRegistrationFailed:" + i10);
                }

                public void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
                    String access$000 = NsdManagerServiceResolver.TAG;
                    Log.i(access$000, "service " + nsdServiceInfo.getServiceName() + "(" + this + ") onServiceRegistered");
                }

                public void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
                    String access$000 = NsdManagerServiceResolver.TAG;
                    Log.i(access$000, "service " + nsdServiceInfo.getServiceName() + "(" + this + ") onServiceUnregistered");
                }

                public void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i10) {
                    String access$000 = NsdManagerServiceResolver.TAG;
                    Log.w(access$000, "service " + nsdServiceInfo.getServiceName() + " onUnregistrationFailed:" + i10);
                }
            };
            if (this.registrationListeners.size() == 0) {
                this.multicastLock.acquire();
            }
            this.registrationListeners.add(r82);
            this.mMFServiceName.add(str);
            this.nsdManager.registerService(nsdServiceInfo, 1, r82);
            Log.d(TAG, "publish " + r82 + " count = " + this.registrationListeners.size());
            return;
        }
        Log.w(TAG, "publish: duplicate MF nsdService");
    }

    public void removeServices() {
        Log.d(TAG, "removeServices: ");
        if (this.registrationListeners.size() > 0) {
            this.multicastLock.release();
        }
        for (NsdManager.RegistrationListener next : this.registrationListeners) {
            String str = TAG;
            Log.i(str, "Remove " + next);
            this.nsdManager.unregisterService(next);
        }
        this.registrationListeners.clear();
        this.mMFServiceName.clear();
    }

    public void resolve(String str, String str2, long j10, long j11, ChipMdnsCallback chipMdnsCallback) {
        String str3 = str;
        String str4 = str2;
        this.multicastLock.acquire();
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        nsdServiceInfo.setServiceName(str3);
        nsdServiceInfo.setServiceType(str4);
        String str5 = TAG;
        Log.d(str5, "resolve: Starting service resolution for '" + str3 + "' type '" + str4 + "'");
        AnonymousClass1 r12 = new Runnable() {
            public void run() {
                Log.d(NsdManagerServiceResolver.TAG, "resolve: Timing out");
                if (NsdManagerServiceResolver.this.multicastLock.isHeld()) {
                    NsdManagerServiceResolver.this.multicastLock.release();
                    if (NsdManagerServiceResolver.this.nsdManagerResolverAvailState != null) {
                        NsdManagerServiceResolver.this.nsdManagerResolverAvailState.signalFree();
                    }
                }
            }
        };
        NsdManagerResolverAvailState nsdManagerResolverAvailState2 = this.nsdManagerResolverAvailState;
        if (nsdManagerResolverAvailState2 != null) {
            nsdManagerResolverAvailState2.acquireResolver();
        }
        final ChipMdnsCallback chipMdnsCallback2 = chipMdnsCallback;
        final String str6 = str;
        final String str7 = str2;
        final long j12 = j10;
        final long j13 = j11;
        final AnonymousClass1 r92 = r12;
        this.nsdManager.resolveService(nsdServiceInfo, new NsdManager.ResolveListener() {
            public void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i10) {
                String access$000 = NsdManagerServiceResolver.TAG;
                Log.w(access$000, "Failed to resolve service '" + nsdServiceInfo.getServiceName() + "': " + i10);
                chipMdnsCallback2.handleServiceResolve(str6, str7, (String) null, (String) null, 0, (Map<String, byte[]>) null, j12, j13);
                if (NsdManagerServiceResolver.this.multicastLock.isHeld()) {
                    NsdManagerServiceResolver.this.multicastLock.release();
                    if (NsdManagerServiceResolver.this.nsdManagerResolverAvailState != null) {
                        NsdManagerServiceResolver.this.nsdManagerResolverAvailState.signalFree();
                    }
                }
                NsdManagerServiceResolver.this.mainThreadHandler.removeCallbacks(r92);
            }

            public void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
                String access$000 = NsdManagerServiceResolver.TAG;
                Log.i(access$000, "Resolved service '" + nsdServiceInfo.getServiceName() + "' to " + nsdServiceInfo.getHost());
                chipMdnsCallback2.handleServiceResolve(str6, str7, nsdServiceInfo.getHost().getHostName(), nsdServiceInfo.getHost().getHostAddress(), nsdServiceInfo.getPort(), nsdServiceInfo.getAttributes(), j12, j13);
                if (NsdManagerServiceResolver.this.multicastLock.isHeld()) {
                    NsdManagerServiceResolver.this.multicastLock.release();
                    if (NsdManagerServiceResolver.this.nsdManagerResolverAvailState != null) {
                        NsdManagerServiceResolver.this.nsdManagerResolverAvailState.signalFree();
                    }
                }
                NsdManagerServiceResolver.this.mainThreadHandler.removeCallbacks(r92);
            }
        });
        this.mainThreadHandler.postDelayed(r12, 30000);
    }
}
