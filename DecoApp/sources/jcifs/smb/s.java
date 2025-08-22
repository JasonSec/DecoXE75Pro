package jcifs.smb;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import jcifs.CIFSException;
import jcifs.spnego.c;
import jcifs.util.b;
import jcifs.util.e;
import org.bouncycastle.asn1.y;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import wl.a;

public class s implements w {

    /* renamed from: u  reason: collision with root package name */
    private static final String f92023u = "session key to server-to-client signing key magic constant";

    /* renamed from: v  reason: collision with root package name */
    private static final String f92024v = "session key to server-to-client sealing key magic constant";

    /* renamed from: w  reason: collision with root package name */
    private static final String f92025w = "session key to client-to-server signing key magic constant";

    /* renamed from: x  reason: collision with root package name */
    private static final String f92026x = "session key to client-to-server sealing key magic constant";

    /* renamed from: y  reason: collision with root package name */
    private static final Logger f92027y = LoggerFactory.getLogger((Class<?>) s.class);

    /* renamed from: z  reason: collision with root package name */
    public static y f92028z;

    /* renamed from: a  reason: collision with root package name */
    private NtlmPasswordAuthenticator f92029a;

    /* renamed from: b  reason: collision with root package name */
    private int f92030b;

    /* renamed from: c  reason: collision with root package name */
    private String f92031c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f92032d = false;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f92033e = null;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f92034f = null;

    /* renamed from: g  reason: collision with root package name */
    private String f92035g = null;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f92036h;

    /* renamed from: i  reason: collision with root package name */
    private final AtomicInteger f92037i = new AtomicInteger(0);

    /* renamed from: j  reason: collision with root package name */
    private final AtomicInteger f92038j = new AtomicInteger(0);

    /* renamed from: k  reason: collision with root package name */
    private int f92039k = 1;

    /* renamed from: l  reason: collision with root package name */
    private d f92040l;

    /* renamed from: m  reason: collision with root package name */
    private String f92041m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f92042n;

    /* renamed from: o  reason: collision with root package name */
    private byte[] f92043o;

    /* renamed from: p  reason: collision with root package name */
    private byte[] f92044p;

    /* renamed from: q  reason: collision with root package name */
    private byte[] f92045q;

    /* renamed from: r  reason: collision with root package name */
    private byte[] f92046r;

    /* renamed from: s  reason: collision with root package name */
    private Cipher f92047s;

    /* renamed from: t  reason: collision with root package name */
    private Cipher f92048t;

    static {
        try {
            f92028z = new y(c.f92123d);
        } catch (IllegalArgumentException e10) {
            f92027y.error("Failed to parse OID", (Throwable) e10);
        }
    }

    public s(d dVar, NtlmPasswordAuthenticator ntlmPasswordAuthenticator, boolean z10) {
        int i10;
        int i11;
        int i12;
        this.f92040l = dVar;
        this.f92029a = ntlmPasswordAuthenticator;
        this.f92030b = this.f92030b | 4 | 524288 | 536870912;
        if (!ntlmPasswordAuthenticator.isAnonymous()) {
            i11 = this.f92030b;
            i12 = 1073774608;
        } else if (ntlmPasswordAuthenticator.isGuest()) {
            i11 = this.f92030b;
            i12 = 1073741824;
        } else {
            i10 = this.f92030b | 2048;
            this.f92030b = i10;
            this.f92036h = z10;
            this.f92031c = dVar.b().H();
        }
        i10 = i11 | i12;
        this.f92030b = i10;
        this.f92036h = z10;
        this.f92031c = dVar.b().H();
    }

    private static byte[] k(byte[] bArr, String str) {
        MessageDigest f10 = b.f();
        f10.update(bArr);
        f10.update(str.getBytes(StandardCharsets.US_ASCII));
        f10.update((byte) 0);
        return f10.digest();
    }

    public boolean a() {
        return (this.f92043o == null || this.f92044p == null) ? false : true;
    }

    public boolean b(y yVar) {
        return f92028z.equals(yVar);
    }

