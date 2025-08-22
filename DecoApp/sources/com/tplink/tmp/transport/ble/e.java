package com.tplink.tmp.transport.ble;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.tmp.transport.EnumTransportStatus;
import com.tplink.tmp.transport.k;
import com.tplink.tpble.EnumBLEStatus;
import com.tplink.tpble.b;
import com.tplink.tpble.d;
import com.tplink.tpble.i;
import io.reactivex.a;
import io.reactivex.g;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;

public class e extends k implements b {

    /* renamed from: n  reason: collision with root package name */
    public static final String f58000n = "BLE";

    /* renamed from: o  reason: collision with root package name */
    private static final int f58001o = 1000;

    /* renamed from: p  reason: collision with root package name */
    private static final int f58002p = 150;

    /* renamed from: l  reason: collision with root package name */
    private io.reactivex.disposables.b f58003l;

    /* renamed from: m  reason: collision with root package name */
    private d f58004m;

    protected e(g gVar) {
        super(gVar);
        h0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(Long l10) throws Exception {
        this.f58004m.e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g e0(i iVar) throws Exception {
        if (iVar.a() != 0) {
            return a.T(new BLETransportLayerException(k0(iVar.a()), iVar.b()));
        }
        i0();
        return a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        com.tplink.tmp.util.a.b(1, f58000n, "transportDisconnect");
        j0();
        this.f58004m.b();
        this.f58004m.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g g0(i iVar) throws Exception {
        return iVar.a() != 0 ? a.T(new BLETransportLayerException(k0(iVar.a()), iVar.b())) : a.w();
    }

    private void h0() {
        g gVar = (g) this.f58026c;
        this.f58004m = new d(new com.tplink.tpble.k(gVar.n(), gVar.q(), gVar.p(), gVar.r(), gVar.o()), this);
    }

    private void i0() {
        this.f58003l = z.interval(1000, 150, TimeUnit.MILLISECONDS).subscribe(new b(this));
    }

    private void j0() {
        io.reactivex.disposables.b bVar = this.f58003l;
        if (bVar != null) {
            bVar.dispose();
            this.f58003l = null;
        }
    }

    private int k0(int i10) {
        switch (i10) {
            case 2:
                return -1501;
            case 3:
                return BLETransportLayerException.ERR_BLE_ADDRESS_NULL;
            case 4:
                return BLETransportLayerException.ERR_BLE_RECONNECTION_FAIL;
            case 5:
                return BLETransportLayerException.ERR_BLE_DEVICE_NULL;
            case 6:
                return BLETransportLayerException.ERR_BLE_NO_READABLE;
            case 7:
                return BLETransportLayerException.ERR_BLE_NO_WRITABLE;
            case 8:
                return BLETransportLayerException.ERR_BLE_SERVICES_DISCOVER_FAIL;
            case 9:
                return BLETransportLayerException.ERR_BLE_STATE_FAIL_NO_CONNECTED;
            case 10:
                return BLETransportLayerException.ERR_BLE_STATE_FAIL_CONNECTED;
            case 11:
                return BLETransportLayerException.ERR_BLE_MTU_CHANGED_FAIL;
            case 12:
                return BLETransportLayerException.ERR_BLE_STATE_DISCONNECTED;
            case 13:
                return BLETransportLayerException.ERR_BLE_STATE_UNKNOWN;
            case 14:
                return BLETransportLayerException.ERR_BLE_GATT_NULL;
            default:
                return i10;
        }
    }

    public void P() {
        com.tplink.tmp.util.a.b(2, f58000n, AbstractSmartDevice.RESET_DEVICE);
        j0();
        h0();
    }

    /* access modifiers changed from: protected */
    public a S() {
        com.tplink.tmp.util.a.b(1, f58000n, "transportConnect");
        return this.f58004m.d().flatMapCompletable(new c(this));
    }

    /* access modifiers changed from: protected */
    public a T() {
        return a.V(new d(this));
    }

    /* access modifiers changed from: protected */
    public a V(byte[] bArr) {
        com.tplink.tmp.util.a.b(1, f58000n, "transportSend");
        return this.f58004m.g(bArr).flatMapCompletable(new a(this));
    }

    /* access modifiers changed from: protected */
    public void W() {
        com.tplink.tmp.util.a.b(1, f58000n, "transportSuspend");
    }

    public void a(i iVar, EnumBLEStatus enumBLEStatus) {
        if (enumBLEStatus == EnumBLEStatus.BLE_STATUS_DISCONNECTED) {
            BLETransportLayerException bLETransportLayerException = new BLETransportLayerException(k0(iVar.a()), iVar.b());
            com.tplink.tmp.util.a.b(3, f58000n, "updateBLEStatus：" + bLETransportLayerException);
            P();
            r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, bLETransportLayerException);
        }
    }

    public void f(byte[] bArr) {
        com.tplink.tmp.util.a.b(1, f58000n, "transportReceive");
        U(bArr);
    }

    public k.a x() {
        return null;
    }
}
