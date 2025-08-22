package com.google.zxing.aztec.encoder;

import com.google.zxing.common.a;
import kotlin.text.y;

final class b extends g {

    /* renamed from: c  reason: collision with root package name */
    private final short f26848c;

    /* renamed from: d  reason: collision with root package name */
    private final short f26849d;

    b(g gVar, int i10, int i11) {
        super(gVar);
        this.f26848c = (short) i10;
        this.f26849d = (short) i11;
    }

    public void c(a aVar, byte[] bArr) {
        int i10;
        int i11 = 0;
        while (true) {
            short s10 = this.f26849d;
            if (i11 < s10) {
                if (i11 == 0 || (i11 == 31 && s10 <= 62)) {
                    int i12 = 5;
                    aVar.d(31, 5);
                    short s11 = this.f26849d;
                    if (s11 > 62) {
                        i10 = s11 - 31;
                        i12 = 16;
                    } else if (i11 == 0) {
                        aVar.d(Math.min(s11, 31), 5);
                    } else {
                        i10 = s11 - 31;
                    }
                    aVar.d(i10, i12);
                }
                aVar.d(bArr[this.f26848c + i11], 8);
                i11++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append(this.f26848c);
        sb2.append("::");
        sb2.append((this.f26848c + this.f26849d) - 1);
        sb2.append(y.f92899f);
        return sb2.toString();
    }
}
