package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.j1;
import androidx.datastore.preferences.protobuf.x0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

final class c2<T> implements w2<T> {

    /* renamed from: a  reason: collision with root package name */
    private final y1 f10583a;

    /* renamed from: b  reason: collision with root package name */
    private final u3<?, ?> f10584b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f10585c;

    /* renamed from: d  reason: collision with root package name */
    private final p0<?> f10586d;

    private c2(u3<?, ?> u3Var, p0<?> p0Var, y1 y1Var) {
        this.f10584b = u3Var;
        this.f10585c = p0Var.e(y1Var);
        this.f10586d = p0Var;
        this.f10583a = y1Var;
    }

    private <UT, UB> int i(u3<UT, UB> u3Var, T t10) {
        return u3Var.i(u3Var.g(t10));
    }

    private <UT, UB, ET extends x0.c<ET>> void j(u3<UT, UB> u3Var, p0<ET> p0Var, T t10, v2 v2Var, o0 o0Var) throws IOException {
        UB f10 = u3Var.f(t10);
        x0<ET> d10 = p0Var.d(t10);
        do {
            try {
                if (v2Var.z() == Integer.MAX_VALUE) {
                    u3Var.o(t10, f10);
                    return;
                }
            } finally {
                u3Var.o(t10, f10);
            }
        } while (l(v2Var, o0Var, p0Var, d10, u3Var, f10));
    }

    static <T> c2<T> k(u3<?, ?> u3Var, p0<?> p0Var, y1 y1Var) {
        return new c2<>(u3Var, p0Var, y1Var);
    }

    private <UT, UB, ET extends x0.c<ET>> boolean l(v2 v2Var, o0 o0Var, p0<ET> p0Var, x0<ET> x0Var, u3<UT, UB> u3Var, UB ub2) throws IOException {
        int tag = v2Var.getTag();
        if (tag == WireFormat.f10538q) {
            Object obj = null;
            int i10 = 0;
            ByteString byteString = null;
            while (v2Var.z() != Integer.MAX_VALUE) {
                int tag2 = v2Var.getTag();
                if (tag2 == WireFormat.f10540s) {
                    i10 = v2Var.g();
                    obj = p0Var.b(o0Var, this.f10583a, i10);
                } else if (tag2 == WireFormat.f10541t) {
                    if (obj != null) {
                        p0Var.h(v2Var, obj, o0Var, x0Var);
                    } else {
                        byteString = v2Var.n();
                    }
                } else if (!v2Var.D()) {
                    break;
                }
            }
            if (v2Var.getTag() == WireFormat.f10539r) {
                if (byteString != null) {
                    if (obj != null) {
                        p0Var.i(byteString, obj, o0Var, x0Var);
                    } else {
                        u3Var.d(ub2, i10, byteString);
                    }
                }
                return true;
            }
            throw InvalidProtocolBufferException.invalidEndTag();
        } else if (WireFormat.b(tag) != 2) {
            return v2Var.D();
        } else {
            Object b10 = p0Var.b(o0Var, this.f10583a, WireFormat.a(tag));
            if (b10 == null) {
                return u3Var.m(ub2, v2Var);
            }
            p0Var.h(v2Var, b10, o0Var, x0Var);
            return true;
        }
    }

    private <UT, UB> void m(u3<UT, UB> u3Var, T t10, Writer writer) throws IOException {
        u3Var.s(u3Var.g(t10), writer);
    }

    public void a(T t10, T t11) {
        y2.J(this.f10584b, t10, t11);
        if (this.f10585c) {
            y2.H(this.f10586d, t10, t11);
        }
    }

    public void b(T t10) {
        this.f10584b.j(t10);
        this.f10586d.f(t10);
    }

    public final boolean c(T t10) {
        return this.f10586d.c(t10).E();
    }

    public int d(T t10) {
        int i10 = i(this.f10584b, t10) + 0;
        return this.f10585c ? i10 + this.f10586d.c(t10).v() : i10;
    }

    public T e() {
        return this.f10583a.L0().x0();
    }

    public boolean equals(T t10, T t11) {
        if (!this.f10584b.g(t10).equals(this.f10584b.g(t11))) {
            return false;
        }
        if (this.f10585c) {
            return this.f10586d.c(t10).equals(this.f10586d.c(t11));
        }
        return true;
    }

    public void f(T t10, v2 v2Var, o0 o0Var) throws IOException {
        j(this.f10584b, this.f10586d, t10, v2Var, o0Var);
    }

