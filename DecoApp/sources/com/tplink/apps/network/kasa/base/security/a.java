package com.tplink.apps.network.kasa.base.security;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f44192a;

    /* renamed from: b  reason: collision with root package name */
    private String f44193b;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f44194a;

        /* renamed from: b  reason: collision with root package name */
        private String f44195b;

        private b() {
        }

        public static b a() {
            return new b();
        }

        public a b() {
            a aVar = new a();
            aVar.d(this.f44194a);
            aVar.e(this.f44195b);
            return aVar;
        }

        public b c(String str) {
            this.f44194a = str;
            return this;
        }

        public b d(String str) {
            this.f44195b = str;
            return this;
        }
    }

    public static b a() {
        return new b();
    }

    public String b() {
        return this.f44192a;
    }

    public String c() {
        return this.f44193b;
    }

    public void d(String str) {
        this.f44192a = str;
    }

    public void e(String str) {
        this.f44193b = str;
    }
}
