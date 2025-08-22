package com.tplink.tmp.transport.ssh2;

import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.a;
import javax.net.SocketFactory;
import pe.h;

public class j extends a {

    /* renamed from: g  reason: collision with root package name */
    private String f58046g;

    /* renamed from: h  reason: collision with root package name */
    private int f58047h;

    /* renamed from: i  reason: collision with root package name */
    private SocketFactory f58048i;

    /* renamed from: j  reason: collision with root package name */
    private String f58049j;

    /* renamed from: k  reason: collision with root package name */
    private String f58050k;

    /* renamed from: l  reason: collision with root package name */
    private String f58051l;

    /* renamed from: m  reason: collision with root package name */
    private int f58052m;

    /* renamed from: n  reason: collision with root package name */
    private int f58053n;

    /* renamed from: o  reason: collision with root package name */
    private String f58054o;

    /* renamed from: p  reason: collision with root package name */
    private String f58055p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f58056q;

    public j(String str, int i10, String str2, String str3, String str4, int i11) {
        this(str, i10, str2, str3, str4, i11, (SocketFactory) null);
    }

    public j(String str, int i10, String str2, String str3, String str4, int i11, SocketFactory socketFactory) {
        this(str, i10, str2, str3, str4, i11, socketFactory, -1);
    }

    public j(String str, int i10, String str2, String str3, String str4, int i11, SocketFactory socketFactory, int i12) {
        this(str, i10, str2, str3, str4, i11, socketFactory, i12, (String) null);
    }

    public j(String str, int i10, String str2, String str3, String str4, int i11, SocketFactory socketFactory, int i12, String str5) {
        super(h.f58044m, -1);
        this.f58047h = 22;
        this.f58051l = "127.0.0.1";
        this.f58052m = h.f67816e;
        this.f58056q = false;
        this.f58046g = str;
        if (i10 != -1) {
            this.f58047h = i10;
        }
        this.f58049j = str2;
        this.f58050k = str3;
        if (str4 != null) {
            this.f58051l = str4;
        }
        if (i11 != -1) {
            this.f58052m = i11;
        }
        this.f58048i = socketFactory;
        this.f58053n = i12;
        this.f58054o = str5;
    }

    public j(String str, String str2, String str3) {
        this(str, -1, str2, str3, (String) null, -1, (SocketFactory) null);
    }

    public void A(SocketFactory socketFactory) {
        this.f58048i = socketFactory;
    }

    public void B(int i10) {
        this.f58053n = i10;
    }

    public void C(String str) {
        this.f58046g = str;
    }

    public void D(int i10) {
        this.f58047h = i10;
    }

    public void E(String str) {
        this.f58054o = str;
    }

    public void F(String str) {
        this.f58055p = str;
    }

    public void G(String str) {
        this.f58051l = str;
    }

    public void H(int i10) {
        this.f58052m = i10;
    }

    public void I(String str) {
        this.f58049j = str;
    }

    public boolean g() {
        if (this.f58056q) {
            return true;
        }
        String str = this.f58055p;
        if (str == null) {
            return super.g();
        }
        a.C0465a aVar = this.f57976c;
        return aVar != null ? !aVar.a(this.f58046g, str) : super.g();
    }

    public void h() throws TransportLayerException {
        if (this.f58046g == null) {
            throw new SSH2TransportLayerException(SSH2TransportLayerException.ERR_TRANSPORT_PARAMS_SSH2_SERVER_IP_EMPTY);
        } else if (this.f58049j == null) {
            throw new SSH2TransportLayerException(-1401);
        } else if (this.f58050k == null) {
            throw new SSH2TransportLayerException(-1402);
        }
    }

    public String n() {
        return this.f58050k;
    }

    public SocketFactory o() {
        return this.f58048i;
    }

    public int p() {
        return this.f58053n;
    }

    public String q() {
        return this.f58046g;
    }

    public int r() {
        return this.f58047h;
    }

    public String s() {
        return this.f58054o;
    }

    public String t() {
        return this.f58055p;
    }

    public String u() {
        return this.f58051l;
    }

    public int v() {
        return this.f58052m;
    }

    public String w() {
        return this.f58049j;
    }

    public boolean x() {
        return this.f58056q;
    }

    public void y(boolean z10) {
        this.f58056q = z10;
    }

    public void z(String str) {
        this.f58050k = str;
    }
}
