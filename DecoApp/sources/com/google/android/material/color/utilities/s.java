package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class s implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f23560a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function f23561b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function f23562c;

    public /* synthetic */ s(Function function, Function function2, Function function3) {
        this.f23560a = function;
        this.f23561b = function2;
        this.f23562c = function3;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(z.b0(this.f23560a, this.f23561b, (a0) obj, this.f23562c));
    }
}
