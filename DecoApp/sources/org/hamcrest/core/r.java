package org.hamcrest.core;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.hamcrest.g;
import org.hamcrest.o;

public abstract class r extends o<String> {

    /* renamed from: c  reason: collision with root package name */
    protected final String f102875c;

    protected r(String str) {
        this.f102875c = str;
    }

    public void describeTo(g gVar) {
        gVar.c("a string ").c(i()).c(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).d(this.f102875c);
    }

    /* renamed from: f */
    public void d(String str, g gVar) {
        gVar.c("was \"").c(str).c("\"");
    }

    /* access modifiers changed from: protected */
    public abstract boolean g(String str);

    /* renamed from: h */
    public boolean e(String str) {
        return g(str);
    }

    /* access modifiers changed from: protected */
    public abstract String i();
}
