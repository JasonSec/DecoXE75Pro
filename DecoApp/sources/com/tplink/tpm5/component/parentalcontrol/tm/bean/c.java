package com.tplink.tpm5.component.parentalcontrol.tm.bean;

import java.sql.Timestamp;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f75778a;

    /* renamed from: b  reason: collision with root package name */
    private String f75779b;

    /* renamed from: c  reason: collision with root package name */
    private Timestamp f75780c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f75781d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f75782e;

    public c() {
        this.f75778a = "";
        this.f75779b = "";
        this.f75781d = false;
        this.f75782e = false;
    }

    public c(String str, String str2) {
        this.f75781d = false;
        this.f75782e = false;
        this.f75778a = str;
        this.f75779b = str2;
    }

    public c(String str, String str2, Timestamp timestamp, boolean z10, boolean z11) {
        this.f75778a = str;
        this.f75779b = str2;
        this.f75780c = timestamp;
        this.f75781d = z10;
        this.f75782e = z11;
    }

    public c(String str, String str2, boolean z10, boolean z11) {
        this.f75778a = str;
        this.f75779b = str2;
        this.f75781d = z10;
        this.f75782e = z11;
    }

    public String a() {
        return this.f75778a;
    }

    public Timestamp b() {
        return this.f75780c;
    }

    public String c() {
        return this.f75779b;
    }

    public boolean d() {
        return this.f75782e;
    }

    public boolean e() {
        return this.f75781d;
    }

    public void f(String str) {
        this.f75778a = str;
    }

    public void g(boolean z10) {
        this.f75782e = z10;
    }

    public void h(boolean z10) {
        this.f75781d = z10;
    }

    public void i(Timestamp timestamp) {
        this.f75780c = timestamp;
    }

    public void j(String str) {
        this.f75779b = str;
    }
}
