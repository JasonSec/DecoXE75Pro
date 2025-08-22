package org.bouncycastle.asn1.x500.style;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.x500.a;
import org.bouncycastle.asn1.x500.c;
import org.bouncycastle.asn1.x500.e;
import org.bouncycastle.asn1.x500.f;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.Strings;

public class d {
    public static void a(StringBuffer stringBuffer, c cVar, Hashtable hashtable) {
        if (cVar.T()) {
            a[] S = cVar.S();
            boolean z10 = true;
            for (int i10 = 0; i10 != S.length; i10++) {
                if (z10) {
                    z10 = false;
                } else {
                    stringBuffer.append('+');
                }
                b(stringBuffer, S[i10], hashtable);
            }
        } else if (cVar.L() != null) {
            b(stringBuffer, cVar.L(), hashtable);
        }
    }

    public static void b(StringBuffer stringBuffer, a aVar, Hashtable hashtable) {
        String str = (String) hashtable.get(aVar.K());
        if (str == null) {
            str = aVar.K().d0();
        }
        stringBuffer.append(str);
        stringBuffer.append('=');
        stringBuffer.append(r(aVar.L()));
    }

    private static boolean c(a aVar, a aVar2) {
        if (aVar == aVar2) {
            return true;
        }
        return aVar != null && aVar2 != null && aVar.K().T(aVar2.K()) && d(aVar.L()).equals(d(aVar2.L()));
    }

    public static String d(h hVar) {
        return e(r(hVar));
    }

    public static String e(String str) {
        int i10 = 0;
        if (str.length() > 0 && str.charAt(0) == '#') {
            c0 h10 = h(str);
            if (h10 instanceof k0) {
                str = ((k0) h10).getString();
            }
        }
        String k10 = Strings.k(str);
        int length = k10.length();
        if (length < 2) {
            return k10;
        }
        int i11 = length - 1;
        while (i10 < i11 && k10.charAt(i10) == '\\' && k10.charAt(i10 + 1) == ' ') {
            i10 += 2;
        }
        int i12 = i10 + 1;
        int i13 = i11;
        while (i13 > i12 && k10.charAt(i13 - 1) == '\\' && k10.charAt(i13) == ' ') {
            i13 -= 2;
        }
        if (i10 > 0 || i13 < i11) {
            k10 = k10.substring(i10, i13 + 1);
        }
        return m(k10);
    }

    private static int f(char c10) {
        if ('0' <= c10 && c10 <= '9') {
            return c10 - '0';
        }
        return (('a' > c10 || c10 > 'f') ? c10 - 'A' : c10 - 'a') + 10;
    }

    public static y g(String str, Hashtable hashtable) {
        if (Strings.o(str).startsWith("OID.")) {
            return new y(str.substring(4));
        }
        if (str.charAt(0) >= '0' && str.charAt(0) <= '9') {
            return new y(str);
        }
        y yVar = (y) hashtable.get(Strings.k(str));
        if (yVar != null) {
            return yVar;
        }
        throw new IllegalArgumentException("Unknown object id - " + str + " - passed to distinguished name");
    }

    private static c0 h(String str) {
        try {
            return c0.V(org.bouncycastle.util.encoders.h.e(str, 1, str.length() - 1));
        } catch (IOException e10) {
            throw new IllegalStateException("unknown encoding in name: " + e10);
        }
    }

