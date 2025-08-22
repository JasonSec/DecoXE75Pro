package org.hamcrest;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.hamcrest.internal.b;

public abstract class i<T, U> extends n<T> {

    /* renamed from: f  reason: collision with root package name */
    private static final b f102879f = new b("featureValueOf", 1, 0);

    /* renamed from: c  reason: collision with root package name */
    private final j<? super U> f102880c;

    /* renamed from: d  reason: collision with root package name */
    private final String f102881d;

    /* renamed from: e  reason: collision with root package name */
    private final String f102882e;

    public i(j<? super U> jVar, String str, String str2) {
        super(f102879f);
        this.f102880c = jVar;
        this.f102881d = str;
        this.f102882e = str2;
    }

    /* access modifiers changed from: protected */
    public boolean d(T t10, g gVar) {
        Object e10 = e(t10);
        if (this.f102880c.c(e10)) {
            return true;
        }
        gVar.c(this.f102882e).c(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        this.f102880c.a(e10, gVar);
        return false;
    }

    public final void describeTo(g gVar) {
        gVar.c(this.f102881d).c(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).b(this.f102880c);
    }

    /* access modifiers changed from: protected */
    public abstract U e(T t10);
}
