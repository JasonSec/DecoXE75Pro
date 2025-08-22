package com.bumptech.glide.load;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;

public class d<T> implements i<T> {

    /* renamed from: c  reason: collision with root package name */
    private final Collection<? extends i<T>> f18635c;

    public d(@NonNull Collection<? extends i<T>> collection) {
        if (!collection.isEmpty()) {
            this.f18635c = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @SafeVarargs
    public d(@NonNull i<T>... iVarArr) {
        if (iVarArr.length != 0) {
            this.f18635c = Arrays.asList(iVarArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @NonNull
    public s<T> a(@NonNull Context context, @NonNull s<T> sVar, int i10, int i11) {
        s<T> sVar2 = sVar;
        for (i a10 : this.f18635c) {
            s<T> a11 = a10.a(context, sVar2, i10, i11);
            if (sVar2 != null && !sVar2.equals(sVar) && !sVar2.equals(a11)) {
                sVar2.c();
            }
            sVar2 = a11;
        }
        return sVar2;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        for (i b10 : this.f18635c) {
            b10.b(messageDigest);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f18635c.equals(((d) obj).f18635c);
        }
        return false;
    }

    public int hashCode() {
        return this.f18635c.hashCode();
    }
}
