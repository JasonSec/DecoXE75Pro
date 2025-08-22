package androidx.datastore.preferences.protobuf;

final class r1 implements x2 {

    /* renamed from: b  reason: collision with root package name */
    private static final x1 f10744b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final x1 f10745a;

    static class a implements x1 {
        a() {
        }

        public w1 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        public boolean b(Class<?> cls) {
            return false;
        }
    }

    private static class b implements x1 {

        /* renamed from: a  reason: collision with root package name */
        private x1[] f10746a;

        b(x1... x1VarArr) {
            this.f10746a = x1VarArr;
        }

        public w1 a(Class<?> cls) {
            for (x1 x1Var : this.f10746a) {
                if (x1Var.b(cls)) {
                    return x1Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        public boolean b(Class<?> cls) {
            for (x1 b10 : this.f10746a) {
                if (b10.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public r1() {
        this(b());
    }

    private r1(x1 x1Var) {
        this.f10745a = (x1) h1.e(x1Var, "messageInfoFactory");
    }

    private static x1 b() {
        return new b(b1.c(), c());
    }

    private static x1 c() {
        try {
            return (x1) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            return f10744b;
        }
    }

    private static boolean d(w1 w1Var) {
        return w1Var.g() == ProtoSyntax.PROTO2;
    }

    private static <T> w2<T> e(Class<T> cls, w1 w1Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            if (d(w1Var)) {
                return b2.Q(cls, w1Var, k2.b(), n1.b(), y2.S(), r0.b(), v1.b());
            }
            return b2.Q(cls, w1Var, k2.b(), n1.b(), y2.S(), (p0<?>) null, v1.b());
        } else if (d(w1Var)) {
            return b2.Q(cls, w1Var, k2.a(), n1.a(), y2.K(), r0.a(), v1.a());
        } else {
            return b2.Q(cls, w1Var, k2.a(), n1.a(), y2.L(), (p0<?>) null, v1.a());
        }
    }

    public <T> w2<T> a(Class<T> cls) {
        u3<?, ?> K;
        p0<?> a10;
        y2.M(cls);
        w1 a11 = this.f10745a.a(cls);
        if (!a11.a()) {
            return e(cls, a11);
        }
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            K = y2.S();
            a10 = r0.b();
        } else {
            K = y2.K();
            a10 = r0.a();
        }
        return c2.k(K, a10, a11.b());
    }
}
