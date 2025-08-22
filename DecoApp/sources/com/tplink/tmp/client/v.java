package com.tplink.tmp.client;

import com.tplink.tmp.tmp.h0;
import com.tplink.tmp.transport.EnumTransportStatus;
import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.k;
import io.reactivex.i0;
import io.reactivex.o0;

public class v implements h0.b, k.a, k.b {

    /* renamed from: a  reason: collision with root package name */
    protected k f57920a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f57921b;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f57922a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.tmp.transport.EnumTransportStatus[] r0 = com.tplink.tmp.transport.EnumTransportStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f57922a = r0
                com.tplink.tmp.transport.EnumTransportStatus r1 = com.tplink.tmp.transport.EnumTransportStatus.TRANSPORT_STATUS_CONNECTED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f57922a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tmp.transport.EnumTransportStatus r1 = com.tplink.tmp.transport.EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tmp.client.v.a.<clinit>():void");
        }
    }

    public v(k kVar) {
        this.f57920a = kVar;
        if (kVar != null) {
            kVar.Q(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k A() throws Exception {
        k kVar = this.f57920a;
        if (kVar != null) {
            return kVar;
        }
        throw new TransportLayerException(TransportLayerException.ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k.a B() throws Exception {
        k kVar = this.f57920a;
        if (kVar != null && kVar.x() != null) {
            return kVar.x();
        }
        throw new TransportLayerException(TransportLayerException.ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k D() throws Exception {
        k kVar = this.f57920a;
        if (kVar != null) {
            return kVar;
        }
        throw new TransportLayerException(TransportLayerException.ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k E(k kVar) throws Exception {
        h(this.f57920a, EnumTransportStatus.TRANSPORT_STATUS_CONNECTED, (Throwable) null);
        return kVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o0 F(k kVar) throws Exception {
        return kVar.s().e1(new p(this, kVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k v() throws Exception {
        k kVar = this.f57920a;
        if (kVar != null) {
            return kVar;
        }
        throw new TransportLayerException(TransportLayerException.ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k.a w() throws Exception {
        k kVar = this.f57920a;
        if (kVar != null && kVar.x() != null) {
            return kVar.x();
        }
        throw new TransportLayerException(TransportLayerException.ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k y() throws Exception {
        k kVar = this.f57920a;
        if (kVar != null) {
            return kVar;
        }
        throw new TransportLayerException(TransportLayerException.ERR_TRANSPORT_PARAMS_UNKNOWN_TRANSPORT_TYPE);
    }

    public boolean a() {
        k kVar = this.f57920a;
        return kVar != null && kVar.B();
    }

    public long b() {
        k kVar = this.f57920a;
        if (kVar == null) {
            return 0;
        }
        return kVar.v();
    }

    public io.reactivex.a c(String str, String str2) {
        return i0.h0(new n(this)).b0(new o(str, str2));
    }

    public void close() {
        i0.h0(new i(this)).b0(new m()).J0();
    }

    public int d() {
        k kVar = this.f57920a;
        if (kVar == null) {
            return -1;
        }
        return kVar.u();
    }

    public void e(h0 h0Var) {
        this.f57921b = h0Var;
    }

    public void f() {
        k kVar = this.f57920a;
        if (kVar != null) {
            kVar.R();
        }
    }

    public i0<byte[]> g(int i10) {
        return i0.h0(new u(this)).a0(new j(i10));
    }

    public void h(k kVar, EnumTransportStatus enumTransportStatus, Throwable th2) {
        if (this.f57921b != null) {
            int i10 = a.f57922a[enumTransportStatus.ordinal()];
            if (i10 == 1) {
                this.f57921b.G0();
            } else if (i10 == 2) {
                k kVar2 = this.f57920a;
                if (kVar == kVar2 || kVar == null || kVar2 == null || kVar2.z() != EnumTransportStatus.TRANSPORT_STATUS_CONNECTED) {
                    this.f57921b.u0(th2);
                    this.f57920a = null;
                }
            }
        }
    }

    public io.reactivex.a i(String str, String str2) {
        return i0.h0(new k(this)).b0(new l(str, str2));
    }

    public void reset() {
        i0.h0(new t(this)).b0(new m()).J0();
    }

    public io.reactivex.a write(byte[] bArr) {
        return i0.h0(new q(this)).a0(new r(this)).b0(new s(bArr));
    }
}
