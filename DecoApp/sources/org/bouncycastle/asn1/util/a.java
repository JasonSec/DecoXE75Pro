package org.bouncycastle.asn1.util;

import java.math.BigInteger;
import org.bouncycastle.asn1.c;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.e0;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.q0;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.u2;
import org.bouncycastle.asn1.v;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.w0;
import org.bouncycastle.asn1.x;
import org.bouncycastle.asn1.x0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.Strings;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f97123a = "    ";

    /* renamed from: b  reason: collision with root package name */
    private static final int f97124b = 32;

    static void a(String str, boolean z10, c0 c0Var, StringBuffer stringBuffer) {
        String str2;
        StringBuilder sb2;
        c0 e02;
        StringBuilder sb3;
        String string;
        StringBuilder sb4;
        BigInteger b02;
        StringBuilder sb5;
        String str3;
        String d02;
        StringBuilder sb6;
        int i10;
        String e10 = Strings.e();
        if (c0Var instanceof u) {
            stringBuffer.append(str);
            stringBuffer.append("NULL");
        } else {
            int i11 = 0;
            if (c0Var instanceof f0) {
                stringBuffer.append(str);
                stringBuffer.append(c0Var instanceof i1 ? "BER Sequence" : c0Var instanceof j2 ? "DER Sequence" : "Sequence");
                stringBuffer.append(e10);
                f0 f0Var = (f0) c0Var;
                String str4 = str + f97123a;
                int size = f0Var.size();
                while (i11 < size) {
                    a(str4, z10, f0Var.c0(i11).o(), stringBuffer);
                    i11++;
                }
                return;
            } else if (c0Var instanceof h0) {
                stringBuffer.append(str);
                stringBuffer.append(c0Var instanceof l1 ? "BER Set" : c0Var instanceof l2 ? "DER Set" : "Set");
                stringBuffer.append(e10);
                h0 h0Var = (h0) c0Var;
                String str5 = str + f97123a;
                int size2 = h0Var.size();
                while (i11 < size2) {
                    a(str5, z10, h0Var.b0(i11).o(), stringBuffer);
                    i11++;
                }
                return;
            } else {
                if (c0Var instanceof org.bouncycastle.asn1.a) {
                    e02 = ((org.bouncycastle.asn1.a) c0Var).f0();
                } else if (c0Var instanceof n0) {
                    stringBuffer.append(str);
                    stringBuffer.append(c0Var instanceof n1 ? "BER Tagged " : c0Var instanceof n2 ? "DER Tagged " : "Tagged ");
                    n0 n0Var = (n0) c0Var;
                    stringBuffer.append(v0.m(n0Var));
                    if (!n0Var.o0()) {
                        stringBuffer.append(" IMPLICIT ");
                    }
                    stringBuffer.append(e10);
                    str = str + f97123a;
                    e02 = n0Var.d0().o();
                } else {
                    if (c0Var instanceof z) {
                        z zVar = (z) c0Var;
                        if (c0Var instanceof e1) {
                            sb6 = new StringBuilder();
                            sb6.append(str);
                            sb6.append("BER Constructed Octet String[");
                            i10 = zVar.b0().length;
                        } else {
                            sb6 = new StringBuilder();
                            sb6.append(str);
                            sb6.append("DER Octet String[");
                            i10 = zVar.b0().length;
                        }
                        sb6.append(i10);
                        sb6.append("] ");
                        stringBuffer.append(sb6.toString());
                        if (z10) {
                            str2 = e(str, zVar.b0());
                        }
                    } else {
                        if (c0Var instanceof y) {
                            sb2 = new StringBuilder();
                            sb2.append(str);
                            sb2.append("ObjectIdentifier(");
                            d02 = ((y) c0Var).d0();
                        } else if (c0Var instanceof e0) {
                            sb2 = new StringBuilder();
                            sb2.append(str);
                            sb2.append("RelativeOID(");
                            d02 = ((e0) c0Var).d0();
                        } else {
                            if (c0Var instanceof f) {
                                sb2 = new StringBuilder();
                                sb2.append(str);
                                sb2.append("Boolean(");
                                sb2.append(((f) c0Var).d0());
                            } else {
                                if (c0Var instanceof t) {
                                    sb4 = new StringBuilder();
                                    sb4.append(str);
                                    sb4.append("Integer(");
                                    b02 = ((t) c0Var).c0();
                                } else if (c0Var instanceof d) {
                                    d dVar = (d) c0Var;
                                    byte[] Z = dVar.Z();
                                    int i12 = dVar.i();
                                    if (dVar instanceof u1) {
                                        sb5 = new StringBuilder();
                                        sb5.append(str);
                                        str3 = "DER Bit String[";
                                    } else if (dVar instanceof u2) {
                                        sb5 = new StringBuilder();
                                        sb5.append(str);
                                        str3 = "DL Bit String[";
                                    } else {
                                        sb5 = new StringBuilder();
                                        sb5.append(str);
                                        str3 = "BER Bit String[";
                                    }
                                    sb5.append(str3);
                                    sb5.append(Z.length);
                                    sb5.append(", ");
                                    sb5.append(i12);
                                    sb5.append("] ");
                                    stringBuffer.append(sb5.toString());
                                    if (z10) {
                                        str2 = e(str, Z);
                                    }
                                } else {
                                    if (c0Var instanceof r) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("IA5String(");
                                        string = ((r) c0Var).getString();
                                    } else if (c0Var instanceof r0) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("UTF8String(");
                                        string = ((r0) c0Var).getString();
                                    } else if (c0Var instanceof v) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("NumericString(");
                                        string = ((v) c0Var).getString();
                                    } else if (c0Var instanceof d0) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("PrintableString(");
                                        string = ((d0) c0Var).getString();
                                    } else if (c0Var instanceof x0) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("VisibleString(");
                                        string = ((x0) c0Var).getString();
                                    } else if (c0Var instanceof c) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("BMPString(");
                                        string = ((c) c0Var).getString();
                                    } else if (c0Var instanceof l0) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("T61String(");
                                        string = ((l0) c0Var).getString();
                                    } else if (c0Var instanceof q) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("GraphicString(");
                                        string = ((q) c0Var).getString();
                                    } else if (c0Var instanceof w0) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("VideotexString(");
                                        string = ((w0) c0Var).getString();
                                    } else if (c0Var instanceof q0) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("UTCTime(");
                                        string = ((q0) c0Var).e0();
                                    } else if (c0Var instanceof o) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("GeneralizedTime(");
                                        string = ((o) c0Var).f0();
                                    } else if (c0Var instanceof k) {
                                        sb4 = new StringBuilder();
                                        sb4.append(str);
                                        sb4.append("DER Enumerated(");
                                        b02 = ((k) c0Var).b0();
                                    } else if (c0Var instanceof x) {
                                        sb3 = new StringBuilder();
                                        sb3.append(str);
                                        sb3.append("ObjectDescriptor(");
                                        string = ((x) c0Var).Z().getString();
                                    } else if (c0Var instanceof l) {
                                        l lVar = (l) c0Var;
                                        stringBuffer.append(str + "External " + e10);
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(str);
                                        sb7.append(f97123a);
                                        str = sb7.toString();
                                        if (lVar.c0() != null) {
                                            stringBuffer.append(str + "Direct Reference: " + lVar.c0().d0() + e10);
                                        }
                                        if (lVar.g0() != null) {
                                            stringBuffer.append(str + "Indirect Reference: " + lVar.g0().toString() + e10);
                                        }
                                        if (lVar.b0() != null) {
                                            a(str, z10, lVar.b0(), stringBuffer);
                                        }
                                        stringBuffer.append(str + "Encoding: " + lVar.d0() + e10);
                                        e02 = lVar.e0();
                                    } else {
                                        sb2 = new StringBuilder();
                                        sb2.append(str);
                                        sb2.append(c0Var.toString());
                                        sb2.append(e10);
                                        str2 = sb2.toString();
                                    }
                                    sb2.append(string);
                                    sb2.append(") ");
                                    sb2.append(e10);
                                    str2 = sb2.toString();
                                }
                                sb2.append(b02);
                            }
                            sb2.append(")");
                            sb2.append(e10);
                            str2 = sb2.toString();
                        }
                        sb2.append(d02);
                        sb2.append(")");
                        sb2.append(e10);
                        str2 = sb2.toString();
                    }
                    stringBuffer.append(str2);
                    return;
                }
                a(str, z10, e02, stringBuffer);
                return;
            }
        }
        stringBuffer.append(e10);
    }

    private static String b(byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = i10; i12 != i10 + i11; i12++) {
            byte b10 = bArr[i12];
            if (b10 >= 32 && b10 <= 126) {
                stringBuffer.append((char) b10);
            }
        }
        return stringBuffer.toString();
    }

    public static String c(Object obj) {
        return d(obj, false);
    }

    public static String d(Object obj, boolean z10) {
        c0 c0Var;
        if (obj instanceof c0) {
            c0Var = (c0) obj;
        } else if (obj instanceof h) {
            c0Var = ((h) obj).o();
        } else {
            return "unknown object type " + obj.toString();
        }
        StringBuffer stringBuffer = new StringBuffer();
        a("", z10, c0Var, stringBuffer);
        return stringBuffer.toString();
    }

    private static String e(String str, byte[] bArr) {
        String b10;
        String e10 = Strings.e();
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = str + f97123a;
        stringBuffer.append(e10);
        for (int i10 = 0; i10 < bArr.length; i10 += 32) {
            int length = bArr.length - i10;
            stringBuffer.append(str2);
            if (length > 32) {
                stringBuffer.append(Strings.c(org.bouncycastle.util.encoders.h.i(bArr, i10, 32)));
                stringBuffer.append(f97123a);
                b10 = b(bArr, i10, 32);
            } else {
                stringBuffer.append(Strings.c(org.bouncycastle.util.encoders.h.i(bArr, i10, bArr.length - i10)));
                for (int length2 = bArr.length - i10; length2 != 32; length2++) {
                    stringBuffer.append("  ");
                }
                stringBuffer.append(f97123a);
                b10 = b(bArr, i10, bArr.length - i10);
            }
            stringBuffer.append(b10);
            stringBuffer.append(e10);
        }
        return stringBuffer.toString();
    }
}
