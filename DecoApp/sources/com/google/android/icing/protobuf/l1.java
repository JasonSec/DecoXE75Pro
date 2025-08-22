package com.google.android.icing.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public class l1 extends c<String> implements m1, RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    private static final l1 f15792d;

    /* renamed from: e  reason: collision with root package name */
    public static final m1 f15793e;

    /* renamed from: c  reason: collision with root package name */
    private final List<Object> f15794c;

    private static class a extends AbstractList<byte[]> implements RandomAccess {

        /* renamed from: a  reason: collision with root package name */
        private final l1 f15795a;

        a(l1 l1Var) {
            this.f15795a = l1Var;
        }

        /* renamed from: b */
        public void add(int i10, byte[] bArr) {
            this.f15795a.p(i10, bArr);
            this.modCount++;
        }

        /* renamed from: c */
        public byte[] get(int i10) {
            return this.f15795a.x(i10);
        }

        /* renamed from: d */
        public byte[] remove(int i10) {
            String E = this.f15795a.remove(i10);
            this.modCount++;
            return l1.s(E);
        }

        /* renamed from: f */
        public byte[] set(int i10, byte[] bArr) {
            Object c10 = this.f15795a.J(i10, bArr);
            this.modCount++;
            return l1.s(c10);
        }

        public int size() {
            return this.f15795a.size();
        }
    }

    private static class b extends AbstractList<ByteString> implements RandomAccess {

        /* renamed from: a  reason: collision with root package name */
        private final l1 f15796a;

        b(l1 l1Var) {
            this.f15796a = l1Var;
        }

        /* renamed from: b */
        public void add(int i10, ByteString byteString) {
            this.f15796a.n(i10, byteString);
            this.modCount++;
        }

        /* renamed from: c */
        public ByteString get(int i10) {
            return this.f15796a.C(i10);
        }

        /* renamed from: d */
        public ByteString remove(int i10) {
            String E = this.f15796a.remove(i10);
            this.modCount++;
            return l1.t(E);
        }

        /* renamed from: f */
        public ByteString set(int i10, ByteString byteString) {
            Object i11 = this.f15796a.H(i10, byteString);
            this.modCount++;
            return l1.t(i11);
        }

        public int size() {
            return this.f15796a.size();
        }
    }

    static {
        l1 l1Var = new l1();
        f15792d = l1Var;
        l1Var.r();
        f15793e = l1Var;
    }

    public l1() {
        this(10);
    }

    public l1(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    public l1(m1 m1Var) {
        this.f15794c = new ArrayList(m1Var.size());
        addAll(m1Var);
    }

    private l1(ArrayList<Object> arrayList) {
        this.f15794c = arrayList;
    }

    public l1(List<String> list) {
        this((ArrayList<Object>) new ArrayList(list));
    }

    /* access modifiers changed from: private */
    public Object H(int i10, ByteString byteString) {
        b();
        return this.f15794c.set(i10, byteString);
    }

    /* access modifiers changed from: private */
    public Object J(int i10, byte[] bArr) {
        b();
        return this.f15794c.set(i10, bArr);
    }

    /* access modifiers changed from: private */
    public void n(int i10, ByteString byteString) {
        b();
        this.f15794c.add(i10, byteString);
        this.modCount++;
    }

    /* access modifiers changed from: private */
    public void p(int i10, byte[] bArr) {
        b();
        this.f15794c.add(i10, bArr);
        this.modCount++;
    }

    /* access modifiers changed from: private */
    public static byte[] s(Object obj) {
        return obj instanceof byte[] ? (byte[]) obj : obj instanceof String ? h1.y((String) obj) : ((ByteString) obj).toByteArray();
    }

    /* access modifiers changed from: private */
    public static ByteString t(Object obj) {
        return obj instanceof ByteString ? (ByteString) obj : obj instanceof String ? ByteString.copyFromUtf8((String) obj) : ByteString.copyFrom((byte[]) obj);
    }

    private static String u(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof ByteString ? ((ByteString) obj).toStringUtf8() : h1.z((byte[]) obj);
    }

    static l1 v() {
        return f15792d;
    }

    public List<?> A() {
        return Collections.unmodifiableList(this.f15794c);
    }

    public List<byte[]> B() {
        return new a(this);
    }

    public ByteString C(int i10) {
        Object obj = this.f15794c.get(i10);
        ByteString t10 = t(obj);
        if (t10 != obj) {
            this.f15794c.set(i10, t10);
        }
        return t10;
    }

    public List<ByteString> D() {
        return new b(this);
    }

    /* renamed from: E */
    public String remove(int i10) {
        b();
        Object remove = this.f15794c.remove(i10);
        this.modCount++;
        return u(remove);
    }

    public /* bridge */ /* synthetic */ boolean F() {
        return super.F();
    }

    /* renamed from: G */
    public String set(int i10, String str) {
        b();
        return u(this.f15794c.set(i10, str));
    }

    public void H1(ByteString byteString) {
        b();
        this.f15794c.add(byteString);
        this.modCount++;
    }

    public void K2(int i10, ByteString byteString) {
        H(i10, byteString);
    }

    public void N(int i10, byte[] bArr) {
        J(i10, bArr);
    }

    public boolean O(Collection<? extends ByteString> collection) {
        b();
        boolean addAll = this.f15794c.addAll(collection);
        this.modCount++;
        return addAll;
    }

    public m1 R() {
        return F() ? new x3(this) : this;
    }

    public Object U(int i10) {
        return this.f15794c.get(i10);
    }

    public void add(byte[] bArr) {
        b();
        this.f15794c.add(bArr);
        this.modCount++;
    }

    public boolean addAll(int i10, Collection<? extends String> collection) {
        b();
        if (collection instanceof m1) {
            collection = ((m1) collection).A();
        }
        boolean addAll = this.f15794c.addAll(i10, collection);
        this.modCount++;
        return addAll;
    }

    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    public void clear() {
        b();
        this.f15794c.clear();
        this.modCount++;
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public String get(int i10) {
        Object obj = this.f15794c.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.f15794c.set(i10, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String z10 = h1.z(bArr);
        if (h1.u(bArr)) {
            this.f15794c.set(i10, z10);
        }
        return z10;
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    /* renamed from: o */
    public void add(int i10, String str) {
        b();
        this.f15794c.add(i10, str);
        this.modCount++;
    }

    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    public int size() {
        return this.f15794c.size();
    }

    /* renamed from: w */
    public l1 a(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.f15794c);
            return new l1((ArrayList<Object>) arrayList);
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: java.util.List<java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: byte[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] x(int r3) {
        /*
            r2 = this;
            java.util.List<java.lang.Object> r0 = r2.f15794c
            java.lang.Object r0 = r0.get(r3)
            byte[] r1 = s(r0)
            if (r1 == r0) goto L_0x0011
            java.util.List<java.lang.Object> r0 = r2.f15794c
            r0.set(r3, r1)
        L_0x0011:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.icing.protobuf.l1.x(int):byte[]");
    }

    public void x1(m1 m1Var) {
        b();
        for (Object next : m1Var.A()) {
            if (next instanceof byte[]) {
                byte[] bArr = (byte[]) next;
                this.f15794c.add(Arrays.copyOf(bArr, bArr.length));
            } else {
                this.f15794c.add(next);
            }
        }
    }

    public boolean y(Collection<byte[]> collection) {
        b();
        boolean addAll = this.f15794c.addAll(collection);
        this.modCount++;
        return addAll;
    }
}
