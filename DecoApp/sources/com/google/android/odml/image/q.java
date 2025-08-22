package com.google.android.odml.image;

import android.media.Image;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
final class q implements o {

    /* renamed from: a  reason: collision with root package name */
    private final Image f25830a;

    /* renamed from: b  reason: collision with root package name */
    private final e f25831b;

    public q(Image image) {
        this.f25830a = image;
        j jVar = new j();
        jVar.b(3);
        int format = image.getFormat();
        jVar.a(format == 42 ? 1 : format == 41 ? 2 : format != 35 ? format != 256 ? 0 : 9 : 7);
        this.f25831b = jVar.c();
    }

    public final Image a() {
        return this.f25830a;
    }

    public final e zzb() {
        return this.f25831b;
    }

    public final void zzc() {
        this.f25830a.close();
    }
}
