package jb;

public class a {

    /* renamed from: n  reason: collision with root package name */
    public static final String f48368n = "admin";

    /* renamed from: o  reason: collision with root package name */
    public static final String f48369o = "admin";

    /* renamed from: a  reason: collision with root package name */
    private String f48370a;

    /* renamed from: b  reason: collision with root package name */
    private String f48371b;

    /* renamed from: c  reason: collision with root package name */
    private String f48372c;

    /* renamed from: d  reason: collision with root package name */
    private String f48373d;

    /* renamed from: e  reason: collision with root package name */
    private String f48374e;

    /* renamed from: f  reason: collision with root package name */
    private String f48375f;

    /* renamed from: g  reason: collision with root package name */
    private String f48376g;

    /* renamed from: h  reason: collision with root package name */
    private String f48377h;

    /* renamed from: i  reason: collision with root package name */
    private String f48378i;

    /* renamed from: j  reason: collision with root package name */
    private String f48379j;

    /* renamed from: k  reason: collision with root package name */
    private String f48380k;

    /* renamed from: l  reason: collision with root package name */
    private String f48381l;

    /* renamed from: m  reason: collision with root package name */
    private String f48382m;

    public a() {
        this("admin", "admin");
    }

    public a(String str, String str2) {
        this.f48370a = str;
        this.f48371b = str2;
    }

    public String a() {
        return this.f48380k;
    }

    public String b() {
        return this.f48379j;
    }

    public String c() {
        return this.f48381l;
    }

    public String d() {
        return this.f48375f;
    }

    public String e() {
        return this.f48372c;
    }

    public String f() {
        return this.f48382m;
    }

    public String g() {
        return this.f48376g;
    }

    public String h() {
        return this.f48378i;
    }

    public String i() {
        return this.f48371b;
    }

    public String j() {
        return this.f48377h;
    }

    public String k() {
        return this.f48373d;
    }

    public String l() {
        return this.f48370a;
    }

    public String m() {
        return this.f48374e;
    }

    public void n(String str) {
        this.f48380k = str;
    }

    public void o(String str) {
        this.f48379j = str;
    }

    public void p(String str) {
        this.f48381l = str;
    }

    public void q(String str) {
        this.f48375f = str;
    }

    public void r(String str) {
        this.f48372c = str;
    }

    public void s(String str) {
        this.f48382m = str;
    }

    public void t(String str) {
        this.f48376g = str;
    }

    public String toString() {
        return "Device{userName='" + this.f48370a + '\'' + ", psw='" + this.f48371b + '\'' + ", ipAddress='" + this.f48372c + '\'' + ", serviceUrl='" + this.f48373d + '\'' + ", uuid='" + this.f48374e + '\'' + ", firmwareVersion='" + this.f48375f + '\'' + ", manufacturer='" + this.f48376g + '\'' + ", serialNumber='" + this.f48377h + '\'' + '}';
    }

    public void u(String str) {
        this.f48378i = str;
    }

    public void v(String str) {
        this.f48371b = str;
    }

    public void w(String str) {
        this.f48377h = str;
    }

    public void x(String str) {
        this.f48373d = str;
        String substring = str.substring(str.indexOf("//") + 2, str.indexOf("/on"));
        String[] split = substring.split(":");
        if (split.length > 0) {
            substring = split[0];
        }
        this.f48372c = substring;
    }

    public void y(String str) {
        this.f48370a = str;
    }

    public void z(String str) {
        this.f48374e = str;
    }
}
