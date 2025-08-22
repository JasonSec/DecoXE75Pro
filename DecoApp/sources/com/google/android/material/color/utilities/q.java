package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class q implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f23546a;

    public /* synthetic */ q(Function function) {
        this.f23546a = function;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(((v6) this.f23546a.apply((a0) obj)).d());
    }
}
