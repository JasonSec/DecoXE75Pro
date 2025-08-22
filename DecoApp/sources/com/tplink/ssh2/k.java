package com.tplink.ssh2;

import com.jcraft.jsch.JSch;
import io.reactivex.e0;
import io.reactivex.z;
import javax.net.SocketFactory;

public class k implements c {

    /* renamed from: a  reason: collision with root package name */
    private final JSch f57542a;

    /* renamed from: b  reason: collision with root package name */
    private k0 f57543b;

    /* renamed from: c  reason: collision with root package name */
    private w f57544c;

    /* renamed from: d  reason: collision with root package name */
    private final c f57545d;

    /* renamed from: e  reason: collision with root package name */
    private String f57546e;

    /* renamed from: f  reason: collision with root package name */
    private int f57547f;

    /* renamed from: g  reason: collision with root package name */
    private String f57548g;

    /* renamed from: h  reason: collision with root package name */
    private String f57549h;

    /* renamed from: i  reason: collision with root package name */
    private int f57550i;

    /* renamed from: j  reason: collision with root package name */
    private l0 f57551j;

    /* renamed from: k  reason: collision with root package name */
    private final String f57552k;

    static {
        JSch.setConfig("userauth.password", "com.tplink.ssh2.TPUserAuthPasswordMethods");
        String config = JSch.getConfig("kex");
        JSch.setConfig("kex", config + ",diffie-hellman-group14-sha256");
        JSch.setConfig("diffie-hellman-group14-sha256", "com.jcraft.jsch.TPDHG256");
    }

    public k(String str, String str2, String str3, int i10, int i11, c cVar, SocketFactory socketFactory) {
        this(str, str2, str3, i10, i11, cVar, socketFactory, (String) null);
    }

    public k(String str, String str2, String str3, int i10, int i11, c cVar, SocketFactory socketFactory, String str4) {
        this.f57542a = new JSch();
        this.f57548g = str;
        this.f57549h = str2;
        this.f57546e = str3;
        this.f57547f = i10;
        this.f57550i = i11;
        this.f57545d = cVar;
        if (socketFactory != null) {
            this.f57551j = new l0(socketFactory);
        }
        this.f57552k = str4;
    }

    public k(String str, String str2, String str3, int i10, c cVar) {
        this(str, str2, str3, i10, cVar, (SocketFactory) null);
    }

    public k(String str, String str2, String str3, int i10, c cVar, SocketFactory socketFactory) {
        this(str, str2, str3, i10, -1, cVar, socketFactory);
    }

    private e0<o> k(Integer num) {
        w wVar = new w("127.0.0.1", num.intValue(), this);
        this.f57544c = wVar;
        return z.just(wVar).flatMap(new d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k0 l() throws Exception {
        k0 k0Var = new k0(this.f57546e, this.f57547f, this.f57548g, this.f57549h, this.f57550i, this.f57551j, this.f57552k);
        this.f57543b = k0Var;
        return k0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 m(k0 k0Var, o oVar) throws Exception {
        return oVar.a() == 0 ? k(Integer.valueOf(k0Var.q())) : z.just(oVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 n(k0 k0Var) throws Exception {
        return k0Var.B(this.f57542a).flatMap(new j(this, k0Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o o(String str, String str2, Boolean bool) throws Exception {
        k0 k0Var = this.f57543b;
        return (k0Var == null || !k0Var.C(str, str2)) ? new o(13, "Scp fail") : new o(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o p(String str, String str2) throws Exception {
        k0 k0Var = this.f57543b;
        return (k0Var == null || !k0Var.D(str, str2)) ? new o(13, "scpFileToRemote fail") : new o(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 q(byte[] bArr) throws Exception {
        w wVar = this.f57544c;
        return wVar == null ? z.just(new o(6, "SSH2 nio Socket is null")) : wVar.x(bArr);
    }

    public void d(byte[] bArr) {
        c cVar = this.f57545d;
        if (cVar != null) {
            cVar.d(bArr);
        }
    }

    public void e(o oVar, EnumSSH2Status enumSSH2Status) {
        if (enumSSH2Status == EnumSSH2Status.SSH2_STATUS_DISCONNECTED) {
            i();
        }
        c cVar = this.f57545d;
        if (cVar != null) {
            cVar.e(oVar, enumSSH2Status);
        }
    }

    public void i() {
        w wVar = this.f57544c;
        if (wVar != null) {
            wVar.l().subscribe();
            this.f57544c = null;
        }
        k0 k0Var = this.f57543b;
        if (k0Var != null) {
            k0Var.p().subscribe();
            this.f57543b = null;
        }
    }

    public z<o> j() {
        return z.fromCallable(new f(this)).flatMap(new g(this));
    }

    public z<o> r(String str, String str2) {
        return z.just(Boolean.TRUE).map(new i(this, str, str2)).onErrorReturnItem(new o(13, "Scp fail"));
    }

    public z<o> s(String str, String str2) {
        return z.fromCallable(new e(this, str, str2)).onErrorReturnItem(new o(13, "scpFileToRemote fail"));
    }

    public z<o> t(byte[] bArr) {
        return z.just(bArr).flatMap(new h(this));
    }
}
