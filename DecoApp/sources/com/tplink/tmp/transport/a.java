package com.tplink.tmp.transport;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected final String f57974a;

    /* renamed from: b  reason: collision with root package name */
    protected int f57975b;

    /* renamed from: c  reason: collision with root package name */
    protected C0465a f57976c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f57977d;

    /* renamed from: e  reason: collision with root package name */
    protected long f57978e;

    /* renamed from: f  reason: collision with root package name */
    protected long f57979f;

    /* renamed from: com.tplink.tmp.transport.a$a  reason: collision with other inner class name */
    public interface C0465a {
        boolean a(String str, String str2);
    }

    public a(String str) {
        this(str, -1);
    }

    public a(String str, int i10) {
        this.f57974a = str;
        this.f57975b = i10;
    }

    public long a() {
        return this.f57979f;
    }

    public int b() {
        return this.f57975b;
    }

    public C0465a c() {
        return this.f57976c;
    }

    public long d() {
        return this.f57978e;
    }

    public String e() {
        return this.f57974a;
    }

    public boolean f() {
        return this.f57977d;
    }

    public boolean g() {
        return false;
    }

    public abstract void h() throws TransportLayerException;

    public void i(long j10) {
        this.f57979f = j10;
    }

    public void j(int i10) {
        this.f57975b = i10;
    }

    public void k(boolean z10) {
        this.f57977d = z10;
    }

    public void l(C0465a aVar) {
        this.f57976c = aVar;
    }

    public void m(long j10) {
        this.f57978e = j10;
    }
}
