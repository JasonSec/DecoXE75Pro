package com.bumptech.glide.load.engine.cache;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.j;

public class i extends j<c, s<?>> implements j {

    /* renamed from: e  reason: collision with root package name */
    private j.a f18857e;

    public i(long j10) {
        super(j10);
    }

    @SuppressLint({"InlinedApi"})
    public void a(int i10) {
        if (i10 >= 40) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            p(getMaxSize() / 2);
        }
    }

    @Nullable
    public /* bridge */ /* synthetic */ s e(@NonNull c cVar, @Nullable s sVar) {
        return (s) super.n(cVar, sVar);
    }

    @Nullable
    public /* bridge */ /* synthetic */ s f(@NonNull c cVar) {
        return (s) super.o(cVar);
    }

    public void g(@NonNull j.a aVar) {
        this.f18857e = aVar;
    }

    /* access modifiers changed from: protected */
    /* renamed from: q */
    public int l(@Nullable s<?> sVar) {
        return sVar == null ? super.l(null) : sVar.a();
    }

    /* access modifiers changed from: protected */
    /* renamed from: r */
    public void m(@NonNull c cVar, @Nullable s<?> sVar) {
        j.a aVar = this.f18857e;
        if (aVar != null && sVar != null) {
            aVar.a(sVar);
        }
    }
}
