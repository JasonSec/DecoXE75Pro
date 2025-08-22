package com.tplink.tpble;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class h {

    /* renamed from: r  reason: collision with root package name */
    private static int f58147r = 0;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static int f58148s = 18;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static boolean f58149t = false;

    /* renamed from: u  reason: collision with root package name */
    private static final int f58150u = 2;

    /* renamed from: v  reason: collision with root package name */
    private static final int f58151v = 5;

    /* renamed from: a  reason: collision with root package name */
    private Application f58152a;

    /* renamed from: b  reason: collision with root package name */
    private BluetoothAdapter f58153b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BluetoothGatt f58154c;

    /* renamed from: d  reason: collision with root package name */
    private BluetoothGattCharacteristic f58155d;

    /* renamed from: e  reason: collision with root package name */
    private BluetoothGattCharacteristic f58156e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final List<byte[]> f58157f = Collections.synchronizedList(new ArrayList());

    /* renamed from: g  reason: collision with root package name */
    private boolean f58158g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f58159h = false;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f58160i = false;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f58161j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f58162k = false;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f58163l = 0;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public k f58164m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f58165n;

    /* renamed from: o  reason: collision with root package name */
    private b f58166o;

    /* renamed from: p  reason: collision with root package name */
    private c<i> f58167p = PublishSubject.l();

    /* renamed from: q  reason: collision with root package name */
    private final BluetoothGattCallback f58168q = new a();

    class a extends BluetoothGattCallback {
        a() {
        }

        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            h.this.K(bluetoothGattCharacteristic);
        }

        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            int length;
            if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(h.this.f58164m.c())) {
                boolean unused = h.this.f58160i = false;
                if (i10 == 0) {
                    if (bluetoothGattCharacteristic.getValue() != null && (length = bluetoothGattCharacteristic.getValue().length) > 20 && length > h.f58148s) {
                        int unused2 = h.f58148s = length;
                        if (h.f58148s >= h.this.f58164m.b()) {
                            int unused3 = h.f58148s = h.this.f58164m.b() - 5;
                        }
                    }
                    h.this.K(bluetoothGattCharacteristic);
                }
            }
        }

        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(h.this.f58164m.e())) {
                if (h.this.f58157f != null && h.this.f58157f.size() > 0) {
                    h.this.f58157f.remove(0);
                }
                boolean unused = h.this.f58160i = false;
                if (h.this.f58157f == null || h.this.f58157f.size() <= 0) {
                    boolean unused2 = h.this.f58161j = false;
                    boolean unused3 = h.f58149t = false;
                    return;
                }
                boolean unused4 = h.this.f58161j = true;
                h.this.O();
            }
        }

        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            i iVar;
            h hVar;
            if (i10 == 0) {
                if (i11 == 2) {
                    int unused = h.this.f58163l = 0;
                    boolean unused2 = h.this.f58165n = true;
                    if (a0.a().b("request_mtu_fail", 0) >= 2) {
                        h.this.f58154c.discoverServices();
                        return;
                    } else {
                        h.this.f58154c.requestMtu(h.this.f58164m.b());
                        return;
                    }
                } else {
                    hVar = h.this;
                    if (i11 != 0) {
                        iVar = new i(13, "bluetooth state unknown");
                    }
                }
            } else if (!h.this.f58165n && h.this.f58163l < 5) {
                h.o(h.this);
                h.this.x();
                h.this.y();
                return;
            } else if (!h.this.f58165n || h.this.f58154c == null) {
                hVar = h.this;
                iVar = new i(9, "bluetooth state fail and bluetooth is not connected");
            } else {
                h.this.H();
                h.this.f58154c.disconnect();
                BluetoothGatt unused3 = h.this.f58154c = null;
                h.this.J(new i(10, "bluetooth state fail and bluetooth is connected"));
                return;
            }
            hVar.F(iVar);
        }

        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
            if (i11 == 0) {
                a0.a().d("request_mtu_fail", 0);
                h.this.f58154c.discoverServices();
                return;
            }
            int b10 = a0.a().b("request_mtu_fail", 0);
            if (b10 < 2) {
                a0.a().d("request_mtu_fail", b10 + 1);
            }
            h.this.F(new i(11, "bluetooth mtu changed fail"));
        }

        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
            if (i10 == 0) {
                h.this.B(bluetoothGatt.getServices());
            } else {
                h.this.F(new i(8, "bluetooth services discover failed"));
            }
        }
    }

    h(k kVar, b bVar) {
        this.f58164m = kVar;
        this.f58166o = bVar;
        Application a10 = j.b().a();
        this.f58152a = a10;
        BluetoothManager bluetoothManager = (BluetoothManager) a10.getSystemService(OnBoardingAnalysisBean.APEntry.BLUETOOTH);
        if (bluetoothManager != null) {
            this.f58153b = bluetoothManager.getAdapter();
        }
    }

    /* access modifiers changed from: private */
    public void B(List<BluetoothGattService> list) {
        for (BluetoothGattService next : list) {
            if (next.getUuid().toString().equalsIgnoreCase(this.f58164m.d())) {
                for (BluetoothGattCharacteristic next2 : next.getCharacteristics()) {
                    if (next2.getUuid().toString().equalsIgnoreCase(this.f58164m.c())) {
                        this.f58155d = next2;
                        this.f58158g = true;
                    } else if (next2.getUuid().toString().equalsIgnoreCase(this.f58164m.e())) {
                        this.f58156e = next2;
                        this.f58159h = true;
                    }
                    if (this.f58158g && this.f58159h) {
                        this.f58162k = true;
                        G();
                        b bVar = this.f58166o;
                        if (bVar != null) {
                            bVar.a(new i(0, "bluetooth state success and bluetooth is connected"), EnumBLEStatus.BLE_STATUS_CONNECTED);
                            return;
                        }
                        return;
                    }
                }
                continue;
            }
        }
        if (!this.f58158g) {
            F(new i(6, "bluetooth is not readable"));
        }
        if (!this.f58159h) {
            F(new i(7, "bluetooth is not writable"));
        }
    }

    private void D(i iVar) {
        c<i> cVar = this.f58167p;
        if (cVar != null) {
            cVar.onNext(iVar);
            if (!this.f58167p.g() && !this.f58167p.i()) {
                this.f58167p.onComplete();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() {
        int i10 = f58147r;
        if (i10 < 10) {
            f58147r = i10 + 1;
            O();
            return;
        }
        f58147r = 0;
        f58149t = false;
    }

    /* access modifiers changed from: private */
    public void F(i iVar) {
        H();
        x();
        J(iVar);
    }

    private void G() {
        D(new i(0));
    }

    /* access modifiers changed from: private */
    public void H() {
        this.f58162k = false;
        this.f58158g = false;
        this.f58159h = false;
        this.f58160i = false;
        this.f58165n = false;
        f58149t = false;
        this.f58161j = false;
        this.f58163l = 0;
    }

    /* access modifiers changed from: private */
    public void J(i iVar) {
        D(iVar);
        b bVar = this.f58166o;
        if (bVar != null) {
            bVar.a(iVar, EnumBLEStatus.BLE_STATUS_DISCONNECTED);
            this.f58166o = null;
        }
    }

    /* access modifiers changed from: private */
    public void K(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (bluetoothGattCharacteristic != null) {
            L(bluetoothGattCharacteristic.getValue());
        }
    }

    private void L(byte[] bArr) {
        b bVar = this.f58166o;
        if (bVar != null && bArr != null && bArr.length > 0) {
            bVar.f(bArr);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void O() {
        /*
            r5 = this;
            java.util.List<byte[]> r0 = r5.f58157f
            monitor-enter(r0)
            java.util.List<byte[]> r1 = r5.f58157f     // Catch:{ all -> 0x003b }
            int r1 = r1.size()     // Catch:{ all -> 0x003b }
            if (r1 <= 0) goto L_0x0039
            java.util.List<byte[]> r1 = r5.f58157f     // Catch:{ all -> 0x003b }
            r2 = 0
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x003b }
            byte[] r1 = (byte[]) r1     // Catch:{ all -> 0x003b }
            if (r1 == 0) goto L_0x0037
            int r3 = r1.length     // Catch:{ all -> 0x003b }
            if (r3 != 0) goto L_0x001a
            goto L_0x0037
        L_0x001a:
            boolean r1 = r5.P(r1)     // Catch:{ all -> 0x003b }
            if (r1 == 0) goto L_0x0023
            f58147r = r2     // Catch:{ all -> 0x003b }
            goto L_0x0039
        L_0x0023:
            android.os.Handler r1 = new android.os.Handler     // Catch:{ all -> 0x003b }
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x003b }
            r1.<init>(r2)     // Catch:{ all -> 0x003b }
            com.tplink.tpble.g r2 = new com.tplink.tpble.g     // Catch:{ all -> 0x003b }
            r2.<init>(r5)     // Catch:{ all -> 0x003b }
            r3 = 100
            r1.postDelayed(r2, r3)     // Catch:{ all -> 0x003b }
            goto L_0x0039
        L_0x0037:
            monitor-exit(r0)     // Catch:{ all -> 0x003b }
            return
        L_0x0039:
            monitor-exit(r0)     // Catch:{ all -> 0x003b }
            return
        L_0x003b:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x003b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpble.h.O():void");
    }

    private boolean P(byte[] bArr) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f58156e;
        if (bluetoothGattCharacteristic == null || this.f58154c == null || this.f58160i) {
            return false;
        }
        this.f58160i = true;
        bluetoothGattCharacteristic.setWriteType(2);
        this.f58156e.setValue(bArr);
        return this.f58154c.writeCharacteristic(this.f58156e);
    }

    static /* synthetic */ int o(h hVar) {
        int i10 = hVar.f58163l;
        hVar.f58163l = i10 + 1;
        return i10;
    }

    /* access modifiers changed from: private */
    public void x() {
        BluetoothGatt bluetoothGatt = this.f58154c;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
            this.f58154c = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void A() {
        H();
        BluetoothGatt bluetoothGatt = this.f58154c;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
        }
    }

    public List<BluetoothGattService> C() {
        BluetoothGatt bluetoothGatt = this.f58154c;
        if (bluetoothGatt == null) {
            return null;
        }
        return bluetoothGatt.getServices();
    }

    /* access modifiers changed from: package-private */
    public boolean I() {
        BluetoothAdapter bluetoothAdapter;
        if (!this.f58162k || (bluetoothAdapter = this.f58153b) == null || this.f58154c == null) {
            return false;
        }
        if (!bluetoothAdapter.isEnabled()) {
            F(new i(9, "bluetooth state fail and bluetooth is not connected"));
            return false;
        } else if (this.f58160i) {
            return false;
        } else {
            if (this.f58161j) {
                O();
                return false;
            }
            this.f58160i = true;
            return this.f58154c.readCharacteristic(this.f58155d);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void M(byte[] r5) {
        /*
            r4 = this;
            android.bluetooth.BluetoothAdapter r0 = r4.f58153b
            if (r0 == 0) goto L_0x0017
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L_0x0017
            com.tplink.tpble.i r5 = new com.tplink.tpble.i
            r0 = 9
            java.lang.String r1 = "bluetooth state fail and bluetooth is not connected"
            r5.<init>(r0, r1)
            r4.F(r5)
            return
        L_0x0017:
            boolean r0 = r4.f58162k
            if (r0 != 0) goto L_0x001c
            return
        L_0x001c:
            if (r5 == 0) goto L_0x0073
            int r0 = r5.length
            if (r0 != 0) goto L_0x0022
            goto L_0x0073
        L_0x0022:
            int r0 = r5.length
            int r1 = f58148s
            r2 = 1
            if (r0 > r1) goto L_0x0030
            java.util.List<byte[]> r0 = r4.f58157f
            r0.add(r5)
        L_0x002d:
            r4.f58161j = r2
            goto L_0x005a
        L_0x0030:
            r0 = 0
        L_0x0031:
            int r1 = r5.length
            int r3 = f58148s
            int r1 = r1 / r3
            if (r0 >= r1) goto L_0x004b
            int r1 = r3 * r0
            int r0 = r0 + 1
            int r3 = r3 * r0
            byte[] r1 = java.util.Arrays.copyOfRange(r5, r1, r3)
            int r3 = r1.length
            if (r3 <= 0) goto L_0x0031
            java.util.List<byte[]> r3 = r4.f58157f
            r3.add(r1)
            r4.f58161j = r2
            goto L_0x0031
        L_0x004b:
            int r3 = r3 * r0
            int r0 = r5.length
            byte[] r5 = java.util.Arrays.copyOfRange(r5, r3, r0)
            int r0 = r5.length
            if (r0 <= 0) goto L_0x005a
            java.util.List<byte[]> r0 = r4.f58157f
            r0.add(r5)
            goto L_0x002d
        L_0x005a:
            boolean r5 = f58149t
            if (r5 != 0) goto L_0x0073
            f58149t = r2
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r5.<init>(r0)
            com.tplink.tpble.f r0 = new com.tplink.tpble.f
            r0.<init>(r4)
            r1 = 200(0xc8, double:9.9E-322)
            r5.postDelayed(r0, r1)
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpble.h.M(byte[]):void");
    }

    public void N(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z10) {
        BluetoothGatt bluetoothGatt;
        if (this.f58153b != null && (bluetoothGatt = this.f58154c) != null) {
            bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z10);
            for (BluetoothGattDescriptor next : bluetoothGattCharacteristic.getDescriptors()) {
                next.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                this.f58154c.writeDescriptor(next);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public e0<i> y() {
        i iVar;
        if (this.f58153b == null) {
            iVar = new i(2, "Bluetooth Adapter is null");
        } else if (this.f58164m.a() == null) {
            iVar = new i(3, "Bluetooth Address is null");
        } else {
            BluetoothGatt bluetoothGatt = this.f58154c;
            if (bluetoothGatt != null) {
                if (!bluetoothGatt.connect()) {
                    F(new i(4, "Bluetooth reConnect fail"));
                }
                return this.f58167p;
            }
            BluetoothDevice remoteDevice = this.f58153b.getRemoteDevice(this.f58164m.a());
            if (remoteDevice == null) {
                iVar = new i(5, "Bluetooth device is null");
            } else {
                if (this.f58154c != null) {
                    H();
                    x();
                }
                this.f58154c = remoteDevice.connectGatt(this.f58152a, false, this.f58168q);
                return this.f58167p;
            }
        }
        F(iVar);
        return this.f58167p;
    }

    public boolean z(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        if (this.f58154c != null) {
            x();
        }
        this.f58154c = bluetoothDevice.connectGatt(this.f58152a, false, this.f58168q);
        return true;
    }
}
