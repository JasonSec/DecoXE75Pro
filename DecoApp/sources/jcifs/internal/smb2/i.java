package jcifs.internal.smb2;

import com.tplink.tls.codec.spake2p.bo.Spake2pBean;
import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ul.b;
import ul.h;
import wl.a;

public class i implements h {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f91386b = LoggerFactory.getLogger((Class<?>) i.class);

    /* renamed from: c  reason: collision with root package name */
    private static final int f91387c = 48;

    /* renamed from: d  reason: collision with root package name */
    private static final int f91388d = 16;

    /* renamed from: e  reason: collision with root package name */
    private static final Provider f91389e = new BouncyCastleProvider();

    /* renamed from: a  reason: collision with root package name */
    private final Mac f91390a;

    public i(byte[] bArr, int i10, byte[] bArr2) throws GeneralSecurityException {
        Mac mac;
        if (i10 == 514 || i10 == 528) {
            mac = Mac.getInstance("HmacSHA256");
        } else {
            if (i10 == 768 || i10 == 770) {
                bArr = j.d(i10, bArr, new byte[0]);
            } else if (i10 != 785) {
                throw new IllegalArgumentException("Unknown dialect");
            } else if (bArr2 != null) {
                bArr = j.d(i10, bArr, bArr2);
            } else {
                throw new IllegalArgumentException("Missing preauthIntegrityHash for SMB 3.1");
            }
            mac = Mac.getInstance("AESCMAC", f91389e);
        }
        mac.init(new SecretKeySpec(bArr, Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC));
        this.f91390a = mac;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0043, code lost:
        if (java.security.MessageDigest.isEqual(r0, r6) != false) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0045, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0046, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean a(byte[] r6, int r7, int r8, int r9, ul.b r10) {
        /*
            r5 = this;
            monitor-enter(r5)
            javax.crypto.Mac r9 = r5.f91390a     // Catch:{ all -> 0x0047 }
            r9.reset()     // Catch:{ all -> 0x0047 }
            int r9 = r7 + 16
            int r9 = wl.a.b(r6, r9)     // Catch:{ all -> 0x0047 }
            r9 = r9 & 8
            r10 = 1
            if (r9 != 0) goto L_0x001a
            org.slf4j.Logger r6 = f91386b     // Catch:{ all -> 0x0047 }
            java.lang.String r7 = "The server did not sign a message we expected to be signed"
            r6.error(r7)     // Catch:{ all -> 0x0047 }
            monitor-exit(r5)
            return r10
        L_0x001a:
            r9 = 16
            byte[] r0 = new byte[r9]     // Catch:{ all -> 0x0047 }
            int r1 = r7 + 48
            r2 = 0
            java.lang.System.arraycopy(r6, r1, r0, r2, r9)     // Catch:{ all -> 0x0047 }
            r3 = r2
        L_0x0025:
            if (r3 >= r9) goto L_0x002e
            int r4 = r1 + r3
            r6[r4] = r2     // Catch:{ all -> 0x0047 }
            int r3 = r3 + 1
            goto L_0x0025
        L_0x002e:
            javax.crypto.Mac r1 = r5.f91390a     // Catch:{ all -> 0x0047 }
            r1.update(r6, r7, r8)     // Catch:{ all -> 0x0047 }
            byte[] r6 = new byte[r9]     // Catch:{ all -> 0x0047 }
            javax.crypto.Mac r7 = r5.f91390a     // Catch:{ all -> 0x0047 }
            byte[] r7 = r7.doFinal()     // Catch:{ all -> 0x0047 }
            java.lang.System.arraycopy(r7, r2, r6, r2, r9)     // Catch:{ all -> 0x0047 }
            boolean r6 = java.security.MessageDigest.isEqual(r0, r6)     // Catch:{ all -> 0x0047 }
            monitor-exit(r5)
            if (r6 != 0) goto L_0x0046
            return r10
        L_0x0046:
            return r2
        L_0x0047:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb2.i.a(byte[], int, int, int, ul.b):boolean");
    }

    public synchronized void b(byte[] bArr, int i10, int i11, b bVar, b bVar2) {
        this.f91390a.reset();
        int i12 = i10 + 48;
        for (int i13 = 0; i13 < 16; i13++) {
            bArr[i12 + i13] = 0;
        }
        int i14 = i10 + 16;
        a.g((long) (a.b(bArr, i14) | 8), bArr, i14);
        this.f91390a.update(bArr, i10, i11);
        System.arraycopy(this.f91390a.doFinal(), 0, bArr, i12, 16);
    }
}
