package com.tplink.apps.feature.parentalcontrols.athome.bean;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp;
import java.util.Locale;
import java.util.Map;

public class f implements Comparable<f> {

    /* renamed from: a  reason: collision with root package name */
    private final ProfileInsightDpiUsedApp f36165a;

    /* renamed from: b  reason: collision with root package name */
    private final String f36166b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, String> f36167c;

    public f(ProfileInsightDpiUsedApp profileInsightDpiUsedApp, String str, Map<String, String> map) {
        this.f36165a = profileInsightDpiUsedApp;
        this.f36166b = str;
        this.f36167c = map;
    }

    /* renamed from: a */
    public int compareTo(f fVar) {
        return fVar.f36165a.getElapsedTime() - this.f36165a.getElapsedTime();
    }

    public String c() {
        return this.f36166b;
    }

    public String e() {
        if (this.f36167c == null) {
            return this.f36165a.getAppName();
        }
        String locale = Locale.getDefault().toString();
        if (locale.length() >= 5) {
            locale = locale.substring(0, 5);
        }
        String str = this.f36167c.get(locale);
        return str == null ? this.f36165a.getAppName() : str;
    }

    public ProfileInsightDpiUsedApp g() {
        return this.f36165a;
    }
}
