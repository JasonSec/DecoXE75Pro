package org.bouncycastle.asn1.x509;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.map.device.token.MAPCookie;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.Strings;

public class w1 extends w {
    public static final y A;
    public static final y B;
    public static final y C;
    public static final y D;
    public static final y E;
    public static final y F;
    public static final y G;
    public static final y H = new y("2.5.4.54");
    public static final y I;
    public static final y J;
    public static final y K;
    public static final y L;
    public static final y M;
    public static final y P;
    public static final y Q;
    public static final y S;
    public static boolean W = false;
    public static final Hashtable X;
    public static final Hashtable Y;
    public static final Hashtable Z;

    /* renamed from: b1  reason: collision with root package name */
    public static final Hashtable f97591b1;

    /* renamed from: h  reason: collision with root package name */
    public static final y f97592h;

    /* renamed from: i  reason: collision with root package name */
    public static final y f97593i;

    /* renamed from: i1  reason: collision with root package name */
    public static final Hashtable f97594i1;

    /* renamed from: j  reason: collision with root package name */
    public static final y f97595j;

    /* renamed from: k  reason: collision with root package name */
    public static final y f97596k;

    /* renamed from: l  reason: collision with root package name */
    public static final y f97597l;

    /* renamed from: m  reason: collision with root package name */
    public static final y f97598m;

    /* renamed from: n  reason: collision with root package name */
    public static final y f97599n;

    /* renamed from: o  reason: collision with root package name */
    public static final y f97600o;

    /* renamed from: p  reason: collision with root package name */
    public static final y f97601p;

    /* renamed from: q  reason: collision with root package name */
    public static final y f97602q;

    /* renamed from: r  reason: collision with root package name */
    public static final y f97603r;

    /* renamed from: s  reason: collision with root package name */
    public static final y f97604s;

    /* renamed from: t  reason: collision with root package name */
    public static final y f97605t;

    /* renamed from: u  reason: collision with root package name */
    public static final y f97606u;

    /* renamed from: v  reason: collision with root package name */
    public static final y f97607v;

    /* renamed from: v1  reason: collision with root package name */
    public static final Hashtable f97608v1;

    /* renamed from: w  reason: collision with root package name */
    public static final y f97609w;

    /* renamed from: x  reason: collision with root package name */
    public static final y f97610x;

    /* renamed from: x1  reason: collision with root package name */
    private static final Boolean f97611x1 = new Boolean(true);

    /* renamed from: y  reason: collision with root package name */
    public static final y f97612y;

    /* renamed from: y1  reason: collision with root package name */
    private static final Boolean f97613y1 = new Boolean(false);

    /* renamed from: z  reason: collision with root package name */
    public static final y f97614z;

    /* renamed from: a  reason: collision with root package name */
    private x1 f97615a;

    /* renamed from: b  reason: collision with root package name */
    private Vector f97616b;

    /* renamed from: c  reason: collision with root package name */
    private Vector f97617c;

    /* renamed from: d  reason: collision with root package name */
    private Vector f97618d;

    /* renamed from: e  reason: collision with root package name */
    private f0 f97619e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f97620f;

    /* renamed from: g  reason: collision with root package name */
    private int f97621g;

