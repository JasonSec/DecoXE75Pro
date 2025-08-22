package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Landroidx/window/layout/q;", "", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/window/layout/u;", "c", "a", "window_release"}, k = 1, mv = {1, 6, 0})
public interface q {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f15456a = a.f15457a;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007J\b\u0010\r\u001a\u00020\u000bH\u0007R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002XD¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/window/layout/q$a;", "", "Landroid/content/Context;", "context", "Landroidx/window/layout/q;", "a", "Landroidx/window/layout/p;", "d", "(Landroid/content/Context;)Landroidx/window/layout/p;", "Landroidx/window/layout/r;", "overridingDecorator", "Lkotlin/d1;", "b", "c", "", "Z", "DEBUG", "", "Ljava/lang/String;", "TAG", "Landroidx/window/layout/r;", "decorator", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f15457a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final boolean f15458b = false;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private static final String f15459c = n0.d(q.class).t();
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private static r f15460d = h.f15412a;

        private a() {
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "getOrCreate")
        public final q a(@NotNull Context context) {
            f0.p(context, "context");
            return f15460d.a(new WindowInfoTrackerImpl(w.f15464b, d(context)));
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final void b(@NotNull r rVar) {
            f0.p(rVar, "overridingDecorator");
            f15460d = rVar;
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final void c() {
            f15460d = h.f15412a;
        }

        @NotNull
        public final p d(@NotNull Context context) {
            f0.p(context, "context");
            j jVar = null;
            try {
                WindowLayoutComponent m10 = SafeWindowLayoutComponentProvider.f15369a.m();
                if (m10 != null) {
                    jVar = new j(m10);
                }
            } catch (Throwable unused) {
                if (f15458b) {
                    Log.d(f15459c, "Failed to load WindowExtensions");
                }
            }
            return jVar == null ? n.f15442c.a(context) : jVar;
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    static void a(@NotNull r rVar) {
        f15456a.b(rVar);
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "getOrCreate")
    static q b(@NotNull Context context) {
        return f15456a.a(context);
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    static void reset() {
        f15456a.c();
    }

    @NotNull
    Flow<u> c(@NotNull Activity activity);
}
