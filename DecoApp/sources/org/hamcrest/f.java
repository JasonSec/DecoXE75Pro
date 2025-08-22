package org.hamcrest;

public abstract class f<T> extends o<T> {

    /* renamed from: c  reason: collision with root package name */
    private final String f102877c;

    public f(String str) {
        if (str != null) {
            this.f102877c = str;
            return;
        }
        throw new IllegalArgumentException("Description must be non null!");
    }

    public final void describeTo(g gVar) {
        gVar.c(this.f102877c);
    }
}
