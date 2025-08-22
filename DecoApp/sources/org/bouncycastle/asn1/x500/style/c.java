package org.bouncycastle.asn1.x500.style;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.map.device.token.MAPCookie;
import io.netty.util.internal.StringUtil;
import java.util.Hashtable;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x500.f;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.y;

public class c extends a {
    public static final y A;
    public static final y B;
    public static final y C;
    public static final y D;
    public static final y E = new y("2.5.4.54").g0();
    public static final y F;
    public static final y G;
    public static final y H;
    public static final y I;
    public static final y J;
    public static final y K;
    public static final y L;
    public static final y M;
    public static final y N;
    private static final Hashtable O;
    private static final Hashtable P;
    public static final f Q = new c();

    /* renamed from: c  reason: collision with root package name */
    public static final y f97152c;

    /* renamed from: d  reason: collision with root package name */
    public static final y f97153d;

    /* renamed from: e  reason: collision with root package name */
    public static final y f97154e;

    /* renamed from: f  reason: collision with root package name */
    public static final y f97155f;

    /* renamed from: g  reason: collision with root package name */
    public static final y f97156g;

    /* renamed from: h  reason: collision with root package name */
    public static final y f97157h = new y("2.5.4.5").g0();

    /* renamed from: i  reason: collision with root package name */
    public static final y f97158i;

    /* renamed from: j  reason: collision with root package name */
    public static final y f97159j;

    /* renamed from: k  reason: collision with root package name */
    public static final y f97160k;

    /* renamed from: l  reason: collision with root package name */
    public static final y f97161l;

    /* renamed from: m  reason: collision with root package name */
    public static final y f97162m;

    /* renamed from: n  reason: collision with root package name */
    public static final y f97163n;

    /* renamed from: o  reason: collision with root package name */
    public static final y f97164o;

    /* renamed from: p  reason: collision with root package name */
    public static final y f97165p;

    /* renamed from: q  reason: collision with root package name */
    public static final y f97166q;

    /* renamed from: r  reason: collision with root package name */
    public static final y f97167r;

    /* renamed from: s  reason: collision with root package name */
    public static final y f97168s;

    /* renamed from: t  reason: collision with root package name */
    public static final y f97169t;

    /* renamed from: u  reason: collision with root package name */
    public static final y f97170u;

    /* renamed from: v  reason: collision with root package name */
    public static final y f97171v;

    /* renamed from: w  reason: collision with root package name */
    public static final y f97172w;

    /* renamed from: x  reason: collision with root package name */
    public static final y f97173x;

    /* renamed from: y  reason: collision with root package name */
    public static final y f97174y;

    /* renamed from: z  reason: collision with root package name */
    public static final y f97175z;

    /* renamed from: a  reason: collision with root package name */
    protected final Hashtable f97176a = a.j(P);

    /* renamed from: b  reason: collision with root package name */
    protected final Hashtable f97177b = a.j(O);