    static {
        y yVar = new y("2.5.4.6");
        f97592h = yVar;
        y yVar2 = new y("2.5.4.10");
        f97593i = yVar2;
        y yVar3 = new y("2.5.4.11");
        f97595j = yVar3;
        y yVar4 = new y("2.5.4.12");
        f97596k = yVar4;
        y yVar5 = new y("2.5.4.3");
        f97597l = yVar5;
        y yVar6 = new y("2.5.4.5");
        f97598m = yVar6;
        y yVar7 = new y("2.5.4.9");
        f97599n = yVar7;
        f97600o = yVar6;
        y yVar8 = new y("2.5.4.7");
        f97601p = yVar8;
        y yVar9 = new y("2.5.4.8");
        f97602q = yVar9;
        y yVar10 = new y("2.5.4.4");
        f97603r = yVar10;
        y yVar11 = new y("2.5.4.42");
        f97604s = yVar11;
        y yVar12 = new y("2.5.4.43");
        f97605t = yVar12;
        y yVar13 = new y("2.5.4.44");
        f97606u = yVar13;
        y yVar14 = new y("2.5.4.45");
        f97607v = yVar14;
        y yVar15 = new y("2.5.4.15");
        f97609w = yVar15;
        y yVar16 = yVar15;
        y yVar17 = new y("2.5.4.17");
        f97610x = yVar17;
        y yVar18 = yVar17;
        y yVar19 = new y("2.5.4.46");
        f97612y = yVar19;
        y yVar20 = yVar19;
        y yVar21 = new y("2.5.4.65");
        f97614z = yVar21;
        y yVar22 = yVar21;
        y yVar23 = new y("1.3.6.1.5.5.7.9.1");
        A = yVar23;
        y yVar24 = yVar23;
        y yVar25 = new y("1.3.6.1.5.5.7.9.2");
        B = yVar25;
        y yVar26 = yVar25;
        y yVar27 = new y("1.3.6.1.5.5.7.9.3");
        C = yVar27;
        y yVar28 = yVar27;
        y yVar29 = new y("1.3.6.1.5.5.7.9.4");
        D = yVar29;
        y yVar30 = yVar29;
        y yVar31 = new y("1.3.6.1.5.5.7.9.5");
        E = yVar31;
        y yVar32 = yVar31;
        y yVar33 = new y("1.3.36.8.3.14");
        F = yVar33;
        y yVar34 = yVar33;
        y yVar35 = new y("2.5.4.16");
        G = yVar35;
        y yVar36 = yVar35;
        y yVar37 = z1.f97684g8;
        I = yVar37;
        y yVar38 = z1.f97685h8;
        J = yVar38;
        y yVar39 = yVar38;
        y yVar40 = s.Z5;
        K = yVar40;
        y yVar41 = yVar37;
        y yVar42 = s.f96793a6;
        L = yVar42;
        y yVar43 = yVar14;
        y yVar44 = s.f96811g6;
        M = yVar44;
        P = yVar40;
        y yVar45 = yVar42;
        y yVar46 = yVar44;
        y yVar47 = new y("0.9.2342.19200300.100.1.25");
        Q = yVar47;
        y yVar48 = yVar13;
        y yVar49 = new y("0.9.2342.19200300.100.1.1");
        S = yVar49;
        Hashtable hashtable = new Hashtable();
        X = hashtable;
        y yVar50 = yVar12;
        Hashtable hashtable2 = new Hashtable();
        Y = hashtable2;
        Hashtable hashtable3 = hashtable2;
        Hashtable hashtable4 = new Hashtable();
        Z = hashtable4;
        Hashtable hashtable5 = hashtable4;
        Hashtable hashtable6 = new Hashtable();
        f97591b1 = hashtable6;
        f97594i1 = hashtable;
        f97608v1 = hashtable6;
        y yVar51 = yVar11;
        hashtable.put(yVar, "C");
        hashtable.put(yVar2, "O");
        hashtable.put(yVar4, ExifInterface.GPS_DIRECTION_TRUE);
        hashtable.put(yVar3, "OU");
        y yVar52 = yVar4;
        hashtable.put(yVar5, "CN");
        hashtable.put(yVar8, "L");
        Object obj = "L";
        hashtable.put(yVar9, "ST");
        hashtable.put(yVar6, "SERIALNUMBER");
        hashtable.put(yVar40, ExifInterface.LONGITUDE_EAST);
        hashtable.put(yVar47, "DC");
        hashtable.put(yVar49, "UID");
        y yVar53 = yVar6;
        hashtable.put(yVar7, "STREET");
        y yVar54 = yVar49;
        hashtable.put(yVar10, "SURNAME");
        y yVar55 = yVar10;
        hashtable.put(yVar51, "GIVENNAME");
        hashtable.put(yVar50, "INITIALS");
        hashtable.put(yVar48, "GENERATION");
        hashtable.put(yVar46, "unstructuredAddress");
        hashtable.put(yVar45, "unstructuredName");
        hashtable.put(yVar43, "UniqueIdentifier");
        hashtable.put(yVar20, "DN");
        hashtable.put(yVar22, "Pseudonym");
        hashtable.put(yVar36, "PostalAddress");
        hashtable.put(yVar34, "NameAtBirth");
        hashtable.put(yVar30, "CountryOfCitizenship");
        hashtable.put(yVar32, "CountryOfResidence");
        hashtable.put(yVar28, "Gender");
        hashtable.put(yVar26, "PlaceOfBirth");
        hashtable.put(yVar24, "DateOfBirth");
        hashtable.put(yVar18, "PostalCode");
        hashtable.put(yVar16, "BusinessCategory");
        hashtable.put(yVar41, "TelephoneNumber");
        hashtable.put(yVar39, MAPCookie.KEY_NAME);
        Hashtable hashtable7 = hashtable3;
        hashtable7.put(yVar, "C");
        y yVar56 = yVar2;
        hashtable7.put(yVar56, "O");
        hashtable7.put(yVar3, "OU");
        Object obj2 = "CN";
        hashtable7.put(yVar5, obj2);
        y yVar57 = yVar5;
        hashtable7.put(yVar8, obj);
        Object obj3 = "ST";
        hashtable7.put(yVar9, obj3);
        hashtable7.put(yVar7, "STREET");
        hashtable7.put(yVar47, "DC");
        y yVar58 = yVar54;
        hashtable7.put(yVar58, "UID");
        Hashtable hashtable8 = hashtable5;
        hashtable8.put(yVar, "C");
        hashtable8.put(yVar56, "O");
        hashtable8.put(yVar3, "OU");
        y yVar59 = yVar57;
        hashtable8.put(yVar59, obj2);
        hashtable8.put(yVar8, obj);
        hashtable8.put(yVar9, obj3);
        hashtable8.put(yVar7, "STREET");
        Hashtable hashtable9 = hashtable6;
        hashtable9.put("c", yVar);
        hashtable9.put("o", yVar56);
        hashtable9.put("t", yVar52);
        hashtable9.put("ou", yVar3);
        hashtable9.put("cn", yVar59);
        hashtable9.put("l", yVar8);
        hashtable9.put("st", yVar9);
        y yVar60 = yVar53;
        hashtable9.put("sn", yVar60);
        hashtable9.put("serialnumber", yVar60);
        hashtable9.put("street", yVar7);
        y yVar61 = yVar40;
        hashtable9.put("emailaddress", yVar61);
        hashtable9.put("dc", yVar47);
        hashtable9.put("e", yVar61);
        hashtable9.put("uid", yVar58);
        hashtable9.put("surname", yVar55);
        hashtable9.put("givenname", yVar51);
        hashtable9.put("initials", yVar50);
        hashtable9.put("generation", yVar48);
        hashtable9.put("unstructuredaddress", yVar46);
        hashtable9.put("unstructuredname", yVar45);
        hashtable9.put("uniqueidentifier", yVar43);
        hashtable9.put("dn", yVar20);
        hashtable9.put("pseudonym", yVar22);
        hashtable9.put("postaladdress", yVar36);
        hashtable9.put("nameofbirth", yVar34);
        hashtable9.put("countryofcitizenship", yVar30);
        hashtable9.put("countryofresidence", yVar32);
        hashtable9.put("gender", yVar28);
        hashtable9.put("placeofbirth", yVar26);
        hashtable9.put("dateofbirth", yVar24);
        hashtable9.put("postalcode", yVar18);
        hashtable9.put("businesscategory", yVar16);
        hashtable9.put("telephonenumber", yVar41);
        hashtable9.put("name", yVar39);
    }

