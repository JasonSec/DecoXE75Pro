package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.h1;
import java.util.Collections;
import java.util.List;

abstract class n1 {

    /* renamed from: a  reason: collision with root package name */
    private static final n1 f15842a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final n1 f15843b = new c();

    private static final class b extends n1 {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?> f15844c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j10) {
            return (List) y3.O(obj, j10);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: com.google.android.icing.protobuf.l1} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.util.ArrayList} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: com.google.android.icing.protobuf.l1} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: com.google.android.icing.protobuf.l1} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static <L> java.util.List<L> g(java.lang.Object r3, long r4, int r6) {
            /*
                java.util.List r0 = f(r3, r4)
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L_0x002d
                boolean r1 = r0 instanceof com.google.android.icing.protobuf.m1
                if (r1 == 0) goto L_0x0014
                com.google.android.icing.protobuf.l1 r0 = new com.google.android.icing.protobuf.l1
                r0.<init>((int) r6)
                goto L_0x0029
            L_0x0014:
                boolean r1 = r0 instanceof com.google.android.icing.protobuf.p2
                if (r1 == 0) goto L_0x0024
                boolean r1 = r0 instanceof com.google.android.icing.protobuf.h1.k
                if (r1 == 0) goto L_0x0024
                com.google.android.icing.protobuf.h1$k r0 = (com.google.android.icing.protobuf.h1.k) r0
                com.google.android.icing.protobuf.h1$k r6 = r0.a(r6)
                r0 = r6
                goto L_0x0029
            L_0x0024:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r6)
            L_0x0029:
                com.google.android.icing.protobuf.y3.q0(r3, r4, r0)
                goto L_0x007a
            L_0x002d:
                java.lang.Class<?> r1 = f15844c
                java.lang.Class r2 = r0.getClass()
                boolean r1 = r1.isAssignableFrom(r2)
                if (r1 == 0) goto L_0x004b
                java.util.ArrayList r1 = new java.util.ArrayList
                int r2 = r0.size()
                int r2 = r2 + r6
                r1.<init>(r2)
                r1.addAll(r0)
            L_0x0046:
                com.google.android.icing.protobuf.y3.q0(r3, r4, r1)
                r0 = r1
                goto L_0x007a
            L_0x004b:
                boolean r1 = r0 instanceof com.google.android.icing.protobuf.x3
                if (r1 == 0) goto L_0x005f
                com.google.android.icing.protobuf.l1 r1 = new com.google.android.icing.protobuf.l1
                int r2 = r0.size()
                int r2 = r2 + r6
                r1.<init>((int) r2)
                com.google.android.icing.protobuf.x3 r0 = (com.google.android.icing.protobuf.x3) r0
                r1.addAll(r0)
                goto L_0x0046
            L_0x005f:
                boolean r1 = r0 instanceof com.google.android.icing.protobuf.p2
                if (r1 == 0) goto L_0x007a
                boolean r1 = r0 instanceof com.google.android.icing.protobuf.h1.k
                if (r1 == 0) goto L_0x007a
                r1 = r0
                com.google.android.icing.protobuf.h1$k r1 = (com.google.android.icing.protobuf.h1.k) r1
                boolean r2 = r1.F()
                if (r2 != 0) goto L_0x007a
                int r0 = r0.size()
                int r0 = r0 + r6
                com.google.android.icing.protobuf.h1$k r0 = r1.a(r0)
                goto L_0x0029
            L_0x007a:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.n1.b.g(java.lang.Object, long, int):java.util.List");
        }

        /* access modifiers changed from: package-private */
        public void c(Object obj, long j10) {
            Object obj2;
            List list = (List) y3.O(obj, j10);
            if (list instanceof m1) {
                obj2 = ((m1) list).R();
            } else if (!f15844c.isAssignableFrom(list.getClass())) {
                if (!(list instanceof p2) || !(list instanceof h1.k)) {
                    obj2 = Collections.unmodifiableList(list);
                } else {
                    h1.k kVar = (h1.k) list;
                    if (kVar.F()) {
                        kVar.r();
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
            y3.q0(obj, j10, obj2);
        }

        /* access modifiers changed from: package-private */
        public <E> void d(Object obj, Object obj2, long j10) {
            List f10 = f(obj2, j10);
            List g10 = g(obj, j10, f10.size());
            int size = g10.size();
            int size2 = f10.size();
            if (size > 0 && size2 > 0) {
                g10.addAll(f10);
            }
            if (size > 0) {
                f10 = g10;
            }
            y3.q0(obj, j10, f10);
        }

        /* access modifiers changed from: package-private */
        public <L> List<L> e(Object obj, long j10) {
            return g(obj, j10, 10);
        }
    }

    private static final class c extends n1 {
        private c() {
            super();
        }

        static <E> h1.k<E> f(Object obj, long j10) {
            return (h1.k) y3.O(obj, j10);
        }

        /* access modifiers changed from: package-private */
        public void c(Object obj, long j10) {
            f(obj, j10).r();
        }

        /* access modifiers changed from: package-private */
        public <E> void d(Object obj, Object obj2, long j10) {
            h1.k f10 = f(obj, j10);
            h1.k f11 = f(obj2, j10);
            int size = f10.size();
            int size2 = f11.size();
            if (size > 0 && size2 > 0) {
                if (!f10.F()) {
                    f10 = f10.a(size2 + size);
                }
                f10.addAll(f11);
            }
            if (size > 0) {
                f11 = f10;
            }
            y3.q0(obj, j10, f11);
        }

        /* access modifiers changed from: package-private */
        public <L> List<L> e(Object obj, long j10) {
            h1.k f10 = f(obj, j10);
            if (f10.F()) {
                return f10;
            }
            int size = f10.size();
            h1.k a10 = f10.a(size == 0 ? 10 : size * 2);
            y3.q0(obj, j10, a10);
            return a10;
        }
    }

    private n1() {
    }

    static n1 a() {
        return f15842a;
    }

    static n1 b() {
        return f15843b;
    }

    /* access modifiers changed from: package-private */
    public abstract void c(Object obj, long j10);

    /* access modifiers changed from: package-private */
    public abstract <L> void d(Object obj, Object obj2, long j10);

    /* access modifiers changed from: package-private */
    public abstract <L> List<L> e(Object obj, long j10);
}
