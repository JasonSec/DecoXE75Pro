package com.tplink.tpble;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.util.Log;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

class t {

    /* renamed from: h  reason: collision with root package name */
    private static final int f58190h = 2;

    /* renamed from: i  reason: collision with root package name */
    private static final int f58191i = 5000;

    /* renamed from: j  reason: collision with root package name */
    private static final int f58192j = 22;

    /* renamed from: k  reason: collision with root package name */
    private static final int f58193k = 9;

    /* renamed from: l  reason: collision with root package name */
    private static final int f58194l = 8;

    /* renamed from: m  reason: collision with root package name */
    private static final String f58195m = "%08x-0000-1000-8000-00805f9b34fb";

    /* renamed from: a  reason: collision with root package name */
    private BluetoothAdapter f58196a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public u f58197b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List<String> f58198c = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public List<l> f58199d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private c<List<l>> f58200e;

    /* renamed from: f  reason: collision with root package name */
    private io.reactivex.disposables.a f58201f;

    /* renamed from: g  reason: collision with root package name */
    private BluetoothAdapter.LeScanCallback f58202g = new a();

    class a implements BluetoothAdapter.LeScanCallback {
        a() {
        }

        public void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
            List h10 = t.this.x(bArr);
            if (bluetoothDevice != null && bluetoothDevice.getAddress() != null && !t.this.f58198c.contains(bluetoothDevice.getAddress())) {
                v l10 = t.this.w(bArr);
                t.this.f58198c.add(bluetoothDevice.getAddress());
                t.this.f58199d.add(new l(i10, bluetoothDevice, l10.b(), l10.a(), h10));
            }
        }
    }

    t(Application application, u uVar) {
        BluetoothManager bluetoothManager = (BluetoothManager) application.getSystemService(OnBoardingAnalysisBean.APEntry.BLUETOOTH);
        if (bluetoothManager != null) {
            this.f58196a = bluetoothManager.getAdapter();
        }
        this.f58197b = uVar;
        this.f58200e = PublishSubject.l();
        this.f58201f = new io.reactivex.disposables.a();
    }

    private List<l> n() {
        if (!this.f58199d.isEmpty()) {
            Collections.sort(this.f58199d, new m());
        }
        return this.f58199d;
    }

    /* access modifiers changed from: private */
    public void o() {
        if (!this.f58200e.g() && !this.f58200e.i()) {
            this.f58200e.onComplete();
        }
        io.reactivex.disposables.a aVar = this.f58201f;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* access modifiers changed from: private */
    public void p(Throwable th2) {
        if (!this.f58200e.g() && !this.f58200e.i()) {
            this.f58200e.onError(th2);
        }
        io.reactivex.disposables.a aVar = this.f58201f;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* access modifiers changed from: private */
    public boolean q(List<UUID> list, String str) {
        if (list != null && list.size() > 0) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10).toString().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int r(l lVar, l lVar2) {
        return lVar2.c() - lVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(Long l10) throws Exception {
        List<l> n10 = n();
        if (!n10.isEmpty()) {
            this.f58200e.onNext(n10);
            o();
        } else if (l10.longValue() == 1) {
            this.f58200e.onNext(n10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 u(Boolean bool) throws Exception {
        z();
        return this.f58200e.j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() throws Exception {
        o();
        B();
    }

    /* access modifiers changed from: private */
    @NonNull
    public v w(byte[] bArr) {
        int i10;
        int i11;
        HashMap hashMap = new HashMap();
        String str = "";
        if (bArr == null || bArr.length == 0) {
            return new v(hashMap, str);
        }
        try {
            int length = bArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                byte b10 = bArr[i12];
                int i13 = i12 + 1;
                if (i13 >= length) {
                    break;
                } else if (b10 < 1) {
                    break;
                } else {
                    byte b11 = bArr[i13];
                    if (b11 == 22 && b10 >= 4 && (i11 = i12 + b10) < length) {
                        int i14 = i12 + 4;
                        hashMap.put(String.format(f58195m, new Object[]{Short.valueOf(ByteBuffer.wrap(Arrays.copyOfRange(bArr, i12 + 2, i14)).order(ByteOrder.LITTLE_ENDIAN).getShort())}), Arrays.copyOfRange(bArr, i14, i11 + 1));
                    } else if ((b11 == 9 || b11 == 8) && (i10 = i12 + b10) < length && b10 > 2) {
                        str = new String(Arrays.copyOfRange(bArr, i12 + 2, i10 + 1));
                    }
                    i12 = i12 + b10 + 1;
                }
            }
        } catch (Exception unused) {
            Log.e("BLEScanClient", "unable to parse scan record: " + Arrays.toString(bArr));
        }
        return new v(hashMap, str);
    }

    /* access modifiers changed from: private */
    public List<UUID> x(byte[] bArr) {
        byte b10;
        ArrayList arrayList = new ArrayList();
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        while (order.remaining() > 2 && (b10 = order.get()) != 0) {
            byte b11 = order.get();
            if (b11 == 2 || b11 == 3) {
                while (b10 >= 2) {
                    arrayList.add(UUID.fromString(String.format(f58195m, new Object[]{Short.valueOf(order.getShort())})));
                    b10 = (byte) (b10 - 2);
                }
            } else if (b11 == 6 || b11 == 7) {
                while (b10 >= 16) {
                    arrayList.add(new UUID(order.getLong(), order.getLong()));
                    b10 = (byte) (b10 - 16);
                }
            } else {
                order.position((order.position() + b10) - 1);
            }
        }
        return arrayList;
    }

    private void y() {
        UUID[] uuidArr = {UUID.fromString(this.f58197b.a())};
        BluetoothAdapter bluetoothAdapter = this.f58196a;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.startLeScan(uuidArr, this.f58202g);
        }
    }

    private void z() {
        this.f58201f.b(z.interval(CoroutineLiveDataKt.f11872a, TimeUnit.MILLISECONDS).take(2).doOnSubscribe(new p(this)).subscribe(new q(this), new r(this), new s(this)));
    }

    /* access modifiers changed from: package-private */
    public z<List<l>> A() {
        return z.just(Boolean.TRUE).flatMap(new n(this)).onErrorReturnItem(new ArrayList()).doFinally(new o(this));
    }

    /* access modifiers changed from: package-private */
    public void B() {
        BluetoothAdapter bluetoothAdapter = this.f58196a;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.stopLeScan(this.f58202g);
        }
    }
}