    public void c(byte[] bArr, byte[] bArr2) throws CIFSException {
        byte[] bArr3 = this.f92044p;
        if (bArr3 != null) {
            int b10 = a.b(bArr2, 0);
            if (b10 == 1) {
                MessageDigest d10 = b.d(bArr3);
                int b11 = a.b(bArr2, 12);
                d10.update(bArr2, 12, 4);
                byte[] digest = d10.digest(bArr);
                byte[] P = org.bouncycastle.util.a.P(digest, 8);
                Logger logger = f92027y;
                if (logger.isDebugEnabled()) {
                    logger.debug("Digest " + e.e(digest));
                    logger.debug("Truncated " + e.e(P));
                }
                boolean z10 = (this.f92030b & 1073741824) != 0;
                if (z10) {
                    try {
                        P = this.f92048t.doFinal(P);
                        if (logger.isDebugEnabled()) {
                            logger.debug("Decrypted " + e.e(P));
                        }
                    } catch (GeneralSecurityException e10) {
                        throw new CIFSException("Failed to decrypt MIC", e10);
                    }
                }
                int andIncrement = this.f92038j.getAndIncrement();
                if (andIncrement == b11) {
                    byte[] bArr4 = new byte[8];
                    System.arraycopy(bArr2, 4, bArr4, 0, 8);
                    if (!MessageDigest.isEqual(P, bArr4)) {
                        if (logger.isDebugEnabled()) {
                            logger.debug(String.format("Seq = %d ver = %d encrypted = %s", new Object[]{Integer.valueOf(b11), Integer.valueOf(b10), Boolean.valueOf(z10)}));
                            logger.debug(String.format("Expected MIC %s != %s", new Object[]{e.e(P), e.e(bArr4)}));
                        }
                        throw new CIFSException("Invalid MIC");
                    }
                    return;
                }
                throw new CIFSException(String.format("Invalid MIC sequence, expect %d have %d", new Object[]{Integer.valueOf(andIncrement), Integer.valueOf(b11)}));
            }
            throw new SmbUnsupportedOperationException("Invalid signature version");
        }
        throw new CIFSException("Signing is not initialized");
    }

    public boolean d() {
        return true;
    }

    public void dispose() throws SmbException {
        this.f92032d = false;
        this.f92047s = null;
        this.f92048t = null;
        this.f92045q = null;
        this.f92046r = null;
        this.f92034f = null;
        this.f92043o = null;
        this.f92044p = null;
        this.f92042n = null;
    }

    public y[] e() {
        return new y[]{f92028z};
    }

    public boolean f(y yVar) {
        return this.f92029a.isPreferredMech(yVar);
    }

    public String g() {
        return this.f92035g;
    }

    public int getFlags() {
        return 0;
    }

    public byte[] h() {
        return this.f92034f;
    }

