package androidx.datastore.preferences.protobuf;

import java.io.IOException;

public class k1 {

    /* renamed from: e  reason: collision with root package name */
    private static final o0 f10652e = o0.d();

    /* renamed from: a  reason: collision with root package name */
    private ByteString f10653a;

    /* renamed from: b  reason: collision with root package name */
    private o0 f10654b;

    /* renamed from: c  reason: collision with root package name */
    protected volatile y1 f10655c;

    /* renamed from: d  reason: collision with root package name */
    private volatile ByteString f10656d;

    public k1() {
    }

    public k1(o0 o0Var, ByteString byteString) {
        a(o0Var, byteString);
        this.f10654b = o0Var;
        this.f10653a = byteString;
    }

    private static void a(o0 o0Var, ByteString byteString) {
        if (o0Var == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        } else if (byteString == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static k1 e(y1 y1Var) {
        k1 k1Var = new k1();
        k1Var.m(y1Var);
        return k1Var;
    }

    private static y1 j(y1 y1Var, ByteString byteString, o0 o0Var) {
        try {
            return y1Var.O().a5(byteString, o0Var).c();
        } catch (InvalidProtocolBufferException unused) {
            return y1Var;
        }
    }

    public void b() {
        this.f10653a = null;
        this.f10655c = null;
        this.f10656d = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r2.f10653a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c() {
        /*
            r2 = this;
            androidx.datastore.preferences.protobuf.ByteString r0 = r2.f10656d
            androidx.datastore.preferences.protobuf.ByteString r1 = androidx.datastore.preferences.protobuf.ByteString.EMPTY
            if (r0 == r1) goto L_0x0013
            androidx.datastore.preferences.protobuf.y1 r0 = r2.f10655c
            if (r0 != 0) goto L_0x0011
            androidx.datastore.preferences.protobuf.ByteString r0 = r2.f10653a
            if (r0 == 0) goto L_0x0013
            if (r0 != r1) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r0 = 0
            goto L_0x0014
        L_0x0013:
            r0 = 1
        L_0x0014:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.k1.c():boolean");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r3.f10655c = r4;
        r3.f10656d = androidx.datastore.preferences.protobuf.ByteString.EMPTY;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x002a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(androidx.datastore.preferences.protobuf.y1 r4) {
        /*
            r3 = this;
            androidx.datastore.preferences.protobuf.y1 r0 = r3.f10655c
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r3)
            androidx.datastore.preferences.protobuf.y1 r0 = r3.f10655c     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x000c
            monitor-exit(r3)     // Catch:{ all -> 0x0032 }
            return
        L_0x000c:
            androidx.datastore.preferences.protobuf.ByteString r0 = r3.f10653a     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            if (r0 == 0) goto L_0x0025
            androidx.datastore.preferences.protobuf.o2 r0 = r4.O1()     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            androidx.datastore.preferences.protobuf.ByteString r1 = r3.f10653a     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            androidx.datastore.preferences.protobuf.o0 r2 = r3.f10654b     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            java.lang.Object r0 = r0.q(r1, r2)     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            androidx.datastore.preferences.protobuf.y1 r0 = (androidx.datastore.preferences.protobuf.y1) r0     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            r3.f10655c = r0     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            androidx.datastore.preferences.protobuf.ByteString r0 = r3.f10653a     // Catch:{ InvalidProtocolBufferException -> 0x002a }
        L_0x0022:
            r3.f10656d = r0     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            goto L_0x0030
        L_0x0025:
            r3.f10655c = r4     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            androidx.datastore.preferences.protobuf.ByteString r0 = androidx.datastore.preferences.protobuf.ByteString.EMPTY     // Catch:{ InvalidProtocolBufferException -> 0x002a }
            goto L_0x0022
        L_0x002a:
            r3.f10655c = r4     // Catch:{ all -> 0x0032 }
            androidx.datastore.preferences.protobuf.ByteString r4 = androidx.datastore.preferences.protobuf.ByteString.EMPTY     // Catch:{ all -> 0x0032 }
            r3.f10656d = r4     // Catch:{ all -> 0x0032 }
        L_0x0030:
            monitor-exit(r3)     // Catch:{ all -> 0x0032 }
            return
        L_0x0032:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0032 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.k1.d(androidx.datastore.preferences.protobuf.y1):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        y1 y1Var = this.f10655c;
        y1 y1Var2 = k1Var.f10655c;
        return (y1Var == null && y1Var2 == null) ? n().equals(k1Var.n()) : (y1Var == null || y1Var2 == null) ? y1Var != null ? y1Var.equals(k1Var.g(y1Var.b1())) : g(y1Var2.b1()).equals(y1Var2) : y1Var.equals(y1Var2);
    }

    public int f() {
        if (this.f10656d != null) {
            return this.f10656d.size();
        }
        ByteString byteString = this.f10653a;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.f10655c != null) {
            return this.f10655c.o0();
        }
        return 0;
    }

    public y1 g(y1 y1Var) {
        d(y1Var);
        return this.f10655c;
    }

    public void h(k1 k1Var) {
        ByteString byteString;
        if (!k1Var.c()) {
            if (c()) {
                k(k1Var);
                return;
            }
            if (this.f10654b == null) {
                this.f10654b = k1Var.f10654b;
            }
            ByteString byteString2 = this.f10653a;
            if (byteString2 != null && (byteString = k1Var.f10653a) != null) {
                this.f10653a = byteString2.concat(byteString);
            } else if (this.f10655c == null && k1Var.f10655c != null) {
                m(j(k1Var.f10655c, this.f10653a, this.f10654b));
            } else if (this.f10655c == null || k1Var.f10655c != null) {
                m(this.f10655c.O().j2(k1Var.f10655c).c());
            } else {
                m(j(this.f10655c, k1Var.f10653a, k1Var.f10654b));
            }
        }
    }

    public int hashCode() {
        return 1;
    }

    public void i(w wVar, o0 o0Var) throws IOException {
        ByteString concat;
        if (c()) {
            concat = wVar.x();
        } else {
            if (this.f10654b == null) {
                this.f10654b = o0Var;
            }
            ByteString byteString = this.f10653a;
            if (byteString != null) {
                concat = byteString.concat(wVar.x());
                o0Var = this.f10654b;
            } else {
                try {
                    m(this.f10655c.O().j4(wVar, o0Var).c());
                    return;
                } catch (InvalidProtocolBufferException unused) {
                    return;
                }
            }
        }
        l(concat, o0Var);
    }

    public void k(k1 k1Var) {
        this.f10653a = k1Var.f10653a;
        this.f10655c = k1Var.f10655c;
        this.f10656d = k1Var.f10656d;
        o0 o0Var = k1Var.f10654b;
        if (o0Var != null) {
            this.f10654b = o0Var;
        }
    }

    public void l(ByteString byteString, o0 o0Var) {
        a(o0Var, byteString);
        this.f10653a = byteString;
        this.f10654b = o0Var;
        this.f10655c = null;
        this.f10656d = null;
    }

    public y1 m(y1 y1Var) {
        y1 y1Var2 = this.f10655c;
        this.f10653a = null;
        this.f10656d = null;
        this.f10655c = y1Var;
        return y1Var2;
    }

    public ByteString n() {
        if (this.f10656d != null) {
            return this.f10656d;
        }
        ByteString byteString = this.f10653a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            if (this.f10656d != null) {
                ByteString byteString2 = this.f10656d;
                return byteString2;
            }
            this.f10656d = this.f10655c == null ? ByteString.EMPTY : this.f10655c.c0();
            ByteString byteString3 = this.f10656d;
            return byteString3;
        }
    }

    /* access modifiers changed from: package-private */
    public void o(Writer writer, int i10) throws IOException {
        ByteString byteString;
        if (this.f10656d != null) {
            byteString = this.f10656d;
        } else {
            byteString = this.f10653a;
            if (byteString == null) {
                if (this.f10655c != null) {
                    writer.w(i10, this.f10655c);
                    return;
                }
                byteString = ByteString.EMPTY;
            }
        }
        writer.O(i10, byteString);
    }
}
