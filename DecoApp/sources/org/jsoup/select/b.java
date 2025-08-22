package org.jsoup.select;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.jsoup.internal.c;
import org.jsoup.nodes.Element;

abstract class b extends c {

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<c> f103202a;

    /* renamed from: b  reason: collision with root package name */
    int f103203b;

    static final class a extends b {
        a(Collection<c> collection) {
            super(collection);
        }

        a(c... cVarArr) {
            this((Collection<c>) Arrays.asList(cVarArr));
        }

        public boolean a(Element element, Element element2) {
            for (int i10 = 0; i10 < this.f103203b; i10++) {
                if (!this.f103202a.get(i10).a(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return c.j(this.f103202a, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
    }

    /* renamed from: org.jsoup.select.b$b  reason: collision with other inner class name */
    static final class C0709b extends b {
        C0709b() {
        }

        C0709b(Collection<c> collection) {
            if (this.f103203b > 1) {
                this.f103202a.add(new a(collection));
            } else {
                this.f103202a.addAll(collection);
            }
            d();
        }

        C0709b(c... cVarArr) {
            this((Collection<c>) Arrays.asList(cVarArr));
        }

        public boolean a(Element element, Element element2) {
            for (int i10 = 0; i10 < this.f103203b; i10++) {
                if (this.f103202a.get(i10).a(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        public void e(c cVar) {
            this.f103202a.add(cVar);
            d();
        }

        public String toString() {
            return c.j(this.f103202a, ", ");
        }
    }

    b() {
        this.f103203b = 0;
        this.f103202a = new ArrayList<>();
    }

    b(Collection<c> collection) {
        this();
        this.f103202a.addAll(collection);
        d();
    }

    /* access modifiers changed from: package-private */
    public void b(c cVar) {
        this.f103202a.set(this.f103203b - 1, cVar);
    }

    /* access modifiers changed from: package-private */
    public c c() {
        int i10 = this.f103203b;
        if (i10 > 0) {
            return this.f103202a.get(i10 - 1);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        this.f103203b = this.f103202a.size();
    }
}
