package androidx.navigation.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.StringRes;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.customview.widget.c;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.g;
import androidx.navigation.ui.r;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.j0;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H$J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\f\u001a\u00020\u000bH$J\"\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R$\u0010\u001f\u001a\u0012\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"Landroidx/navigation/ui/a;", "Landroidx/navigation/NavController$b;", "", "showAsDrawerIndicator", "Lkotlin/d1;", "b", "", "title", "d", "Landroid/graphics/drawable/Drawable;", "icon", "", "contentDescription", "c", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "a", "Landroid/content/Context;", "Landroid/content/Context;", "context", "", "Ljava/util/Set;", "topLevelDestinations", "Ljava/lang/ref/WeakReference;", "Landroidx/customview/widget/c;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "openableLayoutWeakReference", "Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;", "Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;", "arrowDrawable", "Landroid/animation/ValueAnimator;", "e", "Landroid/animation/ValueAnimator;", "animator", "Landroidx/navigation/ui/d;", "configuration", "<init>", "(Landroid/content/Context;Landroidx/navigation/ui/d;)V", "navigation-ui_release"}, k = 1, mv = {1, 6, 0})
public abstract class a implements NavController.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f12747a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Set<Integer> f12748b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final WeakReference<c> f12749c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private DrawerArrowDrawable f12750d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private ValueAnimator f12751e;

    public a(@NotNull Context context, @NotNull d dVar) {
        f0.p(context, "context");
        f0.p(dVar, "configuration");
        this.f12747a = context;
        this.f12748b = dVar.d();
        c c10 = dVar.c();
        this.f12749c = c10 != null ? new WeakReference<>(c10) : null;
    }

    @SuppressLint({"ObjectAnimatorBinding"})
    private final void b(boolean z10) {
        Pair pair;
        DrawerArrowDrawable drawerArrowDrawable = this.f12750d;
        if (drawerArrowDrawable == null || (pair = j0.a(drawerArrowDrawable, Boolean.TRUE)) == null) {
            DrawerArrowDrawable drawerArrowDrawable2 = new DrawerArrowDrawable(this.f12747a);
            this.f12750d = drawerArrowDrawable2;
            pair = j0.a(drawerArrowDrawable2, Boolean.FALSE);
        }
        DrawerArrowDrawable drawerArrowDrawable3 = (DrawerArrowDrawable) pair.component1();
        boolean booleanValue = ((Boolean) pair.component2()).booleanValue();
        c(drawerArrowDrawable3, z10 ? r.d.nav_app_bar_open_drawer_description : r.d.nav_app_bar_navigate_up_description);
        float f10 = z10 ? 0.0f : 1.0f;
        if (booleanValue) {
            float i10 = drawerArrowDrawable3.i();
            ValueAnimator valueAnimator = this.f12751e;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(drawerArrowDrawable3, "progress", new float[]{i10, f10});
            this.f12751e = ofFloat;
            if (ofFloat != null) {
                ofFloat.start();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.animation.ObjectAnimator");
        }
        drawerArrowDrawable3.setProgress(f10);
    }

    public void a(@NotNull NavController navController, @NotNull NavDestination navDestination, @Nullable Bundle bundle) {
        f0.p(navController, "controller");
        f0.p(navDestination, RtspHeaders.Values.DESTINATION);
        if (!(navDestination instanceof g)) {
            WeakReference<c> weakReference = this.f12749c;
            c cVar = weakReference != null ? weakReference.get() : null;
            if (this.f12749c == null || cVar != null) {
                CharSequence E = navDestination.E();
                boolean z10 = true;
                if (E != null) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(E);
                    while (matcher.find()) {
                        String group = matcher.group(1);
                        if (bundle == null || !bundle.containsKey(group)) {
                            throw new IllegalArgumentException("Could not find \"" + group + "\" in " + bundle + " to fill label \"" + E + '\"');
                        }
                        matcher.appendReplacement(stringBuffer, "");
                        stringBuffer.append(String.valueOf(bundle.get(group)));
                    }
                    matcher.appendTail(stringBuffer);
                    d(stringBuffer);
                }
                boolean i10 = p.i(navDestination, this.f12748b);
                if (cVar != null || !i10) {
                    if (cVar == null || !i10) {
                        z10 = false;
                    }
                    b(z10);
                    return;
                }
                c((Drawable) null, 0);
                return;
            }
            navController.G0(this);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void c(@Nullable Drawable drawable, @StringRes int i10);

    /* access modifiers changed from: protected */
    public abstract void d(@Nullable CharSequence charSequence);
}
