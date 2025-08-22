package jcifs.internal.smb2.info;

import java.util.ArrayList;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import jcifs.smb.j;
import tl.g;
import vl.c;
import wl.a;

public class b extends d {

    /* renamed from: p1  reason: collision with root package name */
    public static final int f91407p1 = 72;

    /* renamed from: n1  reason: collision with root package name */
    private final byte f91408n1;

    /* renamed from: o1  reason: collision with root package name */
    private j[] f91409o1;

    public b(g gVar, byte b10) {
        super(gVar);
        this.f91408n1 = b10;
    }

    private c i1() {
        if (this.f91408n1 == 3) {
            return new c(A0(), true);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 9) {
            int a10 = a.a(bArr, i10 + 2) + H0();
            int i11 = i10 + 4;
            int b10 = a.b(bArr, i11);
            int i12 = i11 + 4;
            ArrayList arrayList = new ArrayList();
            do {
                c i13 = i1();
                if (i13 == null) {
                    break;
                }
                i13.f(bArr, i12, b10);
                arrayList.add(i13);
                int g10 = i13.g();
                if (g10 <= 0) {
                    break;
                }
                i12 += g10;
            } while (i12 >= a10 + b10);
            this.f91409o1 = (j[]) arrayList.toArray(new j[arrayList.size()]);
            return i12 - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 9");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public j[] j1() {
        return this.f91409o1;
    }
}
