package com.tplink.tpm5.component.network.client.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class ClientFingTypeCategoryBean {

    /* renamed from: a  reason: collision with root package name */
    private boolean f72448a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f72449b;

    /* renamed from: c  reason: collision with root package name */
    private int f72450c;

    /* renamed from: d  reason: collision with root package name */
    private String f72451d;

    /* renamed from: e  reason: collision with root package name */
    private Boolean f72452e;

    /* renamed from: f  reason: collision with root package name */
    private ClientFingTypeBean f72453f;

    /* renamed from: g  reason: collision with root package name */
    private List<ClientFingTypeCategoryBean> f72454g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FingTypeViewStyle {
        public static final int STYLE_LEFT_ALL_CORNER = 5;
        public static final int STYLE_LEFT_BOTTOM_CORNER = 3;
        public static final int STYLE_LEFT_TOP_CORNER = 1;
        public static final int STYLE_NO_CORNER = 0;
        public static final int STYLE_RIGHT_ALL_CORNER = 6;
        public static final int STYLE_RIGHT_BOTTOM_CORNER = 4;
        public static final int STYLE_RIGHT_TOP_CORNER = 2;
    }

    public ClientFingTypeCategoryBean() {
    }

    public ClientFingTypeCategoryBean(ClientFingTypeBean clientFingTypeBean) {
        this.f72453f = clientFingTypeBean;
    }

    public ClientFingTypeCategoryBean(boolean z10) {
        this.f72449b = z10;
    }

    public ClientFingTypeCategoryBean a() {
        ClientFingTypeCategoryBean clientFingTypeCategoryBean = new ClientFingTypeCategoryBean();
        clientFingTypeCategoryBean.k(this.f72453f);
        clientFingTypeCategoryBean.l(this.f72454g);
        clientFingTypeCategoryBean.n(this.f72451d);
        clientFingTypeCategoryBean.o(this.f72448a);
        clientFingTypeCategoryBean.m(this.f72452e);
        clientFingTypeCategoryBean.j(this.f72449b);
        clientFingTypeCategoryBean.p(this.f72450c);
        return clientFingTypeCategoryBean;
    }

    public int b() {
        List<ClientFingTypeCategoryBean> list = this.f72454g;
        int i10 = 0;
        if (list != null && !list.isEmpty()) {
            for (ClientFingTypeCategoryBean next : this.f72454g) {
                if (!next.i() && !next.h()) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public ClientFingTypeBean c() {
        return this.f72453f;
    }

    public List<ClientFingTypeCategoryBean> d() {
        return this.f72454g;
    }

    public Boolean e() {
        return this.f72452e;
    }

    public String f() {
        return this.f72451d;
    }

    public int g() {
        return this.f72450c;
    }

    public boolean h() {
        return this.f72449b;
    }

    public boolean i() {
        return this.f72448a;
    }

    public void j(boolean z10) {
        this.f72449b = z10;
    }

    public void k(ClientFingTypeBean clientFingTypeBean) {
        this.f72453f = clientFingTypeBean;
    }

    public void l(List<ClientFingTypeCategoryBean> list) {
        this.f72454g = list;
    }

    public void m(Boolean bool) {
        this.f72452e = bool;
    }

    public void n(String str) {
        this.f72451d = str;
    }

    public void o(boolean z10) {
        this.f72448a = z10;
    }

    public void p(int i10) {
        this.f72450c = i10;
    }
}
