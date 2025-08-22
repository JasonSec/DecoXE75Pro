package com.google.android.icing.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class i3 implements w1 {

    /* renamed from: a  reason: collision with root package name */
    private final ProtoSyntax f15762a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f15763b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f15764c;

    /* renamed from: d  reason: collision with root package name */
    private final s0[] f15765d;

    /* renamed from: e  reason: collision with root package name */
    private final y1 f15766e;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<s0> f15767a;

        /* renamed from: b  reason: collision with root package name */
        private ProtoSyntax f15768b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f15769c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f15770d;

        /* renamed from: e  reason: collision with root package name */
        private int[] f15771e;

        /* renamed from: f  reason: collision with root package name */
        private Object f15772f;

        public a() {
            this.f15771e = null;
            this.f15767a = new ArrayList();
        }

        public a(int i10) {
            this.f15771e = null;
            this.f15767a = new ArrayList(i10);
        }

        public i3 a() {
            if (this.f15769c) {
                throw new IllegalStateException("Builder can only build once");
            } else if (this.f15768b != null) {
                this.f15769c = true;
                Collections.sort(this.f15767a);
                return new i3(this.f15768b, this.f15770d, this.f15771e, (s0[]) this.f15767a.toArray(new s0[0]), this.f15772f);
            } else {
                throw new IllegalStateException("Must specify a proto syntax");
            }
        }

        public void b(int[] iArr) {
            this.f15771e = iArr;
        }

        public void c(Object obj) {
            this.f15772f = obj;
        }

        public void d(s0 s0Var) {
            if (!this.f15769c) {
                this.f15767a.add(s0Var);
                return;
            }
            throw new IllegalStateException("Builder can only build once");
        }

        public void e(boolean z10) {
            this.f15770d = z10;
        }

        public void f(ProtoSyntax protoSyntax) {
            this.f15768b = (ProtoSyntax) h1.e(protoSyntax, "syntax");
        }
    }

    i3(ProtoSyntax protoSyntax, boolean z10, int[] iArr, s0[] s0VarArr, Object obj) {
        this.f15762a = protoSyntax;
        this.f15763b = z10;
        this.f15764c = iArr;
        this.f15765d = s0VarArr;
        this.f15766e = (y1) h1.e(obj, "defaultInstance");
    }

    public static a e() {
        return new a();
    }

    public static a f(int i10) {
        return new a(i10);
    }

    public boolean a() {
        return this.f15763b;
    }

    public y1 b() {
        return this.f15766e;
    }

    public int[] c() {
        return this.f15764c;
    }

    public s0[] d() {
        return this.f15765d;
    }

    public ProtoSyntax g() {
        return this.f15762a;
    }
}