    public byte[] i(byte[] bArr) throws CIFSException {
        byte[] bArr2 = this.f92043o;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[4];
            long andIncrement = (long) this.f92037i.getAndIncrement();
            a.g(andIncrement, bArr3, 0);
            MessageDigest d10 = b.d(bArr2);
            d10.update(bArr3);
            d10.update(bArr);
            byte[] digest = d10.digest();
            byte[] bArr4 = new byte[8];
            System.arraycopy(digest, 0, bArr4, 0, 8);
            Logger logger = f92027y;
            if (logger.isDebugEnabled()) {
                logger.debug("Digest " + e.e(digest));
                logger.debug("Truncated " + e.e(bArr4));
            }
            if ((this.f92030b & 1073741824) != 0) {
                try {
                    bArr4 = this.f92047s.doFinal(bArr4);
                    if (logger.isDebugEnabled()) {
                        logger.debug("Encrypted " + e.e(bArr4));
                    }
                } catch (GeneralSecurityException e10) {
                    throw new CIFSException("Failed to encrypt MIC", e10);
                }
            }
            byte[] bArr5 = new byte[16];
            a.g(1, bArr5, 0);
            System.arraycopy(bArr4, 0, bArr5, 4, 8);
            a.g(andIncrement, bArr5, 12);
            return bArr5;
        }
        throw new CIFSException("Signing is not initialized");
    }

    public boolean isEstablished() {
        return this.f92032d;
    }

    public byte[] j(byte[] bArr, int i10, int i11) throws SmbException {
        int i12 = this.f92039k;
        if (i12 == 1) {
            return o(bArr);
        }
        if (i12 == 2) {
            return n(bArr);
        }
        throw new SmbException("Invalid state");
    }

    public byte[] l() {
        return this.f92033e;
    }

    /* access modifiers changed from: protected */
    public void m(byte[] bArr) {
        this.f92043o = k(bArr, f92025w);
        this.f92044p = k(bArr, f92023u);
        Logger logger = f92027y;
        if (logger.isDebugEnabled()) {
            logger.debug("Sign key is " + e.e(this.f92043o));
            logger.debug("Verify key is " + e.e(this.f92044p));
        }
        byte[] k10 = k(bArr, f92026x);
        this.f92045q = k10;
        this.f92047s = b.b(k10);
        if (logger.isDebugEnabled()) {
            logger.debug("Seal key is " + e.e(this.f92045q));
        }
        byte[] k11 = k(bArr, f92024v);
        this.f92046r = k11;
        this.f92048t = b.b(k11);
        if (logger.isDebugEnabled()) {
            logger.debug("Server seal key is " + e.e(this.f92046r));
        }
    }

    /* access modifiers changed from: protected */
    public byte[] n(byte[] bArr) throws SmbException {
        try {
            jcifs.ntlmssp.d dVar = new jcifs.ntlmssp.d(bArr);
            Logger logger = f92027y;
            if (logger.isTraceEnabled()) {
                logger.trace(dVar.toString());
                logger.trace(e.e(bArr));
            }
            this.f92033e = dVar.o();
            if (this.f92036h) {
                if (this.f92040l.b().h0()) {
                    if (!dVar.a(1073741824) || !dVar.a(524288)) {
                        throw new SmbUnsupportedOperationException("Server does not support extended NTLMv2 key exchange");
                    }
                }
                if (!dVar.a(536870912)) {
                    throw new SmbUnsupportedOperationException("Server does not support 128-bit keys");
                }
            }
            this.f92030b &= dVar.b();
            jcifs.ntlmssp.e eVar = new jcifs.ntlmssp.e(this.f92040l, dVar, this.f92041m, this.f92029a.isGuest() ? "invalid" : this.f92029a.getPassword(), this.f92029a.isGuest() ? null : this.f92029a.getUserDomain(), this.f92029a.isGuest() ? "GUEST" : this.f92029a.getUsername(), this.f92031c, this.f92030b, !this.f92029a.isAnonymous());
            eVar.L(this.f92042n, bArr);
            byte[] i10 = eVar.i();
            if (logger.isTraceEnabled()) {
                logger.trace(eVar.toString());
                logger.trace(e.e(bArr));
            }
            byte[] u10 = eVar.u();
            this.f92034f = u10;
            if (!(u10 == null || (this.f92030b & 524288) == 0)) {
                m(eVar.u());
            }
            this.f92032d = true;
            this.f92039k++;
            return i10;
        } catch (SmbException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new SmbException(e11.getMessage(), (Throwable) e11);
        }
    }

    /* access modifiers changed from: protected */
    public byte[] o(byte[] bArr) {
        jcifs.ntlmssp.c cVar = new jcifs.ntlmssp.c(this.f92040l, this.f92030b, this.f92029a.getUserDomain(), this.f92031c);
        byte[] i10 = cVar.i();
        this.f92042n = i10;
        Logger logger = f92027y;
        if (logger.isTraceEnabled()) {
            logger.trace(cVar.toString());
            logger.trace(e.e(i10));
        }
        this.f92039k++;
        return i10;
    }

    public void p(String str) {
        this.f92041m = str;
    }

    public String toString() {
        StringBuilder sb2;
        StringBuilder sb3;
        String str = "NtlmContext[auth=" + this.f92029a + ",ntlmsspFlags=0x" + e.c(this.f92030b, 8) + ",workstation=" + this.f92031c + ",isEstablished=" + this.f92032d + ",state=" + this.f92039k + ",serverChallenge=";
        if (this.f92033e == null) {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("null");
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(e.e(this.f92033e));
        }
        String str2 = sb2.toString() + ",signingKey=";
        if (this.f92034f == null) {
            sb3 = new StringBuilder();
            sb3.append(str2);
            sb3.append("null");
        } else {
            sb3 = new StringBuilder();
            sb3.append(str2);
            sb3.append(e.e(this.f92034f));
        }
        return sb3.toString() + "]";
    }
}