    protected w1() {
        this.f97615a = null;
        this.f97616b = new Vector();
        this.f97617c = new Vector();
        this.f97618d = new Vector();
    }

    public w1(String str) {
        this(W, f97591b1, str);
    }

    public w1(String str, x1 x1Var) {
        this(W, f97591b1, str, x1Var);
    }

    public w1(Hashtable hashtable) {
        this((Vector) null, hashtable);
    }

    public w1(Vector vector, Hashtable hashtable) {
        this(vector, hashtable, (x1) new s1());
    }

    public w1(Vector vector, Hashtable hashtable, x1 x1Var) {
        this.f97615a = null;
        this.f97616b = new Vector();
        this.f97617c = new Vector();
        this.f97618d = new Vector();
        this.f97615a = x1Var;
        int i10 = 0;
        if (vector != null) {
            for (int i11 = 0; i11 != vector.size(); i11++) {
                this.f97616b.addElement(vector.elementAt(i11));
                this.f97618d.addElement(f97613y1);
            }
        } else {
            Enumeration keys = hashtable.keys();
            while (keys.hasMoreElements()) {
                this.f97616b.addElement(keys.nextElement());
                this.f97618d.addElement(f97613y1);
            }
        }
        while (i10 != this.f97616b.size()) {
            y yVar = (y) this.f97616b.elementAt(i10);
            if (hashtable.get(yVar) != null) {
                this.f97617c.addElement(hashtable.get(yVar));
                i10++;
            } else {
                throw new IllegalArgumentException("No attribute for object id - " + yVar.d0() + " - passed to distinguished name");
            }
        }
    }

