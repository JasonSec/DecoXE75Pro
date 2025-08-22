package io.reactivex.internal.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class o<T> implements ol.o<List<T>, List<T>> {

    /* renamed from: a  reason: collision with root package name */
    final Comparator<? super T> f90357a;

    public o(Comparator<? super T> comparator) {
        this.f90357a = comparator;
    }

    /* renamed from: a */
    public List<T> apply(List<T> list) throws Exception {
        Collections.sort(list, this.f90357a);
        return list;
    }
}
