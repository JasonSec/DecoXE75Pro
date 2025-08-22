package com.tplink.tmp.transport.tls;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.tls.codec.tslp.bo.TslpBusinessResponse;
import com.tplink.tls.exception.TlaException;
import com.tplink.tls.session.c;
import com.tplink.tls.session.d;
import com.tplink.tls.session.k;
import com.tplink.tmp.transport.EnumTransportStatus;
import com.tplink.tmp.transport.k;
import com.tplink.tmp.transport.tls.m;
import com.tplink.tmp.transport.tls.scp.ScpChannelLayerException;
import io.reactivex.g;

public class k extends com.tplink.tmp.transport.k implements k.a {

    /* renamed from: o  reason: collision with root package name */
    public static final String f58073o = "TLS";

    /* renamed from: l  reason: collision with root package name */
    private final b f58074l = new b();

    /* renamed from: m  reason: collision with root package name */
    private c f58075m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public cf.a f58076n;

    private final class b implements k.a {
        private b() {
        }

        public void a(TslpBusinessResponse tslpBusinessResponse, TlaException tlaException) {
            if (tlaException != null) {
                TlsTransportLayerException j02 = k.this.w0(tlaException);
                com.tplink.tmp.util.a.b(3, "TLS", "updateTlsStatus：" + j02);
                k.this.P();
                k.this.r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, j02);
            } else if (tslpBusinessResponse != null) {
                if (tslpBusinessResponse.getChannel() != null && tslpBusinessResponse.getChannel().startsWith("TMP")) {
                    com.tplink.tmp.util.a.b(1, "TLS", "transportReceive");
                    k.this.U(tslpBusinessResponse.getRawResponse());
                } else if (tslpBusinessResponse.getChannel() != null && tslpBusinessResponse.getChannel().startsWith("SCP") && k.this.f58076n != null) {
                    k.this.f58076n.c(tslpBusinessResponse.getSequence(), new df.a(tslpBusinessResponse.getRawResponse()));
                }
            }
        }
    }

    protected k(m mVar) {
        super(mVar);
        t0();
    }

    private te.a l0(String str, m.a aVar) {
        if (aVar == null) {
            return null;
        }
        return new te.a(str, aVar.c(), aVar.b(), aVar.d(), aVar.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(String str, String str2) throws Exception {
        this.f58076n.d(str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0() throws Exception {
        ((m) this.f58026c).N(this.f58075m.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g o0(Throwable th2) throws Exception {
        return io.reactivex.a.T(u0(th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g p0(Throwable th2) throws Exception {
        return io.reactivex.a.T(w0(th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(byte[] bArr) throws Exception {
        this.f58075m.e("TMP", bArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g r0(Throwable th2) throws Exception {
        return io.reactivex.a.T(w0(th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(String str, String str2) throws Exception {
        this.f58076n.g(str, str2);
    }

    private void t0() {
        m mVar = (m) this.f58026c;
        d.C0463d[] dVarArr = null;
        d.b l10 = new d.b().n(mVar.q()).q(mVar.s()).u(mVar.t()).r(mVar.r() != null ? mVar.r().replace("-", "").replace(":", "").toUpperCase() : null).y(mVar.w()).l(ne.c.f67390a);
        if (mVar.u() != null) {
            dVarArr = (d.C0463d[]) mVar.u().toArray(new d.C0463d[0]);
        }
        this.f58075m = new c(l10.w(dVarArr).o(mVar.p()).x(mVar.v()).s(mVar.n()).t(l0(mVar.r(), mVar.o())).m(), this.f58074l);
        this.f58076n = new cf.a(this.f58075m);
    }

    private TlsTransportLayerException u0(Throwable th2) {
        if (th2 instanceof TlaException) {
            TlaException tlaException = (TlaException) th2;
            if (tlaException.getExceptions() != null && tlaException.getExceptions().size() > 0) {
                TlaException tlaException2 = null;
                for (TlaException next : tlaException.getExceptions()) {
                    if (tlaException2 == null) {
                        tlaException2 = new TlaException(new TlaException(v0(next), next.getMessage(), next.getCause(), next.getErrorInfo()));
                    } else {
                        tlaException2 = new TlaException(tlaException2, new TlaException(v0(next), next.getMessage(), next.getCause(), next.getErrorInfo()));
                    }
                }
                return new TlsTransportLayerException(v0(th2), (Throwable) tlaException2);
            }
        }
        return w0(th2);
    }

    private int v0(Throwable th2) {
        int errorCode = th2 instanceof TlaException ? ((TlaException) th2).getErrorCode() : TlsTransportLayerException.ERR_TRANSPORT_TLS_COMMON_FAIL;
        if (errorCode == -2402) {
            return TlsTransportLayerException.ERR_TRANSPORT_TLS_INVALID_ARG;
        }
        if (errorCode == -2401) {
            return TlsTransportLayerException.ERR_TRANSPORT_TLS_INTERNAL;
        }
        if (errorCode == -2101) {
            ((m) this.f58026c).A(true);
            return TlsTransportLayerException.ERR_TRANSPORT_TLS_AUTH_ATTEMPTS_LIMIT;
        } else if (errorCode == -2100) {
            return TlsTransportLayerException.ERR_TRANSPORT_TLS_ENCRYPTION_TYPE_UNSUPPORTED;
        } else {
            switch (errorCode) {
                case TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_SN:
                    ((m) this.f58026c).A(true);
                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_NOC_AUTH_CERT_SN;
                case TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL:
                    ((m) this.f58026c).A(true);
                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_NOC_AUTH_CERT_ILLEGAL;
                case -2302:
                    ((m) this.f58026c).A(true);
                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_NOC_AUTH_SIGNATURE_ILLEGAL;
                case -2301:
                    ((m) this.f58026c).A(true);
                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_NOC_AUTH_CREDENTIALS_ILLEGAL;
                case TlaException.ERR_CODE_TLA_NOC_UNSUPPORTED:
                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_NOC_UNSUPPORTED;
                default:
                    switch (errorCode) {
                        case -2203:
                            ((m) this.f58026c).A(true);
                            return TlsTransportLayerException.ERR_TRANSPORT_TLS_SPAKE_AUTH_CREDENTIALS_ILLEGAL;
                        case -2202:
                            return TlsTransportLayerException.ERR_TRANSPORT_TLS_SPAKE_PASSCODE_TYPE_UNSUPPORTED;
                        case -2201:
                            return TlsTransportLayerException.ERR_TRANSPORT_TLS_SPAKE_CIPHER_SUITES_UNSUPPORTED;
                        case -2200:
                            return TlsTransportLayerException.ERR_TRANSPORT_TLS_SPAKE_UNSUPPORTED;
                        default:
                            switch (errorCode) {
                                case -2006:
                                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_DECRYPTION_FAILED;
                                case -2005:
                                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_ENCRYPTION_FAILED;
                                case -2004:
                                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_SESSION_NOT_CONNECTED;
                                case -2003:
                                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_TLS_HANDSHAKE_FAILED;
                                case -2002:
                                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_SOCKET_CONNECT_ABORT;
                                case -2001:
                                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_SOCKET_CONNECT_RESET;
                                case -2000:
                                    return TlsTransportLayerException.ERR_TRANSPORT_TLS_SOCKET_NOT_CONNECTED;
                                default:
                                    return errorCode;
                            }
                    }
            }
        }
    }

    /* access modifiers changed from: private */
    public TlsTransportLayerException w0(Throwable th2) {
        return new TlsTransportLayerException(v0(th2), th2);
    }

    /* access modifiers changed from: private */
    public void x0() {
        cf.a aVar = this.f58076n;
        if (aVar != null) {
            aVar.f();
        }
        c cVar = this.f58075m;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void P() {
        com.tplink.tmp.util.a.b(2, "TLS", AbstractSmartDevice.RESET_DEVICE);
        io.reactivex.a.V(new g(this)).J0();
        t0();
    }

    /* access modifiers changed from: protected */
    public io.reactivex.a S() {
        com.tplink.tmp.util.a.b(1, "TLS", "transportConnect");
        return io.reactivex.a.V(new d(this)).u0(new e(this));
    }

    /* access modifiers changed from: protected */
    public io.reactivex.a T() {
        com.tplink.tmp.util.a.b(1, "TLS", "transportDisconnect");
        return io.reactivex.a.V(new g(this)).u0(new h(this));
    }

    /* access modifiers changed from: protected */
    public io.reactivex.a V(byte[] bArr) {
        com.tplink.tmp.util.a.b(1, "TLS", "transportSend");
        return io.reactivex.a.V(new i(this, bArr)).u0(new j(this));
    }

    /* access modifiers changed from: protected */
    public void W() {
        com.tplink.tmp.util.a.b(1, "TLS", "transportSuspend");
    }

    public io.reactivex.a c(String str, String str2) {
        if (this.f58076n != null) {
            return io.reactivex.a.V(new c(this, str, str2)).N0(io.reactivex.schedulers.b.d());
        }
        throw new ScpChannelLayerException(ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_UNAVAILABLE);
    }

    public io.reactivex.a i(String str, String str2) {
        if (this.f58076n != null) {
            return io.reactivex.a.V(new f(this, str, str2)).N0(io.reactivex.schedulers.b.d());
        }
        throw new ScpChannelLayerException(ScpChannelLayerException.ERR_TRANSPORT_TLS_SCP_UNAVAILABLE);
    }

    public k.a x() {
        return this;
    }
}
