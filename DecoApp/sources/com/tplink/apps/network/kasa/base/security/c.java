package com.tplink.apps.network.kasa.base.security;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private TokenType f44202a;

    /* renamed from: b  reason: collision with root package name */
    private a f44203b;

    /* renamed from: c  reason: collision with root package name */
    private String f44204c;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private a f44205a;

        /* renamed from: b  reason: collision with root package name */
        private TokenType f44206b;

        /* renamed from: c  reason: collision with root package name */
        private String f44207c;

        private b() {
        }

        public static b a() {
            return new b();
        }

        public c b() {
            c cVar = new c();
            cVar.e(this.f44205a);
            cVar.g(this.f44206b);
            cVar.f(this.f44207c);
            return cVar;
        }

        public b c(a aVar) {
            this.f44205a = aVar;
            return this;
        }

        public b d(String str) {
            this.f44207c = str;
            return this;
        }

        public b e(TokenType tokenType) {
            this.f44206b = tokenType;
            return this;
        }
    }

    private c() {
    }

    public static b a() {
        return new b();
    }

    public a b() {
        return this.f44203b;
    }

    public String c() {
        return this.f44204c;
    }

    public TokenType d() {
        return this.f44202a;
    }

    public void e(a aVar) {
        this.f44203b = aVar;
    }

    public void f(String str) {
        this.f44204c = str;
    }

    public void g(TokenType tokenType) {
        this.f44202a = tokenType;
    }
}
