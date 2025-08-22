package org.bouncycastle.jcajce.provider.drbg;

import androidx.lifecycle.CoroutineLiveDataKt;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.security.Security;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.crypto.prng.e;
import org.bouncycastle.crypto.prng.i;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.o;
import org.bouncycastle.util.p;

public class DRBG {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f99147a = "org.bouncycastle.jcajce.provider.drbg.DRBG";

    /* renamed from: b  reason: collision with root package name */
    private static final String[][] f99148b = {new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    private static class CoreSecureRandom extends SecureRandom {
        CoreSecureRandom(Object[] objArr) {
            super(objArr[1], objArr[0]);
        }
    }

    public static class Default extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.e(true);

        /* access modifiers changed from: protected */
        public byte[] engineGenerateSeed(int i10) {
            return random.generateSeed(i10);
        }

        /* access modifiers changed from: protected */
        public void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    private static class HybridRandomProvider extends Provider {
        protected HybridRandomProvider() {
            super("BCHEP", 1.0d, "Bouncy Castle Hybrid Entropy Provider");
        }
    }

    private static class HybridSecureRandom extends SecureRandom {
        /* access modifiers changed from: private */
        public final SecureRandom baseRandom;
        private final SP800SecureRandom drbg;
        private final AtomicInteger samples = new AtomicInteger(0);
        /* access modifiers changed from: private */
        public final AtomicBoolean seedAvailable = new AtomicBoolean(false);

        class a implements e {
            a() {
            }

            public org.bouncycastle.crypto.prng.d get(int i10) {
                return new b(i10);
            }
        }

        private class b implements org.bouncycastle.crypto.prng.d {
            /* access modifiers changed from: private */

            /* renamed from: a  reason: collision with root package name */
            public final int f99150a;
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public final AtomicReference f99151b = new AtomicReference();

            /* renamed from: c  reason: collision with root package name */
            private final AtomicBoolean f99152c = new AtomicBoolean(false);

            private class a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                private final int f99154a;

                a(int i10) {
                    this.f99154a = i10;
                }

                private void a(long j10) {
                    try {
                        Thread.sleep(j10);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }

                public void run() {
                    String c10 = p.c("org.bouncycastle.drbg.gather_pause_secs");
                    long j10 = CoroutineLiveDataKt.f11872a;
                    if (c10 != null) {
                        try {
                            j10 = Long.parseLong(c10) * 1000;
                        } catch (Exception unused) {
                        }
                    }
                    int i10 = this.f99154a;
                    byte[] bArr = new byte[i10];
                    for (int i11 = 0; i11 < b.this.f99150a / 8; i11++) {
                        a(j10);
                        byte[] generateSeed = HybridSecureRandom.this.baseRandom.generateSeed(8);
                        System.arraycopy(generateSeed, 0, bArr, i11 * 8, generateSeed.length);
                    }
                    int d10 = b.this.f99150a - ((b.this.f99150a / 8) * 8);
                    if (d10 != 0) {
                        a(j10);
                        byte[] generateSeed2 = HybridSecureRandom.this.baseRandom.generateSeed(d10);
                        System.arraycopy(generateSeed2, 0, bArr, i10 - generateSeed2.length, generateSeed2.length);
                    }
                    b.this.f99151b.set(bArr);
                    HybridSecureRandom.this.seedAvailable.set(true);
                }
            }

            b(int i10) {
                this.f99150a = (i10 + 7) / 8;
            }

            public byte[] a() {
                byte[] bArr = (byte[]) this.f99151b.getAndSet((Object) null);
                if (bArr == null || bArr.length != this.f99150a) {
                    bArr = HybridSecureRandom.this.baseRandom.generateSeed(this.f99150a);
                } else {
                    this.f99152c.set(false);
                }
                if (!this.f99152c.getAndSet(true)) {
                    Thread thread = new Thread(new a(this.f99150a));
                    thread.setDaemon(true);
                    thread.start();
                }
                return bArr;
            }

            public boolean b() {
                return true;
            }

            public int c() {
                return this.f99150a * 8;
            }
        }

        HybridSecureRandom() {
            super((SecureRandomSpi) null, new HybridRandomProvider());
            SecureRandom d10 = DRBG.h();
            this.baseRandom = d10;
            this.drbg = new i(new a()).g(Strings.i("Bouncy Castle Hybrid Entropy Source")).c(new k(new h0()), d10.generateSeed(32), false);
        }

        public byte[] generateSeed(int i10) {
            byte[] bArr = new byte[i10];
            if (this.samples.getAndIncrement() > 20 && this.seedAvailable.getAndSet(false)) {
                this.samples.set(0);
                this.drbg.reseed((byte[]) null);
            }
            this.drbg.nextBytes(bArr);
            return bArr;
        }

        public void setSeed(long j10) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(j10);
            }
        }

