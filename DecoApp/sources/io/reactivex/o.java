package io.reactivex;

import io.reactivex.annotations.NonNull;
import org.reactivestreams.p;
import org.reactivestreams.q;

public interface o<T> extends p<T> {
    void onSubscribe(@NonNull q qVar);
}
