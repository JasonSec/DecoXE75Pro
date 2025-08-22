package androidx.datastore.preferences.protobuf;

import java.io.IOException;

class w3 extends u3<v3, v3> {
    w3() {
    }

    /* access modifiers changed from: package-private */
    /* renamed from: A */
    public v3 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: B */
    public int h(v3 v3Var) {
        return v3Var.f();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: C */
    public int i(v3 v3Var) {
        return v3Var.g();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: D */
    public v3 k(v3 v3Var, v3 v3Var2) {
        return v3Var2.equals(v3.e()) ? v3Var : v3.o(v3Var, v3Var2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: E */
    public v3 n() {
        return v3.p();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: F */
    public void o(Object obj, v3 v3Var) {
        p(obj, v3Var);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: G */
    public void p(Object obj, v3 v3Var) {
        ((GeneratedMessageLite) obj).unknownFields = v3Var;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: H */
    public v3 r(v3 v3Var) {
        v3Var.j();
        return v3Var;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: I */
    public void s(v3 v3Var, Writer writer) throws IOException {
        v3Var.t(writer);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: J */
    public void t(v3 v3Var, Writer writer) throws IOException {
        v3Var.w(writer);
    }

    /* access modifiers changed from: package-private */
    public void j(Object obj) {
        g(obj).j();
    }

    /* access modifiers changed from: package-private */
    public boolean q(v2 v2Var) {
        return false;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: u */
    public void a(v3 v3Var, int i10, int i11) {
        v3Var.r(WireFormat.c(i10, 5), Integer.valueOf(i11));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: v */
    public void b(v3 v3Var, int i10, long j10) {
        v3Var.r(WireFormat.c(i10, 1), Long.valueOf(j10));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: w */
    public void c(v3 v3Var, int i10, v3 v3Var2) {
        v3Var.r(WireFormat.c(i10, 3), v3Var2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: x */
    public void d(v3 v3Var, int i10, ByteString byteString) {
        v3Var.r(WireFormat.c(i10, 2), byteString);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: y */
    public void e(v3 v3Var, int i10, long j10) {
        v3Var.r(WireFormat.c(i10, 0), Long.valueOf(j10));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: z */
    public v3 f(Object obj) {
        v3 A = g(obj);
        if (A != v3.e()) {
            return A;
        }
        v3 p10 = v3.p();
        p(obj, p10);
        return p10;
    }
}
