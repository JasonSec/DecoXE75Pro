package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.interactive.e;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public final class AuthorizeRequest extends e<b, AuthorizeResult, AuthCancellation, AuthError> {

    /* renamed from: i  reason: collision with root package name */
    static final String f17355i = "com.amazon.identity.auth.device.authorization.request.authorize";

    /* renamed from: j  reason: collision with root package name */
    static final String f17356j = "requestedScopes";

    /* renamed from: k  reason: collision with root package name */
    static final String f17357k = "shouldReturnUserData";

    /* renamed from: b  reason: collision with root package name */
    private List<l> f17358b = new LinkedList();

    /* renamed from: c  reason: collision with root package name */
    private List<n> f17359c = new LinkedList();

    /* renamed from: d  reason: collision with root package name */
    private GrantType f17360d = GrantType.ACCESS_TOKEN;

    /* renamed from: e  reason: collision with root package name */
    private String f17361e;

    /* renamed from: f  reason: collision with root package name */
    private String f17362f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f17363g = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f17364h = true;

    public enum GrantType {
        ACCESS_TOKEN,
        AUTHORIZATION_CODE
    }

    public static final class a extends e.a<AuthorizeRequest> {

        /* renamed from: b  reason: collision with root package name */
        private final AuthorizeRequest f17365b = new AuthorizeRequest(this.f17907a);

        public a(com.amazon.identity.auth.device.api.workflow.a aVar) {
            super(aVar);
        }

        public a b(l lVar) {
            this.f17365b.r(lVar);
            return this;
        }

        public a c(l... lVarArr) {
            this.f17365b.s(lVarArr);
            return this;
        }

        public a d(n nVar) {
            this.f17365b.t(nVar);
            return this;
        }

        public a e(n... nVarArr) {
            this.f17365b.u(nVarArr);
            return this;
        }

        /* renamed from: f */
        public AuthorizeRequest a() {
            return this.f17365b;
        }

        public a g(GrantType grantType) {
            this.f17365b.C(grantType);
            return this;
        }

        public a h(boolean z10) {
            this.f17365b.F(z10);
            return this;
        }

        public a i(boolean z10) {
            this.f17365b.J(z10);
            return this;
        }

        public a j(String str, String str2) {
            this.f17365b.D(str, str2);
            return this;
        }
    }

    AuthorizeRequest(com.amazon.identity.auth.device.api.workflow.a aVar) {
        super(aVar);
    }

    public void A(String str) {
        this.f17361e = str;
    }

    public void B(String str) {
        this.f17362f = str;
    }

    public void C(GrantType grantType) {
        this.f17360d = grantType;
    }

    public void D(String str, String str2) {
        A(str);
        B(str2);
    }

    public void E(List<l> list) {
        this.f17358b = list;
    }

    public void F(boolean z10) {
        this.f17364h = z10;
    }

    public void G(List<n> list) {
        this.f17359c = list;
    }

    public boolean H() {
        return this.f17364h;
    }

    public boolean I() {
        return this.f17363g;
    }

    public void J(boolean z10) {
        this.f17363g = z10;
    }

    public final String h() {
        return "com.amazon.identity.auth.device.authorization.request.authorize";
    }

    public final Class<b> m() {
        return b.class;
    }

    public final Bundle o() {
        Bundle bundle = new Bundle();
        String[] strArr = new String[this.f17358b.size()];
        for (int i10 = 0; i10 < this.f17358b.size(); i10++) {
            strArr[i10] = this.f17358b.get(i10).getName();
        }
        bundle.putStringArray(f17356j, strArr);
        bundle.putBoolean(f17357k, H());
        bundle.putBoolean(LWAConstants.AUTHORIZE_BUNDLE_KEY.SHOW_PROGRESS.val, this.f17363g);
        return bundle;
    }

    public void r(l lVar) {
        this.f17358b.add(lVar);
    }

    public void s(l... lVarArr) {
        Collections.addAll(this.f17358b, lVarArr);
    }

    public void t(n nVar) {
        this.f17359c.add(nVar);
    }

    public void u(n... nVarArr) {
        Collections.addAll(this.f17359c, nVarArr);
    }

    public String v() {
        return this.f17361e;
    }

    public String w() {
        return this.f17362f;
    }

    public GrantType x() {
        return this.f17360d;
    }

    public List<l> y() {
        return this.f17358b;
    }

    public List<n> z() {
        return this.f17359c;
    }
}
