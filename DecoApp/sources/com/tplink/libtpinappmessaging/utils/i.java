package com.tplink.libtpinappmessaging.utils;

import android.text.TextUtils;
import com.google.gson.k;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import dd.h;
import dd.j;
import java.text.SimpleDateFormat;
import java.util.Date;

public class i {

    /* renamed from: f  reason: collision with root package name */
    private static final String f55658f = "i";

    /* renamed from: g  reason: collision with root package name */
    public static final int f55659g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static i f55660h = null;

    /* renamed from: i  reason: collision with root package name */
    private static final SimpleDateFormat f55661i = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: j  reason: collision with root package name */
    private static final SimpleDateFormat f55662j = new SimpleDateFormat("HH");

    /* renamed from: k  reason: collision with root package name */
    private static final String f55663k = "in_app_communication";

    /* renamed from: l  reason: collision with root package name */
    private static final String f55664l = "action_show";

    /* renamed from: m  reason: collision with root package name */
    private static final String f55665m = "action_click";

    /* renamed from: n  reason: collision with root package name */
    private static final String f55666n = "action_close";

    /* renamed from: o  reason: collision with root package name */
    private static final String f55667o = "task_id";

    /* renamed from: p  reason: collision with root package name */
    private static final String f55668p = "local_date";

    /* renamed from: q  reason: collision with root package name */
    private static final String f55669q = "local_hour";

    /* renamed from: r  reason: collision with root package name */
    private static final String f55670r = "pushType";

    /* renamed from: s  reason: collision with root package name */
    private static final String f55671s = "businessType";

    /* renamed from: t  reason: collision with root package name */
    private static final String f55672t = "account_id";

    /* renamed from: u  reason: collision with root package name */
    private static final String f55673u = "unix_timestamp_utc";

    /* renamed from: v  reason: collision with root package name */
    private static final String f55674v = "android";

    /* renamed from: a  reason: collision with root package name */
    private j f55675a;

    /* renamed from: b  reason: collision with root package name */
    private String f55676b;

    /* renamed from: c  reason: collision with root package name */
    private String f55677c;

    /* renamed from: d  reason: collision with root package name */
    private h f55678d;

    /* renamed from: e  reason: collision with root package name */
    private int f55679e;

    private i() {
    }

    private Event a(String str, String str2) {
        Event event = new Event();
        event.setAccountId(this.f55676b);
        event.setAppType(this.f55677c);
        event.setMaterialId(str2);
        event.setOs("android");
        event.setTaskId(str);
        event.setUnixTimestampUtc(System.currentTimeMillis());
        return event;
    }

    private Event b(String str, String str2, String str3, String str4) {
        Event event = new Event();
        event.setAccountId(this.f55676b);
        event.setAppType(this.f55677c);
        event.setOs("android");
        event.setType(str4);
        event.setTaskId(str);
        event.setUnixTimestampUtc(System.currentTimeMillis());
        return event;
    }

    private Event c(String str, String str2, String str3, String str4, String str5) {
        Event event = new Event();
        event.setAccountId(this.f55676b);
        event.setAppType(this.f55677c);
        event.setOs("android");
        event.setType(str5);
        event.setTaskId(str);
        event.setUnixTimestampUtc(System.currentTimeMillis());
        event.setMaterialId(str2);
        return event;
    }

    private String d(String str, String str2, String str3) {
        Date date = new Date();
        String format = f55661i.format(date);
        String format2 = f55662j.format(date);
        k kVar = new k();
        kVar.W(f55667o, str);
        kVar.W(f55670r, str2);
        kVar.W(f55671s, str3);
        kVar.W(f55668p, format);
        kVar.W(f55669q, format2);
        kVar.W(f55673u, System.currentTimeMillis() + "");
        if (!TextUtils.isEmpty(this.f55676b)) {
            kVar.W(f55672t, this.f55676b);
        }
        return f.f55640a.y(kVar);
    }

    public static i g() {
        if (f55660h == null) {
            synchronized (i.class) {
                if (f55660h == null) {
                    f55660h = new i();
                }
            }
        }
        return f55660h;
    }

    private void m(String str, String str2, String str3, String str4) {
        if (this.f55675a != null) {
            j.b(f55658f + " logEvent \n[event]:category:" + str + " action:" + str2 + " label:" + str3 + " value:" + str4);
            this.f55675a.a(str, str2, str3, str4);
        }
    }

    public void e() {
        this.f55676b = null;
    }

    public int f() {
        return this.f55679e;
    }

    public void h(String str, String str2) {
        this.f55678d.e(b(str, "", "", str2));
    }

    public void i(String str, String str2, String str3) {
        this.f55678d.e(b(str, str2, str3, "action_click"));
    }

    public void j(String str, String str2, String str3, String str4) {
        this.f55678d.e(c(str, str2, str3, str4, "action_click"));
    }

    public void k(String str, String str2) {
        this.f55678d.l(a(str, str2), this.f55679e);
    }

    public void l(String str, String str2, String str3) {
        this.f55678d.e(b(str, str2, str3, f55666n));
    }

    public void n(String str, String str2, String str3) {
        this.f55678d.e(b(str, str2, str3, "action_show"));
    }

    public void o(String str, String str2, String str3, String str4) {
        this.f55678d.e(c(str, str2, str3, str4, "action_show"));
    }

    public void p(String str) {
        this.f55676b = str;
    }

    public void q(String str) {
        this.f55677c = str;
    }

    public void r(int i10) {
        this.f55679e = i10;
    }

    public void s(h hVar) {
        this.f55678d = hVar;
    }

    public void t(j jVar) {
        this.f55675a = jVar;
    }
}