        public void setSeed(byte[] bArr) {
            SP800SecureRandom sP800SecureRandom = this.drbg;
            if (sP800SecureRandom != null) {
                sP800SecureRandom.setSeed(bArr);
            }
        }
    }

    public static class NonceAndIV extends SecureRandomSpi {
        private static final SecureRandom random = DRBG.e(false);

        /* access modifiers changed from: protected */
        public byte[] engineGenerateSeed(int i10) {
            return random.generateSeed(i10);
        }

        /* access modifiers changed from: protected */
        public void engineNextBytes(byte[] bArr) {
            random.nextBytes(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineSetSeed(byte[] bArr) {
            random.setSeed(bArr);
        }
    }

    private static class URLSeededSecureRandom extends SecureRandom {
        /* access modifiers changed from: private */
        public final InputStream seedStream;

        class a implements PrivilegedAction<InputStream> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ URL f99156a;

            a(URL url) {
                this.f99156a = url;
            }

            /* renamed from: a */
            public InputStream run() {
                try {
                    return this.f99156a.openStream();
                } catch (IOException unused) {
                    throw new IllegalStateException("unable to open random source");
                }
            }
        }

        class b implements PrivilegedAction<Integer> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ byte[] f99158a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f99159b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ int f99160c;

            b(byte[] bArr, int i10, int i11) {
                this.f99158a = bArr;
                this.f99159b = i10;
                this.f99160c = i11;
            }

            /* renamed from: a */
            public Integer run() {
                try {
                    return Integer.valueOf(URLSeededSecureRandom.this.seedStream.read(this.f99158a, this.f99159b, this.f99160c));
                } catch (IOException unused) {
                    throw new InternalError("unable to read random source");
                }
            }
        }

        URLSeededSecureRandom(URL url) {
            super((SecureRandomSpi) null, new HybridRandomProvider());
            this.seedStream = (InputStream) AccessController.doPrivileged(new a(url));
        }

        private int b(byte[] bArr, int i10, int i11) {
            return ((Integer) AccessController.doPrivileged(new b(bArr, i10, i11))).intValue();
        }

        public byte[] generateSeed(int i10) {
            byte[] bArr;
            synchronized (this) {
                bArr = new byte[i10];
                int i11 = 0;
                while (i11 != i10) {
                    int b10 = b(bArr, i11, i10 - i11);
                    if (b10 <= -1) {
                        break;
                    }
                    i11 += b10;
                }
                if (i11 != i10) {
                    throw new InternalError("unable to fully read random source");
                }
            }
            return bArr;
        }

        public void setSeed(long j10) {
        }

        public void setSeed(byte[] bArr) {
        }
    }

    static class a implements PrivilegedAction<Boolean> {
        a() {
        }

        /* renamed from: a */
        public Boolean run() {
            boolean z10 = false;
            try {
                if (SecureRandom.class.getMethod("getInstanceStrong", new Class[0]) != null) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }
    }

    static class b implements PrivilegedAction<SecureRandom> {
        b() {
        }

        /* renamed from: a */
        public SecureRandom run() {
            try {
                return (SecureRandom) SecureRandom.class.getMethod("getInstanceStrong", new Class[0]).invoke((Object) null, new Object[0]);
            } catch (Exception unused) {
                return DRBG.f();
            }
        }
    }

    static class c implements PrivilegedAction<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f99162a;

        c(String str) {
            this.f99162a = str;
        }

        /* renamed from: a */
        public e run() {
            try {
                return (e) org.bouncycastle.jcajce.provider.symmetric.util.i.a(DRBG.class, this.f99162a).newInstance();
            } catch (Exception e10) {
                throw new IllegalStateException("entropy source " + this.f99162a + " not created: " + e10.getMessage(), e10);
            }
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("SecureRandom.DEFAULT", DRBG.f99147a + "$Default");
            aVar.addAlgorithm("SecureRandom.NONCEANDIV", DRBG.f99147a + "$NonceAndIV");
        }
    }

    /* access modifiers changed from: private */
    public static SecureRandom e(boolean z10) {
        if (p.c("org.bouncycastle.drbg.entropysource") != null) {
            e g10 = g();
            org.bouncycastle.crypto.prng.d dVar = g10.get(128);
            byte[] a10 = dVar.a();
            return new i(g10).g(z10 ? j(a10) : k(a10)).d(new h0(), org.bouncycastle.util.a.B(dVar.a(), dVar.a()), z10);
        }
        HybridSecureRandom hybridSecureRandom = new HybridSecureRandom();
        byte[] generateSeed = hybridSecureRandom.generateSeed(16);
        return new i(hybridSecureRandom, true).g(z10 ? j(generateSeed) : k(generateSeed)).d(new h0(), hybridSecureRandom.generateSeed(32), z10);
    }

    /* access modifiers changed from: private */
    public static SecureRandom f() {
        if (Security.getProperty("securerandom.source") == null) {
            return new CoreSecureRandom(i());
        }
        try {
            return new URLSeededSecureRandom(new URL(Security.getProperty("securerandom.source")));
        } catch (Exception unused) {
            return new CoreSecureRandom(i());
        }
    }

    private static e g() {
        return (e) AccessController.doPrivileged(new c(p.c("org.bouncycastle.drbg.entropysource")));
    }

    /* access modifiers changed from: private */
    public static SecureRandom h() {
        return ((Boolean) AccessController.doPrivileged(new a())).booleanValue() ? (SecureRandom) AccessController.doPrivileged(new b()) : f();
    }

    private static final Object[] i() {
        int i10 = 0;
        while (true) {
            String[][] strArr = f99148b;
            if (i10 >= strArr.length) {
                return null;
            }
            String[] strArr2 = strArr[i10];
            try {
                return new Object[]{Class.forName(strArr2[0]).newInstance(), Class.forName(strArr2[1]).newInstance()};
            } catch (Throwable unused) {
                i10++;
            }
        }
    }

    private static byte[] j(byte[] bArr) {
        return org.bouncycastle.util.a.D(Strings.i("Default"), bArr, o.D(Thread.currentThread().getId()), o.D(System.currentTimeMillis()));
    }

    private static byte[] k(byte[] bArr) {
        return org.bouncycastle.util.a.D(Strings.i("Nonce"), bArr, o.I(Thread.currentThread().getId()), o.I(System.currentTimeMillis()));
    }
}
