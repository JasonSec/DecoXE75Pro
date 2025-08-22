package yb;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.Window;
import androidx.annotation.StyleRes;
import com.tplink.design.util.accessibility.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\u0004H\u0002J\u0016\u0010\u0010\u001a\b\u0018\u00010\u000eR\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\u0017\u001a\u00020\bR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068\u0006@BX\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010!\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lyb/g;", "", "Landroid/app/Activity;", "activity", "", "d", "", "isHighContrastAvailable", "Lkotlin/d1;", "h", "Landroid/content/Context;", "context", "theme", "a", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "e", "Lyb/g$a;", "listener", "i", "j", "b", "l", "g", "<set-?>", "Z", "f", "()Z", "c", "Lyb/g$a;", "()Lyb/g$a;", "k", "(Lyb/g$a;)V", "colorContrastChangeListener", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g f53357a = new g();

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f53358b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static a f53359c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lyb/g$a;", "", "", "isHighContrastAvailable", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(boolean z10);
    }

    private g() {
    }

    private final void a(Context context, @StyleRes int i10) {
        Resources.Theme e10;
        context.getTheme().applyStyle(i10, true);
        if ((context instanceof Activity) && (e10 = e((Activity) context)) != null) {
            e10.applyStyle(i10, true);
        }
    }

    private final int d(Activity activity) {
        if (!f53358b) {
            return 0;
        }
        TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{b.c.highContrastThemeOverlay});
        f0.o(obtainStyledAttributes, "activity.theme.obtainSty…ighContrastThemeOverlay))");
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            return resourceId;
        }
        return 0;
    }

    private final Resources.Theme e(Activity activity) {
        View peekDecorView;
        Context context;
        Window window = activity.getWindow();
        if (window == null || (peekDecorView = window.peekDecorView()) == null || (context = peekDecorView.getContext()) == null) {
            return null;
        }
        return context.getTheme();
    }

    private final void h(boolean z10) {
        a aVar = f53359c;
        if (aVar != null) {
            f0.m(aVar);
            aVar.a(z10);
        }
    }

    public final void b(@NotNull Activity activity) {
        int d10;
        f0.p(activity, "activity");
        if (f53358b) {
            if ((!(activity instanceof c) || ((c) activity).a()) && (d10 = d(activity)) != 0) {
                a(activity, d10);
            }
        }
    }

    @Nullable
    public final a c() {
        return f53359c;
    }

    public final boolean f() {
        return f53358b;
    }

    public final void g() {
        e.f46982a.l();
    }

    public final void i(@Nullable a aVar) {
        f53359c = aVar;
    }

    public final void j() {
        f53359c = null;
    }

    public final void k(@Nullable a aVar) {
        f53359c = aVar;
    }

    public final void l(boolean z10) {
        f53358b = z10;
        h(f53358b);
        e eVar = e.f46982a;
        eVar.m();
        eVar.o(z10);
    }
}
