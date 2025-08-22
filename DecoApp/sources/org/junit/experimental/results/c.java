package org.junit.experimental.results;

import org.hamcrest.g;
import org.hamcrest.j;
import org.hamcrest.o;

public class c {

    static class a extends o<b> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f103259c;

        a(int i10) {
            this.f103259c = i10;
        }

        public void describeTo(g gVar) {
            gVar.c("has " + this.f103259c + " failures");
        }

        /* renamed from: f */
        public boolean e(b bVar) {
            return bVar.a() == this.f103259c;
        }
    }

    static class b extends org.hamcrest.b<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f103260a;

        b(String str) {
            this.f103260a = str;
        }

        public boolean c(Object obj) {
            return obj.toString().contains(this.f103260a) && c.a(1).c(obj);
        }

        public void describeTo(g gVar) {
            gVar.c("has single failure containing " + this.f103260a);
        }
    }

    /* renamed from: org.junit.experimental.results.c$c  reason: collision with other inner class name */
    static class C0715c extends org.hamcrest.b<b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f103261a;

        C0715c(String str) {
            this.f103261a = str;
        }

        public boolean c(Object obj) {
            return obj.toString().contains(this.f103261a);
        }

        public void describeTo(g gVar) {
            gVar.c("has failure containing " + this.f103261a);
        }
    }

    public static j<b> a(int i10) {
        return new a(i10);
    }

    public static j<b> b(String str) {
        return new C0715c(str);
    }

    public static j<Object> c(String str) {
        return new b(str);
    }

    public static j<b> d() {
        return a(0);
    }
}
