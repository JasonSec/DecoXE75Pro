package com.tplink.tpm5.component.parentalcontrol.tm.bean;

public class b implements Comparable<b> {

    /* renamed from: a  reason: collision with root package name */
    private String f75772a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f75773b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f75774c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f75775d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f75776e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f75777f;

    public b() {
        this.f75772a = "";
        this.f75773b = false;
        this.f75774c = false;
        this.f75775d = false;
        this.f75776e = false;
        this.f75777f = false;
    }

    public b(String str, boolean z10) {
        this.f75774c = false;
        this.f75775d = false;
        this.f75776e = false;
        this.f75777f = false;
        this.f75772a = str;
        this.f75773b = z10;
    }

    public b(String str, boolean z10, boolean z11) {
        this.f75775d = false;
        this.f75776e = false;
        this.f75777f = false;
        this.f75772a = str;
        this.f75773b = z10;
        this.f75774c = z11;
    }

    public b(String str, boolean z10, boolean z11, boolean z12) {
        this.f75776e = false;
        this.f75777f = false;
        this.f75772a = str;
        this.f75773b = z10;
        this.f75774c = z11;
        this.f75775d = z12;
    }

    /* renamed from: a */
    public int compareTo(b bVar) {
        return j() ? 1 : 0;
    }

    public String c() {
        return this.f75772a;
    }

    public boolean e() {
        return this.f75773b;
    }

    public boolean g() {
        return this.f75777f;
    }

    public boolean h() {
        return this.f75775d;
    }

    public boolean j() {
        return this.f75776e;
    }

    public boolean k() {
        return this.f75774c;
    }

    public void l(b bVar) {
        this.f75772a = bVar.c();
        this.f75773b = bVar.e();
        this.f75774c = bVar.e();
        this.f75775d = bVar.h();
    }

    public void m(boolean z10) {
        this.f75773b = z10;
    }

    public void p(String str) {
        this.f75772a = str;
    }

    public void q(boolean z10) {
        this.f75777f = z10;
    }

    public void r(boolean z10) {
        this.f75775d = z10;
    }

    public void s(boolean z10) {
        this.f75776e = z10;
    }

    public void t(boolean z10) {
        this.f75774c = z10;
    }
}
