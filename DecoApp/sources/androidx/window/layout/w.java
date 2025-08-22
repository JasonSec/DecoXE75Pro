package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.messaging.Constants;
import com.tplink.cloud.bean.ota.AppPlatform;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0003J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001c¨\u0006 "}, d2 = {"Landroidx/window/layout/w;", "Landroidx/window/layout/WindowMetricsCalculator;", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "bounds", "Lkotlin/d1;", "l", "Landroid/content/Context;", "context", "", "j", "Landroid/view/Display;", "display", "Landroid/view/DisplayCutout;", "i", "Landroidx/window/layout/v;", "c", "d", "h", "(Landroid/app/Activity;)Landroid/graphics/Rect;", "g", "f", "e", "Landroid/graphics/Point;", "k", "(Landroid/view/Display;)Landroid/graphics/Point;", "", "Ljava/lang/String;", "TAG", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class w implements WindowMetricsCalculator {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final w f15464b = new w();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f15465c;

    static {
        String simpleName = w.class.getSimpleName();
        f0.o(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        f15465c = simpleName;
    }

    private w() {
    }

    @RequiresApi(28)
    @SuppressLint({"BanUncheckedReflection"})
    private final DisplayCutout i(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(new Class[0]);
            constructor.setAccessible(true);
            Object newInstance = constructor.newInstance(new Object[0]);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", new Class[]{newInstance.getClass()});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, new Object[]{newInstance});
            Field declaredField = newInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(newInstance);
            if (obj instanceof DisplayCutout) {
                return (DisplayCutout) obj;
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e10) {
            Log.w(f15465c, e10);
        }
        return null;
    }

    private final int j(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", AppPlatform.ANDROID);
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final void l(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }

    @NotNull
    public v c(@NotNull Activity activity) {
        f0.p(activity, "activity");
        int i10 = Build.VERSION.SDK_INT;
        return new v(i10 >= 30 ? d.f15409a.a(activity) : i10 >= 29 ? h(activity) : i10 >= 28 ? g(activity) : f(activity));
    }

    @NotNull
    public v d(@NotNull Activity activity) {
        Rect rect;
        f0.p(activity, "activity");
        if (Build.VERSION.SDK_INT >= 30) {
            rect = d.f15409a.b(activity);
        } else {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            f0.o(defaultDisplay, Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            Point k10 = k(defaultDisplay);
            rect = new Rect(0, 0, k10.x, k10.y);
        }
        return new v(rect);
    }

    @RequiresApi(14)
    @NotNull
    public final Rect e(@NotNull Activity activity) {
        int i10;
        f0.p(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        f0.o(defaultDisplay, "defaultDisplay");
        Point k10 = k(defaultDisplay);
        Rect rect = new Rect();
        int i11 = k10.x;
        if (i11 == 0 || (i10 = k10.y) == 0) {
            defaultDisplay.getRectSize(rect);
        } else {
            rect.right = i11;
            rect.bottom = i10;
        }
        return rect;
    }

    @RequiresApi(24)
    @NotNull
    public final Rect f(@NotNull Activity activity) {
        f0.p(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!a.f15408a.a(activity)) {
            f0.o(defaultDisplay, "defaultDisplay");
            Point k10 = k(defaultDisplay);
            int j10 = j(activity);
            int i10 = rect.bottom;
            if (i10 + j10 == k10.y) {
                rect.bottom = i10 + j10;
            } else {
                int i11 = rect.right;
                if (i11 + j10 == k10.x) {
                    rect.right = i11 + j10;
                }
            }
        }
        return rect;
    }

    @RequiresApi(28)
    @NotNull
    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    public final Rect g(@NotNull Activity activity) {
        DisplayCutout i10;
        Rect rect;
        f0.p(activity, "activity");
        Rect rect2 = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (a.f15408a.a(activity)) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj, new Object[0]);
                if (invoke != null) {
                    rect = (Rect) invoke;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", new Class[0]).invoke(obj, new Object[0]);
                if (invoke2 != null) {
                    rect = (Rect) invoke2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
            }
            rect2.set(rect);
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e10) {
            Log.w(f15465c, e10);
            l(activity, rect2);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        e eVar = e.f15410a;
        f0.o(defaultDisplay, "currentDisplay");
        eVar.a(defaultDisplay, point);
        a aVar = a.f15408a;
        if (!aVar.a(activity)) {
            int j10 = j(activity);
            int i11 = rect2.bottom;
            if (i11 + j10 == point.y) {
                rect2.bottom = i11 + j10;
            } else {
                int i12 = rect2.right;
                if (i12 + j10 == point.x) {
                    rect2.right = i12 + j10;
                } else if (rect2.left == j10) {
                    rect2.left = 0;
                }
            }
        }
        if ((rect2.width() < point.x || rect2.height() < point.y) && !aVar.a(activity) && (i10 = i(defaultDisplay)) != null) {
            int i13 = rect2.left;
            f fVar = f.f15411a;
            if (i13 == fVar.b(i10)) {
                rect2.left = 0;
            }
            if (point.x - rect2.right == fVar.c(i10)) {
                rect2.right += fVar.c(i10);
            }
            if (rect2.top == fVar.d(i10)) {
                rect2.top = 0;
            }
            if (point.y - rect2.bottom == fVar.a(i10)) {
                rect2.bottom += fVar.a(i10);
            }
        }
        return rect2;
    }

    @RequiresApi(29)
    @NotNull
    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    public final Rect h(@NotNull Activity activity) {
        f0.p(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object invoke = obj.getClass().getDeclaredMethod("getBounds", new Class[0]).invoke(obj, new Object[0]);
            if (invoke != null) {
                return new Rect((Rect) invoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e10) {
            Log.w(f15465c, e10);
            return g(activity);
        }
    }

    @RequiresApi(14)
    @NotNull
    @VisibleForTesting
    public final Point k(@NotNull Display display) {
        f0.p(display, Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        Point point = new Point();
        e.f15410a.a(display, point);
        return point;
    }
}
