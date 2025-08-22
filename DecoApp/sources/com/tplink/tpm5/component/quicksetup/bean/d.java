package com.tplink.tpm5.component.quicksetup.bean;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private int f76472a;

    /* renamed from: b  reason: collision with root package name */
    private String f76473b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f76474c;

    public d(int i10, String str) {
        this.f76472a = i10;
        this.f76473b = str;
        this.f76474c = false;
    }

    public d(int i10, String str, boolean z10) {
        this.f76472a = i10;
        this.f76473b = str;
        this.f76474c = z10;
    }

    public int a() {
        return this.f76472a;
    }

    public String b() {
        return this.f76473b;
    }

    public boolean c() {
        return this.f76474c;
    }

    public void d(boolean z10) {
        this.f76474c = z10;
    }

    public void e(int i10) {
        this.f76472a = i10;
    }

    public void f(String str) {
        this.f76473b = str;
    }
}
