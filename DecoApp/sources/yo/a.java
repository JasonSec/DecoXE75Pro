package yo;

import java.util.Vector;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.pqc.crypto.gmss.e;
import org.bouncycastle.pqc.crypto.gmss.f;
import org.bouncycastle.pqc.crypto.gmss.i;
import org.bouncycastle.pqc.crypto.gmss.j;
import org.bouncycastle.pqc.crypto.gmss.n;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private c0 f104483a;

    private a(f0 f0Var) {
        f0 f0Var2 = (f0) f0Var.c0(0);
        int[] iArr = new int[f0Var2.size()];
        for (int i10 = 0; i10 < f0Var2.size(); i10++) {
            iArr[i10] = J(f0Var2.c0(i10));
        }
        f0 f0Var3 = (f0) f0Var.c0(1);
        int size = f0Var3.size();
        byte[][] bArr = new byte[size][];
        for (int i11 = 0; i11 < size; i11++) {
            bArr[i11] = ((f2) f0Var3.c0(i11)).b0();
        }
        f0 f0Var4 = (f0) f0Var.c0(2);
        int size2 = f0Var4.size();
        byte[][] bArr2 = new byte[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            bArr2[i12] = ((f2) f0Var4.c0(i12)).b0();
        }
        f0 f0Var5 = (f0) f0Var.c0(3);
        int size3 = f0Var5.size();
        byte[][][] bArr3 = new byte[size3][][];
        for (int i13 = 0; i13 < size3; i13++) {
            f0 f0Var6 = (f0) f0Var5.c0(i13);
            bArr3[i13] = new byte[f0Var6.size()][];
            int i14 = 0;
            while (true) {
                byte[][] bArr4 = bArr3[i13];
                if (i14 >= bArr4.length) {
                    break;
                }
                bArr4[i14] = ((f2) f0Var6.c0(i14)).b0();
                i14++;
            }
        }
        f0 f0Var7 = (f0) f0Var.c0(4);
        int size4 = f0Var7.size();
        byte[][][] bArr5 = new byte[size4][][];
        for (int i15 = 0; i15 < size4; i15++) {
            f0 f0Var8 = (f0) f0Var7.c0(i15);
            bArr5[i15] = new byte[f0Var8.size()][];
            int i16 = 0;
            while (true) {
                byte[][] bArr6 = bArr5[i15];
                if (i16 >= bArr6.length) {
                    break;
                }
                bArr6[i16] = ((f2) f0Var8.c0(i16)).b0();
                i16++;
            }
        }
        n[][] nVarArr = new n[((f0) f0Var.c0(5)).size()][];
    }

    public a(int[] iArr, byte[][] bArr, byte[][] bArr2, byte[][][] bArr3, byte[][][] bArr4, n[][] nVarArr, n[][] nVarArr2, Vector[] vectorArr, Vector[] vectorArr2, Vector[][] vectorArr3, Vector[][] vectorArr4, byte[][][] bArr5, e[] eVarArr, e[] eVarArr2, e[] eVarArr3, int[] iArr2, byte[][] bArr6, i[] iVarArr, byte[][] bArr7, j[] jVarArr, f fVar, b bVar) {
        b[] bVarArr = new b[1];
        b[] bVarArr2 = bVarArr;
        bVarArr[0] = bVar;
        this.f104483a = K(iArr, bArr, bArr2, bArr3, bArr4, bArr5, nVarArr, nVarArr2, vectorArr, vectorArr2, vectorArr3, vectorArr4, eVarArr, eVarArr2, eVarArr3, iArr2, bArr6, iVarArr, bArr7, jVarArr, fVar, bVarArr2);
    }

    private static int J(h hVar) {
        return ((t) hVar).i0();
    }

    private c0 K(int[] iArr, byte[][] bArr, byte[][] bArr2, byte[][][] bArr3, byte[][][] bArr4, byte[][][] bArr5, n[][] nVarArr, n[][] nVarArr2, Vector[] vectorArr, Vector[] vectorArr2, Vector[][] vectorArr3, Vector[][] vectorArr4, e[] eVarArr, e[] eVarArr2, e[] eVarArr3, int[] iArr2, byte[][] bArr6, i[] iVarArr, byte[][] bArr7, j[] jVarArr, f fVar, b[] bVarArr) {
        int[] iArr3 = iArr;
        byte[][] bArr8 = bArr;
        byte[][] bArr9 = bArr2;
        byte[][][] bArr10 = bArr3;
        byte[][][] bArr11 = bArr4;
        byte[][][] bArr12 = bArr5;
        n[][] nVarArr3 = nVarArr;
        n[][] nVarArr4 = nVarArr2;
        Vector[] vectorArr5 = vectorArr;
        Vector[] vectorArr6 = vectorArr2;
        Vector[][] vectorArr7 = vectorArr3;
        Vector[][] vectorArr8 = vectorArr4;
        e[] eVarArr4 = eVarArr;
        e[] eVarArr5 = eVarArr2;
        e[] eVarArr6 = eVarArr3;
        int[] iArr4 = iArr2;
        b[] bVarArr2 = bVarArr;
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar2 = new org.bouncycastle.asn1.i();
        int i10 = 0;
        while (i10 < iArr3.length) {
            iVar2.a(new t((long) iArr3[i10]));
            i10++;
            Vector[] vectorArr9 = vectorArr2;
            Vector[][] vectorArr10 = vectorArr3;
        }
        iVar.a(new j2(iVar2));
        org.bouncycastle.asn1.i iVar3 = new org.bouncycastle.asn1.i();
        for (byte[] f2Var : bArr8) {
            iVar3.a(new f2(f2Var));
        }
        iVar.a(new j2(iVar3));
        org.bouncycastle.asn1.i iVar4 = new org.bouncycastle.asn1.i();
        for (byte[] f2Var2 : bArr9) {
            iVar4.a(new f2(f2Var2));
        }
        iVar.a(new j2(iVar4));
        org.bouncycastle.asn1.i iVar5 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar6 = new org.bouncycastle.asn1.i();
        for (int i11 = 0; i11 < bArr10.length; i11++) {
            for (byte[] f2Var3 : bArr10[i11]) {
                iVar5.a(new f2(f2Var3));
            }
            iVar6.a(new j2(iVar5));
            iVar5 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar6));
        org.bouncycastle.asn1.i iVar7 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar8 = new org.bouncycastle.asn1.i();
        for (int i12 = 0; i12 < bArr11.length; i12++) {
            for (byte[] f2Var4 : bArr11[i12]) {
                iVar7.a(new f2(f2Var4));
            }
            iVar8.a(new j2(iVar7));
            iVar7 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar8));
        org.bouncycastle.asn1.i iVar9 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar10 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar11 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar12 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar13 = new org.bouncycastle.asn1.i();
        int i13 = 0;
        while (i13 < nVarArr3.length) {
            int i14 = 0;
            while (i14 < nVarArr3[i13].length) {
                iVar11.a(new j2((h) bVarArr2[0]));
                int i15 = nVarArr3[i13][i14].g()[1];
                iVar12.a(new f2(nVarArr3[i13][i14].f()[0]));
                iVar12.a(new f2(nVarArr3[i13][i14].f()[1]));
                iVar12.a(new f2(nVarArr3[i13][i14].f()[2]));
                int i16 = 0;
                while (i16 < i15) {
                    iVar12.a(new f2(nVarArr3[i13][i14].f()[i16 + 3]));
                    i16++;
                    Vector[] vectorArr11 = vectorArr;
                }
                iVar11.a(new j2(iVar12));
                iVar12 = new org.bouncycastle.asn1.i();
                iVar13.a(new t((long) nVarArr3[i13][i14].g()[0]));
                iVar13.a(new t((long) i15));
                iVar13.a(new t((long) nVarArr3[i13][i14].g()[2]));
                iVar13.a(new t((long) nVarArr3[i13][i14].g()[3]));
                iVar13.a(new t((long) nVarArr3[i13][i14].g()[4]));
                iVar13.a(new t((long) nVarArr3[i13][i14].g()[5]));
                int i17 = 0;
                while (i17 < i15) {
                    iVar13.a(new t((long) nVarArr3[i13][i14].g()[i17 + 6]));
                    i17++;
                    byte[][][] bArr13 = bArr5;
                    nVarArr3 = nVarArr;
                }
                iVar11.a(new j2(iVar13));
                iVar13 = new org.bouncycastle.asn1.i();
                iVar10.a(new j2(iVar11));
                iVar11 = new org.bouncycastle.asn1.i();
                i14++;
                byte[][][] bArr14 = bArr5;
                nVarArr3 = nVarArr;
                Vector[] vectorArr12 = vectorArr;
            }
            iVar9.a(new j2(iVar10));
            iVar10 = new org.bouncycastle.asn1.i();
            i13++;
            byte[][][] bArr15 = bArr5;
            nVarArr3 = nVarArr;
            Vector[] vectorArr13 = vectorArr;
        }
        iVar.a(new j2(iVar9));
        org.bouncycastle.asn1.i iVar14 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar15 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar16 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar17 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar18 = new org.bouncycastle.asn1.i();
        for (int i18 = 0; i18 < nVarArr4.length; i18++) {
            for (int i19 = 0; i19 < nVarArr4[i18].length; i19++) {
                iVar16.a(new j2((h) bVarArr2[0]));
                int i20 = nVarArr4[i18][i19].g()[1];
                iVar17.a(new f2(nVarArr4[i18][i19].f()[0]));
                iVar17.a(new f2(nVarArr4[i18][i19].f()[1]));
                iVar17.a(new f2(nVarArr4[i18][i19].f()[2]));
                for (int i21 = 0; i21 < i20; i21++) {
                    iVar17.a(new f2(nVarArr4[i18][i19].f()[i21 + 3]));
                }
                iVar16.a(new j2(iVar17));
                iVar17 = new org.bouncycastle.asn1.i();
                iVar18.a(new t((long) nVarArr4[i18][i19].g()[0]));
                iVar18.a(new t((long) i20));
                iVar18.a(new t((long) nVarArr4[i18][i19].g()[2]));
                iVar18.a(new t((long) nVarArr4[i18][i19].g()[3]));
                iVar18.a(new t((long) nVarArr4[i18][i19].g()[4]));
                iVar18.a(new t((long) nVarArr4[i18][i19].g()[5]));
                for (int i22 = 0; i22 < i20; i22++) {
                    iVar18.a(new t((long) nVarArr4[i18][i19].g()[i22 + 6]));
                }
                iVar16.a(new j2(iVar18));
                iVar18 = new org.bouncycastle.asn1.i();
                iVar15.a(new j2(iVar16));
                iVar16 = new org.bouncycastle.asn1.i();
            }
            iVar14.a(new j2((h) new j2(iVar15)));
            iVar15 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar14));
        org.bouncycastle.asn1.i iVar19 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar20 = new org.bouncycastle.asn1.i();
        byte[][][] bArr16 = bArr5;
        for (int i23 = 0; i23 < bArr16.length; i23++) {
            for (byte[] f2Var5 : bArr16[i23]) {
                iVar19.a(new f2(f2Var5));
            }
            iVar20.a(new j2(iVar19));
            iVar19 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar20));
        org.bouncycastle.asn1.i iVar21 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar22 = new org.bouncycastle.asn1.i();
        Vector[] vectorArr14 = vectorArr;
        for (int i24 = 0; i24 < vectorArr14.length; i24++) {
            for (int i25 = 0; i25 < vectorArr14[i24].size(); i25++) {
                iVar21.a(new f2((byte[]) vectorArr14[i24].elementAt(i25)));
            }
            iVar22.a(new j2(iVar21));
            iVar21 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar22));
        org.bouncycastle.asn1.i iVar23 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar24 = new org.bouncycastle.asn1.i();
        Vector[] vectorArr15 = vectorArr2;
        for (int i26 = 0; i26 < vectorArr15.length; i26++) {
            for (int i27 = 0; i27 < vectorArr15[i26].size(); i27++) {
                iVar23.a(new f2((byte[]) vectorArr15[i26].elementAt(i27)));
            }
            iVar24.a(new j2(iVar23));
            iVar23 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar24));
        org.bouncycastle.asn1.i iVar25 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar26 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar27 = new org.bouncycastle.asn1.i();
        Vector[][] vectorArr16 = vectorArr3;
        for (int i28 = 0; i28 < vectorArr16.length; i28++) {
            for (int i29 = 0; i29 < vectorArr16[i28].length; i29++) {
                for (int i30 = 0; i30 < vectorArr16[i28][i29].size(); i30++) {
                    iVar25.a(new f2((byte[]) vectorArr16[i28][i29].elementAt(i30)));
                }
                iVar26.a(new j2(iVar25));
                iVar25 = new org.bouncycastle.asn1.i();
            }
            iVar27.a(new j2(iVar26));
            iVar26 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar27));
        org.bouncycastle.asn1.i iVar28 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar29 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar30 = new org.bouncycastle.asn1.i();
        Vector[][] vectorArr17 = vectorArr4;
        for (int i31 = 0; i31 < vectorArr17.length; i31++) {
            for (int i32 = 0; i32 < vectorArr17[i31].length; i32++) {
                for (int i33 = 0; i33 < vectorArr17[i31][i32].size(); i33++) {
                    iVar28.a(new f2((byte[]) vectorArr17[i31][i32].elementAt(i33)));
                }
                iVar29.a(new j2(iVar28));
                iVar28 = new org.bouncycastle.asn1.i();
            }
            iVar30.a(new j2(iVar29));
            iVar29 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar30));
        org.bouncycastle.asn1.i iVar31 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar32 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar33 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar34 = new org.bouncycastle.asn1.i();
        e[] eVarArr7 = eVarArr;
        for (int i34 = 0; i34 < eVarArr7.length; i34++) {
            iVar32.a(new j2((h) bVarArr2[0]));
            byte[][] c10 = eVarArr7[i34].c();
            iVar33.a(new f2(c10[0]));
            iVar33.a(new f2(c10[1]));
            iVar33.a(new f2(c10[2]));
            iVar33.a(new f2(c10[3]));
            iVar32.a(new j2(iVar33));
            iVar33 = new org.bouncycastle.asn1.i();
            int[] d10 = eVarArr7[i34].d();
            iVar34.a(new t((long) d10[0]));
            iVar34.a(new t((long) d10[1]));
            iVar34.a(new t((long) d10[2]));
            iVar34.a(new t((long) d10[3]));
            iVar32.a(new j2(iVar34));
            iVar34 = new org.bouncycastle.asn1.i();
            iVar31.a(new j2(iVar32));
            iVar32 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar31));
        org.bouncycastle.asn1.i iVar35 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar36 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar37 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar38 = new org.bouncycastle.asn1.i();
        e[] eVarArr8 = eVarArr2;
        for (int i35 = 0; i35 < eVarArr8.length; i35++) {
            iVar36.a(new j2((h) bVarArr2[0]));
            byte[][] c11 = eVarArr8[i35].c();
            iVar37.a(new f2(c11[0]));
            iVar37.a(new f2(c11[1]));
            iVar37.a(new f2(c11[2]));
            iVar37.a(new f2(c11[3]));
            iVar36.a(new j2(iVar37));
            iVar37 = new org.bouncycastle.asn1.i();
            int[] d11 = eVarArr8[i35].d();
            iVar38.a(new t((long) d11[0]));
            iVar38.a(new t((long) d11[1]));
            iVar38.a(new t((long) d11[2]));
            iVar38.a(new t((long) d11[3]));
            iVar36.a(new j2(iVar38));
            iVar38 = new org.bouncycastle.asn1.i();
            iVar35.a(new j2(iVar36));
            iVar36 = new org.bouncycastle.asn1.i();
        }
        iVar.a(new j2(iVar35));
        org.bouncycastle.asn1.i iVar39 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar40 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar41 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar42 = new org.bouncycastle.asn1.i();
        e[] eVarArr9 = eVarArr3;
        org.bouncycastle.asn1.i iVar43 = iVar;
        for (int i36 = 0; i36 < eVarArr9.length; i36++) {
            iVar40.a(new j2((h) bVarArr2[0]));
            byte[][] c12 = eVarArr9[i36].c();
            iVar41.a(new f2(c12[0]));
            iVar41.a(new f2(c12[1]));
            iVar41.a(new f2(c12[2]));
            iVar41.a(new f2(c12[3]));
            iVar40.a(new j2(iVar41));
            iVar41 = new org.bouncycastle.asn1.i();
            int[] d12 = eVarArr9[i36].d();
            iVar42.a(new t((long) d12[0]));
            iVar42.a(new t((long) d12[1]));
            iVar42.a(new t((long) d12[2]));
            iVar42.a(new t((long) d12[3]));
            iVar40.a(new j2(iVar42));
            iVar42 = new org.bouncycastle.asn1.i();
            iVar39.a(new j2(iVar40));
            iVar40 = new org.bouncycastle.asn1.i();
        }
        iVar43.a(new j2(iVar39));
        org.bouncycastle.asn1.i iVar44 = new org.bouncycastle.asn1.i();
        int[] iArr5 = iArr2;
        b[] bVarArr3 = bVarArr2;
        for (int i37 : iArr5) {
            iVar44.a(new t((long) i37));
        }
        iVar43.a(new j2(iVar44));
        org.bouncycastle.asn1.i iVar45 = new org.bouncycastle.asn1.i();
        byte[][] bArr17 = bArr6;
        for (byte[] f2Var6 : bArr17) {
            iVar45.a(new f2(f2Var6));
        }
        iVar43.a(new j2(iVar45));
        org.bouncycastle.asn1.i iVar46 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar47 = new org.bouncycastle.asn1.i();
        new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar48 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar49 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar50 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar51 = new org.bouncycastle.asn1.i();
        i[] iVarArr2 = iVarArr;
        int i38 = 0;
        while (i38 < iVarArr2.length) {
            iVar47.a(new j2((h) bVarArr3[0]));
            new org.bouncycastle.asn1.i();
            int i39 = iVarArr2[i38].f()[0];
            int i40 = iVarArr2[i38].f()[7];
            iVar48.a(new f2(iVarArr2[i38].e()[0]));
            int i41 = 0;
            while (i41 < i39) {
                i41++;
                iVar48.a(new f2(iVarArr2[i38].e()[i41]));
            }
            for (int i42 = 0; i42 < i40; i42++) {
                iVar48.a(new f2(iVarArr2[i38].e()[i39 + 1 + i42]));
            }
            iVar47.a(new j2(iVar48));
            org.bouncycastle.asn1.i iVar52 = new org.bouncycastle.asn1.i();
            iVar49.a(new t((long) i39));
            iVar49.a(new t((long) iVarArr2[i38].f()[1]));
            iVar49.a(new t((long) iVarArr2[i38].f()[2]));
            iVar49.a(new t((long) iVarArr2[i38].f()[3]));
            iVar49.a(new t((long) iVarArr2[i38].f()[4]));
            iVar49.a(new t((long) iVarArr2[i38].f()[5]));
            iVar49.a(new t((long) iVarArr2[i38].f()[6]));
            iVar49.a(new t((long) i40));
            for (int i43 = 0; i43 < i39; i43++) {
                iVar49.a(new t((long) iVarArr2[i38].f()[i43 + 8]));
            }
            for (int i44 = 0; i44 < i40; i44++) {
                iVar49.a(new t((long) iVarArr2[i38].f()[i39 + 8 + i44]));
            }
            iVar47.a(new j2(iVar49));
            org.bouncycastle.asn1.i iVar53 = new org.bouncycastle.asn1.i();
            org.bouncycastle.asn1.i iVar54 = new org.bouncycastle.asn1.i();
            org.bouncycastle.asn1.i iVar55 = new org.bouncycastle.asn1.i();
            org.bouncycastle.asn1.i iVar56 = new org.bouncycastle.asn1.i();
            if (iVarArr2[i38].g() != null) {
                int i45 = 0;
                while (i45 < iVarArr2[i38].g().length) {
                    iVar54.a(new j2((h) bVarArr3[0]));
                    int i46 = iVarArr2[i38].g()[i45].g()[1];
                    org.bouncycastle.asn1.i iVar57 = iVar52;
                    iVar55.a(new f2(iVarArr2[i38].g()[i45].f()[0]));
                    iVar55.a(new f2(iVarArr2[i38].g()[i45].f()[1]));
                    iVar55.a(new f2(iVarArr2[i38].g()[i45].f()[2]));
                    int i47 = 0;
                    while (i47 < i46) {
                        iVar55.a(new f2(iVarArr2[i38].g()[i45].f()[i47 + 3]));
                        i47++;
                        iVar53 = iVar53;
                    }
                    org.bouncycastle.asn1.i iVar58 = iVar53;
                    iVar54.a(new j2(iVar55));
                    iVar55 = new org.bouncycastle.asn1.i();
                    org.bouncycastle.asn1.i iVar59 = iVar43;
                    iVar56.a(new t((long) iVarArr2[i38].g()[i45].g()[0]));
                    iVar56.a(new t((long) i46));
                    iVar56.a(new t((long) iVarArr2[i38].g()[i45].g()[2]));
                    iVar56.a(new t((long) iVarArr2[i38].g()[i45].g()[3]));
                    iVar56.a(new t((long) iVarArr2[i38].g()[i45].g()[4]));
                    iVar56.a(new t((long) iVarArr2[i38].g()[i45].g()[5]));
                    int i48 = 0;
                    while (i48 < i46) {
                        iVar56.a(new t((long) iVarArr2[i38].g()[i45].g()[i48 + 6]));
                        i48++;
                        i46 = i46;
                        iVar59 = iVar59;
                    }
                    iVar54.a(new j2(iVar56));
                    iVar56 = new org.bouncycastle.asn1.i();
                    iVar50.a(new j2(iVar54));
                    iVar54 = new org.bouncycastle.asn1.i();
                    i45++;
                    iVar52 = iVar57;
                    iVar53 = iVar58;
                    iVar43 = iVar59;
                }
            }
            org.bouncycastle.asn1.i iVar60 = iVar52;
            org.bouncycastle.asn1.i iVar61 = iVar53;
            org.bouncycastle.asn1.i iVar62 = iVar43;
            iVar47.a(new j2(iVar50));
            iVar50 = new org.bouncycastle.asn1.i();
            org.bouncycastle.asn1.i iVar63 = new org.bouncycastle.asn1.i();
            if (iVarArr2[i38].b() != null) {
                for (int i49 = 0; i49 < iVarArr2[i38].b().length; i49++) {
                    for (int i50 = 0; i50 < iVarArr2[i38].b()[i49].size(); i50++) {
                        iVar63.a(new f2((byte[]) iVarArr2[i38].b()[i49].elementAt(i50)));
                    }
                    iVar51.a(new j2(iVar63));
                    iVar63 = new org.bouncycastle.asn1.i();
                }
            }
            iVar47.a(new j2(iVar51));
            iVar51 = new org.bouncycastle.asn1.i();
            iVar46.a(new j2(iVar47));
            iVar47 = new org.bouncycastle.asn1.i();
            i38++;
            iVar48 = iVar60;
            iVar49 = iVar61;
            iVar43 = iVar62;
        }
        j2 j2Var = new j2(iVar46);
        org.bouncycastle.asn1.i iVar64 = iVar43;
        iVar64.a(j2Var);
        org.bouncycastle.asn1.i iVar65 = new org.bouncycastle.asn1.i();
        byte[][] bArr18 = bArr7;
        for (byte[] f2Var7 : bArr18) {
            iVar65.a(new f2(f2Var7));
        }
        iVar64.a(new j2(iVar65));
        org.bouncycastle.asn1.i iVar66 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar67 = new org.bouncycastle.asn1.i();
        new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar68 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar69 = new org.bouncycastle.asn1.i();
        j[] jVarArr2 = jVarArr;
        for (int i51 = 0; i51 < jVarArr2.length; i51++) {
            iVar67.a(new j2((h) bVarArr3[0]));
            new org.bouncycastle.asn1.i();
            iVar68.a(new f2(jVarArr2[i51].c()[0]));
            iVar68.a(new f2(jVarArr2[i51].c()[1]));
            iVar68.a(new f2(jVarArr2[i51].c()[2]));
            iVar68.a(new f2(jVarArr2[i51].c()[3]));
            iVar68.a(new f2(jVarArr2[i51].c()[4]));
            iVar67.a(new j2(iVar68));
            iVar68 = new org.bouncycastle.asn1.i();
            iVar69.a(new t((long) jVarArr2[i51].d()[0]));
            iVar69.a(new t((long) jVarArr2[i51].d()[1]));
            iVar69.a(new t((long) jVarArr2[i51].d()[2]));
            iVar69.a(new t((long) jVarArr2[i51].d()[3]));
            iVar69.a(new t((long) jVarArr2[i51].d()[4]));
            iVar69.a(new t((long) jVarArr2[i51].d()[5]));
            iVar69.a(new t((long) jVarArr2[i51].d()[6]));
            iVar69.a(new t((long) jVarArr2[i51].d()[7]));
            iVar69.a(new t((long) jVarArr2[i51].d()[8]));
            iVar67.a(new j2(iVar69));
            iVar69 = new org.bouncycastle.asn1.i();
            iVar66.a(new j2(iVar67));
            iVar67 = new org.bouncycastle.asn1.i();
        }
        iVar64.a(new j2(iVar66));
        org.bouncycastle.asn1.i iVar70 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar71 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar72 = new org.bouncycastle.asn1.i();
        org.bouncycastle.asn1.i iVar73 = new org.bouncycastle.asn1.i();
        for (int i52 = 0; i52 < fVar.a().length; i52++) {
            iVar71.a(new t((long) fVar.a()[i52]));
            iVar72.a(new t((long) fVar.d()[i52]));
            iVar73.a(new t((long) fVar.b()[i52]));
        }
        iVar70.a(new t((long) fVar.c()));
        iVar70.a(new j2(iVar71));
        iVar70.a(new j2(iVar72));
        iVar70.a(new j2(iVar73));
        iVar64.a(new j2(iVar70));
        org.bouncycastle.asn1.i iVar74 = new org.bouncycastle.asn1.i();
        for (b a10 : bVarArr3) {
            iVar74.a(a10);
        }
        iVar64.a(new j2(iVar74));
        return new j2(iVar64);
    }

    public c0 o() {
        return this.f104483a;
    }
}
