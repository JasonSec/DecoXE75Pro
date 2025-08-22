package androidx.camera.extensions.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public class p {

    /* renamed from: b  reason: collision with root package name */
    private static final p f5071b = new p("1.2.0");

    /* renamed from: a  reason: collision with root package name */
    private final o f5072a;

    p(int i10, int i11, int i12, String str) {
        this.f5072a = o.g(i10, i11, i12, str);
    }

    public p(@NonNull String str) {
        this.f5072a = o.p(str);
    }

    @NonNull
    public static p a() {
        return f5071b;
    }

    @NonNull
    public o b() {
        return this.f5072a;
    }

    @NonNull
    public String c() {
        return this.f5072a.toString();
    }
}
