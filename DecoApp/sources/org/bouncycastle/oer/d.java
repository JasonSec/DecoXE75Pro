package org.bouncycastle.oer;

import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: c  reason: collision with root package name */
    public static final d f100550c = new d(false, (h) null);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f100551a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final h f100552b;

    class a implements PrivilegedAction<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f100553a;

        a(Class cls) {
            this.f100553a = cls;
        }

        public T run() {
            try {
                Method method = this.f100553a.getMethod("getInstance", new Class[]{Object.class});
                return this.f100553a.cast(method.invoke((Object) null, new Object[]{d.this.f100552b}));
            } catch (Exception e10) {
                throw new IllegalStateException("could not invoke getInstance on type " + e10.getMessage(), e10);
            }
        }
    }

    private d(boolean z10, h hVar) {
        this.f100551a = z10;
        this.f100552b = hVar;
    }

    public static d L(Object obj) {
        return obj instanceof d ? (d) obj : obj instanceof h ? new d(true, (h) obj) : f100550c;
    }

    public static <T> T S(Class<T> cls, Object obj) {
        d L = L(obj);
        if (!L.f100551a) {
            return null;
        }
        return L.Q(cls);
    }

    public h K() {
        return !this.f100551a ? f100550c : this.f100552b;
    }

    public <T> T Q(Class<T> cls) {
        if (this.f100551a) {
            return this.f100552b.getClass().isInstance(cls) ? cls.cast(this.f100552b) : AccessController.doPrivileged(new a(cls));
        }
        return null;
    }

    public boolean T() {
        return this.f100551a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f100551a != dVar.f100551a) {
            return false;
        }
        h hVar = this.f100552b;
        h hVar2 = dVar.f100552b;
        return hVar != null ? hVar.equals(hVar2) : hVar2 == null;
    }

    public int hashCode() {
        int hashCode = ((super.hashCode() * 31) + (this.f100551a ? 1 : 0)) * 31;
        h hVar = this.f100552b;
        return hashCode + (hVar != null ? hVar.hashCode() : 0);
    }

    public c0 o() {
        if (this.f100551a) {
            return K().o();
        }
        throw new RuntimeException("bang");
    }

    public String toString() {
        if (!this.f100551a) {
            return "ABSENT";
        }
        return "OPTIONAL(" + this.f100552b + ")";
    }
}
