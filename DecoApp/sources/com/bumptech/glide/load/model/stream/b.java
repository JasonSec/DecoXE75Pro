package com.bumptech.glide.load.model.stream;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.h;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import com.bumptech.glide.load.model.s;
import java.io.InputStream;

public class b implements o<h, InputStream> {

    /* renamed from: b  reason: collision with root package name */
    public static final e<Integer> f19201b = e.g("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final n<h, h> f19202a;

    public static class a implements p<h, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final n<h, h> f19203a = new n<>(500);

        public void c() {
        }

        @NonNull
        public o<h, InputStream> d(s sVar) {
            return new b(this.f19203a);
        }
    }

    public b() {
        this((n<h, h>) null);
    }

    public b(@Nullable n<h, h> nVar) {
        this.f19202a = nVar;
    }

    /* renamed from: c */
    public o.a<InputStream> b(@NonNull h hVar, int i10, int i11, @NonNull f fVar) {
        n<h, h> nVar = this.f19202a;
        if (nVar != null) {
            h b10 = nVar.b(hVar, 0, 0);
            if (b10 == null) {
                this.f19202a.c(hVar, 0, 0, hVar);
            } else {
                hVar = b10;
            }
        }
        return new o.a<>(hVar, new j(hVar, ((Integer) fVar.c(f19201b)).intValue()));
    }

    /* renamed from: d */
    public boolean a(@NonNull h hVar) {
        return true;
    }
}
