package com.google.android.icing.protobuf;

import com.google.android.icing.protobuf.GeneratedMessageLite;
import com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class o0 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f15847b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f15848c = true;

    /* renamed from: d  reason: collision with root package name */
    static final String f15849d = "com.google.android.icing.protobuf.Extension";

    /* renamed from: e  reason: collision with root package name */
    private static final Class<?> f15850e = h();

    /* renamed from: f  reason: collision with root package name */
    private static volatile o0 f15851f;

    /* renamed from: g  reason: collision with root package name */
    static final o0 f15852g = new o0(true);

    /* renamed from: a  reason: collision with root package name */
    private final Map<a, GeneratedMessageLite.h<?, ?>> f15853a;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Object f15854a;

        /* renamed from: b  reason: collision with root package name */
        private final int f15855b;

        a(Object obj, int i10) {
            this.f15854a = obj;
            this.f15855b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15854a == aVar.f15854a && this.f15855b == aVar.f15855b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f15854a) * 65535) + this.f15855b;
        }
    }

    o0() {
        this.f15853a = new HashMap();
    }

    o0(o0 o0Var) {
        this.f15853a = o0Var == f15852g ? Collections.emptyMap() : Collections.unmodifiableMap(o0Var.f15853a);
    }

    o0(boolean z10) {
        this.f15853a = Collections.emptyMap();
    }

    public static o0 d() {
        o0 o0Var = f15851f;
        if (o0Var == null) {
            synchronized (o0.class) {
                o0Var = f15851f;
                if (o0Var == null) {
                    o0Var = f15848c ? n0.b() : f15852g;
                    f15851f = o0Var;
                }
            }
        }
        return o0Var;
    }

    public static boolean f() {
        return f15847b;
    }

    public static o0 g() {
        return f15848c ? n0.a() : new o0();
    }

    static Class<?> h() {
        try {
            return Class.forName(f15849d);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void i(boolean z10) {
        f15847b = z10;
    }

    public final void a(m0<?, ?> m0Var) {
        if (GeneratedMessageLite.h.class.isAssignableFrom(m0Var.getClass())) {
            b((GeneratedMessageLite.h) m0Var);
        }
        if (f15848c && n0.d(this)) {
            try {
                getClass().getMethod(ContactFragment.f68926y2, new Class[]{f15850e}).invoke(this, new Object[]{m0Var});
            } catch (Exception e10) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", new Object[]{m0Var}), e10);
            }
        }
    }

    public final void b(GeneratedMessageLite.h<?, ?> hVar) {
        this.f15853a.put(new a(hVar.h(), hVar.d()), hVar);
    }

    public <ContainingType extends y1> GeneratedMessageLite.h<ContainingType, ?> c(ContainingType containingtype, int i10) {
        return this.f15853a.get(new a(containingtype, i10));
    }

    public o0 e() {
        return new o0(this);
    }
}
