package com.tplink.tmp.transport.ata;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.ata.common.ATAException;
import com.tplink.tmp.transport.EnumTransportStatus;
import com.tplink.tmp.transport.k;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import za.h0;

public class g extends k implements h0.a {

    /* renamed from: n  reason: collision with root package name */
    public static final String f57986n = "ATA";

    /* renamed from: l  reason: collision with root package name */
    private h0 f57987l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f57988m = false;

    protected g(i iVar) {
        super(iVar);
        l0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        this.f57988m = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean h0() throws Exception {
        return Boolean.valueOf(!this.f57988m || ((i) this.f58026c).n().d().getToken() == null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g i0(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? a.w() : this.f57987l.P().ignoreElements();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(b bVar) throws Exception {
        r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, new ATATransportLayerException(ATATransportLayerException.ERR_ATA_DISCONNECTED_MANUALLY));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(byte[] bArr) throws Exception {
        com.tplink.tmp.util.a.b(1, f57986n, "transportSend");
        this.f57987l.L0(bArr);
    }

    private void l0() {
        i iVar = (i) this.f58026c;
        this.f57987l = new h0(iVar.o(), iVar.p(), iVar.n(), this);
    }

    public void P() {
        com.tplink.tmp.util.a.b(2, f57986n, AbstractSmartDevice.RESET_DEVICE);
        this.f57987l.M();
        l0();
    }

    /* access modifiers changed from: protected */
    public a S() {
        com.tplink.tmp.util.a.b(1, f57986n, "transportConnect");
        return this.f57987l.O().ignoreElements().M(new e(this)).u0(new f());
    }

    /* access modifiers changed from: protected */
    public a T() {
        com.tplink.tmp.util.a.b(1, f57986n, "transportDisconnect");
        return z.fromCallable(new b(this)).flatMapCompletable(new c(this)).N0(io.reactivex.schedulers.b.d()).R(new d(this));
    }

    /* access modifiers changed from: protected */
    public a V(byte[] bArr) {
        return a.V(new a(this, bArr));
    }

    /* access modifiers changed from: protected */
    public void W() {
        com.tplink.tmp.util.a.b(1, f57986n, "transportSuspend");
        this.f57987l.M();
    }

    public void b(Throwable th2) {
        if (z() != EnumTransportStatus.TRANSPORT_STATUS_CONNECTED) {
            P();
            return;
        }
        com.tplink.tmp.util.a.b(3, f57986n, "onATAError：" + th2);
        boolean z10 = th2 instanceof ATAException;
        int i10 = ATATransportLayerException.ERR_ATA_DISCONNECTED_NETWORK;
        if (z10) {
            int errorCode = ((ATAException) th2).getErrorCode();
            if (errorCode == 1) {
                i10 = ATATransportLayerException.ERR_ATA_DISCONNECTED_HANDLING;
            } else if (errorCode == 2) {
                i10 = ATATransportLayerException.ERR_ATA_DISCONNECTED_RAW_DATA;
            } else if (errorCode == 3) {
                i10 = ATATransportLayerException.ERR_ATA_DISCONNECTED_SN;
            } else if (errorCode == 4) {
                i10 = ATATransportLayerException.ERR_ATA_DISCONNECTED_CONNECT;
            } else if (errorCode == 5) {
                i10 = ATATransportLayerException.ERR_ATA_DISCONNECTED_TOKEN_EXPIRED;
            }
        }
        P();
        r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, new ATATransportLayerException(i10, th2));
    }

    public void g(byte[] bArr) {
        com.tplink.tmp.util.a.b(1, f57986n, "transportReceive");
        U(bArr);
    }

    public k.a x() {
        return null;
    }
}