    public w1(Vector vector, Vector vector2) {
        this(vector, vector2, (x1) new s1());
    }

    public w1(Vector vector, Vector vector2, x1 x1Var) {
        this.f97615a = null;
        this.f97616b = new Vector();
        this.f97617c = new Vector();
        this.f97618d = new Vector();
        this.f97615a = x1Var;
        if (vector.size() == vector2.size()) {
            for (int i10 = 0; i10 < vector.size(); i10++) {
                this.f97616b.addElement(vector.elementAt(i10));
                this.f97617c.addElement(vector2.elementAt(i10));
                this.f97618d.addElement(f97613y1);
            }
            return;
        }
        throw new IllegalArgumentException("oids vector must be same length as values.");
    }

    public w1(f0 f0Var) {
        Vector vector;
        this.f97615a = null;
        this.f97616b = new Vector();
        this.f97617c = new Vector();
        this.f97618d = new Vector();
        this.f97619e = f0Var;
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            h0 Z2 = h0.Z(((h) d02.nextElement()).o());
            int i10 = 0;
            while (true) {
                if (i10 < Z2.size()) {
                    f0 a02 = f0.a0(Z2.b0(i10).o());
                    if (a02.size() == 2) {
                        this.f97616b.addElement(y.e0(a02.c0(0)));
                        h c02 = a02.c0(1);
                        if (!(c02 instanceof k0) || (c02 instanceof s0)) {
                            try {
                                this.f97617c.addElement("#" + L(org.bouncycastle.util.encoders.h.h(c02.o().G(j.f96487a))));
                            } catch (IOException unused) {
                                throw new IllegalArgumentException("cannot encode value");
                            }
                        } else {
                            String string = ((k0) c02).getString();
                            if (string.length() <= 0 || string.charAt(0) != '#') {
                                vector = this.f97617c;
                            } else {
                                vector = this.f97617c;
                                string = "\\" + string;
                            }
                            vector.addElement(string);
                        }
                        this.f97618d.addElement(i10 != 0 ? f97611x1 : f97613y1);
                        i10++;
                    } else {
                        throw new IllegalArgumentException("badly sized pair");
                    }
                }
            }
        }
    }

    public w1(boolean z10, String str) {
        this(z10, f97591b1, str);
    }

    public w1(boolean z10, String str, x1 x1Var) {
        this(z10, f97591b1, str, x1Var);
    }

    public w1(boolean z10, Hashtable hashtable, String str) {
        this(z10, hashtable, str, new s1());
    }

    public w1(boolean z10, Hashtable hashtable, String str, x1 x1Var) {
        this.f97615a = null;
        this.f97616b = new Vector();
        this.f97617c = new Vector();
        this.f97618d = new Vector();
        this.f97615a = x1Var;
        y1 y1Var = new y1(str);
        while (y1Var.a()) {
            String b10 = y1Var.b();
            if (b10.indexOf(43) > 0) {
                y1 y1Var2 = new y1(b10, '+');
                String b11 = y1Var2.b();
                Boolean bool = f97613y1;
                while (true) {
                    J(hashtable, b11, bool);
                    if (!y1Var2.a()) {
                        break;
                    }
                    b11 = y1Var2.b();
                    bool = f97611x1;
                }
            } else {
                J(hashtable, b10, f97613y1);
            }
        }
        if (z10) {
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            Vector vector3 = new Vector();
            int i10 = 1;
            for (int i11 = 0; i11 < this.f97616b.size(); i11++) {
                if (((Boolean) this.f97618d.elementAt(i11)).booleanValue()) {
                    vector.insertElementAt(this.f97616b.elementAt(i11), i10);
                    vector2.insertElementAt(this.f97617c.elementAt(i11), i10);
                    vector3.insertElementAt(this.f97618d.elementAt(i11), i10);
                    i10++;
                } else {
                    vector.insertElementAt(this.f97616b.elementAt(i11), 0);
                    vector2.insertElementAt(this.f97617c.elementAt(i11), 0);
                    vector3.insertElementAt(this.f97618d.elementAt(i11), 0);
                    i10 = 1;
                }
            }
            this.f97616b = vector;
            this.f97617c = vector2;
            this.f97618d = vector3;
        }
    }

    private void J(Hashtable hashtable, String str, Boolean bool) {
        y1 y1Var = new y1(str, '=');
        String b10 = y1Var.b();
        if (y1Var.a()) {
            String b11 = y1Var.b();
            this.f97616b.addElement(S(b10, hashtable));
            this.f97617c.addElement(e0(b11));
            this.f97618d.addElement(bool);
            return;
        }
        throw new IllegalArgumentException("badly formatted directory string");
    }

    private void K(StringBuffer stringBuffer, Hashtable hashtable, y yVar, String str) {
        int i10;
        String str2 = (String) hashtable.get(yVar);
        if (str2 == null) {
            str2 = yVar.d0();
        }
        stringBuffer.append(str2);
        stringBuffer.append('=');
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
            length += 2;
        }
        while (i10 < length2 && stringBuffer.charAt(i10) == ' ') {
            stringBuffer.insert(i10, "\\");
            length = i10 + 2;
            length2++;
        }
        while (true) {
            length2--;
            if (length2 > i10 && stringBuffer.charAt(length2) == ' ') {
                stringBuffer.insert(length2, '\\');
            }
        }
        while (i10 <= length2) {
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
            length2++;
        }
    }

    private String L(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & 255);
        }
        return new String(cArr);
    }

    private String Q(String str) {
        String k10 = Strings.k(str.trim());
        if (k10.length() <= 0 || k10.charAt(0) != '#') {
            return k10;
        }
        c0 T = T(k10);
        return T instanceof k0 ? Strings.k(((k0) T).getString().trim()) : k10;
    }

    private y S(String str, Hashtable hashtable) {
        String trim = str.trim();
        if (Strings.o(trim).startsWith("OID.")) {
            return new y(trim.substring(4));
        }
        if (trim.charAt(0) >= '0' && trim.charAt(0) <= '9') {
            return new y(trim);
        }
        y yVar = (y) hashtable.get(Strings.k(trim));
        if (yVar != null) {
            return yVar;
        }
        throw new IllegalArgumentException("Unknown object id - " + trim + " - passed to distinguished name");
    }

    private c0 T(String str) {
        try {
            return c0.V(org.bouncycastle.util.encoders.h.e(str, 1, str.length() - 1));
        } catch (IOException e10) {
            throw new IllegalStateException("unknown encoding in name: " + e10);
        }
    }

    private boolean W(String str, String str2) {
        String Q2 = Q(str);
        String Q3 = Q(str2);
        return Q2.equals(Q3) || c0(Q2).equals(c0(Q3));
    }

    public static w1 X(Object obj) {
        if (obj instanceof w1) {
            return (w1) obj;
        }
        if (obj instanceof d) {
            return new w1(f0.a0(((d) obj).o()));
        }
        if (obj != null) {
            return new w1(f0.a0(obj));
        }
        return null;
    }

    public static w1 Y(n0 n0Var, boolean z10) {
        return X(f0.b0(n0Var, z10));
    }

    private String c0(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char charAt = str.charAt(0);
            stringBuffer.append(charAt);
            int i10 = 1;
            while (i10 < str.length()) {
                char charAt2 = str.charAt(i10);
                if (charAt != ' ' || charAt2 != ' ') {
                    stringBuffer.append(charAt2);
                }
                i10++;
                charAt = charAt2;
            }
        }
        return stringBuffer.toString();
    }

    private String e0(String str) {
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
        while (i10 != charArray.length) {
            char c10 = charArray[i10];
            if (c10 != ' ') {
                z12 = true;
            }
            if (c10 == '\"') {
                if (!z10) {
                    z11 = !z11;
                    z10 = false;
                    i10++;
                }
            } else if (c10 == '\\' && !z10 && !z11) {
                i11 = stringBuffer.length();
                z10 = true;
                i10++;
            } else if (c10 == ' ' && !z10 && !z12) {
                i10++;
            }
            stringBuffer.append(c10);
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

    public boolean V(Object obj, boolean z10) {
        if (!z10) {
            return equals(obj);
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w1) && !(obj instanceof f0)) {
            return false;
        }
        if (o().T(((h) obj).o())) {
            return true;
        }
        try {
            w1 X2 = X(obj);
            int size = this.f97616b.size();
            if (size != X2.f97616b.size()) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (!((y) this.f97616b.elementAt(i10)).T((y) X2.f97616b.elementAt(i10)) || !W((String) this.f97617c.elementAt(i10), (String) X2.f97617c.elementAt(i10))) {
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public Vector Z() {
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f97616b.size(); i10++) {
            vector.addElement(this.f97616b.elementAt(i10));
        }
        return vector;
    }

    public Vector a0() {
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f97617c.size(); i10++) {
            vector.addElement(this.f97617c.elementAt(i10));
        }
        return vector;
    }

    public Vector b0(y yVar) {
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f97617c.size(); i10++) {
            if (this.f97616b.elementAt(i10).equals(yVar)) {
                String str = (String) this.f97617c.elementAt(i10);
                if (str.length() > 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
                    str = str.substring(1);
                }
                vector.addElement(str);
            }
        }
        return vector;
    }

    public String d0(boolean z10, Hashtable hashtable) {
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        StringBuffer stringBuffer2 = null;
        for (int i10 = 0; i10 < this.f97616b.size(); i10++) {
            if (((Boolean) this.f97618d.elementAt(i10)).booleanValue()) {
                stringBuffer2.append('+');
                K(stringBuffer2, hashtable, (y) this.f97616b.elementAt(i10), (String) this.f97617c.elementAt(i10));
            } else {
                stringBuffer2 = new StringBuffer();
                K(stringBuffer2, hashtable, (y) this.f97616b.elementAt(i10), (String) this.f97617c.elementAt(i10));
                vector.addElement(stringBuffer2);
            }
        }
        boolean z11 = true;
        if (z10) {
            for (int size = vector.size() - 1; size >= 0; size--) {
                if (z11) {
                    z11 = false;
                } else {
                    stringBuffer.append(StringUtil.COMMA);
                }
                stringBuffer.append(vector.elementAt(size).toString());
            }
        } else {
            for (int i11 = 0; i11 < vector.size(); i11++) {
                if (z11) {
                    z11 = false;
                } else {
                    stringBuffer.append(StringUtil.COMMA);
                }
                stringBuffer.append(vector.elementAt(i11).toString());
            }
        }
        return stringBuffer.toString();
    }

    public boolean equals(Object obj) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w1) && !(obj instanceof f0)) {
            return false;
        }
        if (o().T(((h) obj).o())) {
            return true;
        }
        try {
            w1 X2 = X(obj);
            int size = this.f97616b.size();
            if (size != X2.f97616b.size()) {
                return false;
            }
            boolean[] zArr = new boolean[size];
            if (this.f97616b.elementAt(0).equals(X2.f97616b.elementAt(0))) {
                i10 = 1;
                i11 = size;
                i12 = 0;
            } else {
                i12 = size - 1;
                i11 = -1;
                i10 = -1;
            }
            while (i12 != i11) {
                y yVar = (y) this.f97616b.elementAt(i12);
                String str = (String) this.f97617c.elementAt(i12);
                int i13 = 0;
                while (true) {
                    if (i13 >= size) {
                        z10 = false;
                        break;
                    } else if (!zArr[i13] && yVar.T((y) X2.f97616b.elementAt(i13)) && W(str, (String) X2.f97617c.elementAt(i13))) {
                        zArr[i13] = true;
                        z10 = true;
                        break;
                    } else {
                        i13++;
                    }
                }
                if (!z10) {
                    return false;
                }
                i12 += i10;
            }
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public int hashCode() {
        if (this.f97620f) {
            return this.f97621g;
        }
        this.f97620f = true;
        for (int i10 = 0; i10 != this.f97616b.size(); i10++) {
            String c02 = c0(Q((String) this.f97617c.elementAt(i10)));
            int hashCode = this.f97621g ^ this.f97616b.elementAt(i10).hashCode();
            this.f97621g = hashCode;
            this.f97621g = c02.hashCode() ^ hashCode;
        }
        return this.f97621g;
    }

    public c0 o() {
        j2 j2Var;
        if (this.f97619e == null) {
            i iVar = new i();
            i iVar2 = new i();
            y yVar = null;
            int i10 = 0;
            while (i10 != this.f97616b.size()) {
                i iVar3 = new i(2);
                y yVar2 = (y) this.f97616b.elementAt(i10);
                iVar3.a(yVar2);
                iVar3.a(this.f97615a.c(yVar2, (String) this.f97617c.elementAt(i10)));
                if (yVar == null || ((Boolean) this.f97618d.elementAt(i10)).booleanValue()) {
                    j2Var = new j2(iVar3);
                } else {
                    iVar.a(new l2(iVar2));
                    iVar2 = new i();
                    j2Var = new j2(iVar3);
                }
                iVar2.a(j2Var);
                i10++;
                yVar = yVar2;
            }
            iVar.a(new l2(iVar2));
            this.f97619e = new j2(iVar);
        }
        return this.f97619e;
    }

    public String toString() {
        return d0(W, X);
    }
}
