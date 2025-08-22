package io.reactivex;

import io.reactivex.annotations.NonNull;

public interface v<Downstream, Upstream> {
    @NonNull
    t<? super Upstream> a(@NonNull t<? super Downstream> tVar) throws Exception;
}