    static {
        y g02 = new y("2.5.4.6").g0();
        f97152c = g02;
        y g03 = new y("2.5.4.10").g0();
        f97153d = g03;
        y g04 = new y("2.5.4.11").g0();
        f97154e = g04;
        y g05 = new y("2.5.4.12").g0();
        f97155f = g05;
        y g06 = new y("2.5.4.3").g0();
        f97156g = g06;
        y g07 = new y("2.5.4.9").g0();
        f97158i = g07;
        y g08 = new y("2.5.4.5").g0();
        f97159j = g08;
        y g09 = new y("2.5.4.7").g0();
        f97160k = g09;
        y g010 = new y("2.5.4.8").g0();
        f97161l = g010;
        y g011 = new y("2.5.4.4").g0();
        f97162m = g011;
        y g012 = new y("2.5.4.42").g0();
        f97163n = g012;
        y g013 = new y("2.5.4.43").g0();
        f97164o = g013;
        y g014 = new y("2.5.4.44").g0();
        f97165p = g014;
        y g015 = new y("2.5.4.45").g0();
        f97166q = g015;
        y g016 = new y("2.5.4.13").g0();
        f97167r = g016;
        y yVar = g015;
        y g017 = new y("2.5.4.15").g0();
        f97168s = g017;
        y yVar2 = g017;
        y g018 = new y("2.5.4.17").g0();
        f97169t = g018;
        y yVar3 = g018;
        y g019 = new y("2.5.4.46").g0();
        f97170u = g019;
        y yVar4 = g019;
        y g020 = new y("2.5.4.65").g0();
        f97171v = g020;
        y yVar5 = g020;
        y g021 = new y("2.5.4.72").g0();
        f97172w = g021;
        y yVar6 = g021;
        y g022 = new y("1.3.6.1.5.5.7.9.1").g0();
        f97173x = g022;
        y yVar7 = g022;
        y g023 = new y("1.3.6.1.5.5.7.9.2").g0();
        f97174y = g023;
        y yVar8 = g023;
        y g024 = new y("1.3.6.1.5.5.7.9.3").g0();
        f97175z = g024;
        y yVar9 = g024;
        y g025 = new y("1.3.6.1.5.5.7.9.4").g0();
        A = g025;
        y yVar10 = g025;
        y g026 = new y("1.3.6.1.5.5.7.9.5").g0();
        B = g026;
        y yVar11 = g026;
        y g027 = new y("1.3.36.8.3.14").g0();
        C = g027;
        y yVar12 = g027;
        y g028 = new y("2.5.4.16").g0();
        D = g028;
        y yVar13 = g028;
        y yVar14 = z1.f97684g8;
        F = yVar14;
        y yVar15 = z1.f97685h8;
        G = yVar15;
        y yVar16 = yVar15;
        y yVar17 = z1.f97686i8;
        H = yVar17;
        y yVar18 = yVar17;
        y yVar19 = s.Z5;
        I = yVar19;
        y yVar20 = yVar14;
        y yVar21 = s.f96793a6;
        J = yVar21;
        y yVar22 = yVar21;
        y yVar23 = s.f96811g6;
        K = yVar23;
        L = yVar19;
        y yVar24 = yVar23;
        y yVar25 = g016;
        y yVar26 = new y("0.9.2342.19200300.100.1.25");
        M = yVar26;
        y yVar27 = g014;
        y yVar28 = new y("0.9.2342.19200300.100.1.1");
        N = yVar28;
        Hashtable hashtable = new Hashtable();
        O = hashtable;
        y yVar29 = g013;
        Hashtable hashtable2 = new Hashtable();
        P = hashtable2;
        hashtable.put(g02, "C");
        hashtable.put(g03, "O");
        hashtable.put(g05, ExifInterface.GPS_DIRECTION_TRUE);
        hashtable.put(g04, "OU");
        hashtable.put(g06, "CN");
        hashtable.put(g09, "L");
        hashtable.put(g010, "ST");
        hashtable.put(g08, "SERIALNUMBER");
        hashtable.put(yVar19, ExifInterface.LONGITUDE_EAST);
        hashtable.put(yVar26, "DC");
        hashtable.put(yVar28, "UID");
        hashtable.put(g07, "STREET");
        hashtable.put(g011, "SURNAME");
        hashtable.put(g012, "GIVENNAME");
        y yVar30 = g012;
        hashtable.put(yVar29, "INITIALS");
        hashtable.put(yVar27, "GENERATION");
        hashtable.put(yVar25, "DESCRIPTION");
        hashtable.put(yVar6, "ROLE");
        hashtable.put(yVar24, "unstructuredAddress");
        hashtable.put(yVar22, "unstructuredName");
        hashtable.put(yVar, "UniqueIdentifier");
        hashtable.put(yVar4, "DN");
        hashtable.put(yVar5, "Pseudonym");
        hashtable.put(yVar13, "PostalAddress");
        hashtable.put(yVar12, "NameAtBirth");
        hashtable.put(yVar10, "CountryOfCitizenship");
        hashtable.put(yVar11, "CountryOfResidence");
        hashtable.put(yVar9, "Gender");
        hashtable.put(yVar8, "PlaceOfBirth");
        hashtable.put(yVar7, "DateOfBirth");
        hashtable.put(yVar3, "PostalCode");
        hashtable.put(yVar2, "BusinessCategory");
        hashtable.put(yVar20, "TelephoneNumber");
        hashtable.put(yVar16, MAPCookie.KEY_NAME);
        y yVar31 = yVar18;
        hashtable.put(yVar31, "organizationIdentifier");
        Hashtable hashtable3 = hashtable2;
        hashtable3.put("c", g02);
        hashtable3.put("o", g03);
        hashtable3.put("t", g05);
        hashtable3.put("ou", g04);
        hashtable3.put("cn", g06);
        hashtable3.put("l", g09);
        hashtable3.put("st", g010);
        hashtable3.put("sn", g011);
        hashtable3.put("serialnumber", g08);
        hashtable3.put("street", g07);
        hashtable3.put("emailaddress", yVar19);
        hashtable3.put("dc", yVar26);
        hashtable3.put("e", yVar19);
        hashtable3.put("uid", yVar28);
        hashtable3.put("surname", g011);
        hashtable3.put("givenname", yVar30);
        hashtable3.put("initials", yVar29);
        hashtable3.put("generation", yVar27);
        hashtable3.put("description", yVar25);
        hashtable3.put("role", yVar6);
        hashtable3.put("unstructuredaddress", yVar24);
        hashtable3.put("unstructuredname", yVar22);
        hashtable3.put("uniqueidentifier", yVar);
        hashtable3.put("dn", yVar4);
        hashtable3.put("pseudonym", yVar5);
        hashtable3.put("postaladdress", yVar13);
        hashtable3.put("nameatbirth", yVar12);
        hashtable3.put("countryofcitizenship", yVar10);
        hashtable3.put("countryofresidence", yVar11);
        hashtable3.put("gender", yVar9);
        hashtable3.put("placeofbirth", yVar8);
        hashtable3.put("dateofbirth", yVar7);
        hashtable3.put("postalcode", yVar3);
        hashtable3.put("businesscategory", yVar2);
        hashtable3.put("telephonenumber", yVar20);
        hashtable3.put("name", yVar16);
        hashtable3.put("organizationidentifier", yVar31);
    }

    protected c() {
    }

    public org.bouncycastle.asn1.x500.c[] b(String str) {
        return d.l(str, this);
    }

    public y c(String str) {
        return d.g(str, this.f97176a);
    }

    public String f(y yVar) {
        return (String) O.get(yVar);
    }

    public String[] g(y yVar) {
        return d.i(yVar, this.f97176a);
    }

    public String h(d dVar) {
        StringBuffer stringBuffer = new StringBuffer();
        org.bouncycastle.asn1.x500.c[] T = dVar.T();
        boolean z10 = true;
        for (org.bouncycastle.asn1.x500.c a10 : T) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append(StringUtil.COMMA);
            }
            d.a(stringBuffer, a10, this.f97177b);
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: protected */
    public h k(y yVar, String str) {
        return (yVar.T(I) || yVar.T(M)) ? new c2(str) : yVar.T(f97173x) ? new o(str) : (yVar.T(f97152c) || yVar.T(f97157h) || yVar.T(f97170u) || yVar.T(F)) ? new i2(str) : super.k(yVar, str);
    }
}
