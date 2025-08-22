package com.tplink.tpm5.component.appwidget.parentcontrol.config;

import android.graphics.Bitmap;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f60187a;

    /* renamed from: b  reason: collision with root package name */
    private String f60188b;

    /* renamed from: c  reason: collision with root package name */
    private String f60189c;

    /* renamed from: d  reason: collision with root package name */
    private Bitmap f60190d;

    public a() {
    }

    public a(String str, String str2, String str3, Bitmap bitmap) {
        this.f60187a = str;
        this.f60188b = str2;
        this.f60189c = str3;
        this.f60190d = bitmap;
    }

    public String a() {
        return this.f60189c;
    }

    public String b() {
        return this.f60187a;
    }

    public String c() {
        return this.f60188b;
    }

    public Bitmap d() {
        return this.f60190d;
    }

    public void e(String str) {
        this.f60189c = str;
    }

    public void f(String str) {
        this.f60187a = str;
    }

    public void g(String str) {
        this.f60188b = str;
    }

    public void h(Bitmap bitmap) {
        this.f60190d = bitmap;
    }
}
