package jcifs.smb;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import jcifs.CIFSException;
import jcifs.internal.smb1.com.d;
import jcifs.internal.smb2.create.c;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import tl.w;

class e0 implements w {

    /* renamed from: o  reason: collision with root package name */
    private static final Logger f91806o = LoggerFactory.getLogger((Class<?>) e0.class);

    /* renamed from: a  reason: collision with root package name */
    private final g f91807a;

    /* renamed from: b  reason: collision with root package name */
    private final int f91808b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f91809c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f91810d = true;

    /* renamed from: e  reason: collision with root package name */
    private final long f91811e;

    /* renamed from: f  reason: collision with root package name */
    private y0 f91812f;

    /* renamed from: g  reason: collision with root package name */
    private final AtomicLong f91813g = new AtomicLong(1);

    /* renamed from: h  reason: collision with root package name */
    private final int f91814h;

    /* renamed from: i  reason: collision with root package name */
    private final int f91815i;

    /* renamed from: j  reason: collision with root package name */
    private final int f91816j;

    /* renamed from: k  reason: collision with root package name */
    private final int f91817k;

    /* renamed from: l  reason: collision with root package name */
    private final String f91818l;

    /* renamed from: m  reason: collision with root package name */
    private final StackTraceElement[] f91819m;

    /* renamed from: n  reason: collision with root package name */
    private long f91820n;

    public e0(g gVar, int i10, y0 y0Var, String str, int i11, int i12, int i13, int i14, long j10) {
        this.f91807a = gVar;
        this.f91808b = i10;
        this.f91820n = j10;
        this.f91809c = null;
        this.f91818l = str;
        this.f91814h = i11;
        this.f91815i = i12;
        this.f91816j = i13;
        this.f91817k = i14;
        this.f91812f = y0Var.a();
        this.f91811e = y0Var.e();
        if (gVar.t()) {
            this.f91819m = Thread.currentThread().getStackTrace();
        } else {
            this.f91819m = null;
        }
    }

    public e0(g gVar, byte[] bArr, y0 y0Var, String str, int i10, int i11, int i12, int i13, long j10) {
        this.f91807a = gVar;
        this.f91809c = bArr;
        this.f91820n = j10;
        this.f91808b = 0;
        this.f91818l = str;
        this.f91814h = i10;
        this.f91815i = i11;
        this.f91816j = i12;
        this.f91817k = i13;
        this.f91812f = y0Var.a();
        this.f91811e = y0Var.e();
        if (gVar.t()) {
            this.f91819m = Thread.currentThread().getStackTrace();
        } else {
            this.f91819m = null;
        }
    }

    public long N0() {
        return this.f91820n;
    }

    public e0 a() {
        long incrementAndGet = this.f91813g.incrementAndGet();
        Logger logger = f91806o;
        if (logger.isTraceEnabled()) {
            logger.trace(String.format("Acquire %s (%d)", new Object[]{this, Long.valueOf(incrementAndGet)}));
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public void c(long j10, boolean z10) throws CIFSException {
        y0 y0Var = this.f91812f;
        if (y0Var != null) {
            try {
                if (isValid()) {
                    Logger logger = f91806o;
                    if (logger.isDebugEnabled()) {
                        logger.debug("Closing file handle " + this);
                    }
                    if (y0Var.t()) {
                        y0Var.V2(new c(this.f91807a, this.f91809c), RequestParam.NO_RETRY);
                    } else {
                        y0Var.h(new d(this.f91807a, this.f91808b, j10), new jcifs.internal.smb1.com.c(this.f91807a), RequestParam.NO_RETRY);
                    }
                }
            } catch (Throwable th2) {
                this.f91810d = false;
                y0Var.release();
                this.f91812f = null;
                throw th2;
            }
        }
        this.f91810d = false;
        if (y0Var != null) {
            y0Var.release();
        }
        this.f91812f = null;
    }

    public void close() throws CIFSException {
        release();
    }

    public int e() throws SmbException {
        if (isValid()) {
            return this.f91808b;
        }
        throw new SmbException("Descriptor is no longer valid");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        byte[] bArr = this.f91809c;
        return bArr != null ? Arrays.equals(bArr, e0Var.f91809c) && this.f91811e == e0Var.f91811e : this.f91808b == e0Var.f91808b && this.f91811e == e0Var.f91811e;
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        if (this.f91813g.get() != 0 && this.f91810d) {
            Logger logger = f91806o;
            logger.warn("File handle was not properly closed: " + this);
            StackTraceElement[] stackTraceElementArr = this.f91819m;
            if (stackTraceElementArr != null) {
                logger.warn(Arrays.toString(stackTraceElementArr));
            }
        }
    }

    public byte[] g() throws SmbException {
        if (isValid()) {
            return this.f91809c;
        }
        throw new SmbException("Descriptor is no longer valid");
    }

    /* renamed from: h */
    public y0 M3() {
        return this.f91812f.a();
    }

    public int hashCode() {
        byte[] bArr = this.f91809c;
        return (int) (((long) (bArr != null ? Arrays.hashCode(bArr) : this.f91808b)) + (this.f91811e * 3));
    }

    public boolean isValid() {
        return this.f91810d && this.f91811e == this.f91812f.e() && this.f91812f.isConnected();
    }

    public void j() {
        this.f91810d = false;
    }

    public synchronized void release() throws CIFSException {
        long decrementAndGet = this.f91813g.decrementAndGet();
        if (decrementAndGet == 0) {
            c(0, false);
        } else {
            Logger logger = f91806o;
            if (logger.isTraceEnabled()) {
                logger.trace(String.format("Release %s (%d)", new Object[]{this, Long.valueOf(decrementAndGet)}));
            }
        }
    }

    public synchronized void s2(long j10) throws CIFSException {
        c(j10, true);
    }

    public String toString() {
        Object[] objArr = new Object[7];
        objArr[0] = this.f91818l;
        byte[] bArr = this.f91809c;
        objArr[1] = bArr != null ? e.e(bArr) : Integer.valueOf(this.f91808b);
        objArr[2] = Long.valueOf(this.f91811e);
        objArr[3] = Integer.valueOf(this.f91814h);
        objArr[4] = Integer.valueOf(this.f91815i);
        objArr[5] = Integer.valueOf(this.f91816j);
        objArr[6] = Integer.valueOf(this.f91817k);
        return String.format("FileHandle %s [fid=%s,tree=%d,flags=%x,access=%x,attrs=%x,options=%x]", objArr);
    }
}
