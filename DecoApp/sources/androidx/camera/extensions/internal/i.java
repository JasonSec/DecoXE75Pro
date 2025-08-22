package androidx.camera.extensions.internal;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.y1;
import androidx.camera.extensions.impl.ExtensionVersionImpl;

@RequiresApi(21)
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5040a = "ExtenderVersion";

    /* renamed from: b  reason: collision with root package name */
    private static volatile i f5041b;

    private static class a extends i {
        a() {
        }

        /* access modifiers changed from: package-private */
        public o c() {
            return null;
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            return false;
        }
    }

    private static class b extends i {

        /* renamed from: d  reason: collision with root package name */
        private static ExtensionVersionImpl f5042d;

        /* renamed from: c  reason: collision with root package name */
        private o f5043c;

        b() {
            if (f5042d == null) {
                f5042d = new ExtensionVersionImpl();
            }
            o p10 = o.p(f5042d.checkApiVersion(p.a().c()));
            if (p10 != null && p.a().b().k() == p10.k()) {
                this.f5043c = p10;
            }
            y1.a(i.f5040a, "Selected vendor runtime: " + this.f5043c);
        }

        /* access modifiers changed from: package-private */
        public o c() {
            return this.f5043c;
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            try {
                return f5042d.isAdvancedExtenderImplemented();
            } catch (NoSuchMethodError unused) {
                return false;
            }
        }
    }

    private static i a() {
        if (f5041b != null) {
            return f5041b;
        }
        synchronized (i.class) {
            if (f5041b == null) {
                try {
                    f5041b = new b();
                } catch (NoClassDefFoundError unused) {
                    y1.a(f5040a, "No versioning extender found. Falling back to default.");
                    f5041b = new a();
                }
            }
        }
        return f5041b;
    }

    @Nullable
    public static o b() {
        return a().c();
    }

    public static boolean d() {
        return a().e();
    }

    public static boolean f() {
        return a().c() != null;
    }

    /* access modifiers changed from: package-private */
    public abstract o c();

    /* access modifiers changed from: package-private */
    public abstract boolean e();
}
