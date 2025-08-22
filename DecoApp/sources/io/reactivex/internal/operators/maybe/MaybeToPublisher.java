package io.reactivex.internal.operators.maybe;

import io.reactivex.w;
import ol.o;

public enum MaybeToPublisher implements o<w<Object>, org.reactivestreams.o<Object>> {
    INSTANCE;

    public static <T> o<w<T>, org.reactivestreams.o<T>> instance() {
        return INSTANCE;
    }

    public org.reactivestreams.o<Object> apply(w<Object> wVar) throws Exception {
        return new MaybeToFlowable(wVar);
    }
}
