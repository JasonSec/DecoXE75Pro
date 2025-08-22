package com.tplink.tpm5.util.talkback;

import android.graphics.Rect;

public class c {

    /* renamed from: e  reason: collision with root package name */
    public static final int f79588e = 255;

    /* renamed from: f  reason: collision with root package name */
    public static final int f79589f = 127;

    /* renamed from: a  reason: collision with root package name */
    private int f79590a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f79591b;

    /* renamed from: c  reason: collision with root package name */
    private String f79592c;

    /* renamed from: d  reason: collision with root package name */
    private int f79593d = 127;

    public c(int i10, Rect rect, String str) {
        this.f79590a = i10;
        this.f79591b = rect;
        this.f79592c = str;
    }

    public int a() {
        return this.f79593d;
    }

    public Rect b() {
        return this.f79591b;
    }

    public int c() {
        return this.f79590a;
    }

    public String d() {
        return this.f79592c;
    }

    public void e(int i10) {
        this.f79593d = i10;
    }

    public void f(Rect rect) {
        this.f79591b = rect;
    }

    public void g(int i10) {
        this.f79590a = i10;
    }

    public void h(String str) {
        this.f79592c = str;
    }
}
