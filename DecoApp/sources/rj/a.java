package rj;

import android.net.Network;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f87330a;

    /* renamed from: b  reason: collision with root package name */
    private String f87331b;

    /* renamed from: c  reason: collision with root package name */
    private Network f87332c;

    /* renamed from: d  reason: collision with root package name */
    private String f87333d;

    public a(String str, String str2, Network network, String str3) {
        this.f87330a = str;
        this.f87331b = str2;
        this.f87332c = network;
        this.f87333d = str3;
    }

    public a(String str, String str2, String str3) {
        this.f87330a = str;
        this.f87331b = str2;
        this.f87333d = str3;
    }

    public String a() {
        return this.f87331b;
    }

    public String b() {
        return this.f87333d;
    }

    public Network c() {
        return this.f87332c;
    }

    public String d() {
        return this.f87330a;
    }

    public void e(String str) {
        this.f87331b = str;
    }

    public void f(String str) {
        this.f87333d = str;
    }

    public void g(Network network) {
        this.f87332c = network;
    }

    public void h(String str) {
        this.f87330a = str;
    }
}
