package org.bouncycastle.openssl.bc;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.generators.g0;
import org.bouncycastle.crypto.generators.j0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.openssl.PEMException;
import org.bouncycastle.util.j;

class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f100889a;

    /* renamed from: b  reason: collision with root package name */
    private static final Set f100890b;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f100891c;

    static {
        HashMap hashMap = new HashMap();
        f100889a = hashMap;
        HashSet hashSet = new HashSet();
        f100890b = hashSet;
        HashSet hashSet2 = new HashSet();
        f100891c = hashSet2;
        hashSet.add(s.f96846s5);
        hashSet.add(s.f96849t5);
        hashSet.add(s.f96852u5);
        hashSet.add(s.f96855v5);
        hashSet.add(s.f96858w5);
        hashSet.add(s.f96861x5);
        hashSet2.add(s.f96864y5);
        y yVar = s.B5;
        hashSet2.add(yVar);
        y yVar2 = d.f96619y;
        hashSet2.add(yVar2);
        y yVar3 = d.G;
        hashSet2.add(yVar3);
        y yVar4 = d.O;
        hashSet2.add(yVar4);
        hashMap.put(yVar.d0(), j.g(192));
        hashMap.put(yVar2.d0(), j.g(128));
        hashMap.put(yVar3.d0(), j.g(192));
        hashMap.put(yVar4.d0(), j.g(256));
        hashMap.put(s.N7.d0(), j.g(128));
        hashMap.put(s.O7, j.g(40));
        hashMap.put(s.R7, j.g(128));
        hashMap.put(s.Q7, j.g(192));
        hashMap.put(s.T7, j.g(128));
        hashMap.put(s.U7, j.g(40));
    }

    b() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x0130 A[SYNTHETIC, Splitter:B:59:0x0130] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0136 A[Catch:{ Exception -> 0x016a }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x013e A[Catch:{ Exception -> 0x016a }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0142 A[Catch:{ Exception -> 0x016a }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0163 A[Catch:{ Exception -> 0x016a }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0164 A[Catch:{ Exception -> 0x016a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static byte[] a(boolean r16, byte[] r17, char[] r18, java.lang.String r19, byte[] r20) throws org.bouncycastle.openssl.PEMException {
        /*
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            org.bouncycastle.crypto.paddings.d r5 = new org.bouncycastle.crypto.paddings.d
            r5.<init>()
            java.lang.String r6 = "-CFB"
            boolean r6 = r3.endsWith(r6)
            java.lang.String r7 = "CFB"
            r8 = 0
            java.lang.String r9 = "CBC"
            if (r6 == 0) goto L_0x001f
            r6 = r7
            r5 = r8
            goto L_0x0020
        L_0x001f:
            r6 = r9
        L_0x0020:
            java.lang.String r10 = "-ECB"
            boolean r10 = r3.endsWith(r10)
            java.lang.String r11 = "DES-EDE3"
            java.lang.String r12 = "DES-EDE"
            if (r10 != 0) goto L_0x003b
            boolean r10 = r12.equals(r3)
            if (r10 != 0) goto L_0x003b
            boolean r10 = r11.equals(r3)
            if (r10 == 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r10 = r4
            goto L_0x003e
        L_0x003b:
            java.lang.String r6 = "ECB"
            r10 = r8
        L_0x003e:
            java.lang.String r13 = "-OFB"
            boolean r13 = r3.endsWith(r13)
            java.lang.String r14 = "OFB"
            if (r13 == 0) goto L_0x004a
            r6 = r14
            goto L_0x004b
        L_0x004a:
            r8 = r5
        L_0x004b:
            boolean r5 = r3.startsWith(r12)
            r12 = 0
            r13 = 8
            if (r5 == 0) goto L_0x0067
            boolean r3 = r3.startsWith(r11)
            r3 = r3 ^ 1
            r5 = 24
            org.bouncycastle.crypto.params.n1 r2 = d(r2, r5, r4, r3)
            org.bouncycastle.crypto.engines.t r3 = new org.bouncycastle.crypto.engines.t
            r3.<init>()
            goto L_0x00ff
        L_0x0067:
            java.lang.String r5 = "DES-"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x007a
            org.bouncycastle.crypto.params.n1 r2 = c(r2, r13, r4)
            org.bouncycastle.crypto.engines.s r3 = new org.bouncycastle.crypto.engines.s
            r3.<init>()
            goto L_0x00ff
        L_0x007a:
            java.lang.String r5 = "BF-"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x008f
            r3 = 16
            org.bouncycastle.crypto.params.n1 r2 = c(r2, r3, r4)
            org.bouncycastle.crypto.engines.i r3 = new org.bouncycastle.crypto.engines.i
            r3.<init>()
            goto L_0x00ff
        L_0x008f:
            java.lang.String r5 = "RC2-"
            boolean r5 = r3.startsWith(r5)
            r11 = 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x00c6
            java.lang.String r5 = "RC2-40-"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x00a4
            r11 = 40
            goto L_0x00ae
        L_0x00a4:
            java.lang.String r5 = "RC2-64-"
            boolean r3 = r3.startsWith(r5)
            if (r3 == 0) goto L_0x00ae
            r11 = 64
        L_0x00ae:
            org.bouncycastle.crypto.params.a2 r3 = new org.bouncycastle.crypto.params.a2
            int r5 = r11 / 8
            org.bouncycastle.crypto.params.n1 r2 = c(r2, r5, r4)
            byte[] r2 = r2.a()
            r3.<init>(r2, r11)
            org.bouncycastle.crypto.engines.o0 r2 = new org.bouncycastle.crypto.engines.o0
            r2.<init>()
            r15 = r3
            r3 = r2
            r2 = r15
            goto L_0x00ff
        L_0x00c6:
            java.lang.String r5 = "AES-"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x018a
            int r5 = r4.length
            if (r5 <= r13) goto L_0x00d7
            byte[] r5 = new byte[r13]
            java.lang.System.arraycopy(r4, r12, r5, r12, r13)
            r4 = r5
        L_0x00d7:
            java.lang.String r5 = "AES-128-"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x00e0
            goto L_0x00f5
        L_0x00e0:
            java.lang.String r5 = "AES-192-"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x00eb
            r11 = 192(0xc0, float:2.69E-43)
            goto L_0x00f5
        L_0x00eb:
            java.lang.String r5 = "AES-256-"
            boolean r5 = r3.startsWith(r5)
            if (r5 == 0) goto L_0x0173
            r11 = 256(0x100, float:3.59E-43)
        L_0x00f5:
            int r11 = r11 / r13
            org.bouncycastle.crypto.params.n1 r2 = c(r2, r11, r4)
            org.bouncycastle.crypto.engines.a r3 = new org.bouncycastle.crypto.engines.a
            r3.<init>()
        L_0x00ff:
            boolean r4 = r6.equals(r9)
            if (r4 == 0) goto L_0x010c
            org.bouncycastle.crypto.modes.c r4 = new org.bouncycastle.crypto.modes.c
            r4.<init>(r3)
        L_0x010a:
            r3 = r4
            goto L_0x012e
        L_0x010c:
            boolean r4 = r6.equals(r7)
            if (r4 == 0) goto L_0x011d
            org.bouncycastle.crypto.modes.e r4 = new org.bouncycastle.crypto.modes.e
            int r5 = r3.getBlockSize()
            int r5 = r5 * r13
            r4.<init>(r3, r5)
            goto L_0x010a
        L_0x011d:
            boolean r4 = r6.equals(r14)
            if (r4 == 0) goto L_0x012e
            org.bouncycastle.crypto.modes.x r4 = new org.bouncycastle.crypto.modes.x
            int r5 = r3.getBlockSize()
            int r5 = r5 * r13
            r4.<init>(r3, r5)
            goto L_0x010a
        L_0x012e:
            if (r8 != 0) goto L_0x0136
            org.bouncycastle.crypto.h r4 = new org.bouncycastle.crypto.h     // Catch:{ Exception -> 0x016a }
            r4.<init>(r3)     // Catch:{ Exception -> 0x016a }
            goto L_0x013b
        L_0x0136:
            org.bouncycastle.crypto.paddings.e r4 = new org.bouncycastle.crypto.paddings.e     // Catch:{ Exception -> 0x016a }
            r4.<init>(r3, r8)     // Catch:{ Exception -> 0x016a }
        L_0x013b:
            r6 = r4
            if (r10 != 0) goto L_0x0142
            r6.f(r0, r2)     // Catch:{ Exception -> 0x016a }
            goto L_0x014a
        L_0x0142:
            org.bouncycastle.crypto.params.v1 r3 = new org.bouncycastle.crypto.params.v1     // Catch:{ Exception -> 0x016a }
            r3.<init>(r2, r10)     // Catch:{ Exception -> 0x016a }
            r6.f(r0, r3)     // Catch:{ Exception -> 0x016a }
        L_0x014a:
            int r0 = r1.length     // Catch:{ Exception -> 0x016a }
            int r7 = r6.c(r0)     // Catch:{ Exception -> 0x016a }
            byte[] r8 = new byte[r7]     // Catch:{ Exception -> 0x016a }
            r2 = 0
            int r3 = r1.length     // Catch:{ Exception -> 0x016a }
            r5 = 0
            r0 = r6
            r1 = r17
            r4 = r8
            int r0 = r0.h(r1, r2, r3, r4, r5)     // Catch:{ Exception -> 0x016a }
            int r1 = r6.a(r8, r0)     // Catch:{ Exception -> 0x016a }
            int r0 = r0 + r1
            if (r0 != r7) goto L_0x0164
            return r8
        L_0x0164:
            byte[] r1 = new byte[r0]     // Catch:{ Exception -> 0x016a }
            java.lang.System.arraycopy(r8, r12, r1, r12, r0)     // Catch:{ Exception -> 0x016a }
            return r1
        L_0x016a:
            r0 = move-exception
            org.bouncycastle.openssl.EncryptionException r1 = new org.bouncycastle.openssl.EncryptionException
            java.lang.String r2 = "exception using cipher - please check password and data."
            r1.<init>(r2, r0)
            throw r1
        L_0x0173:
            org.bouncycastle.openssl.EncryptionException r0 = new org.bouncycastle.openssl.EncryptionException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "unknown AES encryption with private key: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x018a:
            org.bouncycastle.openssl.EncryptionException r0 = new org.bouncycastle.openssl.EncryptionException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "unknown encryption with private key: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.openssl.bc.b.a(boolean, byte[], char[], java.lang.String, byte[]):byte[]");
    }

    public static n1 b(String str, char[] cArr, byte[] bArr, int i10) {
        j0 j0Var = new j0(new c0());
        j0Var.j(org.bouncycastle.crypto.c0.b(cArr), bArr, i10);
        return (n1) j0Var.e(e(str));
    }

    private static n1 c(char[] cArr, int i10, byte[] bArr) throws PEMException {
        return d(cArr, i10, bArr, false);
    }

    private static n1 d(char[] cArr, int i10, byte[] bArr, boolean z10) throws PEMException {
        g0 g0Var = new g0();
        g0Var.j(org.bouncycastle.crypto.c0.b(cArr), bArr, 1);
        n1 n1Var = (n1) g0Var.e(i10 * 8);
        if (!z10 || n1Var.a().length != 24) {
            return n1Var;
        }
        byte[] a10 = n1Var.a();
        System.arraycopy(a10, 0, a10, 16, 8);
        return new n1(a10);
    }

    static int e(String str) {
        Map map = f100889a;
        if (map.containsKey(str)) {
            return ((Integer) map.get(str)).intValue();
        }
        throw new IllegalStateException("no key size for algorithm: " + str);
    }

    public static boolean f(y yVar) {
        return yVar.d0().startsWith(s.M7.d0());
    }

    static boolean g(y yVar) {
        return f100890b.contains(yVar);
    }

    static boolean h(y yVar) {
        return f100891c.contains(yVar);
    }
}
