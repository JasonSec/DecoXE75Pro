package com.google.android.material.color.utilities;

import java.util.function.BiFunction;
import java.util.function.Function;

public final /* synthetic */ class u implements BiFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f23565a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0 f23566b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function f23567c;

    public /* synthetic */ u(Function function, a0 a0Var, Function function2) {
        this.f23565a = function;
        this.f23566b = a0Var;
        this.f23567c = function2;
    }

    public final Object apply(Object obj, Object obj2) {
        return z.Y(this.f23565a, this.f23566b, this.f23567c, (Double) obj, (Double) obj2);
    }
}
