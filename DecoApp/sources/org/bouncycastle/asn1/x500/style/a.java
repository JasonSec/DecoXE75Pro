package org.bouncycastle.asn1.x500.style;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.x500.c;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x500.f;
import org.bouncycastle.asn1.y;

public abstract class a implements f {
    private int i(h hVar) {
        return d.d(hVar).hashCode();
    }

    public static Hashtable j(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable2.put(nextElement, hashtable.get(nextElement));
        }
        return hashtable2;
    }

    private boolean l(boolean z10, c cVar, c[] cVarArr) {
        if (z10) {
            int length = cVarArr.length - 1;
            while (length >= 0) {
                c cVar2 = cVarArr[length];
                if (cVar2 == null || !m(cVar, cVar2)) {
                    length--;
                } else {
                    cVarArr[length] = null;
                    return true;
                }
            }
        } else {
            int i10 = 0;
            while (i10 != cVarArr.length) {
                c cVar3 = cVarArr[i10];
                if (cVar3 == null || !m(cVar, cVar3)) {
                    i10++;
                } else {
                    cVarArr[i10] = null;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean a(d dVar, d dVar2) {
        c[] T = dVar.T();
        c[] T2 = dVar2.T();
        if (T.length != T2.length) {
            return false;
        }
        boolean z10 = (T[0].L() == null || T2[0].L() == null) ? false : !T[0].L().K().T(T2[0].L().K());
        for (int i10 = 0; i10 != T.length; i10++) {
            if (!l(z10, T[i10], T2)) {
                return false;
            }
        }
        return true;
    }

    public int d(d dVar) {
        c[] T = dVar.T();
        int i10 = 0;
        for (int i11 = 0; i11 != T.length; i11++) {
            if (T[i11].T()) {
                org.bouncycastle.asn1.x500.a[] S = T[i11].S();
                for (int i12 = 0; i12 != S.length; i12++) {
                    i10 = (i10 ^ S[i12].K().hashCode()) ^ i(S[i12].L());
                }
            } else {
                i10 = (i10 ^ T[i11].L().K().hashCode()) ^ i(T[i11].L().L());
            }
        }
        return i10;
    }

    public h e(y yVar, String str) {
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            return k(yVar, str);
        }
        try {
            return d.q(str, 1);
        } catch (IOException unused) {
            throw new ASN1ParsingException("can't recode value for oid " + yVar.d0());
        }
    }

    /* access modifiers changed from: protected */
    public h k(y yVar, String str) {
        return new p2(str);
    }

    /* access modifiers changed from: protected */
    public boolean m(c cVar, c cVar2) {
        return d.k(cVar, cVar2);
    }
}
