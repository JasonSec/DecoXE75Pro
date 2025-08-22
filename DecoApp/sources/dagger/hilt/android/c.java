package dagger.hilt.android;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import dagger.hilt.a;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\b¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\n\u001a\u00020\tH\b¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u000e\u001a\u00020\rH\b¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\b¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Ldagger/hilt/android/c;", "", "T", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "entryPoint", "d", "(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", "b", "(Landroid/app/Activity;Ljava/lang/Class;)Ljava/lang/Object;", "Landroidx/fragment/app/Fragment;", "fragment", "f", "(Landroidx/fragment/app/Fragment;Ljava/lang/Class;)Ljava/lang/Object;", "Landroid/view/View;", "view", "h", "(Landroid/view/View;Ljava/lang/Class;)Ljava/lang/Object;", "c", "(Landroid/content/Context;)Ljava/lang/Object;", "a", "(Landroid/app/Activity;)Ljava/lang/Object;", "e", "(Landroidx/fragment/app/Fragment;)Ljava/lang/Object;", "g", "(Landroid/view/View;)Ljava/lang/Object;", "<init>", "()V", "java_dagger_hilt_android-entry_point_accessors_internal_kt"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f80209a = new c();

    private c() {
    }

    @JvmStatic
    public static final <T> T b(@NotNull Activity activity, @NotNull Class<T> cls) {
        f0.p(activity, "activity");
        f0.p(cls, "entryPoint");
        return a.a(activity, cls);
    }

    @JvmStatic
    public static final <T> T d(@NotNull Context context, @NotNull Class<T> cls) {
        f0.p(context, "context");
        f0.p(cls, "entryPoint");
        return a.a(zk.a.a(context.getApplicationContext()), cls);
    }

    @JvmStatic
    public static final <T> T f(@NotNull Fragment fragment, @NotNull Class<T> cls) {
        f0.p(fragment, "fragment");
        f0.p(cls, "entryPoint");
        return a.a(fragment, cls);
    }

    @JvmStatic
    public static final <T> T h(@NotNull View view, @NotNull Class<T> cls) {
        f0.p(view, "view");
        f0.p(cls, "entryPoint");
        return a.a(view, cls);
    }

    public final /* synthetic */ <T> T a(Activity activity) {
        f0.p(activity, "activity");
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return b(activity, Object.class);
    }

    public final /* synthetic */ <T> T c(Context context) {
        f0.p(context, "context");
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return d(context, Object.class);
    }

    public final /* synthetic */ <T> T e(Fragment fragment) {
        f0.p(fragment, "fragment");
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return f(fragment, Object.class);
    }

    public final /* synthetic */ <T> T g(View view) {
        f0.p(view, "view");
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return h(view, Object.class);
    }
}
