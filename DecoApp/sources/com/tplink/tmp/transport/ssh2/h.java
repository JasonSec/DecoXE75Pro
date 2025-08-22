package com.tplink.tmp.transport.ssh2;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.ssh2.EnumSSH2Status;
import com.tplink.ssh2.c;
import com.tplink.ssh2.o;
import com.tplink.tmp.transport.EnumTransportStatus;
import com.tplink.tmp.transport.k;
import io.reactivex.a;
import io.reactivex.g;
import java.util.Objects;

public class h extends k implements c, k.a {

    /* renamed from: m  reason: collision with root package name */
    public static final String f58044m = "SSH2";

    /* renamed from: l  reason: collision with root package name */
    private com.tplink.ssh2.k f58045l;

    protected h(j jVar) {
        super(jVar);
        h0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g d0(o oVar) throws Exception {
        return oVar.a() != 0 ? a.T(new SSH2TransportLayerException(i0(oVar.a()), oVar.b())) : a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g e0(o oVar) throws Exception {
        return oVar.a() != 0 ? a.T(new SSH2TransportLayerException(i0(oVar.a()), oVar.b())) : a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g f0(o oVar) throws Exception {
        return oVar.a() != 0 ? a.T(new SSH2TransportLayerException(i0(oVar.a()), oVar.b())) : a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g g0(o oVar) throws Exception {
        return oVar.a() != 0 ? a.T(new SSH2TransportLayerException(i0(oVar.a()), oVar.b())) : a.w();
    }

    private void h0() {
        j jVar = (j) this.f58026c;
        this.f58045l = new com.tplink.ssh2.k(jVar.w(), jVar.n(), jVar.q(), jVar.r(), jVar.p(), this, jVar.o(), jVar.s());
    }

    private int i0(int i10) {
        switch (i10) {
            case 1:
                return SSH2TransportLayerException.ERR_SSH2_SESSION_CONNECT_FAIL;
            case 2:
                return SSH2TransportLayerException.ERR_SSH2_SESSION_PORT_FORWARDING_FAIL;
            case 3:
                return SSH2TransportLayerException.ERR_SSH2_SESSION_DISCONNECT_EXCEPTION;
            case 4:
                return SSH2TransportLayerException.ERR_SSH2_NIO_SOCKET_DISCONNECTED;
            case 5:
                return SSH2TransportLayerException.ERR_SSH2_NIO_SOCKET_CONNECT_FAIL;
            case 6:
                return SSH2TransportLayerException.ERR_SSH2_NIO_SOCKET_NULL;
            case 7:
                return SSH2TransportLayerException.ERR_SSH2_NIO_SOCKET_SESSION_NULL;
            case 8:
                return SSH2TransportLayerException.ERR_SSH2_NIO_SOCKET_CLOSE_EXCEPTION;
            case 9:
                return SSH2TransportLayerException.ERR_SSH2_NIO_SOCKET_THROW_EXCEPTION;
            case 10:
                return SSH2TransportLayerException.ERR_SSH2_NIO_SOCKET_SESSION_CLOSED;
            case 11:
                ((j) this.f58026c).y(true);
                return SSH2TransportLayerException.ERR_SSH2_AUTH_FAIL;
            case 12:
                return SSH2TransportLayerException.ERR_SSH2_TIMEOUT;
            case 13:
                return SSH2TransportLayerException.ERR_SSH2_EXEC_SCP_FAIL;
            default:
                return i10;
        }
    }

    public void P() {
        com.tplink.tmp.util.a.b(2, f58044m, AbstractSmartDevice.RESET_DEVICE);
        this.f58045l.i();
        h0();
    }

    /* access modifiers changed from: protected */
    public a S() {
        com.tplink.tmp.util.a.b(1, f58044m, "transportConnect");
        return this.f58045l.j().flatMapCompletable(new g(this));
    }

    /* access modifiers changed from: protected */
    public a T() {
        com.tplink.tmp.util.a.b(1, f58044m, "transportDisconnect");
        com.tplink.ssh2.k kVar = this.f58045l;
        Objects.requireNonNull(kVar);
        return a.V(new c(kVar));
    }

    /* access modifiers changed from: protected */
    public a V(byte[] bArr) {
        com.tplink.tmp.util.a.b(1, f58044m, "transportSend");
        return this.f58045l.t(bArr).flatMapCompletable(new d(this));
    }

    /* access modifiers changed from: protected */
    public void W() {
        com.tplink.tmp.util.a.b(1, f58044m, "transportSuspend");
    }

    public a c(String str, String str2) {
        com.tplink.tmp.util.a.b(1, f58044m, String.format("download %s to %s", new Object[]{str, str2}));
        return this.f58045l.r(str, str2).flatMapCompletable(new e(this));
    }

    public void d(byte[] bArr) {
        com.tplink.tmp.util.a.b(1, f58044m, "transportReceive");
        U(bArr);
    }

    public void e(o oVar, EnumSSH2Status enumSSH2Status) {
        if (enumSSH2Status == EnumSSH2Status.SSH2_STATUS_DISCONNECTED) {
            SSH2TransportLayerException sSH2TransportLayerException = new SSH2TransportLayerException(i0(oVar.a()), oVar.b());
            com.tplink.tmp.util.a.b(3, f58044m, "updateSSH2Status：" + sSH2TransportLayerException);
            P();
            r(EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, sSH2TransportLayerException);
        }
    }

    public a i(String str, String str2) {
        com.tplink.tmp.util.a.b(1, f58044m, String.format("upload %s to %s", new Object[]{str2, str}));
        return this.f58045l.s(str, str2).flatMapCompletable(new f(this));
    }

    public k.a x() {
        return this;
    }
}
