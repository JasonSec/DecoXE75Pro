package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class r implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f23550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function f23551b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function f23552c;

    public /* synthetic */ r(Function function, Function function2, Function function3) {
        this.f23550a = function;
        this.f23551b = function2;
        this.f23552c = function3;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(z.c0(this.f23550a, this.f23551b, (a0) obj, this.f23552c));
    }
}