    public void g(T t10, Writer writer) throws IOException {
        Iterator<Map.Entry<?, Object>> H = this.f10586d.c(t10).H();
        while (H.hasNext()) {
            Map.Entry next = H.next();
            x0.c cVar = (x0.c) next.getKey();
            if (cVar.i() != WireFormat.JavaType.MESSAGE || cVar.d() || cVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            writer.b(cVar.getNumber(), next instanceof j1.b ? ((j1.b) next).a().n() : next.getValue());
        }
        m(this.f10584b, t10, writer);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: androidx.datastore.preferences.protobuf.GeneratedMessageLite$h} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(T r11, byte[] r12, int r13, int r14, androidx.datastore.preferences.protobuf.l.b r15) throws java.io.IOException {
        /*
            r10 = this;
            r0 = r11
            androidx.datastore.preferences.protobuf.GeneratedMessageLite r0 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite) r0
            androidx.datastore.preferences.protobuf.v3 r1 = r0.unknownFields
            androidx.datastore.preferences.protobuf.v3 r2 = androidx.datastore.preferences.protobuf.v3.e()
            if (r1 != r2) goto L_0x0011
            androidx.datastore.preferences.protobuf.v3 r1 = androidx.datastore.preferences.protobuf.v3.p()
            r0.unknownFields = r1
        L_0x0011:
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$e r11 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite.e) r11
            androidx.datastore.preferences.protobuf.x0 r11 = r11.E2()
            r0 = 0
            r2 = r0
        L_0x0019:
            if (r13 >= r14) goto L_0x00d7
            int r4 = androidx.datastore.preferences.protobuf.l.I(r12, r13, r15)
            int r13 = r15.f10661a
            int r3 = androidx.datastore.preferences.protobuf.WireFormat.f10538q
            r5 = 2
            if (r13 == r3) goto L_0x006b
            int r3 = androidx.datastore.preferences.protobuf.WireFormat.b(r13)
            if (r3 != r5) goto L_0x0066
            androidx.datastore.preferences.protobuf.p0<?> r2 = r10.f10586d
            androidx.datastore.preferences.protobuf.o0 r3 = r15.f10664d
            androidx.datastore.preferences.protobuf.y1 r5 = r10.f10583a
            int r6 = androidx.datastore.preferences.protobuf.WireFormat.a(r13)
            java.lang.Object r2 = r2.b(r3, r5, r6)
            r8 = r2
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$h r8 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite.h) r8
            if (r8 == 0) goto L_0x005b
            androidx.datastore.preferences.protobuf.q2 r13 = androidx.datastore.preferences.protobuf.q2.a()
            androidx.datastore.preferences.protobuf.y1 r2 = r8.c()
            java.lang.Class r2 = r2.getClass()
            androidx.datastore.preferences.protobuf.w2 r13 = r13.i(r2)
            int r13 = androidx.datastore.preferences.protobuf.l.p(r13, r12, r4, r14, r15)
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r2 = r8.f10496d
            java.lang.Object r3 = r15.f10663c
            r11.O(r2, r3)
            goto L_0x0064
        L_0x005b:
            r2 = r13
            r3 = r12
            r5 = r14
            r6 = r1
            r7 = r15
            int r13 = androidx.datastore.preferences.protobuf.l.G(r2, r3, r4, r5, r6, r7)
        L_0x0064:
            r2 = r8
            goto L_0x0019
        L_0x0066:
            int r13 = androidx.datastore.preferences.protobuf.l.N(r13, r12, r4, r14, r15)
            goto L_0x0019
        L_0x006b:
            r13 = 0
            r3 = r0
        L_0x006d:
            if (r4 >= r14) goto L_0x00cb
            int r4 = androidx.datastore.preferences.protobuf.l.I(r12, r4, r15)
            int r6 = r15.f10661a
            int r7 = androidx.datastore.preferences.protobuf.WireFormat.a(r6)
            int r8 = androidx.datastore.preferences.protobuf.WireFormat.b(r6)
            if (r7 == r5) goto L_0x00ac
            r9 = 3
            if (r7 == r9) goto L_0x0083
            goto L_0x00c1
        L_0x0083:
            if (r2 == 0) goto L_0x00a1
            androidx.datastore.preferences.protobuf.q2 r6 = androidx.datastore.preferences.protobuf.q2.a()
            androidx.datastore.preferences.protobuf.y1 r7 = r2.c()
            java.lang.Class r7 = r7.getClass()
            androidx.datastore.preferences.protobuf.w2 r6 = r6.i(r7)
            int r4 = androidx.datastore.preferences.protobuf.l.p(r6, r12, r4, r14, r15)
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$g r6 = r2.f10496d
            java.lang.Object r7 = r15.f10663c
            r11.O(r6, r7)
            goto L_0x006d
        L_0x00a1:
            if (r8 != r5) goto L_0x00c1
            int r4 = androidx.datastore.preferences.protobuf.l.b(r12, r4, r15)
            java.lang.Object r3 = r15.f10663c
            androidx.datastore.preferences.protobuf.ByteString r3 = (androidx.datastore.preferences.protobuf.ByteString) r3
            goto L_0x006d
        L_0x00ac:
            if (r8 != 0) goto L_0x00c1
            int r4 = androidx.datastore.preferences.protobuf.l.I(r12, r4, r15)
            int r13 = r15.f10661a
            androidx.datastore.preferences.protobuf.p0<?> r2 = r10.f10586d
            androidx.datastore.preferences.protobuf.o0 r6 = r15.f10664d
            androidx.datastore.preferences.protobuf.y1 r7 = r10.f10583a
            java.lang.Object r2 = r2.b(r6, r7, r13)
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$h r2 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite.h) r2
            goto L_0x006d
        L_0x00c1:
            int r7 = androidx.datastore.preferences.protobuf.WireFormat.f10539r
            if (r6 != r7) goto L_0x00c6
            goto L_0x00cb
        L_0x00c6:
            int r4 = androidx.datastore.preferences.protobuf.l.N(r6, r12, r4, r14, r15)
            goto L_0x006d
        L_0x00cb:
            if (r3 == 0) goto L_0x00d4
            int r13 = androidx.datastore.preferences.protobuf.WireFormat.c(r13, r5)
            r1.r(r13, r3)
        L_0x00d4:
            r13 = r4
            goto L_0x0019
        L_0x00d7:
            if (r13 != r14) goto L_0x00da
            return
        L_0x00da:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r11 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.c2.h(java.lang.Object, byte[], int, int, androidx.datastore.preferences.protobuf.l$b):void");
    }

    public int hashCode(T t10) {
        int hashCode = this.f10584b.g(t10).hashCode();
        return this.f10585c ? (hashCode * 53) + this.f10586d.c(t10).hashCode() : hashCode;
    }
}
