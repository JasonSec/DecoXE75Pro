package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class o0 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f10720b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f10721c = true;

    /* renamed from: d  reason: collision with root package name */
    static final String f10722d = "androidx.datastore.preferences.protobuf.Extension";

    /* renamed from: e  reason: collision with root package name */
    private static final Class<?> f10723e = h();

    /* renamed from: f  reason: collision with root package name */
    private static volatile o0 f10724f;

    /* renamed from: g  reason: collision with root package name */
    static final o0 f10725g = new o0(true);

    /* renamed from: a  reason: collision with root package name */
    private final Map<a, GeneratedMessageLite.h<?, ?>> f10726a;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Object f10727a;

        /* renamed from: b  reason: collision with root package name */
        private final int f10728b;

        a(Object obj, int i10) {
            this.f10727a = obj;
            this.f10728b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f10727a == aVar.f10727a && this.f10728b == aVar.f10728b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f10727a) * 65535) + this.f10728b;
        }
    }

    o0() {
        this.f10726a = new HashMap();
    }

    o0(o0 o0Var) {
        this.f10726a = o0Var == f10725g ? Collections.emptyMap() : Collections.unmodifiableMap(o0Var.f10726a);
    }

    o0(boolean z10) {
        this.f10726a = Collections.emptyMap();
    }

    public static o0 d() {
        o0 o0Var = f10724f;
        if (o0Var == null) {
            synchronized (o0.class) {
                o0Var = f10724f;
                if (o0Var == null) {
                    o0Var = f10721c ? n0.b() : f10725g;
                    f10724f = o0Var;
                }
            }
        }
        return o0Var;
    }

    public static boolean f() {
        return f10720b;
    }

    public static o0 g() {
        return f10721c ? n0.a() : new o0();
    }

    static Class<?> h() {
        try {
            return Class.forName(f10722d);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void i(boolean z10) {
        f10720b = z10;
    }

    public final void a(m0<?, ?> m0Var) {
        if (GeneratedMessageLite.h.class.isAssignableFrom(m0Var.getClass())) {
            b((GeneratedMessageLite.h) m0Var);
        }
        if (f10721c && n0.d(this)) {
            try {
                getClass().getMethod(ContactFragment.f68926y2, new Class[]{f10723e}).invoke(this, new Object[]{m0Var});
            } catch (Exception e10) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", new Object[]{m0Var}), e10);
            }
        }
    }

    public final void b(GeneratedMessageLite.h<?, ?> hVar) {
        this.f10726a.put(new a(hVar.h(), hVar.d()), hVar);
    }

    public <ContainingType extends y1> GeneratedMessageLite.h<ContainingType, ?> c(ContainingType containingtype, int i10) {
        return this.f10726a.get(new a(containingtype, i10));
    }

    public o0 e() {
        return new o0(this);
    }
}
