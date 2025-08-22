package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.layout.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0002\u000b\u000fB\u001f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0000X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u001eR\u0014\u0010\"\u001a\u00020 8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010!R\u0014\u0010%\u001a\u00020#8VX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010$¨\u0006("}, d2 = {"Landroidx/window/layout/m;", "Landroidx/window/layout/l;", "", "toString", "", "other", "", "equals", "", "hashCode", "Landroidx/window/core/b;", "a", "Landroidx/window/core/b;", "featureBounds", "Landroidx/window/layout/m$b;", "b", "Landroidx/window/layout/m$b;", "d", "()Landroidx/window/layout/m$b;", "type", "Landroidx/window/layout/l$c;", "c", "Landroidx/window/layout/l$c;", "getState", "()Landroidx/window/layout/l$c;", "state", "Landroid/graphics/Rect;", "getBounds", "()Landroid/graphics/Rect;", "bounds", "()Z", "isSeparating", "Landroidx/window/layout/l$a;", "()Landroidx/window/layout/l$a;", "occlusionType", "Landroidx/window/layout/l$b;", "()Landroidx/window/layout/l$b;", "orientation", "<init>", "(Landroidx/window/core/b;Landroidx/window/layout/m$b;Landroidx/window/layout/l$c;)V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class m implements l {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f15434d = new a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final androidx.window.core.b f15435a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f15436b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final l.c f15437c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/window/layout/m$a;", "", "Landroidx/window/core/b;", "bounds", "Lkotlin/d1;", "a", "(Landroidx/window/core/b;)V", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final void a(@NotNull androidx.window.core.b bVar) {
            f0.p(bVar, "bounds");
            boolean z10 = false;
            if ((bVar.f() == 0 && bVar.b() == 0) ? false : true) {
                if (bVar.c() == 0 || bVar.e() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features".toString());
                }
                return;
            }
            throw new IllegalArgumentException("Bounds must be non zero".toString());
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\u0004B\u0011\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/window/layout/m$b;", "", "", "toString", "a", "Ljava/lang/String;", "description", "<init>", "(Ljava/lang/String;)V", "b", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f15438b = new a((u) null);
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final b f15439c = new b("FOLD");
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final b f15440d = new b("HINGE");
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f15441a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/window/layout/m$b$a;", "", "Landroidx/window/layout/m$b;", "FOLD", "Landroidx/window/layout/m$b;", "a", "()Landroidx/window/layout/m$b;", "HINGE", "b", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }

            @NotNull
            public final b a() {
                return b.f15439c;
            }

            @NotNull
            public final b b() {
                return b.f15440d;
            }
        }

        private b(String str) {
            this.f15441a = str;
        }

        @NotNull
        public String toString() {
            return this.f15441a;
        }
    }

    public m(@NotNull androidx.window.core.b bVar, @NotNull b bVar2, @NotNull l.c cVar) {
        f0.p(bVar, "featureBounds");
        f0.p(bVar2, "type");
        f0.p(cVar, "state");
        this.f15435a = bVar;
        this.f15436b = bVar2;
        this.f15437c = cVar;
        f15434d.a(bVar);
    }

    public boolean a() {
        b bVar = this.f15436b;
        b.a aVar = b.f15438b;
        if (f0.g(bVar, aVar.b())) {
            return true;
        }
        return f0.g(this.f15436b, aVar.a()) && f0.g(getState(), l.c.f15432d);
    }

    @NotNull
    public l.b b() {
        return this.f15435a.f() > this.f15435a.b() ? l.b.f15428d : l.b.f15427c;
    }

    @NotNull
    public l.a c() {
        return (this.f15435a.f() == 0 || this.f15435a.b() == 0) ? l.a.f15423c : l.a.f15424d;
    }

    @NotNull
    public final b d() {
        return this.f15436b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f0.g(m.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj != null) {
            m mVar = (m) obj;
            return f0.g(this.f15435a, mVar.f15435a) && f0.g(this.f15436b, mVar.f15436b) && f0.g(getState(), mVar.getState());
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
    }

    @NotNull
    public Rect getBounds() {
        return this.f15435a.i();
    }

    @NotNull
    public l.c getState() {
        return this.f15437c;
    }

    public int hashCode() {
        return (((this.f15435a.hashCode() * 31) + this.f15436b.hashCode()) * 31) + getState().hashCode();
    }

    @NotNull
    public String toString() {
        return m.class.getSimpleName() + " { " + this.f15435a + ", type=" + this.f15436b + ", state=" + getState() + " }";
    }
}
