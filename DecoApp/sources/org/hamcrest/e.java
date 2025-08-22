package org.hamcrest;

public abstract class e<T> extends b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f102876a;

    public e(String str) {
        if (str != null) {
            this.f102876a = str;
            return;
        }
        throw new IllegalArgumentException("Description should be non null!");
    }

    public final void describeTo(g gVar) {
        gVar.c(this.f102876a);
    }
}
