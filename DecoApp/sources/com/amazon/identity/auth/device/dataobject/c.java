package com.amazon.identity.auth.device.dataobject;

import java.util.Locale;

public class c {

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ boolean f17685d = false;

    /* renamed from: a  reason: collision with root package name */
    private final String f17686a;

    /* renamed from: b  reason: collision with root package name */
    private final String f17687b;

    /* renamed from: c  reason: collision with root package name */
    private String f17688c;

    public c(String str) {
        this(str, (String) null);
    }

    public c(String str, String str2) {
        this.f17688c = null;
        this.f17686a = str;
        this.f17687b = str2;
    }

    public static String a(String str, String str2) {
        return str;
    }

    public static boolean f(String str) {
        return str.startsWith(com.tplink.tpm5.component.quicksetup.view.common.c.N);
    }

    public String b() {
        return this.f17687b;
    }

    public synchronized String c() {
        if (this.f17688c == null) {
            this.f17688c = a(this.f17686a, Locale.getDefault().getLanguage());
        }
        return this.f17688c;
    }

    public String d() {
        return this.f17686a;
    }

    public boolean e() {
        return f(this.f17686a);
    }

    public void g(String str) {
        this.f17688c = str;
    }
}
