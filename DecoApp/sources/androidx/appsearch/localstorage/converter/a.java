package androidx.appsearch.localstorage.converter;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.g;
import androidx.core.util.r;
import com.google.android.icing.proto.c1;
import com.google.android.icing.proto.o;
import com.google.android.icing.proto.w1;
import com.google.android.icing.protobuf.ByteString;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f1988a = new String[0];

    /* renamed from: b  reason: collision with root package name */
    private static final long[] f1989b = new long[0];

    /* renamed from: c  reason: collision with root package name */
    private static final double[] f1990c = new double[0];

    /* renamed from: d  reason: collision with root package name */
    private static final boolean[] f1991d = new boolean[0];

    /* renamed from: e  reason: collision with root package name */
    private static final byte[][] f1992e = ((byte[][]) Array.newInstance(Byte.TYPE, new int[]{0, 0}));

    /* renamed from: f  reason: collision with root package name */
    private static final g[] f1993f = new g[0];

    private a() {
    }

    private static void a(@NonNull String str, @NonNull g.a<?> aVar, @NonNull w1 w1Var) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= w1Var.m1()) {
                break;
            } else if (str.equals(w1Var.M0(i11).q1())) {
                i10 = w1Var.M0(i11).U7().getNumber();
                break;
            } else {
                i11++;
            }
        }
        switch (i10) {
            case 1:
                aVar.r(str, f1988a);
                return;
            case 2:
                aVar.q(str, f1989b);
                return;
            case 3:
                aVar.p(str, f1990c);
                return;
            case 4:
                aVar.m(str, f1991d);
                return;
            case 5:
                aVar.n(str, f1992e);
                return;
            case 6:
                aVar.o(str, f1993f);
                return;
            default:
                throw new IllegalStateException("Unknown type of value: " + str);
        }
    }

    @NonNull
    public static o b(@NonNull g gVar) {
        r.l(gVar);
        o.b qa2 = o.qa();
        qa2.C9(gVar.g()).y9(gVar.y()).u9(gVar.i()).A9(gVar.z()).B9(gVar.A()).r9(gVar.f());
        ArrayList arrayList = new ArrayList(gVar.u());
        Collections.sort(arrayList);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String str = (String) arrayList.get(i10);
            c1.b G9 = c1.Ja().G9(str);
            Object j10 = gVar.j(str);
            if (j10 instanceof String[]) {
                String[] strArr = (String[]) j10;
                for (String q92 : strArr) {
                    G9.q9(q92);
                }
            } else if (j10 instanceof long[]) {
                long[] jArr = (long[]) j10;
                for (long p92 : jArr) {
                    G9.p9(p92);
                }
            } else if (j10 instanceof double[]) {
                double[] dArr = (double[]) j10;
                for (double o92 : dArr) {
                    G9.o9(o92);
                }
            } else if (j10 instanceof boolean[]) {
                boolean[] zArr = (boolean[]) j10;
                for (boolean i92 : zArr) {
                    G9.i9(i92);
                }
            } else if (j10 instanceof byte[][]) {
                byte[][] bArr = (byte[][]) j10;
                for (byte[] copyFrom : bArr) {
                    G9.j9(ByteString.copyFrom(copyFrom));
                }
            } else if (j10 instanceof g[]) {
                g[] gVarArr = (g[]) j10;
                for (g b10 : gVarArr) {
                    G9.n9(b(b10));
                }
            } else {
                throw new IllegalStateException(String.format("Property \"%s\" has unsupported value type %s", new Object[]{str, j10.getClass().toString()}));
            }
            qa2.f9(G9);
        }
        return (o) qa2.c();
    }

    @NonNull
    public static g c(@NonNull o oVar, @NonNull String str, @NonNull Map<String, w1> map) {
        r.l(oVar);
        g.a j10 = new g.a(oVar.U(), oVar.getUri(), oVar.getSchema()).t(oVar.r0()).u(oVar.L2()).j(oVar.Z1());
        String str2 = str + oVar.getSchema();
        for (int i10 = 0; i10 < oVar.m1(); i10++) {
            c1 M0 = oVar.M0(i10);
            String name = M0.getName();
            if (M0.n5() > 0) {
                int n52 = M0.n5();
                String[] strArr = new String[n52];
                for (int i11 = 0; i11 < n52; i11++) {
                    strArr[i11] = M0.l2(i11);
                }
                j10.r(name, strArr);
            } else if (M0.f7() > 0) {
                int f72 = M0.f7();
                long[] jArr = new long[f72];
                for (int i12 = 0; i12 < f72; i12++) {
                    jArr[i12] = M0.m6(i12);
                }
                j10.q(name, jArr);
            } else if (M0.Y5() > 0) {
                int Y5 = M0.Y5();
                double[] dArr = new double[Y5];
                for (int i13 = 0; i13 < Y5; i13++) {
                    dArr[i13] = M0.n8(i13);
                }
                j10.p(name, dArr);
            } else if (M0.v4() > 0) {
                int v42 = M0.v4();
                boolean[] zArr = new boolean[v42];
                for (int i14 = 0; i14 < v42; i14++) {
                    zArr[i14] = M0.B7(i14);
                }
                j10.m(name, zArr);
            } else if (M0.P4() > 0) {
                int P4 = M0.P4();
                byte[][] bArr = new byte[P4][];
                for (int i15 = 0; i15 < P4; i15++) {
                    bArr[i15] = M0.f8(i15).toByteArray();
                }
                j10.n(name, bArr);
            } else if (M0.i4() > 0) {
                int i42 = M0.i4();
                g[] gVarArr = new g[i42];
                for (int i16 = 0; i16 < i42; i16++) {
                    gVarArr[i16] = c(M0.Q2(i16), str, map);
                }
                j10.o(name, gVarArr);
            } else {
                a(name, j10, map.get(str2));
            }
        }
        return j10.a();
    }
}
