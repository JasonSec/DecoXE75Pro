package org.bouncycastle.crypto.generators;

import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import java.util.Set;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Strings;

public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f50395a = {c.f91088g1, c.f91089h1, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, a.f91201k2, a.f91202l2, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, a.f91198h2, 105, 106, 107, 108, 109, 110, 111, 112, c.f91092k1, c.f91093l1, c.f91094m1, c.f91095n1, c.f91096o1, 118, 119, 120, 121, 122, 48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57};

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f50396b = new byte[128];

    /* renamed from: c  reason: collision with root package name */
    private static final String f50397c = "2y";

    /* renamed from: d  reason: collision with root package name */
    private static final Set<String> f50398d;

    static {
        HashSet hashSet = new HashSet();
        f50398d = hashSet;
        hashSet.add("2");
        hashSet.add("2x");
        hashSet.add("2a");
        hashSet.add(f50397c);
        hashSet.add("2b");
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = f50396b;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = f50395a;
            if (i10 < bArr2.length) {
                f50396b[bArr2[i10]] = (byte) i10;
                i10++;
            } else {
                return;
            }
        }
    }

    private f0() {
    }

    public static boolean a(String str, byte[] bArr) {
        if (bArr != null) {
            return e(str, org.bouncycastle.util.a.p(bArr));
        }
        throw new IllegalArgumentException("Missing password.");
    }

    public static boolean b(String str, char[] cArr) {
        if (cArr != null) {
            return e(str, Strings.n(cArr));
        }
        throw new IllegalArgumentException("Missing password.");
    }

    private static String c(String str, byte[] bArr, byte[] bArr2, int i10) {
        String str2;
        if (f50398d.contains(str)) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append('$');
            sb2.append(str);
            sb2.append('$');
            if (i10 < 10) {
                str2 = "0" + i10;
            } else {
                str2 = Integer.toString(i10);
            }
            sb2.append(str2);
            sb2.append('$');
            g(sb2, bArr2);
            g(sb2, b.e(bArr, bArr2, i10));
            return sb2.toString();
        }
        throw new IllegalArgumentException("Version " + str + " is not accepted by this implementation.");
    }

    private static byte[] d(String str) {
        char[] charArray = str.toCharArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16);
        if (charArray.length == 22) {
            for (char c10 : charArray) {
                if (c10 > 'z' || c10 < '.' || (c10 > '9' && c10 < 'A')) {
                    throw new IllegalArgumentException("Salt string contains invalid character: " + c10);
                }
            }
            char[] cArr = new char[24];
            System.arraycopy(charArray, 0, cArr, 0, charArray.length);
            for (int i10 = 0; i10 < 24; i10 += 4) {
                byte[] bArr = f50396b;
                byte b10 = bArr[cArr[i10]];
                byte b11 = bArr[cArr[i10 + 1]];
                byte b12 = bArr[cArr[i10 + 2]];
                byte b13 = bArr[cArr[i10 + 3]];
                byteArrayOutputStream.write((b10 << 2) | (b11 >> 4));
                byteArrayOutputStream.write((b11 << 4) | (b12 >> 2));
                byteArrayOutputStream.write(b13 | (b12 << 6));
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArr2 = new byte[16];
            System.arraycopy(byteArray, 0, bArr2, 0, 16);
            return bArr2;
        }
        throw new DataLengthException("Invalid base64 salt length: " + charArray.length + " , 22 required.");
    }

    private static boolean e(String str, byte[] bArr) {
        String str2;
        if (str == null) {
            throw new IllegalArgumentException("Missing bcryptString.");
        } else if (str.charAt(1) == '2') {
            int length = str.length();
            if (length == 60 || (length == 59 && str.charAt(2) == '$')) {
                int i10 = 3;
                if (str.charAt(2) == '$') {
                    if (!(str.charAt(0) == '$' && str.charAt(5) == '$')) {
                        throw new IllegalArgumentException("Invalid Bcrypt String format.");
                    }
                } else if (!(str.charAt(0) == '$' && str.charAt(3) == '$' && str.charAt(6) == '$')) {
                    throw new IllegalArgumentException("Invalid Bcrypt String format.");
                }
                if (str.charAt(2) == '$') {
                    str2 = str.substring(1, 2);
                } else {
                    str2 = str.substring(1, 3);
                    i10 = 4;
                }
                if (f50398d.contains(str2)) {
                    String substring = str.substring(i10, i10 + 2);
                    try {
                        int parseInt = Integer.parseInt(substring);
                        if (parseInt >= 4 && parseInt <= 31) {
                            return Strings.b(str, f(str2, bArr, d(str.substring(str.lastIndexOf(36) + 1, length - 31)), parseInt));
                        }
                        throw new IllegalArgumentException("Invalid cost factor: " + parseInt + ", 4 < cost < 31 expected.");
                    } catch (NumberFormatException unused) {
                        throw new IllegalArgumentException("Invalid cost factor: " + substring);
                    }
                } else {
                    throw new IllegalArgumentException("Bcrypt version '" + str2 + "' is not supported by this implementation");
                }
            } else {
                throw new DataLengthException("Bcrypt String length: " + length + ", 60 required.");
            }
        } else {
            throw new IllegalArgumentException("not a Bcrypt string");
        }
    }

    private static String f(String str, byte[] bArr, byte[] bArr2, int i10) {
        if (!f50398d.contains(str)) {
            throw new IllegalArgumentException("Version " + str + " is not accepted by this implementation.");
        } else if (bArr2 == null) {
            throw new IllegalArgumentException("Salt required.");
        } else if (bArr2.length != 16) {
            throw new DataLengthException("16 byte salt required: " + bArr2.length);
        } else if (i10 < 4 || i10 > 31) {
            throw new IllegalArgumentException("Invalid cost factor.");
        } else {
            int i11 = 72;
            if (bArr.length < 72) {
                i11 = bArr.length + 1;
            }
            byte[] bArr3 = new byte[i11];
            if (i11 > bArr.length) {
                i11 = bArr.length;
            }
            System.arraycopy(bArr, 0, bArr3, 0, i11);
            org.bouncycastle.util.a.d0(bArr, (byte) 0);
            String c10 = c(str, bArr3, bArr2, i10);
            org.bouncycastle.util.a.d0(bArr3, (byte) 0);
            return c10;
        }
    }

    private static void g(StringBuilder sb2, byte[] bArr) {
        boolean z10;
        if (bArr.length == 24 || bArr.length == 16) {
            if (bArr.length == 16) {
                byte[] bArr2 = new byte[18];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                bArr = bArr2;
                z10 = true;
            } else {
                bArr[bArr.length - 1] = 0;
                z10 = false;
            }
            int length = bArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                byte b10 = bArr[i10] & 255;
                byte b11 = bArr[i10 + 1] & 255;
                byte b12 = bArr[i10 + 2] & 255;
                byte[] bArr3 = f50395a;
                sb2.append((char) bArr3[(b10 >>> 2) & 63]);
                sb2.append((char) bArr3[((b10 << 4) | (b11 >>> 4)) & 63]);
                sb2.append((char) bArr3[((b11 << 2) | (b12 >>> 6)) & 63]);
                sb2.append((char) bArr3[b12 & 63]);
            }
            int length2 = sb2.length();
            sb2.setLength(z10 ? length2 - 2 : length2 - 1);
            return;
        }
        throw new DataLengthException("Invalid length: " + bArr.length + ", 24 for key or 16 for salt expected");
    }

    public static String h(String str, byte[] bArr, byte[] bArr2, int i10) {
        if (bArr != null) {
            return f(str, org.bouncycastle.util.a.p(bArr), bArr2, i10);
        }
        throw new IllegalArgumentException("Password required.");
    }

    public static String i(String str, char[] cArr, byte[] bArr, int i10) {
        if (cArr != null) {
            return f(str, Strings.n(cArr), bArr, i10);
        }
        throw new IllegalArgumentException("Password required.");
    }

    public static String j(byte[] bArr, byte[] bArr2, int i10) {
        return h(f50397c, bArr, bArr2, i10);
    }

    public static String k(char[] cArr, byte[] bArr, int i10) {
        return i(f50397c, cArr, bArr, i10);
    }
}
