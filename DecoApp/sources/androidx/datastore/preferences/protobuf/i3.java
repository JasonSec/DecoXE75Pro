package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class i3 implements w1 {

    /* renamed from: a  reason: collision with root package name */
    private final ProtoSyntax f10635a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f10636b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f10637c;

    /* renamed from: d  reason: collision with root package name */
    private final s0[] f10638d;

    /* renamed from: e  reason: collision with root package name */
    private final y1 f10639e;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<s0> f10640a;

        /* renamed from: b  reason: collision with root package name */
        private ProtoSyntax f10641b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10642c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f10643d;

        /* renamed from: e  reason: collision with root package name */
        private int[] f10644e;

        /* renamed from: f  reason: collision with root package name */
        private Object f10645f;

        public a() {
            this.f10644e = null;
            this.f10640a = new ArrayList();
        }

        public a(int i10) {
            this.f10644e = null;
            this.f10640a = new ArrayList(i10);
        }

        public i3 a() {
            if (this.f10642c) {
                throw new IllegalStateException("Builder can only build once");
            } else if (this.f10641b != null) {
                this.f10642c = true;
                Collections.sort(this.f10640a);
                return new i3(this.f10641b, this.f10643d, this.f10644e, (s0[]) this.f10640a.toArray(new s0[0]), this.f10645f);
            } else {
                throw new IllegalStateException("Must specify a proto syntax");
            }
        }

        public void b(int[] iArr) {
            this.f10644e = iArr;
        }

        public void c(Object obj) {
            this.f10645f = obj;
        }

        public void d(s0 s0Var) {
            if (!this.f10642c) {
                this.f10640a.add(s0Var);
                return;
            }
            throw new IllegalStateException("Builder can only build once");
        }

        public void e(boolean z10) {
            this.f10643d = z10;
        }

        public void f(ProtoSyntax protoSyntax) {
            this.f10641b = (ProtoSyntax) h1.e(protoSyntax, "syntax");
        }
    }

    i3(ProtoSyntax protoSyntax, boolean z10, int[] iArr, s0[] s0VarArr, Object obj) {
        this.f10635a = protoSyntax;
        this.f10636b = z10;
        this.f10637c = iArr;
        this.f10638d = s0VarArr;
        this.f10639e = (y1) h1.e(obj, "defaultInstance");
    }

    public static a e() {
        return new a();
    }

    public static a f(int i10) {
        return new a(i10);
    }

    public boolean a() {
        return this.f10636b;
    }

    public y1 b() {
        return this.f10639e;
    }

    public int[] c() {
        return this.f10637c;
    }

    public s0[] d() {
        return this.f10638d;
    }

    public ProtoSyntax g() {
        return this.f10635a;
    }
}
