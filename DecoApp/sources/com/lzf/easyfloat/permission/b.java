package com.lzf.easyfloat.permission;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import com.lzf.easyfloat.interfaces.h;
import com.lzf.easyfloat.utils.e;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import y3.a;
import y3.c;
import y3.d;
import y3.f;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0000XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u001c¨\u0006 "}, d2 = {"Lcom/lzf/easyfloat/permission/b;", "", "Landroid/content/Context;", "context", "", "a", "Landroid/app/Activity;", "activity", "Lcom/lzf/easyfloat/interfaces/h;", "onPermissionResult", "Lkotlin/d1;", "j", "e", "g", "f", "i", "h", "d", "Landroid/app/Fragment;", "fragment", "b", "c", "k", "(Landroid/app/Fragment;)V", "", "I", "requestCode", "", "Ljava/lang/String;", "TAG", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final int f27674a = 199;

    /* renamed from: b  reason: collision with root package name */
    private static final String f27675b = "PermissionUtils--->";

    /* renamed from: c  reason: collision with root package name */
    public static final b f27676c = new b();

    private b() {
    }

    @JvmStatic
    public static final boolean a(@NotNull Context context) {
        f0.q(context, "context");
        return f27676c.d(context);
    }

    private final void b(Fragment fragment) {
        if (f.f35248b.c()) {
            y3.b.a(fragment);
            return;
        }
        try {
            c(fragment);
        } catch (Exception e10) {
            e eVar = e.f27686c;
            String stackTraceString = Log.getStackTraceString(e10);
            f0.h(stackTraceString, "Log.getStackTraceString(e)");
            eVar.d(f27675b, stackTraceString);
        }
    }

    @JvmStatic
    public static final void c(@NotNull Fragment fragment) {
        f0.q(fragment, "fragment");
        try {
            Intent intent = new Intent(Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION").get((Object) null).toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("package:");
            Activity activity = fragment.getActivity();
            f0.h(activity, "fragment.activity");
            sb2.append(activity.getPackageName());
            intent.setData(Uri.parse(sb2.toString()));
            fragment.startActivityForResult(intent, 199);
        } catch (Exception e10) {
            e.f27686c.d(f27675b, String.valueOf(e10));
        }
    }

    private final boolean d(Context context) {
        if (f.f35248b.c()) {
            return f(context);
        }
        try {
            Object invoke = Settings.class.getDeclaredMethod("canDrawOverlays", new Class[]{Context.class}).invoke((Object) null, new Object[]{context});
            if (invoke != null) {
                return ((Boolean) invoke).booleanValue();
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e10) {
            Log.e(f27675b, Log.getStackTraceString(e10));
            return true;
        }
    }

    private final boolean e(Context context) {
        return a.b(context);
    }

    private final boolean f(Context context) {
        return y3.b.b(context);
    }

    private final boolean g(Context context) {
        return c.b(context);
    }

    private final boolean h(Context context) {
        return d.b(context);
    }

    private final boolean i(Context context) {
        return y3.e.b(context);
    }

    @JvmStatic
    public static final void j(@NotNull Activity activity, @NotNull h hVar) {
        f0.q(activity, "activity");
        f0.q(hVar, "onPermissionResult");
        a.f27671c.a(activity, hVar);
    }

    public final void k(@NotNull Fragment fragment) {
        f0.q(fragment, "fragment");
        b(fragment);
    }
}
