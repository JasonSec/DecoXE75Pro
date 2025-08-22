package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.transition.g;
import com.bumptech.glide.request.transition.j;

public final class b<TranscodeType> extends m<b<TranscodeType>, TranscodeType> {
    @NonNull
    public static <TranscodeType> b<TranscodeType> i(int i10) {
        return (b) new b().f(i10);
    }

    @NonNull
    public static <TranscodeType> b<TranscodeType> j(@NonNull g<? super TranscodeType> gVar) {
        return (b) new b().g(gVar);
    }

    @NonNull
    public static <TranscodeType> b<TranscodeType> k(@NonNull j.a aVar) {
        return (b) new b().h(aVar);
    }

    @NonNull
    public static <TranscodeType> b<TranscodeType> l() {
        return (b) new b().b();
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }
}
