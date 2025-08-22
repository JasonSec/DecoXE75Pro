package e7;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.app.q3;
import androidx.core.view.ViewCompat;
import androidx.core.view.t3;
import androidx.core.view.u5;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.libtputility.platform.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0000\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\t\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\t\u001a\n\u0010\f\u001a\u00020\u0007*\u00020\t\u001a\n\u0010\u000f\u001a\u00020\u000e*\u00020\r\u001a\n\u0010\u0010\u001a\u00020\u0007*\u00020\r\u001a\u001a\u0010\u0015\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013\u001a\f\u0010\u0016\u001a\u00020\u0007*\u0004\u0018\u00010\r\u001a\n\u0010\u0017\u001a\u00020\u0007*\u00020\r\u001a\f\u0010\u0018\u001a\u00020\u0007*\u0004\u0018\u00010\r\u001a\f\u0010\u0019\u001a\u00020\u0007*\u0004\u0018\u00010\r\u001a\u0016\u0010\u001c\u001a\u00020\u0007*\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u001a\u0018\u0010\u001f\u001a\u00020\u0007*\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d\u001a\n\u0010 \u001a\u00020\u001a*\u00020\r\u001a\f\u0010!\u001a\u00020\u0007*\u0004\u0018\u00010\r\u001a\u0006\u0010\"\u001a\u00020\u0001\u001a\u0006\u0010#\u001a\u00020\u0001\u001a\u001a\u0010&\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001a\u001a\u0016\u0010(\u001a\u0004\u0018\u00010\u001a*\u00020'2\u0006\u0010$\u001a\u00020\u001aH\u0002\u001a\u0014\u0010*\u001a\u00020\u000e*\u0004\u0018\u00010\r2\u0006\u0010)\u001a\u00020\u000e\u001a\u0014\u0010,\u001a\u00020\u000e*\u0004\u0018\u00010\r2\u0006\u0010+\u001a\u00020\u000e¨\u0006-"}, d2 = {"Landroid/app/Activity;", "Lkotlin/d1;", "w", "g", "i", "h", "j", "", "s", "Landroidx/fragment/app/Fragment;", "x", "y", "t", "Landroid/content/Context;", "", "f", "n", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "filter", "v", "q", "p", "l", "r", "", "className", "k", "Ljava/lang/Class;", "activity", "m", "b", "o", "z", "u", "key", "value", "a", "Landroid/net/Uri;", "e", "fontSize", "d", "attrResId", "c", "extensions_release"}, k = 2, mv = {1, 7, 1})
public final class c {
    @NotNull
    public static final String a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        String str4;
        f0.p(str, "<this>");
        f0.p(str2, "key");
        f0.p(str3, "value");
        boolean z10 = true;
        if (!(str.length() == 0)) {
            if (!(str2.length() == 0)) {
                Uri parse = Uri.parse(str);
                f0.o(parse, "uri");
                String e10 = e(parse, str2);
                if (!(e10 == null || e10.length() == 0)) {
                    z10 = false;
                }
                if (z10) {
                    str = parse.buildUpon().appendQueryParameter(str2, str3).toString();
                    str4 = "uri.buildUpon().appendQu…er(key, value).toString()";
                } else {
                    Uri.Builder clearQuery = parse.buildUpon().clearQuery();
                    for (String next : parse.getQueryParameterNames()) {
                        if (f0.g(str2, next)) {
                            clearQuery.appendQueryParameter(next, str3);
                        } else {
                            f0.o(next, "item");
                            clearQuery.appendQueryParameter(next, e(parse, next));
                        }
                    }
                    str = clearQuery.toString();
                    str4 = "builder.toString()";
                }
                f0.o(str, str4);
            }
        }
        return str;
    }

    @NotNull
    public static final String b(@NotNull Context context) {
        f0.p(context, "<this>");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            f0.o(applicationInfo, "packageManager.getApplic…ageManager.GET_META_DATA)");
            CharSequence loadLabel = applicationInfo.loadLabel(context.getPackageManager());
            f0.o(loadLabel, "appInfo.loadLabel(packageManager)");
            return loadLabel.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static final int c(@Nullable Context context, int i10) {
        if (context == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static final int d(@Nullable Context context, int i10) {
        return context == null ? i10 : (int) (context.getResources().getConfiguration().fontScale * ((float) i10));
    }

    private static final String e(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public static final int f(@NotNull Context context) {
        f0.p(context, "<this>");
        return context.getResources().getConfiguration().uiMode & 48;
    }

    public static final void g(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        if ((activity.getWindow().getAttributes().flags & 67108864) != 0) {
            u5 B0 = ViewCompat.B0(activity.getWindow().getDecorView());
            if (B0 != null) {
                B0.i(true);
            }
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 1024 | 256 | 8192);
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(0);
        }
    }

    public static final void h(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        if ((activity.getWindow().getAttributes().flags & 67108864) != 0) {
            u5 B0 = ViewCompat.B0(activity.getWindow().getDecorView());
            if (B0 != null) {
                B0.i(true);
            }
            activity.getWindow().clearFlags(67108864);
            t3.c(activity.getWindow(), false);
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(0);
        }
    }

    public static final void i(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        if ((activity.getWindow().getAttributes().flags & 67108864) != 0) {
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 1024 | 256);
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(0);
        }
    }

    public static final void j(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        if ((activity.getWindow().getAttributes().flags & 67108864) != 0) {
            activity.getWindow().clearFlags(67108864);
            t3.c(activity.getWindow(), false);
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(0);
        }
    }

    public static final boolean k(@Nullable Context context, @Nullable String str) {
        ComponentName a10;
        if (b.i(str)) {
            return false;
        }
        List<ActivityManager.RunningTaskInfo> list = null;
        ActivityManager activityManager = (ActivityManager) (context != null ? context.getSystemService("activity") : null);
        boolean z10 = true;
        if (activityManager != null) {
            list = activityManager.getRunningTasks(1);
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            z10 = false;
        }
        if (z10 || (a10 = list.get(0).topActivity) == null) {
            return false;
        }
        return f0.g(str, a10.getClassName());
    }

    public static final boolean l(@Nullable Context context) {
        float f10;
        float f11;
        if (((WindowManager) (context != null ? context.getSystemService("window") : null)) != null) {
            int g10 = a.g(context);
            int f12 = a.f(context);
            if (g10 < f12) {
                f11 = (float) g10;
                f10 = (float) f12;
            } else {
                float f13 = (float) g10;
                f11 = (float) f12;
                f10 = f13;
            }
            if (f10 / f11 >= 1.97f) {
                return true;
            }
        }
        return false;
    }

    public static final boolean m(@NotNull Context context, @Nullable Class<?> cls) {
        f0.p(context, "<this>");
        ComponentName resolveActivity = new Intent(context, cls).resolveActivity(context.getPackageManager());
        if (resolveActivity != null) {
            Object systemService = context.getSystemService("activity");
            f0.n(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            for (ActivityManager.RunningTaskInfo a10 : ((ActivityManager) systemService).getRunningTasks(50)) {
                if (f0.g(a10.baseActivity, resolveActivity)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean n(@NotNull Context context) {
        f0.p(context, "<this>");
        return f(context) == 32;
    }

    public static final boolean o(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        return q3.p(context).a();
    }

    public static final boolean p(@NotNull Context context) {
        f0.p(context, "<this>");
        boolean z10 = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        String property = System.getProperty("ro.build.characteristics", "default");
        Object systemService = context.getSystemService("window");
        f0.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return z10 || (property != null && u.K1(property, "tablet", true)) || Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 7.0d;
    }

    public static final boolean q(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("power") : null;
        f0.n(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode();
    }

    public static final boolean r(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        String packageName = context.getApplicationContext().getPackageName();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
            if (f0.g(next.processName, packageName) && next.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static final boolean s(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        return ((activity.getWindow().getAttributes().flags & 67108864) == 0 && (activity.getWindow().getDecorView().getSystemUiVisibility() & 1280) == 0) ? false : true;
    }

    public static final boolean t(@NotNull Fragment fragment) {
        f0.p(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return s(activity);
        }
        return false;
    }

    public static final void u() {
    }

    public static final void v(@NotNull Context context, @NotNull BroadcastReceiver broadcastReceiver, @NotNull IntentFilter intentFilter) {
        f0.p(context, "<this>");
        f0.p(broadcastReceiver, "receiver");
        f0.p(intentFilter, "filter");
        if (Build.VERSION.SDK_INT >= 33) {
            Intent unused = context.registerReceiver(broadcastReceiver, intentFilter, 2);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public static final void w(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        activity.getWindow().getDecorView().setFitsSystemWindows(true);
        activity.getWindow().getDecorView().setSystemUiVisibility(1284);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(attributes);
        }
    }

    public static final void x(@NotNull Fragment fragment) {
        f0.p(fragment, "<this>");
        if (fragment.getActivity() != null && t(fragment)) {
            FragmentActivity activity = fragment.getActivity();
            f0.m(activity);
            Window window = activity.getWindow();
            f0.o(window, "activity!!.window");
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 256 | 8192);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public static final void y(@NotNull Fragment fragment) {
        f0.p(fragment, "<this>");
        if (fragment.getActivity() != null && t(fragment)) {
            FragmentActivity activity = fragment.getActivity();
            f0.m(activity);
            Window window = activity.getWindow();
            f0.o(window, "activity!!.window");
            window.getDecorView().setSystemUiVisibility((window.getDecorView().getSystemUiVisibility() & -8193) | 1024 | 256);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public static final void z() {
        Class<ValueAnimator> cls = ValueAnimator.class;
        try {
            Method method = cls.getMethod("setDurationScale", new Class[]{Float.TYPE});
            method.setAccessible(true);
            method.invoke((Object) null, new Object[]{Float.valueOf(1.0f)});
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            e10.printStackTrace();
        }
    }
}
