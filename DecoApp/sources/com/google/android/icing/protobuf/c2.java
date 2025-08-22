package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.WireFormat;
import com.google.android.icing.protobuf.j1;
import com.google.android.icing.protobuf.x0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

final class c2<T> implements w2<T> {

    /* renamed from: a  reason: collision with root package name */
    private final y1 f15710a;

    /* renamed from: b  reason: collision with root package name */
    private final u3<?, ?> f15711b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f15712c;

    /* renamed from: d  reason: collision with root package name */
    private final p0<?> f15713d;

    private c2(u3<?, ?> u3Var, p0<?> p0Var, y1 y1Var) {
        this.f15711b = u3Var;
        this.f15712c = p0Var.e(y1Var);
        this.f15713d = p0Var;
        this.f15710a = y1Var;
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
        if (tag == WireFormat.f15665q) {
            Object obj = null;
            int i10 = 0;
            ByteString byteString = null;
            while (v2Var.z() != Integer.MAX_VALUE) {
                int tag2 = v2Var.getTag();
                if (tag2 == WireFormat.f15667s) {
                    i10 = v2Var.g();
                    obj = p0Var.b(o0Var, this.f15710a, i10);
                } else if (tag2 == WireFormat.f15668t) {
                    if (obj != null) {
                        p0Var.h(v2Var, obj, o0Var, x0Var);
                    } else {
                        byteString = v2Var.n();
                    }
                } else if (!v2Var.D()) {
                    break;
                }
            }
            if (v2Var.getTag() == WireFormat.f15666r) {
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
            Object b10 = p0Var.b(o0Var, this.f15710a, WireFormat.a(tag));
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
        y2.J(this.f15711b, t10, t11);
        if (this.f15712c) {
            y2.H(this.f15713d, t10, t11);
        }
    }

    public void b(T t10) {
        this.f15711b.j(t10);
        this.f15713d.f(t10);
    }

    public final boolean c(T t10) {
        return this.f15713d.c(t10).E();
    }

    public int d(T t10) {
        int i10 = i(this.f15711b, t10) + 0;
        return this.f15712c ? i10 + this.f15713d.c(t10).v() : i10;
    }

    public T e() {
        return this.f15710a.L0().x0();
    }

    public boolean equals(T t10, T t11) {
        if (!this.f15711b.g(t10).equals(this.f15711b.g(t11))) {
            return false;
        }
        if (this.f15712c) {
            return this.f15713d.c(t10).equals(this.f15713d.c(t11));
        }
        return true;
    }

    public void f(T t10, v2 v2Var, o0 o0Var) throws IOException {
        j(this.f15711b, this.f15713d, t10, v2Var, o0Var);
    }

    public void g(T t10, Writer writer) throws IOException {
        Iterator<Map.Entry<?, Object>> H = this.f15713d.c(t10).H();
        while (H.hasNext()) {
            Map.Entry next = H.next();
            x0.c cVar = (x0.c) next.getKey();
            if (cVar.i() != WireFormat.JavaType.MESSAGE || cVar.d() || cVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            writer.b(cVar.getNumber(), next instanceof j1.b ? ((j1.b) next).a().n() : next.getValue());
        }
        m(this.f15711b, t10, writer);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: com.google.android.icing.protobuf.GeneratedMessageLite$h} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(T r11, byte[] r12, int r13, int r14, com.google.android.icing.protobuf.l.b r15) throws java.io.IOException {
        /*
            r10 = this;
            r0 = r11
            com.google.android.icing.protobuf.GeneratedMessageLite r0 = (com.google.android.icing.protobuf.GeneratedMessageLite) r0
            com.google.android.icing.protobuf.v3 r1 = r0.unknownFields
            com.google.android.icing.protobuf.v3 r2 = com.google.android.icing.protobuf.v3.e()
            if (r1 != r2) goto L_0x0011
            com.google.android.icing.protobuf.v3 r1 = com.google.android.icing.protobuf.v3.p()
            r0.unknownFields = r1
        L_0x0011:
            com.google.android.icing.protobuf.GeneratedMessageLite$e r11 = (com.google.android.icing.protobuf.GeneratedMessageLite.e) r11
            com.google.android.icing.protobuf.x0 r11 = r11.w9()
            r0 = 0
            r2 = r0
        L_0x0019:
            if (r13 >= r14) goto L_0x00d7
            int r4 = com.google.android.icing.protobuf.l.I(r12, r13, r15)
            int r13 = r15.f15788a
            int r3 = com.google.android.icing.protobuf.WireFormat.f15665q
            r5 = 2
            if (r13 == r3) goto L_0x006b
            int r3 = com.google.android.icing.protobuf.WireFormat.b(r13)
            if (r3 != r5) goto L_0x0066
            com.google.android.icing.protobuf.p0<?> r2 = r10.f15713d
            com.google.android.icing.protobuf.o0 r3 = r15.f15791d
            com.google.android.icing.protobuf.y1 r5 = r10.f15710a
            int r6 = com.google.android.icing.protobuf.WireFormat.a(r13)
            java.lang.Object r2 = r2.b(r3, r5, r6)
            r8 = r2
            com.google.android.icing.protobuf.GeneratedMessageLite$h r8 = (com.google.android.icing.protobuf.GeneratedMessageLite.h) r8
            if (r8 == 0) goto L_0x005b
            com.google.android.icing.protobuf.q2 r13 = com.google.android.icing.protobuf.q2.a()
            com.google.android.icing.protobuf.y1 r2 = r8.c()
            java.lang.Class r2 = r2.getClass()
            com.google.android.icing.protobuf.w2 r13 = r13.i(r2)
            int r13 = com.google.android.icing.protobuf.l.p(r13, r12, r4, r14, r15)
            com.google.android.icing.protobuf.GeneratedMessageLite$g r2 = r8.f15623d
            java.lang.Object r3 = r15.f15790c
            r11.O(r2, r3)
            goto L_0x0064
        L_0x005b:
            r2 = r13
            r3 = r12
            r5 = r14
            r6 = r1
            r7 = r15
            int r13 = com.google.android.icing.protobuf.l.G(r2, r3, r4, r5, r6, r7)
        L_0x0064:
            r2 = r8
            goto L_0x0019
        L_0x0066:
            int r13 = com.google.android.icing.protobuf.l.N(r13, r12, r4, r14, r15)
            goto L_0x0019
        L_0x006b:
            r13 = 0
            r3 = r0
        L_0x006d:
            if (r4 >= r14) goto L_0x00cb
            int r4 = com.google.android.icing.protobuf.l.I(r12, r4, r15)
            int r6 = r15.f15788a
            int r7 = com.google.android.icing.protobuf.WireFormat.a(r6)
            int r8 = com.google.android.icing.protobuf.WireFormat.b(r6)
            if (r7 == r5) goto L_0x00ac
            r9 = 3
            if (r7 == r9) goto L_0x0083
            goto L_0x00c1
        L_0x0083:
            if (r2 == 0) goto L_0x00a1
            com.google.android.icing.protobuf.q2 r6 = com.google.android.icing.protobuf.q2.a()
            com.google.android.icing.protobuf.y1 r7 = r2.c()
            java.lang.Class r7 = r7.getClass()
            com.google.android.icing.protobuf.w2 r6 = r6.i(r7)
            int r4 = com.google.android.icing.protobuf.l.p(r6, r12, r4, r14, r15)
            com.google.android.icing.protobuf.GeneratedMessageLite$g r6 = r2.f15623d
            java.lang.Object r7 = r15.f15790c
            r11.O(r6, r7)
            goto L_0x006d
        L_0x00a1:
            if (r8 != r5) goto L_0x00c1
            int r4 = com.google.android.icing.protobuf.l.b(r12, r4, r15)
            java.lang.Object r3 = r15.f15790c
            com.google.android.icing.protobuf.ByteString r3 = (com.google.android.icing.protobuf.ByteString) r3
            goto L_0x006d
        L_0x00ac:
            if (r8 != 0) goto L_0x00c1
            int r4 = com.google.android.icing.protobuf.l.I(r12, r4, r15)
            int r13 = r15.f15788a
            com.google.android.icing.protobuf.p0<?> r2 = r10.f15713d
            com.google.android.icing.protobuf.o0 r6 = r15.f15791d
            com.google.android.icing.protobuf.y1 r7 = r10.f15710a
            java.lang.Object r2 = r2.b(r6, r7, r13)
            com.google.android.icing.protobuf.GeneratedMessageLite$h r2 = (com.google.android.icing.protobuf.GeneratedMessageLite.h) r2
            goto L_0x006d
        L_0x00c1:
            int r7 = com.google.android.icing.protobuf.WireFormat.f15666r
            if (r6 != r7) goto L_0x00c6
            goto L_0x00cb
        L_0x00c6:
            int r4 = com.google.android.icing.protobuf.l.N(r6, r12, r4, r14, r15)
            goto L_0x006d
        L_0x00cb:
            if (r3 == 0) goto L_0x00d4
            int r13 = com.google.android.icing.protobuf.WireFormat.c(r13, r5)
            r1.r(r13, r3)
        L_0x00d4:
            r13 = r4
            goto L_0x0019
        L_0x00d7:
            if (r13 != r14) goto L_0x00da
            return
        L_0x00da:
            com.google.android.icing.protobuf.InvalidProtocolBufferException r11 = com.google.android.icing.protobuf.InvalidProtocolBufferException.parseFailure()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.c2.h(java.lang.Object, byte[], int, int, com.google.android.icing.protobuf.l$b):void");
    }

    public int hashCode(T t10) {
        int hashCode = this.f15711b.g(t10).hashCode();
        return this.f15712c ? (hashCode * 53) + this.f15713d.c(t10).hashCode() : hashCode;
    }
}
