package com.tplink.apps.architecture;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.common.utils.h;
import g7.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import t1.c;
import td.a;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\bc\u0010dJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J!\u0010\r\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH$¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0005H\u0014J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH$J\b\u0010\u0011\u001a\u00020\u0005H\u0014J\b\u0010\u0012\u001a\u00020\u0005H\u0014J\b\u0010\u0013\u001a\u00020\u0005H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\b\u0010\u0016\u001a\u00020\u0014H\u0014J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0019\u001a\u00020\u0005H\u0014J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0017H\u0015J$\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0015J/\u0010$\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00172\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0005¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u00172\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0004¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"H\u0004J\b\u0010+\u001a\u00020\"H\u0004J\b\u0010,\u001a\u00020\"H\u0004J\u0012\u0010.\u001a\u00020\"2\b\b\u0001\u0010-\u001a\u00020\"H\u0004J\u0014\u00100\u001a\u0004\u0018\u00010/2\b\b\u0001\u0010-\u001a\u00020\"H\u0004J\u0012\u00101\u001a\u00020\u00172\b\b\u0001\u0010-\u001a\u00020\"H\u0004J\u0012\u00102\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u00105\u001a\u00020\u0005H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\b\u00107\u001a\u00020\u0005H\u0016J\u0012\u0010:\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u000108H\u0016J\u0012\u0010<\u001a\u00020\u00142\b\u0010;\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010=\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u000bH\u0014R\u0018\u0010@\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010F\u001a\u00028\u00008\u0004@\u0004X.¢\u0006\u0012\n\u0004\bA\u0010?\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010IR\u0016\u0010O\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010IR\u001d\u0010T\u001a\u0004\u0018\u00010P8DX\u0002¢\u0006\f\n\u0004\bQ\u0010J\u001a\u0004\bR\u0010SR\u001d\u0010Y\u001a\u0004\u0018\u00010U8DX\u0002¢\u0006\f\n\u0004\bV\u0010J\u001a\u0004\bW\u0010XR\u001b\u0010]\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\bZ\u0010J\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020H8DX\u0002¢\u0006\f\u001a\u0004\b^\u0010_*\u0004\b`\u0010a¨\u0006e"}, d2 = {"Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lt1/c;", "T", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lg7/b$a;", "Lkotlin/d1;", "K2", "J2", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "G2", "(Landroid/view/View;Landroid/os/Bundle;)Lt1/c;", "r3", "q3", "n3", "o3", "m3", "", "Z2", "a3", "", "W2", "i3", "screenName", "j3", "category", "action", "label", "g3", "dstUriString", "extras", "", "flags", "d3", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Integer;)V", "Landroid/content/Intent;", "H2", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Integer;)Landroid/content/Intent;", "attrResId", "M2", "N2", "O2", "resId", "P2", "Landroid/graphics/drawable/Drawable;", "Q2", "S2", "onCreate", "view", "L1", "onResume", "onPause", "onDestroyView", "Landroid/os/Message;", "msg", "handleMessage", "intent", "k3", "l3", "X", "Lt1/c;", "_viewBinding", "Y", "Y2", "()Lt1/c;", "p3", "(Lt1/c;)V", "viewBinding", "Lkotlin/p;", "Lg7/b;", "Z", "Lkotlin/p;", "_fragmentHandlerDelegate", "b1", "fragmentVisible", "i1", "fragmentVisibleFirst", "Lcom/tplink/apps/architecture/lifecycle/a$d;", "v1", "T2", "()Lcom/tplink/apps/architecture/lifecycle/a$d;", "defaultPageGlobalHandler", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "x1", "R2", "()Lcom/tplink/apps/architecture/lifecycle/a$e;", "customResourcesDelegate", "y1", "X2", "()Ljava/lang/String;", "navigationAction", "U2", "()Lg7/b;", "getFragmentHandler$delegate", "(Lcom/tplink/apps/architecture/BaseMvvmModalSheet;)Ljava/lang/Object;", "fragmentHandler", "<init>", "()V", "architecture_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseMvvmModalSheet<T extends c> extends TPModalBottomSheet implements b.a {
    @Nullable
    private T X;
    /* access modifiers changed from: protected */
    public T Y;
    @NotNull
    private final p<b> Z = r.a(new BaseMvvmModalSheet$_fragmentHandlerDelegate$1(this));

    /* renamed from: b1  reason: collision with root package name */
    private boolean f28076b1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f28077i1 = true;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final p f28078v1 = r.a(BaseMvvmModalSheet$defaultPageGlobalHandler$2.f28082a);
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    private final p f28079x1 = r.a(BaseMvvmModalSheet$customResourcesDelegate$2.f28081a);
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    private final p f28080y1 = r.a(new BaseMvvmModalSheet$navigationAction$2(this));

    public static /* synthetic */ Intent I2(BaseMvvmModalSheet baseMvvmModalSheet, String str, Bundle bundle, Integer num, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                bundle = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            return baseMvvmModalSheet.H2(str, bundle, num);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildModularNavigateIntent");
    }

    private final void J2() {
        if (this.f28076b1) {
            this.f28076b1 = false;
            m3();
        }
    }

    private final void K2() {
        if (isResumed() && !isHidden() && getUserVisibleHint() && !this.f28076b1) {
            this.f28076b1 = true;
            n3();
            if (this.f28077i1) {
                this.f28077i1 = false;
                o3();
            }
        }
    }

    private static Object V2(BaseMvvmModalSheet<c> baseMvvmModalSheet) {
        return baseMvvmModalSheet.Z;
    }

    private final String X2() {
        return (String) this.f28080y1.getValue();
    }

    public static /* synthetic */ void e3(BaseMvvmModalSheet baseMvvmModalSheet, String str, Bundle bundle, Integer num, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                bundle = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            baseMvvmModalSheet.d3(str, bundle, num);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateModularActivity");
    }

    public static /* synthetic */ void h3(BaseMvvmModalSheet baseMvvmModalSheet, String str, String str2, String str3, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            baseMvvmModalSheet.g3(str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDataTrackEvent");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract T G2(@NotNull View view, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    @NotNull
    public final Intent H2(@NotNull String str, @Nullable Bundle bundle, @Nullable Integer num) {
        f0.p(str, "dstUriString");
        Intent intent = new Intent(X2(), Uri.parse(str));
        Context context = getContext();
        intent.setPackage(context != null ? context.getPackageName() : null);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (num != null) {
            num.intValue();
            intent.addFlags(num.intValue());
        }
        return intent;
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        a.c("ModalSheet Action:" + getClass().getSimpleName() + " onContentViewCreated!");
        T G2 = G2(view, bundle);
        this.X = G2;
        f0.m(G2);
        p3(G2);
        q3(bundle);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public final int M2(int i10) {
        Resources.Theme theme;
        TypedValue typedValue = new TypedValue();
        FragmentActivity activity = getActivity();
        if (!(activity == null || (theme = activity.getTheme()) == null)) {
            theme.resolveAttribute(i10, typedValue, true);
        }
        return typedValue.resourceId;
    }

    /* access modifiers changed from: protected */
    public final int N2() {
        return M2(b.c.colorPrimary);
    }

    /* access modifiers changed from: protected */
    public final int O2() {
        return M2(b.c.colorPrimaryVariant);
    }

    /* access modifiers changed from: protected */
    public final int P2(@ColorRes int i10) {
        Context context = getContext();
        if (context != null) {
            a.e R2 = R2();
            Integer valueOf = R2 != null ? Integer.valueOf(R2.b(context, i10)) : null;
            if (valueOf != null) {
                return valueOf.intValue();
            }
        }
        return ContextCompat.getColor(requireContext(), i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Drawable Q2(@DrawableRes int i10) {
        Context context = getContext();
        if (context != null) {
            a.e R2 = R2();
            Drawable a10 = R2 != null ? R2.a(context, i10) : null;
            if (a10 != null) {
                return a10;
            }
        }
        return e.a.b(requireContext(), i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final a.e R2() {
        return (a.e) this.f28079x1.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String S2(@StringRes int i10) {
        Context context = getContext();
        if (context != null) {
            a.e R2 = R2();
            String g10 = R2 != null ? R2.g(context, i10) : null;
            if (g10 != null) {
                return g10;
            }
        }
        String string = getString(i10);
        f0.o(string, "getString(resId)");
        return string;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final a.d T2() {
        return (a.d) this.f28078v1.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final g7.b U2() {
        return this.Z.getValue();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String W2() {
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final T Y2() {
        T t10 = this.Y;
        if (t10 != null) {
            return t10;
        }
        f0.S("viewBinding");
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean Z2() {
        return this.f28076b1;
    }

    /* access modifiers changed from: protected */
    public boolean a3() {
        return this.f28077i1;
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void b3(@NotNull String str) {
        f0.p(str, "dstUriString");
        e3(this, str, (Bundle) null, (Integer) null, 6, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void c3(@NotNull String str, @Nullable Bundle bundle) {
        f0.p(str, "dstUriString");
        e3(this, str, bundle, (Integer) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void d3(@NotNull String str, @Nullable Bundle bundle, @Nullable Integer num) {
        f0.p(str, "dstUriString");
        try {
            Intent intent = new Intent(X2(), Uri.parse(str));
            Context context = getContext();
            intent.setPackage(context != null ? context.getPackageName() : null);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (num != null) {
                num.intValue();
                intent.addFlags(num.intValue());
            }
            startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            td.a.i(e10, str, new Object[0]);
        }
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void f3(@NotNull String str, @NotNull String str2) {
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        h3(this, str, str2, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public void g3(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        a.c c10;
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        a.d T2 = T2();
        if (T2 != null && (c10 = T2.c()) != null) {
            c10.c(str, str2, str3);
        }
    }

    public void handleMessage(@Nullable Message message) {
    }

    /* access modifiers changed from: protected */
    public void i3() {
        a.d T2;
        a.c c10;
        String W2 = W2();
        if (W2 != null && (T2 = T2()) != null && (c10 = T2.c()) != null) {
            c10.m(this, W2);
        }
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public void j3(@NotNull String str) {
        a.c c10;
        f0.p(str, "screenName");
        a.d T2 = T2();
        if (T2 != null && (c10 = T2.c()) != null) {
            c10.m(this, str);
        }
    }

    public boolean k3(@Nullable Intent intent) {
        List<Fragment> I0 = getChildFragmentManager().I0();
        f0.o(I0, "childFragmentManager.fragments");
        if (!(!I0.isEmpty())) {
            return false;
        }
        for (Fragment next : I0) {
            if ((next instanceof BaseMvvmFragment) && ((BaseMvvmFragment) next).b1(intent)) {
                return false;
            }
            if ((next instanceof BaseMvvmModalSheet) && ((BaseMvvmModalSheet) next).k3(intent)) {
                return false;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void l3(@NotNull View view) {
        f0.p(view, "view");
        a.d T2 = T2();
        if (T2 != null) {
            T2.f(view, (gm.a<d1>) null);
        }
    }

    /* access modifiers changed from: protected */
    public void m3() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserInvisible!");
    }

    /* access modifiers changed from: protected */
    public void n3() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserVisible!");
        i3();
    }

    /* access modifiers changed from: protected */
    public void o3() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserVisibleFirst!");
    }

    public void onCreate(@Nullable Bundle bundle) {
        td.a.c("ModalSheet Action:" + getClass().getSimpleName() + " onCreate!");
        L2(bundle);
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (this.Y != null) {
            r3();
        }
        this.X = null;
        if (this.Z.isInitialized()) {
            U2().removeCallbacksAndMessages((Object) null);
        }
    }

    public void onPause() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onPause!");
        super.onPause();
        J2();
    }

    public void onResume() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onResume!");
        super.onResume();
        K2();
    }

    /* access modifiers changed from: protected */
    public final void p3(@NotNull T t10) {
        f0.p(t10, "<set-?>");
        this.Y = t10;
    }

    /* access modifiers changed from: protected */
    public abstract void q3(@Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public void r3() {
    }
}
