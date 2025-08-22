package com.google.android.material.color.utilities;

import java.util.function.BiFunction;
import java.util.function.Function;

public final /* synthetic */ class p implements BiFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f23544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0 f23545b;

    public /* synthetic */ p(Function function, a0 a0Var) {
        this.f23544a = function;
        this.f23545b = a0Var;
    }

    public final Object apply(Object obj, Object obj2) {
        return z.W(this.f23544a, this.f23545b, (Double) obj, (Double) obj2);
    }
}
