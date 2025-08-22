package com.lzf.easyfloat.widget.activityfloat;

import android.app.Activity;
import android.content.ComponentName;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.e;
import gm.l;
import gm.q;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001a\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000eJ\u0012\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/lzf/easyfloat/widget/activityfloat/b;", "", "", "tag", "Lcom/lzf/easyfloat/widget/activityfloat/FloatingView;", "c", "kotlin.jvm.PlatformType", "g", "Lx3/a;", "config", "Lkotlin/d1;", "a", "b", "(Ljava/lang/String;)Lkotlin/d1;", "", "visibility", "l", "", "h", "dragEnable", "j", "Landroid/view/View;", "e", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "parentFrame", "Landroid/app/Activity;", "Landroid/app/Activity;", "d", "()Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private FrameLayout f27712a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Activity f27713b;

    public b(@NotNull Activity activity) {
        f0.q(activity, "activity");
        this.f27713b = activity;
        Window window = activity.getWindow();
        f0.h(window, "activity.window");
        View findViewById = window.getDecorView().findViewById(16908290);
        f0.h(findViewById, "activity.window.decorVie…yId(android.R.id.content)");
        this.f27712a = (FrameLayout) findViewById;
    }

    private final FloatingView c(String str) {
        return (FloatingView) this.f27712a.findViewWithTag(g(str));
    }

    public static /* synthetic */ View f(b bVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return bVar.e(str);
    }

    private final String g(String str) {
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f27713b.getComponentName();
        f0.h(componentName, "activity.componentName");
        return componentName.getClassName();
    }

    public static /* synthetic */ boolean i(b bVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return bVar.h(str);
    }

    public static /* synthetic */ void k(b bVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        bVar.j(z10, str);
    }

    public final void a(@NotNull a aVar) {
        a.C0280a a10;
        q<Boolean, String, View, d1> e10;
        f0.q(aVar, "config");
        FloatingView floatingView = new FloatingView(this.f27713b, (AttributeSet) null, 2, (u) null);
        floatingView.setTag(g(aVar.I()));
        int i10 = -1;
        int i11 = aVar.U() ? -1 : -2;
        if (!aVar.L()) {
            i10 = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i10);
        if (f0.g(aVar.P(), new Pair(0, 0))) {
            layoutParams.gravity = aVar.J();
        }
        floatingView.setLayoutParams(layoutParams);
        floatingView.setFloatConfig(aVar);
        this.f27712a.addView(floatingView);
        aVar.n0(floatingView);
        e B = aVar.B();
        if (B != null) {
            B.d(true, (String) null, floatingView);
        }
        com.lzf.easyfloat.interfaces.a H = aVar.H();
        if (H != null && (a10 = H.a()) != null && (e10 = a10.e()) != null) {
            d1 invoke = e10.invoke(Boolean.TRUE, null, floatingView);
        }
    }

    @Nullable
    public final d1 b(@Nullable String str) {
        FloatingView c10 = c(str);
        if (c10 == null) {
            return null;
        }
        c10.g();
        return d1.f92397a;
    }

    @NotNull
    public final Activity d() {
        return this.f27713b;
    }

    @Nullable
    public final View e(@Nullable String str) {
        x3.a config;
        FloatingView c10 = c(str);
        if (c10 == null || (config = c10.getConfig()) == null) {
            return null;
        }
        return config.O();
    }

    public final boolean h(@Nullable String str) {
        FloatingView c10 = c(str);
        return c10 != null && c10.getVisibility() == 0;
    }

    public final void j(boolean z10, @Nullable String str) {
        x3.a config;
        FloatingView c10 = c(str);
        if (c10 != null && (config = c10.getConfig()) != null) {
            config.d0(z10);
        }
    }

    @Nullable
    public final FloatingView l(@Nullable String str, int i10) {
        l<View, d1> lVar;
        a.C0280a a10;
        a.C0280a a11;
        FloatingView c10 = c(str);
        if (c10 == null) {
            return null;
        }
        c10.setVisibility(i10);
        if (i10 == 8) {
            e B = c10.getConfig().B();
            if (B != null) {
                B.c(c10);
            }
            com.lzf.easyfloat.interfaces.a H = c10.getConfig().H();
            if (H == null || (a11 = H.a()) == null || (lVar = a11.i()) == null) {
                return c10;
            }
        } else {
            e B2 = c10.getConfig().B();
            if (B2 != null) {
                B2.f(c10);
            }
            com.lzf.easyfloat.interfaces.a H2 = c10.getConfig().H();
            if (H2 == null || (a10 = H2.a()) == null || (lVar = a10.j()) == null) {
                return c10;
            }
        }
        d1 invoke = lVar.invoke(c10);
        return c10;
    }
}
