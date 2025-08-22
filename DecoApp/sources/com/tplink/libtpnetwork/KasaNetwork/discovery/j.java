package com.tplink.libtpnetwork.KasaNetwork.discovery;

import android.app.Application;
import oa.b;
import oa.c;
import td.a;

public class j implements b {

    /* renamed from: e  reason: collision with root package name */
    public static final int f55969e = 3000;

    /* renamed from: f  reason: collision with root package name */
    public static final int f55970f = 9999;

    /* renamed from: g  reason: collision with root package name */
    public static final String f55971g = "255.255.255.255";

    /* renamed from: h  reason: collision with root package name */
    public static final int f55972h = 5000;

    /* renamed from: a  reason: collision with root package name */
    private c f55973a;

    /* renamed from: b  reason: collision with root package name */
    private final i f55974b;

    /* renamed from: c  reason: collision with root package name */
    private String f55975c;

    /* renamed from: d  reason: collision with root package name */
    private String f55976d;

    public j(Application application) {
        this.f55974b = new i(application);
    }

    public void E0(c cVar) {
        this.f55973a = cVar;
    }

    public c F2() {
        return this.f55973a;
    }

    public void J2(String str) {
        this.f55975c = str;
    }

    public void N2(String str) {
        this.f55976d = str;
    }

    public b W1(Application application) {
        j jVar = new j(application);
        jVar.E0(this.f55973a.clone());
        jVar.J2(this.f55975c);
        jVar.N2(this.f55976d);
        return jVar;
    }

    public void a() {
        try {
            c F2 = F2();
            if (F2 != null) {
                String str = this.f55975c;
                if (str != null) {
                    this.f55974b.i(this.f55973a, str, this.f55976d);
                    return;
                }
                this.f55974b.B(this.f55973a);
                this.f55974b.j(F2, com.tplink.apps.network.kasa.discovery.common.b.g(), 9999, "255.255.255.255", 3000, true);
            }
        } catch (Exception e10) {
            a.f("TPOnboardingDiscoveryAgent" + e10);
        }
    }

    public String l0() {
        return this.f55975c;
    }

    public void run() {
        a();
    }
}
