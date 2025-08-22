package com.lzf.easyfloat.utils;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.os.Bundle;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.widget.appfloat.b;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J%\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0007R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/lzf/easyfloat/utils/d;", "", "Landroid/app/Activity;", "activity", "Lkotlin/d1;", "f", "e", "", "isShow", "", "tag", "i", "(ZLjava/lang/String;)Lkotlin/d1;", "Landroid/app/Application;", "application", "h", "g", "", "a", "I", "activityCount", "b", "Landroid/app/Application;", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static int f27681a;

    /* renamed from: b  reason: collision with root package name */
    private static Application f27682b;

    /* renamed from: c  reason: collision with root package name */
    public static final d f27683c = new d();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\u000e\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000f"}, d2 = {"com/lzf/easyfloat/utils/d$a", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "onActivityCreated", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivityDestroyed", "outState", "onActivitySaveInstanceState", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        public void onActivityCreated(@Nullable Activity activity, @Nullable Bundle bundle) {
        }

        public void onActivityDestroyed(@Nullable Activity activity) {
        }

        public void onActivityPaused(@Nullable Activity activity) {
        }

        public void onActivityResumed(@Nullable Activity activity) {
            d.f27683c.f(activity);
        }

        public void onActivitySaveInstanceState(@Nullable Activity activity, @Nullable Bundle bundle) {
        }

        public void onActivityStarted(@Nullable Activity activity) {
            if (activity != null) {
                d dVar = d.f27683c;
                d.f27681a = d.f27681a + 1;
            }
        }

        public void onActivityStopped(@Nullable Activity activity) {
            if (activity != null) {
                d dVar = d.f27683c;
                d.f27681a = d.f27681a - 1;
                dVar.e();
            }
        }
    }

    private d() {
    }

    /* access modifiers changed from: private */
    public final void e() {
        if (!g()) {
            for (Map.Entry next : b.f27733c.f().entrySet()) {
                String str = (String) next.getKey();
                x3.a k10 = ((com.lzf.easyfloat.widget.appfloat.a) next.getValue()).k();
                f27683c.i(k10.S() != ShowPattern.FOREGROUND && k10.Q(), str);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void f(Activity activity) {
        if (activity != null) {
            for (Map.Entry next : b.f27733c.f().entrySet()) {
                String str = (String) next.getKey();
                x3.a k10 = ((com.lzf.easyfloat.widget.appfloat.a) next.getValue()).k();
                if (k10.S() == ShowPattern.BACKGROUND) {
                    f27683c.i(false, str);
                } else if (k10.Q()) {
                    d dVar = f27683c;
                    Set<String> F = k10.F();
                    ComponentName componentName = activity.getComponentName();
                    f0.h(componentName, "activity.componentName");
                    dVar.i(!F.contains(componentName.getClassName()), str);
                }
            }
        }
    }

    private final d1 i(boolean z10, String str) {
        return b.j(b.f27733c, z10, str, false, 4, (Object) null);
    }

    static /* synthetic */ d1 j(d dVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = dVar.g();
        }
        return dVar.i(z10, str);
    }

    public final boolean g() {
        return f27681a > 0;
    }

    public final void h(@NotNull Application application) {
        f0.q(application, "application");
        f27682b = application;
        application.registerActivityLifecycleCallbacks(new a());
    }
}
