package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class g implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f23500a;

    public /* synthetic */ g(Function function) {
        this.f23500a = function;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(((v6) this.f23500a.apply((a0) obj)).f());
    }
}
