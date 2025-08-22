package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;
import net.posick.mdns.net.b;

final class e extends i {

    /* renamed from: f  reason: collision with root package name */
    private static final int f27334f = 8;

    /* renamed from: g  reason: collision with root package name */
    private static final int f27335g = 20;

    /* renamed from: h  reason: collision with root package name */
    private static final int f27336h = 16;

    /* renamed from: d  reason: collision with root package name */
    private final String f27337d;

    /* renamed from: e  reason: collision with root package name */
    private final String f27338e;

    e(a aVar, String str, String str2) {
        super(aVar);
        this.f27337d = str2;
        this.f27338e = str;
    }

    private void k(StringBuilder sb2, int i10) {
        int f10 = b().f(i10, 16);
        if (f10 != 38400) {
            sb2.append('(');
            sb2.append(this.f27337d);
            sb2.append(')');
            int i11 = f10 % 32;
            int i12 = f10 / 32;
            int i13 = (i12 % 12) + 1;
            int i14 = i12 / 12;
            if (i14 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i14);
            if (i13 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i13);
            if (i11 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i11);
        }
    }

    public String d() throws NotFoundException {
        if (c().n() == 84) {
            StringBuilder sb2 = new StringBuilder();
            f(sb2, 8);
            j(sb2, 48, 20);
            k(sb2, 68);
            return sb2.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* access modifiers changed from: protected */
    public void h(StringBuilder sb2, int i10) {
        sb2.append('(');
        sb2.append(this.f27338e);
        sb2.append(i10 / b.f93173o);
        sb2.append(')');
    }

    /* access modifiers changed from: protected */
    public int i(int i10) {
        return i10 % b.f93173o;
    }
}
