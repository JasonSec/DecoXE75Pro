package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.b;
import com.google.zxing.common.a;
import com.google.zxing.k;
import java.util.Map;

public final class s extends x {

    /* renamed from: k  reason: collision with root package name */
    private final x f27365k = new h();

    private static k s(k kVar) throws FormatException {
        String g10 = kVar.g();
        if (g10.charAt(0) == '0') {
            k kVar2 = new k(g10.substring(1), (byte[]) null, kVar.f(), BarcodeFormat.UPC_A);
            if (kVar.e() != null) {
                kVar2.i(kVar.e());
            }
            return kVar2;
        }
        throw FormatException.getFormatInstance();
    }

    public k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return s(this.f27365k.a(bVar, map));
    }

    public k b(int i10, a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return s(this.f27365k.b(i10, aVar, map));
    }

    public k c(b bVar) throws NotFoundException, FormatException {
        return s(this.f27365k.c(bVar));
    }

    /* access modifiers changed from: protected */
    public int l(a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        return this.f27365k.l(aVar, iArr, sb2);
    }

    public k m(int i10, a aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return s(this.f27365k.m(i10, aVar, iArr, map));
    }

    /* access modifiers changed from: package-private */
    public BarcodeFormat q() {
        return BarcodeFormat.UPC_A;
    }
}