    public static String[] i(y yVar, Hashtable hashtable) {
        Enumeration elements = hashtable.elements();
        int i10 = 0;
        int i11 = 0;
        while (elements.hasMoreElements()) {
            if (yVar.equals(elements.nextElement())) {
                i11++;
            }
        }
        String[] strArr = new String[i11];
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            if (yVar.equals(hashtable.get(str))) {
                strArr[i10] = str;
                i10++;
            }
        }
        return strArr;
    }

    private static boolean j(char c10) {
        return ('0' <= c10 && c10 <= '9') || ('a' <= c10 && c10 <= 'f') || ('A' <= c10 && c10 <= 'F');
    }

    public static boolean k(c cVar, c cVar2) {
        if (cVar.size() != cVar2.size()) {
            return false;
        }
        a[] S = cVar.S();
        a[] S2 = cVar2.S();
        if (S.length != S2.length) {
            return false;
        }
        for (int i10 = 0; i10 != S.length; i10++) {
            if (!c(S[i10], S2[i10])) {
                return false;
            }
        }
        return true;
    }

    public static c[] l(String str, f fVar) {
        f fVar2 = new f(str);
        e eVar = new e(fVar);
        while (fVar2.a()) {
            String b10 = fVar2.b();
            if (b10.indexOf(43) > 0) {
                f fVar3 = new f(b10, '+');
                f fVar4 = new f(fVar3.b(), '=');
                String b11 = fVar4.b();
                if (fVar4.a()) {
                    String b12 = fVar4.b();
                    y c10 = fVar.c(b11.trim());
                    if (fVar3.a()) {
                        Vector vector = new Vector();
                        Vector vector2 = new Vector();
                        while (true) {
                            vector.addElement(c10);
                            vector2.addElement(p(b12));
                            if (!fVar3.a()) {
                                eVar.a(n(vector), o(vector2));
                                break;
                            }
                            f fVar5 = new f(fVar3.b(), '=');
                            String b13 = fVar5.b();
                            if (fVar5.a()) {
                                b12 = fVar5.b();
                                c10 = fVar.c(b13.trim());
                            } else {
                                throw new IllegalArgumentException("badly formatted directory string");
                            }
                        }
                    } else {
                        eVar.d(c10, p(b12));
                    }
                } else {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
            } else {
                f fVar6 = new f(b10, '=');
                String b14 = fVar6.b();
                if (fVar6.a()) {
                    eVar.d(fVar.c(b14.trim()), p(fVar6.b()));
                } else {
                    throw new IllegalArgumentException("badly formatted directory string");
                }
            }
        }
        return eVar.g().T();
    }

    public static String m(String str) {
        if (str.indexOf("  ") < 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char charAt = str.charAt(0);
        stringBuffer.append(charAt);
        for (int i10 = 1; i10 < str.length(); i10++) {
            char charAt2 = str.charAt(i10);
            if (charAt != ' ' || charAt2 != ' ') {
                stringBuffer.append(charAt2);
                charAt = charAt2;
            }
        }
        return stringBuffer.toString();
    }

    private static y[] n(Vector vector) {
        int size = vector.size();
        y[] yVarArr = new y[size];
        for (int i10 = 0; i10 != size; i10++) {
            yVarArr[i10] = (y) vector.elementAt(i10);
        }
        return yVarArr;
    }

    private static String[] o(Vector vector) {
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 != size; i10++) {
            strArr[i10] = (String) vector.elementAt(i10);
        }
        return strArr;
    }

    private static String p(String str) {
        int i10;
        if (str.length() == 0 || (str.indexOf(92) < 0 && str.indexOf(34) < 0)) {
            return str.trim();
        }
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer(str.length());
        if (charArray[0] == '\\' && charArray[1] == '#') {
            stringBuffer.append("\\#");
            i10 = 2;
        } else {
            i10 = 0;
        }
        boolean z10 = false;
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        char c10 = 0;
        while (i10 != charArray.length) {
            char c11 = charArray[i10];
            if (c11 != ' ') {
                z12 = true;
            }
            if (c11 == '\"') {
                if (!z10) {
                    z11 = !z11;
                }
                stringBuffer.append(c11);
            } else if (c11 == '\\' && !z10 && !z11) {
                i11 = stringBuffer.length();
                z10 = true;
                i10++;
            } else if (c11 != ' ' || z10 || z12) {
                if (z10 && j(c11)) {
                    if (c10 != 0) {
                        stringBuffer.append((char) ((f(c10) * 16) + f(c11)));
                        z10 = false;
                        c10 = 0;
                    } else {
                        c10 = c11;
                    }
                    i10++;
                }
                stringBuffer.append(c11);
            } else {
                i10++;
            }
            z10 = false;
            i10++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.charAt(stringBuffer.length() - 1) == ' ' && i11 != stringBuffer.length() - 1) {
                stringBuffer.setLength(stringBuffer.length() - 1);
            }
        }
        return stringBuffer.toString();
    }

    public static h q(String str, int i10) throws IOException {
        int length = (str.length() - i10) / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 != length; i11++) {
            int i12 = (i11 * 2) + i10;
            char charAt = str.charAt(i12);
            bArr[i11] = (byte) (f(str.charAt(i12 + 1)) | (f(charAt) << 4));
        }
        return c0.V(bArr);
    }

    public static String r(h hVar) {
        int i10;
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 0;
        if (!(hVar instanceof k0) || (hVar instanceof s0)) {
            try {
                stringBuffer.append('#');
                stringBuffer.append(org.bouncycastle.util.encoders.h.j(hVar.o().G(j.f96487a)));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String string = ((k0) hVar).getString();
            if (string.length() > 0 && string.charAt(0) == '#') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(string);
        }
        int length = stringBuffer.length();
        int i12 = 2;
        if (!(stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#')) {
            i12 = 0;
        }
        while (i10 != length) {
            char charAt = stringBuffer.charAt(i10);
            if (!(charAt == '\"' || charAt == '\\' || charAt == '+' || charAt == ',')) {
                switch (charAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        i10++;
                        continue;
                }
            }
            stringBuffer.insert(i10, "\\");
            i10 += 2;
            length++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.length() > i11 && stringBuffer.charAt(i11) == ' ') {
                stringBuffer.insert(i11, "\\");
                i11 += 2;
            }
        }
        int length2 = stringBuffer.length() - 1;
        while (length2 >= 0 && stringBuffer.charAt(length2) == ' ') {
            stringBuffer.insert(length2, '\\');
            length2--;
        }
        return stringBuffer.toString();
    }
}
