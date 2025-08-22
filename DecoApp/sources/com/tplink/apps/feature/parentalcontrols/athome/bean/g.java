package com.tplink.apps.feature.parentalcontrols.athome.bean;

import java.util.List;
import java.util.Map;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f36168a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f36169b;

    /* renamed from: c  reason: collision with root package name */
    private List<com.tplink.apps.data.parentalcontrols.athome.model.a> f36170c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f36171d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, Integer> f36172e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, a> f36173f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f36174g;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f36175a;

        /* renamed from: b  reason: collision with root package name */
        private String f36176b;

        /* renamed from: c  reason: collision with root package name */
        private String f36177c;

        /* renamed from: d  reason: collision with root package name */
        private String f36178d;

        /* renamed from: e  reason: collision with root package name */
        private String f36179e;

        public a() {
        }

        public a(String str, String str2) {
            this.f36175a = str;
            this.f36176b = str2;
        }

        public String a() {
            return this.f36177c;
        }

        public String b() {
            return this.f36179e;
        }

        public String c() {
            return this.f36178d;
        }

        public String d() {
            return this.f36175a;
        }

        public String e() {
            return this.f36176b;
        }

        public void f(String str) {
            this.f36177c = str;
        }

        public void g(String str) {
            this.f36179e = str;
        }

        public void h(String str) {
            this.f36178d = str;
        }

        public void i(String str) {
            this.f36175a = str;
        }

        public void j(String str) {
            this.f36176b = str;
        }
    }

    public g() {
    }

    public g(boolean z10, boolean z11, boolean z12, List<com.tplink.apps.data.parentalcontrols.athome.model.a> list, Map<String, Integer> map, Map<String, a> map2, List<String> list2) {
        this.f36168a = z10;
        this.f36169b = z11;
        this.f36174g = z12;
        this.f36170c = list;
        this.f36172e = map;
        this.f36173f = map2;
        this.f36171d = list2;
    }

    public Map<String, a> a() {
        return this.f36173f;
    }

    public List<com.tplink.apps.data.parentalcontrols.athome.model.a> b() {
        return this.f36170c;
    }

    public Map<String, Integer> c() {
        return this.f36172e;
    }

    public List<String> d() {
        return this.f36171d;
    }

    public boolean e() {
        return this.f36174g;
    }

    public boolean f() {
        return this.f36168a;
    }

    public boolean g() {
        return this.f36169b;
    }

    public void h(boolean z10) {
        this.f36174g = z10;
    }

    public void i(Map<String, a> map) {
        this.f36173f = map;
    }

    public void j(List<com.tplink.apps.data.parentalcontrols.athome.model.a> list) {
        this.f36170c = list;
    }

    public void k(Map<String, Integer> map) {
        this.f36172e = map;
    }

    public void l(boolean z10) {
        this.f36168a = z10;
    }

    public void m(boolean z10) {
        this.f36169b = z10;
    }

    public void n(List<String> list) {
        this.f36171d = list;
    }
}
