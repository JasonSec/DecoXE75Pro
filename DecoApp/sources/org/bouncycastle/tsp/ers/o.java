package org.bouncycastle.tsp.ers;

import dp.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.tsp.i;

class o {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<byte[]> f102329a = new b();

    private o() {
    }

    static List<byte[]> a(org.bouncycastle.operator.o oVar, List<g> list) {
        q qVar = new q();
        for (int i10 = 0; i10 != list.size(); i10++) {
            qVar.a(list.get(i10).a(oVar));
        }
        return qVar.b();
    }

    static List<byte[]> b(byte[][] bArr) {
        q qVar = new q();
        for (int i10 = 0; i10 != bArr.length; i10++) {
            qVar.a(bArr[i10]);
        }
        return qVar.b();
    }

    static byte[] c(org.bouncycastle.operator.o oVar, byte[] bArr, byte[] bArr2) {
        return f102329a.compare(bArr, bArr2) <= 0 ? h(oVar, bArr, bArr2) : h(oVar, bArr2, bArr);
    }

    static byte[] d(org.bouncycastle.operator.o oVar, byte[][] bArr) {
        return bArr.length == 2 ? c(oVar, bArr[0], bArr[1]) : f(oVar, b(bArr).iterator());
    }

    static byte[] e(org.bouncycastle.operator.o oVar, InputStream inputStream) {
        try {
            OutputStream outputStream = oVar.getOutputStream();
            c.b(inputStream, outputStream);
            outputStream.close();
            return oVar.c();
        } catch (IOException e10) {
            throw p.a("unable to calculate hash: " + e10.getMessage(), e10);
        }
    }

    static byte[] f(org.bouncycastle.operator.o oVar, Iterator<byte[]> it2) {
        try {
            OutputStream outputStream = oVar.getOutputStream();
            while (it2.hasNext()) {
                outputStream.write(it2.next());
            }
            outputStream.close();
            return oVar.c();
        } catch (IOException e10) {
            throw p.a("unable to calculate hash: " + e10.getMessage(), e10);
        }
    }

    static byte[] g(org.bouncycastle.operator.o oVar, byte[] bArr) {
        try {
            OutputStream outputStream = oVar.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            return oVar.c();
        } catch (IOException e10) {
            throw p.a("unable to calculate hash: " + e10.getMessage(), e10);
        }
    }

    static byte[] h(org.bouncycastle.operator.o oVar, byte[] bArr, byte[] bArr2) {
        try {
            OutputStream outputStream = oVar.getOutputStream();
            outputStream.write(bArr);
            outputStream.write(bArr2);
            outputStream.close();
            return oVar.c();
        } catch (IOException e10) {
            throw p.a("unable to calculate hash: " + e10.getMessage(), e10);
        }
    }

    static byte[] i(org.bouncycastle.operator.o oVar, i iVar) {
        byte[][] Q = iVar.Q();
        return Q.length > 1 ? f(oVar, b(Q).iterator()) : Q[0];
    }
}
