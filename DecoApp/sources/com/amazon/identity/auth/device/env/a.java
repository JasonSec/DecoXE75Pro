package com.amazon.identity.auth.device.env;

import android.content.Context;
import com.amazon.identity.auth.device.api.authorization.Region;
import com.amazon.identity.auth.device.authorization.Service;
import com.amazon.identity.auth.device.authorization.Stage;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.h;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public abstract class a {

    /* renamed from: f  reason: collision with root package name */
    private static final String f17864f = "https://";

    /* renamed from: g  reason: collision with root package name */
    static final boolean f17865g = false;

    /* renamed from: h  reason: collision with root package name */
    static final boolean f17866h = true;

    /* renamed from: i  reason: collision with root package name */
    private static Map<String, String> f17867i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private static Map<String, Region> f17868j = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    protected Stage f17869a = Stage.PROD;

    /* renamed from: b  reason: collision with root package name */
    private Service f17870b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f17871c = false;

    /* renamed from: d  reason: collision with root package name */
    private Region f17872d = Region.NA;

    /* renamed from: e  reason: collision with root package name */
    private String f17873e;

    public a(Context context, AppInfo appInfo) {
        this.f17872d = h.c(context);
        if (appInfo != null) {
            this.f17873e = appInfo.J();
        }
    }

    static void a(Service service, Stage stage, boolean z10, Region region, String str) {
        f17867i.put(g(service, stage, z10, region), str);
        if (Region.AUTO != region && Service.PANDA == service) {
            f17868j.put(str, region);
        }
    }

    private String f(String str) throws MalformedURLException {
        return "https://" + new URL(str).getHost();
    }

    private static String g(Service service, Stage stage, boolean z10, Region region) {
        return String.format("%s.%s.%s.%s", new Object[]{service.toString(), stage.toString(), Boolean.valueOf(z10), region.toString()});
    }

    public a b(Region region) {
        this.f17872d = region;
        return this;
    }

    public a c(boolean z10) {
        this.f17871c = z10;
        return this;
    }

    public a d(Service service) {
        this.f17870b = service;
        return this;
    }

    public String e() {
        if (Region.AUTO == this.f17872d) {
            this.f17872d = h();
        }
        return f17867i.get(g(this.f17870b, this.f17869a, this.f17871c, this.f17872d));
    }

    public Region h() {
        Region region = Region.NA;
        try {
            String str = this.f17873e;
            return str != null ? f17868j.get(f(str)) : region;
        } catch (MalformedURLException unused) {
            return region;
        }
    }
}
