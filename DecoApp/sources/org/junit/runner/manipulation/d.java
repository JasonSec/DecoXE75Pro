package org.junit.runner.manipulation;

import java.util.Comparator;
import org.junit.runner.Description;

public class d implements Comparator<Description> {

    /* renamed from: b  reason: collision with root package name */
    public static final d f103412b = new d(new a());

    /* renamed from: a  reason: collision with root package name */
    private final Comparator<Description> f103413a;

    static class a implements Comparator<Description> {
        a() {
        }

        /* renamed from: a */
        public int compare(Description description, Description description2) {
            return 0;
        }
    }

    public d(Comparator<Description> comparator) {
        this.f103413a = comparator;
    }

    public void a(Object obj) {
        if (obj instanceof c) {
            ((c) obj).a(this);
        }
    }

    /* renamed from: b */
    public int compare(Description description, Description description2) {
        return this.f103413a.compare(description, description2);
    }
}
