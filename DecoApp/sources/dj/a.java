package dj;

import com.google.gson.annotations.SerializedName;

public class a {
    @SerializedName("greeting_id")

    /* renamed from: a  reason: collision with root package name */
    private String f80281a;

    /* renamed from: b  reason: collision with root package name */
    private String f80282b;

    /* renamed from: c  reason: collision with root package name */
    private String f80283c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f80284d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f80285e;

    public a() {
    }

    public a(String str, String str2, String str3, boolean z10, boolean z11) {
        this.f80281a = str;
        this.f80282b = str2;
        this.f80283c = str3;
        this.f80284d = z10;
        this.f80285e = z11;
    }

    public String a() {
        return this.f80281a;
    }

    public String b() {
        return this.f80283c;
    }

    public String c() {
        return this.f80282b;
    }

    public boolean d() {
        return this.f80285e;
    }

    public boolean e() {
        return this.f80284d;
    }

    public void f(String str) {
        this.f80281a = str;
    }

    public void g(boolean z10) {
        this.f80285e = z10;
    }

    public void h(String str) {
        this.f80283c = str;
    }

    public void i(String str) {
        this.f80282b = str;
    }

    public void j(boolean z10) {
        this.f80284d = z10;
    }
}
