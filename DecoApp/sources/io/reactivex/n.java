package io.reactivex;

import io.reactivex.annotations.NonNull;
import org.reactivestreams.p;

public interface n<Downstream, Upstream> {
    @NonNull
    p<? super Upstream> a(@NonNull p<? super Downstream> pVar) throws Exception;
}
