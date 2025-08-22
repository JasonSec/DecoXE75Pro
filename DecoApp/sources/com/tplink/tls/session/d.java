package com.tplink.tls.session;

import android.net.Network;
import com.tplink.tls.exception.TlaException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class d {

    /* renamed from: j  reason: collision with root package name */
    public static final String f57710j = "noc";

    /* renamed from: k  reason: collision with root package name */
    public static final String f57711k = "spake2";

    /* renamed from: a  reason: collision with root package name */
    private final String f57712a;

    /* renamed from: b  reason: collision with root package name */
    private final int f57713b;

    /* renamed from: c  reason: collision with root package name */
    private final Network f57714c;

    /* renamed from: d  reason: collision with root package name */
    private final String f57715d;

    /* renamed from: e  reason: collision with root package name */
    private final String f57716e;

    /* renamed from: f  reason: collision with root package name */
    private final k f57717f;

    /* renamed from: g  reason: collision with root package name */
    private final k f57718g;

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f57719h;

    /* renamed from: i  reason: collision with root package name */
    private te.a f57720i;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f57721a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f57722b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public Network f57723c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f57724d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public String f57725e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public List<String> f57726f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public List<C0463d> f57727g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public c f57728h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public h f57729i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public List<String> f57730j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public te.a f57731k;

        public b l(String... strArr) {
            this.f57726f = Arrays.asList(strArr);
            return this;
        }

        public d m() {
            if (this.f57721a == null || this.f57722b < 0) {
                throw new TlaException((int) TlaException.ERR_CODE_TLA_HOST_OR_PORT_EMPTY);
            }
            List<C0463d> list = this.f57727g;
            if (list != null && !list.isEmpty()) {
                for (C0463d a10 : this.f57727g) {
                    a10.a();
                }
            }
            c cVar = this.f57728h;
            if (cVar != null) {
                cVar.f();
            }
            List<C0463d> list2 = this.f57727g;
            if ((list2 != null && !list2.isEmpty()) || this.f57728h != null) {
                return new d(this);
            }
            throw new TlaException((int) TlaException.ERR_CODE_TLA_NONE_CONFIG);
        }

        public b n(String str) {
            this.f57721a = str;
            return this;
        }

        public b o(c cVar) {
            this.f57728h = cVar;
            return this;
        }

        public b p(String str, String str2, String str3, String str4, String str5) {
            this.f57728h = new c(str, str2, str3, str4, str5);
            return this;
        }

        public b q(int i10) {
            this.f57722b = i10;
            return this;
        }

        public b r(String str) {
            this.f57725e = str;
            return this;
        }

        public b s(List<String> list) {
            this.f57730j = list;
            return this;
        }

        public b t(te.a aVar) {
            this.f57731k = aVar;
            return this;
        }

        public b u(Network network) {
            this.f57723c = network;
            return this;
        }

        public b v(String str, String str2, String str3, String str4, String str5, Integer... numArr) {
            if (this.f57727g == null) {
                this.f57727g = new ArrayList();
            }
            this.f57727g.add(new C0463d(str, str2, str3, str4, Arrays.asList(numArr), str5));
            return this;
        }

        public b w(C0463d... dVarArr) {
            if (dVarArr != null) {
                this.f57727g = Arrays.asList(dVarArr);
            }
            return this;
        }

        public b x(h hVar) {
            this.f57729i = hVar;
            return this;
        }

        public b y(String str) {
            this.f57724d = str;
            return this;
        }
    }

    public static class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f57732a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f57733b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f57734c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f57735d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public String f57736e;

        public c() {
        }

        public c(String str, String str2, String str3, String str4, String str5) {
            this.f57732a = str;
            this.f57733b = str2;
            this.f57734c = str3;
            this.f57735d = str4;
            this.f57736e = str5;
        }

        public void f() {
            if (this.f57732a != null) {
                String str = this.f57733b;
                if (str != null || this.f57734c != null || this.f57735d != null) {
                    if (str == null || this.f57734c == null || this.f57735d == null) {
                        throw new TlaException((int) TlaException.ERR_CODE_TLA_NOC_AUTH_CERTIFICATES_PARTIALLY_EMPTY);
                    }
                    return;
                }
                return;
            }
            throw new TlaException((int) TlaException.ERR_CODE_TLA_AUTHID_EMPTY);
        }

        public String g() {
            return this.f57732a;
        }

        public String h() {
            return this.f57735d;
        }

        public String i() {
            return this.f57736e;
        }

        public String j() {
            return this.f57734c;
        }

        public String k() {
            return this.f57733b;
        }

        public void l(String str) {
            this.f57732a = str;
        }

        public void m(String str) {
            this.f57735d = str;
        }

        public void n(String str) {
            this.f57736e = str;
        }

        public void o(String str) {
            this.f57734c = str;
        }

        public void p(String str) {
            this.f57733b = str;
        }
    }

    /* renamed from: com.tplink.tls.session.d$d  reason: collision with other inner class name */
    public static class C0463d {

        /* renamed from: a  reason: collision with root package name */
        private String f57737a;

        /* renamed from: b  reason: collision with root package name */
        private String f57738b;

        /* renamed from: c  reason: collision with root package name */
        private String f57739c;

        /* renamed from: d  reason: collision with root package name */
        private String f57740d;

        /* renamed from: e  reason: collision with root package name */
        private List<Integer> f57741e;

        /* renamed from: f  reason: collision with root package name */
        private String f57742f;

        public C0463d() {
        }

        public C0463d(String str, String str2, String str3, String str4, List<Integer> list, String str5) {
            this.f57737a = str;
            this.f57738b = str2;
            this.f57739c = str3;
            this.f57740d = str4;
            this.f57741e = list;
            this.f57742f = str5;
        }

        public void a() {
            String str = this.f57739c;
            if ((str == null && this.f57740d != null) || (str != null && this.f57740d == null)) {
                throw new TlaException((int) TlaException.ERR_CODE_TLA_SPAKE2_AUTH_CREDENTIALS_PARTIALLY_EMPTY);
            }
        }

        public List<Integer> b() {
            return this.f57741e;
        }

        public String c() {
            return this.f57739c;
        }

        public String d() {
            return this.f57740d;
        }

        public String e() {
            return this.f57737a;
        }

        public String f() {
            return this.f57738b;
        }

        public String g() {
            return this.f57742f;
        }

        public void h(List<Integer> list) {
            this.f57741e = list;
        }

        public void i(String str) {
            this.f57739c = str;
        }

        public void j(String str) {
            this.f57740d = str;
        }

        public void k(String str) {
            this.f57737a = str;
        }

        public void l(String str) {
            this.f57738b = str;
        }

        public void m(String str) {
            this.f57742f = str;
        }
    }

    private d(b bVar) {
        this.f57712a = bVar.f57721a;
        this.f57713b = bVar.f57722b;
        this.f57714c = bVar.f57723c;
        this.f57715d = bVar.f57724d;
        this.f57716e = bVar.f57725e;
        this.f57720i = bVar.f57731k;
        if (bVar.f57727g == null || bVar.f57727g.isEmpty()) {
            this.f57718g = null;
        } else {
            this.f57718g = new we.a(bVar.f57729i, bVar.f57725e, bVar.f57726f, bVar.f57727g);
        }
        if (bVar.f57728h != null) {
            this.f57717f = new ue.a(bVar.f57729i, bVar.f57725e, bVar.f57726f == null ? Collections.emptyList() : bVar.f57726f, bVar.f57728h.f57732a, bVar.f57728h.f57733b, bVar.f57728h.f57734c, bVar.f57728h.f57735d, bVar.f57728h.f57736e);
        } else {
            this.f57717f = null;
        }
        if (bVar.f57730j == null || bVar.f57730j.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            this.f57719h = arrayList;
            arrayList.add(f57710j);
            arrayList.add(f57711k);
            return;
        }
        this.f57719h = bVar.f57730j;
    }

    public List<String> a() {
        return this.f57719h;
    }

    public te.a b() {
        return this.f57720i;
    }

    public String c() {
        return this.f57712a;
    }

    public k d() {
        return this.f57717f;
    }

    public int e() {
        return this.f57713b;
    }

    public Network f() {
        return this.f57714c;
    }

    public k g() {
        return this.f57718g;
    }

    public String h() {
        return this.f57715d;
    }

    public String i() {
        return this.f57716e;
    }

    public void j(te.a aVar) {
        this.f57720i = aVar;
    }
}
