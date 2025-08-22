package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.prefill.d;
import com.bumptech.glide.util.n;
import java.util.HashMap;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final j f19045a;

    /* renamed from: b  reason: collision with root package name */
    private final e f19046b;

    /* renamed from: c  reason: collision with root package name */
    private final DecodeFormat f19047c;

    /* renamed from: d  reason: collision with root package name */
    private a f19048d;

    public b(j jVar, e eVar, DecodeFormat decodeFormat) {
        this.f19045a = jVar;
        this.f19046b = eVar;
        this.f19047c = decodeFormat;
    }

    private static int b(d dVar) {
        return n.g(dVar.d(), dVar.b(), dVar.a());
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public c a(d... dVarArr) {
        long maxSize = (this.f19045a.getMaxSize() - this.f19045a.d()) + this.f19046b.getMaxSize();
        int i10 = 0;
        for (d c10 : dVarArr) {
            i10 += c10.c();
        }
        float f10 = ((float) maxSize) / ((float) i10);
        HashMap hashMap = new HashMap();
        for (d dVar : dVarArr) {
            hashMap.put(dVar, Integer.valueOf(Math.round(((float) dVar.c()) * f10) / b(dVar)));
        }
        return new c(hashMap);
    }

    public void c(d.a... aVarArr) {
        a aVar = this.f19048d;
        if (aVar != null) {
            aVar.b();
        }
        d[] dVarArr = new d[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            d.a aVar2 = aVarArr[i10];
            if (aVar2.b() == null) {
                aVar2.c(this.f19047c == DecodeFormat.PREFER_ARGB_8888 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            dVarArr[i10] = aVar2.a();
        }
        a aVar3 = new a(this.f19046b, this.f19045a, a(dVarArr));
        this.f19048d = aVar3;
        n.x(aVar3);
    }
}
