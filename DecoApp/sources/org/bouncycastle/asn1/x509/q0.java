package org.bouncycastle.asn1.x509;

import com.alibaba.android.arouter.utils.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.x500.c;
import org.bouncycastle.asn1.x500.style.d;
import org.bouncycastle.asn1.x500.style.e;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import org.bouncycastle.util.j;

public class q0 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    private Set f97456a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private Set f97457b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private Set f97458c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private Set f97459d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private Set f97460e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private Set f97461f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    private Set f97462g;

    /* renamed from: h  reason: collision with root package name */
    private Set f97463h;

    /* renamed from: i  reason: collision with root package name */
    private Set f97464i;

    /* renamed from: j  reason: collision with root package name */
    private Set f97465j;

    /* renamed from: k  reason: collision with root package name */
    private Set f97466k;

    /* renamed from: l  reason: collision with root package name */
    private Set f97467l;

    private byte[][] A(byte[] bArr, byte[] bArr2) {
        int length = bArr.length / 2;
        byte[] bArr3 = new byte[length];
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr, 0, bArr3, 0, length);
        System.arraycopy(bArr, length, bArr4, 0, length);
        byte[] bArr5 = new byte[length];
        byte[] bArr6 = new byte[length];
        System.arraycopy(bArr2, 0, bArr5, 0, length);
        System.arraycopy(bArr2, length, bArr6, 0, length);
        return new byte[][]{bArr3, bArr4, bArr5, bArr6};
    }

    private String B(b0 b0Var) {
        return r.Z(b0Var.Q()).getString();
    }

    private int C(Collection collection) {
        int i10 = 0;
        if (collection == null) {
            return 0;
        }
        for (Object next : collection) {
            i10 += next instanceof byte[] ? a.s0((byte[]) next) : next.hashCode();
        }
        return i10;
    }

    private Set D(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            f0 a02 = f0.a0(((e0) it2.next()).J().Q().o());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    f0 f0Var = (f0) it3.next();
                    if (h0(a02, f0Var)) {
                        hashSet.add(a02);
                    } else if (h0(f0Var, a02)) {
                        hashSet.add(f0Var);
                    }
                }
            } else if (a02 != null) {
                hashSet.add(a02);
            }
        }
        return hashSet;
    }

    private Set E(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            String B = B(((e0) it2.next()).J());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (i0(str, B)) {
                        hashSet.add(str);
                    } else if (i0(B, str)) {
                        hashSet.add(B);
                    }
                }
            } else if (B != null) {
                hashSet.add(B);
            }
        }
        return hashSet;
    }

    private Set F(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            String B = B(((e0) it2.next()).J());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    G(B, (String) it3.next(), hashSet);
                }
            } else if (B != null) {
                hashSet.add(B);
            }
        }
        return hashSet;
    }

    private void G(String str, String str2, Set set) {
        if (str.indexOf(64) != -1) {
            String substring = str.substring(str.indexOf(64) + 1);
            if (str2.indexOf(64) != -1) {
                if (!str.equalsIgnoreCase(str2)) {
                    return;
                }
            } else if (str2.startsWith(b.f17338h)) {
                if (!i0(substring, str2)) {
                    return;
                }
            } else if (!substring.equalsIgnoreCase(str2)) {
                return;
            }
        } else {
            if (str.startsWith(b.f17338h)) {
                if (str2.indexOf(64) != -1) {
                    if (!i0(str2.substring(str.indexOf(64) + 1), str)) {
                        return;
                    }
                } else if (str2.startsWith(b.f17338h)) {
                    if (!i0(str, str2) && !str.equalsIgnoreCase(str2)) {
                        if (!i0(str2, str)) {
                            return;
                        }
                    }
                } else if (!i0(str2, str)) {
                    return;
                }
            } else if (str2.indexOf(64) != -1) {
                if (!str2.substring(str2.indexOf(64) + 1).equalsIgnoreCase(str)) {
                    return;
                }
            } else if (str2.startsWith(b.f17338h)) {
                if (!i0(str, str2)) {
                    return;
                }
            } else if (!str.equalsIgnoreCase(str2)) {
                return;
            }
            set.add(str2);
            return;
        }
        set.add(str);
    }

    private Set H(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            byte[] b02 = z.Z(((e0) it2.next()).J().Q()).b0();
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    hashSet.addAll(I((byte[]) it3.next(), b02));
                }
            } else if (b02 != null) {
                hashSet.add(b02);
            }
        }
        return hashSet;
    }

    private Set I(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return Collections.EMPTY_SET;
        }
        byte[][] A = A(bArr, bArr2);
        byte[] bArr3 = A[0];
        byte[] bArr4 = A[1];
        byte[] bArr5 = A[2];
        byte[] bArr6 = A[3];
        byte[][] S = S(bArr3, bArr4, bArr5, bArr6);
        return w(Q(S[0], S[2]), R(S[1], S[3])) == 1 ? Collections.EMPTY_SET : Collections.singleton(N(T(S[0], S[2]), T(bArr4, bArr6)));
    }

    private Set J(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            p0 J = p0.J(((e0) it2.next()).J().Q());
            if (set != null) {
                for (Object J2 : set) {
                    K(J, p0.J(J2), hashSet);
                }
            } else if (J != null) {
                hashSet.add(J);
            }
        }
        return hashSet;
    }

    private void K(p0 p0Var, p0 p0Var2, Set set) {
        if (p0Var.equals(p0Var2)) {
            set.add(p0Var);
        }
    }

    private Set L(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            String B = B(((e0) it2.next()).J());
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    M((String) it3.next(), B, hashSet);
                }
            } else if (B != null) {
                hashSet.add(B);
            }
        }
        return hashSet;
    }

    private void M(String str, String str2, Set set) {
        if (str.indexOf(64) != -1) {
            String substring = str.substring(str.indexOf(64) + 1);
            if (str2.indexOf(64) != -1) {
                if (!str.equalsIgnoreCase(str2)) {
                    return;
                }
            } else if (str2.startsWith(b.f17338h)) {
                if (!i0(substring, str2)) {
                    return;
                }
            } else if (!substring.equalsIgnoreCase(str2)) {
                return;
            }
        } else {
            if (str.startsWith(b.f17338h)) {
                if (str2.indexOf(64) != -1) {
                    if (!i0(str2.substring(str.indexOf(64) + 1), str)) {
                        return;
                    }
                } else if (str2.startsWith(b.f17338h)) {
                    if (!i0(str, str2) && !str.equalsIgnoreCase(str2)) {
                        if (!i0(str2, str)) {
                            return;
                        }
                    }
                } else if (!i0(str2, str)) {
                    return;
                }
            } else if (str2.indexOf(64) != -1) {
                if (!str2.substring(str2.indexOf(64) + 1).equalsIgnoreCase(str)) {
                    return;
                }
            } else if (str2.startsWith(b.f17338h)) {
                if (!i0(str, str2)) {
                    return;
                }
            } else if (!str.equalsIgnoreCase(str2)) {
                return;
            }
            set.add(str2);
            return;
        }
        set.add(str);
    }

    private byte[] N(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[(length * 2)];
        System.arraycopy(bArr, 0, bArr3, 0, length);
        System.arraycopy(bArr2, 0, bArr3, length, length);
        return bArr3;
    }

    private boolean O(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length / 2) {
            return false;
        }
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, length, bArr3, 0, length);
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr4[i10] = (byte) (bArr2[i10] & bArr3[i10]);
            bArr5[i10] = (byte) (bArr[i10] & bArr3[i10]);
        }
        return a.g(bArr4, bArr5);
    }

    private boolean P(String str, String str2) {
        String z10 = z(str);
        return !str2.startsWith(b.f17338h) ? z10.equalsIgnoreCase(str2) : i0(z10, str2);
    }

    private static byte[] Q(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if ((bArr[i10] & 65535) > (65535 & bArr2[i10])) {
                return bArr;
            }
        }
        return bArr2;
    }

    private static byte[] R(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if ((bArr[i10] & 65535) < (65535 & bArr2[i10])) {
                return bArr;
            }
        }
        return bArr2;
    }

    private byte[][] S(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int length = bArr.length;
        byte[] bArr5 = new byte[length];
        byte[] bArr6 = new byte[length];
        byte[] bArr7 = new byte[length];
        byte[] bArr8 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr5[i10] = (byte) (bArr[i10] & bArr2[i10]);
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            bArr6[i10] = (byte) ((b10 & b11) | (~b11));
            bArr7[i10] = (byte) (bArr3[i10] & bArr4[i10]);
            byte b12 = bArr3[i10];
            byte b13 = bArr4[i10];
            bArr8[i10] = (byte) ((b12 & b13) | (~b13));
        }
        return new byte[][]{bArr5, bArr6, bArr7, bArr8};
    }

    private static byte[] T(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] | bArr2[i10]);
        }
        return bArr3;
    }

    private boolean U(p0 p0Var, p0 p0Var2) {
        return p0Var2.equals(p0Var);
    }

    private String V(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            if (sb2.length() > 0) {
                sb2.append(b.f17338h);
            }
            sb2.append(Integer.toString(bArr[i10] & 255));
        }
        sb2.append(com.tplink.tpm5.component.more.wan.b.K);
        boolean z10 = true;
        for (int length = bArr.length / 2; length < bArr.length; length++) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(b.f17338h);
            }
            sb2.append(Integer.toString(bArr[length] & 255));
        }
        return sb2.toString();
    }

    private String W(Set set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (sb2.length() > 1) {
                sb2.append(AppInfo.f17638o);
            }
            sb2.append(V((byte[]) it2.next()));
        }
        sb2.append("]");
        return sb2.toString();
    }

    private String X(Set set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (Object J : set) {
            if (sb2.length() > 1) {
                sb2.append(AppInfo.f17638o);
            }
            p0 J2 = p0.J(J);
            sb2.append(J2.K().d0());
            sb2.append(":");
            try {
                sb2.append(h.j(J2.L().o().getEncoded()));
            } catch (IOException e10) {
                sb2.append(e10.toString());
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    private Set Y(Set set, f0 f0Var) {
        if (!set.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (Object a02 : set) {
                f0 a03 = f0.a0(a02);
                if (h0(f0Var, a03)) {
                    hashSet.add(a03);
                } else {
                    if (!h0(a03, f0Var)) {
                        hashSet.add(a03);
                    }
                    hashSet.add(f0Var);
                }
            }
            return hashSet;
        } else if (f0Var == null) {
            return set;
        } else {
            set.add(f0Var);
            return set;
        }
    }

    private Set Z(Set set, String str) {
        if (!set.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (!i0(str2, str)) {
                    boolean i02 = i0(str, str2);
                    hashSet.add(str2);
                    if (i02) {
                    }
                }
                hashSet.add(str);
            }
            return hashSet;
        } else if (str == null) {
            return set;
        } else {
            set.add(str);
            return set;
        }
    }

    private Set a0(Set set, String str) {
        if (!set.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                b0((String) it2.next(), str, hashSet);
            }
            return hashSet;
        } else if (str == null) {
            return set;
        } else {
            set.add(str);
            return set;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0052, code lost:
        if (i0(r6.substring(r5.indexOf(64) + 1), r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006c, code lost:
        if (i0(r6, r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0073, code lost:
        if (i0(r6, r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008a, code lost:
        if (r6.substring(r5.indexOf(64) + 1).equalsIgnoreCase(r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0097, code lost:
        if (i0(r5, r6) != false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x009e, code lost:
        if (r5.equalsIgnoreCase(r6) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001f, code lost:
        if (r5.equalsIgnoreCase(r6) != false) goto L_0x00a0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b0(java.lang.String r5, java.lang.String r6, java.util.Set r7) {
        /*
            r4 = this;
            r0 = 64
            int r1 = r5.indexOf(r0)
            java.lang.String r2 = "."
            r3 = -1
            if (r1 == r3) goto L_0x0038
            int r1 = r5.indexOf(r0)
            int r1 = r1 + 1
            java.lang.String r1 = r5.substring(r1)
            int r0 = r6.indexOf(r0)
            if (r0 == r3) goto L_0x0023
            boolean r0 = r5.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x0023:
            boolean r0 = r6.startsWith(r2)
            if (r0 == 0) goto L_0x0031
            boolean r0 = r4.i0(r1, r6)
            if (r0 == 0) goto L_0x00a4
            goto L_0x0099
        L_0x0031:
            boolean r0 = r1.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x00a4
            goto L_0x0099
        L_0x0038:
            boolean r1 = r5.startsWith(r2)
            if (r1 == 0) goto L_0x0076
            int r1 = r6.indexOf(r0)
            if (r1 == r3) goto L_0x0055
            int r0 = r5.indexOf(r0)
            int r0 = r0 + 1
            java.lang.String r0 = r6.substring(r0)
            boolean r0 = r4.i0(r0, r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x0055:
            boolean r0 = r6.startsWith(r2)
            if (r0 == 0) goto L_0x006f
            boolean r0 = r4.i0(r5, r6)
            if (r0 != 0) goto L_0x00a7
            boolean r0 = r5.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x0068
            goto L_0x00a7
        L_0x0068:
            boolean r0 = r4.i0(r6, r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x006f:
            boolean r0 = r4.i0(r6, r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x0076:
            int r1 = r6.indexOf(r0)
            if (r1 == r3) goto L_0x008d
            int r0 = r5.indexOf(r0)
            int r0 = r0 + 1
            java.lang.String r0 = r6.substring(r0)
            boolean r0 = r0.equalsIgnoreCase(r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x008d:
            boolean r0 = r6.startsWith(r2)
            if (r0 == 0) goto L_0x009a
            boolean r0 = r4.i0(r5, r6)
            if (r0 == 0) goto L_0x00a4
        L_0x0099:
            goto L_0x00a7
        L_0x009a:
            boolean r0 = r5.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x00a4
        L_0x00a0:
            r7.add(r5)
            goto L_0x00aa
        L_0x00a4:
            r7.add(r5)
        L_0x00a7:
            r7.add(r6)
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.q0.b0(java.lang.String, java.lang.String, java.util.Set):void");
    }

    private Set c0(Set set, byte[] bArr) {
        if (!set.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                hashSet.addAll(d0((byte[]) it2.next(), bArr));
            }
            return hashSet;
        } else if (bArr == null) {
            return set;
        } else {
            set.add(bArr);
            return set;
        }
    }

    private Set d0(byte[] bArr, byte[] bArr2) {
        HashSet hashSet = new HashSet();
        boolean g10 = a.g(bArr, bArr2);
        hashSet.add(bArr);
        if (!g10) {
            hashSet.add(bArr2);
        }
        return hashSet;
    }

    private Set e0(Set set, p0 p0Var) {
        HashSet hashSet;
        if (set == null) {
            hashSet = new HashSet();
        }
        hashSet.add(p0Var);
        return hashSet;
    }

    private Set f0(Set set, String str) {
        if (!set.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                g0((String) it2.next(), str, hashSet);
            }
            return hashSet;
        } else if (str == null) {
            return set;
        } else {
            set.add(str);
            return set;
        }
    }

    private final void g(StringBuilder sb2, String str) {
        sb2.append(str);
        sb2.append(Strings.e());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0052, code lost:
        if (i0(r6.substring(r5.indexOf(64) + 1), r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006c, code lost:
        if (i0(r6, r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0073, code lost:
        if (i0(r6, r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008a, code lost:
        if (r6.substring(r5.indexOf(64) + 1).equalsIgnoreCase(r5) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0097, code lost:
        if (i0(r5, r6) != false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x009e, code lost:
        if (r5.equalsIgnoreCase(r6) != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001f, code lost:
        if (r5.equalsIgnoreCase(r6) != false) goto L_0x00a0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g0(java.lang.String r5, java.lang.String r6, java.util.Set r7) {
        /*
            r4 = this;
            r0 = 64
            int r1 = r5.indexOf(r0)
            java.lang.String r2 = "."
            r3 = -1
            if (r1 == r3) goto L_0x0038
            int r1 = r5.indexOf(r0)
            int r1 = r1 + 1
            java.lang.String r1 = r5.substring(r1)
            int r0 = r6.indexOf(r0)
            if (r0 == r3) goto L_0x0023
            boolean r0 = r5.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x0023:
            boolean r0 = r6.startsWith(r2)
            if (r0 == 0) goto L_0x0031
            boolean r0 = r4.i0(r1, r6)
            if (r0 == 0) goto L_0x00a4
            goto L_0x0099
        L_0x0031:
            boolean r0 = r1.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x00a4
            goto L_0x0099
        L_0x0038:
            boolean r1 = r5.startsWith(r2)
            if (r1 == 0) goto L_0x0076
            int r1 = r6.indexOf(r0)
            if (r1 == r3) goto L_0x0055
            int r0 = r5.indexOf(r0)
            int r0 = r0 + 1
            java.lang.String r0 = r6.substring(r0)
            boolean r0 = r4.i0(r0, r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x0055:
            boolean r0 = r6.startsWith(r2)
            if (r0 == 0) goto L_0x006f
            boolean r0 = r4.i0(r5, r6)
            if (r0 != 0) goto L_0x00a7
            boolean r0 = r5.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x0068
            goto L_0x00a7
        L_0x0068:
            boolean r0 = r4.i0(r6, r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x006f:
            boolean r0 = r4.i0(r6, r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x0076:
            int r1 = r6.indexOf(r0)
            if (r1 == r3) goto L_0x008d
            int r0 = r5.indexOf(r0)
            int r0 = r0 + 1
            java.lang.String r0 = r6.substring(r0)
            boolean r0 = r0.equalsIgnoreCase(r5)
            if (r0 == 0) goto L_0x00a4
            goto L_0x00a0
        L_0x008d:
            boolean r0 = r6.startsWith(r2)
            if (r0 == 0) goto L_0x009a
            boolean r0 = r4.i0(r5, r6)
            if (r0 == 0) goto L_0x00a4
        L_0x0099:
            goto L_0x00a7
        L_0x009a:
            boolean r0 = r5.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x00a4
        L_0x00a0:
            r7.add(r5)
            goto L_0x00aa
        L_0x00a4:
            r7.add(r5)
        L_0x00a7:
            r7.add(r6)
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.q0.g0(java.lang.String, java.lang.String, java.util.Set):void");
    }

    private void h(Set set, f0 f0Var) throws NameConstraintValidatorException {
        if (!set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (h0(f0Var, (f0) it2.next())) {
                    throw new NameConstraintValidatorException("Subject distinguished name is from an excluded subtree");
                }
            }
        }
    }

    private static boolean h0(f0 f0Var, f0 f0Var2) {
        if (f0Var2.size() < 1 || f0Var2.size() > f0Var.size()) {
            return false;
        }
        c Q = c.Q(f0Var2.c0(0));
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= f0Var.size()) {
                i10 = i11;
                break;
            } else if (d.k(Q, c.Q(f0Var.c0(i10)))) {
                break;
            } else {
                i11 = i10;
                i10++;
            }
        }
        if (f0Var2.size() > f0Var.size() - i10) {
            return false;
        }
        for (int i12 = 0; i12 < f0Var2.size(); i12++) {
            c Q2 = c.Q(f0Var2.c0(i12));
            c Q3 = c.Q(f0Var.c0(i10 + i12));
            if (Q2.size() != Q3.size() || !Q2.L().K().T(Q3.L().K())) {
                return false;
            }
            if (Q2.size() != 1 || !Q2.L().K().T(e.G)) {
                if (!d.k(Q2, Q3)) {
                    return false;
                }
            } else if (!Q3.L().L().toString().startsWith(Q2.L().L().toString())) {
                return false;
            }
        }
        return true;
    }

    private boolean i0(String str, String str2) {
        if (str2.startsWith(b.f17338h)) {
            str2 = str2.substring(1);
        }
        String[] g10 = Strings.g(str2, '.');
        String[] g11 = Strings.g(str, '.');
        if (g11.length <= g10.length) {
            return false;
        }
        int length = g11.length - g10.length;
        for (int i10 = -1; i10 < g10.length; i10++) {
            if (i10 == -1) {
                if (g11[i10 + length].equals("")) {
                    return false;
                }
            } else if (!g10[i10].equalsIgnoreCase(g11[i10 + length])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0011  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j(java.util.Set r3, java.lang.String r4) throws org.bouncycastle.asn1.x509.NameConstraintValidatorException {
        /*
            r2 = this;
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            java.util.Iterator r3 = r3.iterator()
        L_0x000b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x002c
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = r2.i0(r4, r0)
            if (r1 != 0) goto L_0x0024
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 != 0) goto L_0x0024
            goto L_0x000b
        L_0x0024:
            org.bouncycastle.asn1.x509.NameConstraintValidatorException r3 = new org.bouncycastle.asn1.x509.NameConstraintValidatorException
            java.lang.String r4 = "DNS is from an excluded subtree."
            r3.<init>(r4)
            throw r3
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.q0.j(java.util.Set, java.lang.String):void");
    }

    private void k(Set set, String str) throws NameConstraintValidatorException {
        if (!set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (x(str, (String) it2.next())) {
                    throw new NameConstraintValidatorException("Email address is from an excluded subtree.");
                }
            }
        }
    }

    private void l(Set set, byte[] bArr) throws NameConstraintValidatorException {
        if (!set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (O(bArr, (byte[]) it2.next())) {
                    throw new NameConstraintValidatorException("IP is from an excluded subtree.");
                }
            }
        }
    }

    private void m(Set set, p0 p0Var) throws NameConstraintValidatorException {
        if (!set.isEmpty()) {
            for (Object J : set) {
                if (U(p0Var, p0.J(J))) {
                    throw new NameConstraintValidatorException("OtherName is from an excluded subtree.");
                }
            }
        }
    }

    private void n(Set set, String str) throws NameConstraintValidatorException {
        if (!set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (P(str, (String) it2.next())) {
                    throw new NameConstraintValidatorException("URI is from an excluded subtree.");
                }
            }
        }
    }

    private void o(Set set, f0 f0Var) throws NameConstraintValidatorException {
        if (set != null) {
            if (!set.isEmpty() || f0Var.size() != 0) {
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    if (h0(f0Var, (f0) it2.next())) {
                        return;
                    }
                }
                throw new NameConstraintValidatorException("Subject distinguished name is not from a permitted subtree");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:5:0x000d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void q(java.util.Set r4, java.lang.String r5) throws org.bouncycastle.asn1.x509.NameConstraintValidatorException {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            java.util.Iterator r0 = r4.iterator()
        L_0x0007:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0020
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r3.i0(r5, r1)
            if (r2 != 0) goto L_0x001f
            boolean r1 = r5.equalsIgnoreCase(r1)
            if (r1 == 0) goto L_0x0007
        L_0x001f:
            return
        L_0x0020:
            int r5 = r5.length()
            if (r5 != 0) goto L_0x002d
            int r4 = r4.size()
            if (r4 != 0) goto L_0x002d
            return
        L_0x002d:
            org.bouncycastle.asn1.x509.NameConstraintValidatorException r4 = new org.bouncycastle.asn1.x509.NameConstraintValidatorException
            java.lang.String r5 = "DNS is not from a permitted subtree."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x509.q0.q(java.util.Set, java.lang.String):void");
    }

    private void r(Set set, String str) throws NameConstraintValidatorException {
        if (set != null) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (x(str, (String) it2.next())) {
                    return;
                }
            }
            if (str.length() != 0 || set.size() != 0) {
                throw new NameConstraintValidatorException("Subject email address is not from a permitted subtree.");
            }
        }
    }

    private void s(Set set, byte[] bArr) throws NameConstraintValidatorException {
        if (set != null) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (O(bArr, (byte[]) it2.next())) {
                    return;
                }
            }
            if (bArr.length != 0 || set.size() != 0) {
                throw new NameConstraintValidatorException("IP is not from a permitted subtree.");
            }
        }
    }

    private void t(Set set, p0 p0Var) throws NameConstraintValidatorException {
        if (set != null) {
            for (Object J : set) {
                if (U(p0Var, p0.J(J))) {
                    return;
                }
            }
            throw new NameConstraintValidatorException("Subject OtherName is not from a permitted subtree.");
        }
    }

    private void u(Set set, String str) throws NameConstraintValidatorException {
        if (set != null) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (P(str, (String) it2.next())) {
                    return;
                }
            }
            if (str.length() != 0 || set.size() != 0) {
                throw new NameConstraintValidatorException("URI is not from a permitted subtree.");
            }
        }
    }

    private boolean v(Collection collection, Collection collection2) {
        boolean z10;
        if (collection == collection2) {
            return true;
        }
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        for (Object next : collection) {
            Iterator it2 = collection2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (y(next, it2.next())) {
                        z10 = true;
                        continue;
                        break;
                    }
                } else {
                    z10 = false;
                    continue;
                    break;
                }
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    private static int w(byte[] bArr, byte[] bArr2) {
        if (a.g(bArr, bArr2)) {
            return 0;
        }
        return a.g(Q(bArr, bArr2), bArr) ? 1 : -1;
    }

    private boolean x(String str, String str2) {
        String substring = str.substring(str.indexOf(64) + 1);
        if (str2.indexOf(64) != -1) {
            return str.equalsIgnoreCase(str2) || substring.equalsIgnoreCase(str2.substring(1));
        }
        if (str2.charAt(0) != '.') {
            if (substring.equalsIgnoreCase(str2)) {
                return true;
            }
        } else if (i0(substring, str2)) {
            return true;
        }
    }

    private boolean y(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return (!(obj instanceof byte[]) || !(obj2 instanceof byte[])) ? obj.equals(obj2) : a.g((byte[]) obj, (byte[]) obj2);
    }

    private static String z(String str) {
        String substring = str.substring(str.indexOf(58) + 1);
        if (substring.indexOf("//") != -1) {
            substring = substring.substring(substring.indexOf("//") + 2);
        }
        if (substring.lastIndexOf(58) != -1) {
            substring = substring.substring(0, substring.lastIndexOf(58));
        }
        String substring2 = substring.substring(substring.indexOf(58) + 1);
        String substring3 = substring2.substring(substring2.indexOf(64) + 1);
        return substring3.indexOf(47) != -1 ? substring3.substring(0, substring3.indexOf(47)) : substring3;
    }

    public void a(b0 b0Var) throws NameConstraintValidatorException {
        int n10 = b0Var.n();
        if (n10 == 0) {
            t(this.f97467l, p0.J(b0Var.Q()));
        } else if (n10 == 1) {
            r(this.f97464i, B(b0Var));
        } else if (n10 == 2) {
            q(this.f97463h, B(b0Var));
        } else if (n10 == 4) {
            p(org.bouncycastle.asn1.x500.d.L(b0Var.Q()));
        } else if (n10 == 6) {
            u(this.f97465j, B(b0Var));
        } else if (n10 == 7) {
            s(this.f97466k, z.Z(b0Var.Q()).b0());
        }
    }

    public void b(e0 e0Var) {
        b0 J = e0Var.J();
        int n10 = J.n();
        if (n10 == 0) {
            this.f97461f = e0(this.f97461f, p0.J(J.Q()));
        } else if (n10 == 1) {
            this.f97458c = a0(this.f97458c, B(J));
        } else if (n10 == 2) {
            this.f97457b = Z(this.f97457b, B(J));
        } else if (n10 == 4) {
            this.f97456a = Y(this.f97456a, (f0) J.Q().o());
        } else if (n10 == 6) {
            this.f97459d = f0(this.f97459d, B(J));
        } else if (n10 == 7) {
            this.f97460e = c0(this.f97460e, z.Z(J.Q()).b0());
        } else {
            throw new IllegalStateException("Unknown tag encountered: " + J.n());
        }
    }

    public void c(e0 e0Var) {
        e(new e0[]{e0Var});
    }

    public void d(int i10) {
        if (i10 == 0) {
            this.f97467l = new HashSet();
        } else if (i10 == 1) {
            this.f97464i = new HashSet();
        } else if (i10 == 2) {
            this.f97463h = new HashSet();
        } else if (i10 == 4) {
            this.f97462g = new HashSet();
        } else if (i10 == 6) {
            this.f97465j = new HashSet();
        } else if (i10 == 7) {
            this.f97466k = new HashSet();
        } else {
            throw new IllegalStateException("Unknown tag encountered: " + i10);
        }
    }

    public void e(e0[] e0VarArr) {
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 != e0VarArr.length; i10++) {
            e0 e0Var = e0VarArr[i10];
            Integer g10 = j.g(e0Var.J().n());
            if (hashMap.get(g10) == null) {
                hashMap.put(g10, new HashSet());
            }
            ((Set) hashMap.get(g10)).add(e0Var);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if (intValue == 0) {
                this.f97467l = J(this.f97467l, (Set) entry.getValue());
            } else if (intValue == 1) {
                this.f97464i = F(this.f97464i, (Set) entry.getValue());
            } else if (intValue == 2) {
                this.f97463h = E(this.f97463h, (Set) entry.getValue());
            } else if (intValue == 4) {
                this.f97462g = D(this.f97462g, (Set) entry.getValue());
            } else if (intValue == 6) {
                this.f97465j = L(this.f97465j, (Set) entry.getValue());
            } else if (intValue == 7) {
                this.f97466k = H(this.f97466k, (Set) entry.getValue());
            } else {
                throw new IllegalStateException("Unknown tag encountered: " + intValue);
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return v(q0Var.f97456a, this.f97456a) && v(q0Var.f97457b, this.f97457b) && v(q0Var.f97458c, this.f97458c) && v(q0Var.f97460e, this.f97460e) && v(q0Var.f97459d, this.f97459d) && v(q0Var.f97461f, this.f97461f) && v(q0Var.f97462g, this.f97462g) && v(q0Var.f97463h, this.f97463h) && v(q0Var.f97464i, this.f97464i) && v(q0Var.f97466k, this.f97466k) && v(q0Var.f97465j, this.f97465j) && v(q0Var.f97467l, this.f97467l);
    }

    public void f(b0 b0Var) throws NameConstraintValidatorException {
        int n10 = b0Var.n();
        if (n10 == 0) {
            m(this.f97461f, p0.J(b0Var.Q()));
        } else if (n10 == 1) {
            k(this.f97458c, B(b0Var));
        } else if (n10 == 2) {
            j(this.f97457b, B(b0Var));
        } else if (n10 == 4) {
            i(org.bouncycastle.asn1.x500.d.L(b0Var.Q()));
        } else if (n10 == 6) {
            n(this.f97459d, B(b0Var));
        } else if (n10 == 7) {
            l(this.f97460e, z.Z(b0Var.Q()).b0());
        }
    }

    public int hashCode() {
        return C(this.f97456a) + C(this.f97457b) + C(this.f97458c) + C(this.f97460e) + C(this.f97459d) + C(this.f97461f) + C(this.f97462g) + C(this.f97463h) + C(this.f97464i) + C(this.f97466k) + C(this.f97465j) + C(this.f97467l);
    }

    public void i(org.bouncycastle.asn1.x500.d dVar) throws NameConstraintValidatorException {
        h(this.f97456a, f0.a0(dVar));
    }

    public void p(org.bouncycastle.asn1.x500.d dVar) throws NameConstraintValidatorException {
        o(this.f97462g, f0.a0(dVar.o()));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        g(sb2, "permitted:");
        if (this.f97462g != null) {
            g(sb2, "DN:");
            g(sb2, this.f97462g.toString());
        }
        if (this.f97463h != null) {
            g(sb2, "DNS:");
            g(sb2, this.f97463h.toString());
        }
        if (this.f97464i != null) {
            g(sb2, "Email:");
            g(sb2, this.f97464i.toString());
        }
        if (this.f97465j != null) {
            g(sb2, "URI:");
            g(sb2, this.f97465j.toString());
        }
        if (this.f97466k != null) {
            g(sb2, "IP:");
            g(sb2, W(this.f97466k));
        }
        if (this.f97467l != null) {
            g(sb2, "OtherName:");
            g(sb2, X(this.f97467l));
        }
        g(sb2, "excluded:");
        if (!this.f97456a.isEmpty()) {
            g(sb2, "DN:");
            g(sb2, this.f97456a.toString());
        }
        if (!this.f97457b.isEmpty()) {
            g(sb2, "DNS:");
            g(sb2, this.f97457b.toString());
        }
        if (!this.f97458c.isEmpty()) {
            g(sb2, "Email:");
            g(sb2, this.f97458c.toString());
        }
        if (!this.f97459d.isEmpty()) {
            g(sb2, "URI:");
            g(sb2, this.f97459d.toString());
        }
        if (!this.f97460e.isEmpty()) {
            g(sb2, "IP:");
            g(sb2, W(this.f97460e));
        }
        if (!this.f97461f.isEmpty()) {
            g(sb2, "OtherName:");
            g(sb2, X(this.f97461f));
        }
        return sb2.toString();
    }
}
