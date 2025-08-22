package jcifs.internal.smb2.create;

import jcifs.internal.smb2.a;
import jcifs.internal.smb2.b;
import jcifs.internal.smb2.f;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.g;

public class c extends jcifs.internal.smb2.c<d> implements a {

    /* renamed from: m1  reason: collision with root package name */
    private static final Logger f91299m1 = LoggerFactory.getLogger((Class<?>) c.class);

    /* renamed from: j1  reason: collision with root package name */
    private byte[] f91300j1;

    /* renamed from: k1  reason: collision with root package name */
    private final String f91301k1;

    /* renamed from: l1  reason: collision with root package name */
    private int f91302l1;

    public c(g gVar, String str) {
        this(gVar, f.f91383u, str);
    }

    public c(g gVar, byte[] bArr) {
        this(gVar, bArr, "");
    }

    public c(g gVar, byte[] bArr, String str) {
        super(gVar, 6);
        this.f91300j1 = bArr;
        this.f91301k1 = str;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        wl.a.f(24, bArr, i10);
        wl.a.f((long) this.f91302l1, bArr, i10 + 2);
        int i11 = i10 + 4 + 4;
        System.arraycopy(this.f91300j1, 0, bArr, i11, 16);
        int i12 = i11 + 16;
        Logger logger = f91299m1;
        if (logger.isDebugEnabled()) {
            logger.debug(String.format("Closing %s (%s)", new Object[]{e.e(this.f91300j1), this.f91301k1}));
        }
        return i12 - i10;
    }

    /* access modifiers changed from: protected */
    /* renamed from: l1 */
    public d f1(d dVar, jcifs.internal.smb2.c<d> cVar) {
        return new d(dVar.b(), this.f91300j1, this.f91301k1);
    }

    public void m1(int i10) {
        this.f91302l1 = i10;
    }

    public int size() {
        return b.b1(88);
    }

    public void y(byte[] bArr) {
        this.f91300j1 = bArr;
    }
}
