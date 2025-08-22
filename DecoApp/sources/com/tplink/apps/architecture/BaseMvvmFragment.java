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
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.lib.networktoolsbox.common.utils.h;
import g7.b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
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

@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\t¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J-\u0010\u0016\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H$¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0006H\u0014J\u0012\u0010\u0019\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H$J\b\u0010\u001a\u001a\u00020\u0006H\u0014J\b\u0010\u001b\u001a\u00020\u0006H\u0014J\b\u0010\u001c\u001a\u00020\u0006H\u0014J\b\u0010\u001d\u001a\u00020\fH\u0014J\b\u0010\u001e\u001a\u00020\fH\u0014J\n\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010!\u001a\u00020\u0006H\u0014J\b\u0010\"\u001a\u00020\u0006H\u0014J$\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001fH\u0015J\b\u0010'\u001a\u00020\fH\u0014J\b\u0010(\u001a\u00020\u0006H\u0014J\b\u0010)\u001a\u00020\u0006H\u0014J\u0012\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0014J\u0016\u0010/\u001a\u00020\u00062\f\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010-H\u0004J\u0016\u00100\u001a\u00020\u00062\f\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010-H\u0004J/\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u001f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0005¢\u0006\u0004\b5\u00106J/\u00108\u001a\u0002072\u0006\u00101\u001a\u00020\u001f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0004¢\u0006\u0004\b8\u00109J\u0010\u0010;\u001a\u0002032\u0006\u0010:\u001a\u000203H\u0004J\b\u0010<\u001a\u000203H\u0004J\b\u0010=\u001a\u000203H\u0004J\u0012\u0010?\u001a\u0002032\b\b\u0001\u0010>\u001a\u000203H\u0004J\u0014\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0001\u0010>\u001a\u000203H\u0004J\u0012\u0010B\u001a\u00020\u001f2\b\b\u0001\u0010>\u001a\u000203H\u0004J&\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020C2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010G\u001a\u00020\u0006H\u0016J\b\u0010H\u001a\u00020\u0006H\u0016J\b\u0010I\u001a\u00020\u0006H\u0016J\u0010\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\fH\u0016J\u0010\u0010M\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\fH\u0016J\u0010\u0010P\u001a\u00020\f2\u0006\u0010O\u001a\u00020NH\u0016J\u0012\u0010R\u001a\u00020\f2\b\u0010Q\u001a\u0004\u0018\u000107H\u0016J\b\u0010S\u001a\u00020\fH\u0016J\u0012\u0010V\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010TH\u0016J\b\u0010W\u001a\u00020\u0006H\u0016J\u0010\u0010X\u001a\u00020\u00062\u0006\u0010E\u001a\u00020CH\u0014J\u0016\u0010\\\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020Y2\u0006\u0010[\u001a\u00020\fJ\u000e\u0010]\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020YR\u0018\u0010`\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010f\u001a\u00028\u00008\u0004@\u0004X.¢\u0006\u0012\n\u0004\ba\u0010_\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020h0g8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010n\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010p\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010mR\u001d\u0010t\u001a\u0004\u0018\u00010q8DX\u0002¢\u0006\f\n\u0004\b\u000b\u0010j\u001a\u0004\br\u0010sR\u001d\u0010y\u001a\u0004\u0018\u00010u8DX\u0002¢\u0006\f\n\u0004\bv\u0010j\u001a\u0004\bw\u0010xR\u001b\u0010}\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\bz\u0010j\u001a\u0004\b{\u0010|R\u001d\u0010\u0001\u001a\b\u0012\u0004\u0012\u000200~8\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R \u0010\u0001\u001a\u00020h8DX\u0002¢\u0006\u0010\u001a\u0006\b\u0001\u0010\u0001*\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lt1/c;", "T", "Landroidx/fragment/app/Fragment;", "Lg7/b$a;", "Lcom/tplink/apps/architecture/g;", "Lkotlin/d1;", "w0", "v0", "u0", "t0", "f", "", "onlyRecursive", "y0", "x0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "q0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Lt1/c;", "m1", "l1", "g1", "h1", "f1", "R0", "S0", "", "L0", "p0", "a1", "category", "action", "label", "Y0", "Q0", "c1", "d1", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "j1", "Ljava/lang/Class;", "activityClass", "O0", "P0", "dstUriString", "extras", "", "flags", "V0", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Integer;)V", "Landroid/content/Intent;", "r0", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Integer;)Landroid/content/Intent;", "attrResId", "B0", "C0", "D0", "resId", "E0", "Landroid/graphics/drawable/Drawable;", "F0", "H0", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "onPause", "onDestroyView", "hidden", "onHiddenChanged", "isVisibleToUser", "setUserVisibleHint", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "intent", "b1", "m", "Landroid/os/Message;", "msg", "handleMessage", "z0", "e1", "Lcom/tplink/apps/architecture/h;", "cb", "recursive", "i1", "n1", "a", "Lt1/c;", "_viewBinding", "b", "N0", "()Lt1/c;", "k1", "(Lt1/c;)V", "viewBinding", "Lkotlin/p;", "Lg7/b;", "c", "Lkotlin/p;", "_fragmentHandlerDelegate", "d", "Z", "fragmentVisible", "e", "fragmentVisibleFirst", "Lcom/tplink/apps/architecture/lifecycle/a$d;", "I0", "()Lcom/tplink/apps/architecture/lifecycle/a$d;", "defaultPageGlobalHandler", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "g", "G0", "()Lcom/tplink/apps/architecture/lifecycle/a$e;", "customResourcesDelegate", "h", "M0", "()Ljava/lang/String;", "navigationAction", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/tplink/apps/architecture/i;", "i", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mLifecycleVisibilityCallbacks", "J0", "()Lg7/b;", "getFragmentHandler$delegate", "(Lcom/tplink/apps/architecture/BaseMvvmFragment;)Ljava/lang/Object;", "fragmentHandler", "<init>", "()V", "architecture_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseMvvmFragment<T extends c> extends Fragment implements b.a, g {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private T f28065a;

    /* renamed from: b  reason: collision with root package name */
    protected T f28066b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p<b> f28067c = r.a(new BaseMvvmFragment$_fragmentHandlerDelegate$1(this));

    /* renamed from: d  reason: collision with root package name */
    private boolean f28068d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f28069e = true;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f28070f = r.a(BaseMvvmFragment$defaultPageGlobalHandler$2.f28075a);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f28071g = r.a(BaseMvvmFragment$customResourcesDelegate$2.f28074a);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f28072h = r.a(new BaseMvvmFragment$navigationAction$2(this));
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final CopyOnWriteArrayList<i> f28073i = new CopyOnWriteArrayList<>();

    /* access modifiers changed from: private */
    public static final void A0(BaseMvvmFragment baseMvvmFragment) {
        f0.p(baseMvvmFragment, "this$0");
        if (baseMvvmFragment.isAdded()) {
            try {
                baseMvvmFragment.getParentFragmentManager().r1();
            } catch (IllegalStateException unused) {
                a.A("Fragment Action:" + baseMvvmFragment.getClass().getSimpleName() + " finish error!");
            }
        }
    }

    private static Object K0(BaseMvvmFragment<c> baseMvvmFragment) {
        return baseMvvmFragment.f28067c;
    }

    private final String M0() {
        return (String) this.f28072h.getValue();
    }

    public static /* synthetic */ void W0(BaseMvvmFragment baseMvvmFragment, String str, Bundle bundle, Integer num, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                bundle = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            baseMvvmFragment.V0(str, bundle, num);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateModularActivity");
    }

    public static /* synthetic */ void Z0(BaseMvvmFragment baseMvvmFragment, String str, String str2, String str3, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            baseMvvmFragment.Y0(str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDataTrackEvent");
    }

    public static /* synthetic */ Intent s0(BaseMvvmFragment baseMvvmFragment, String str, Bundle bundle, Integer num, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                bundle = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            return baseMvvmFragment.r0(str, bundle, num);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildModularNavigateIntent");
    }

    private final void t0() {
        for (Fragment next : getChildFragmentManager().I0()) {
            if (next instanceof BaseMvvmFragment) {
                ((BaseMvvmFragment) next).v0();
            }
        }
    }

    private final void u0() {
        for (Fragment next : getChildFragmentManager().I0()) {
            if (next instanceof BaseMvvmFragment) {
                ((BaseMvvmFragment) next).w0();
            }
        }
    }

    private final void v0() {
        if (this.f28068d) {
            this.f28068d = false;
            f1();
            t0();
        }
    }

    private final void w0() {
        if (getParentFragment() instanceof BaseMvvmFragment) {
            BaseMvvmFragment baseMvvmFragment = (BaseMvvmFragment) getParentFragment();
            f0.m(baseMvvmFragment);
            if (!baseMvvmFragment.R0()) {
                return;
            }
        }
        if (isResumed() && !isHidden() && getUserVisibleHint() && !this.f28068d) {
            this.f28068d = true;
            g1();
            if (this.f28069e) {
                this.f28069e = false;
                h1();
            }
            u0();
        }
    }

    private final void x0(Fragment fragment, boolean z10) {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (parentFragment instanceof BaseMvvmFragment)) {
            ((BaseMvvmFragment) parentFragment).x0(fragment, true);
        }
        Iterator<i> it2 = this.f28073i.iterator();
        while (it2.hasNext()) {
            i next = it2.next();
            if (!z10 || next.b()) {
                h a10 = next.a();
                FragmentManager parentFragmentManager = getParentFragmentManager();
                f0.o(parentFragmentManager, "parentFragmentManager");
                a10.o(parentFragmentManager, fragment);
            }
        }
    }

    private final void y0(Fragment fragment, boolean z10) {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (parentFragment instanceof BaseMvvmFragment)) {
            ((BaseMvvmFragment) parentFragment).y0(fragment, true);
        }
        Iterator<i> it2 = this.f28073i.iterator();
        while (it2.hasNext()) {
            i next = it2.next();
            if (!z10 || next.b()) {
                h a10 = next.a();
                FragmentManager parentFragmentManager = getParentFragmentManager();
                f0.o(parentFragmentManager, "parentFragmentManager");
                a10.p(parentFragmentManager, fragment);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final int B0(int i10) {
        Resources.Theme theme;
        TypedValue typedValue = new TypedValue();
        FragmentActivity activity = getActivity();
        if (!(activity == null || (theme = activity.getTheme()) == null)) {
            theme.resolveAttribute(i10, typedValue, true);
        }
        return typedValue.resourceId;
    }

    /* access modifiers changed from: protected */
    public final int C0() {
        return B0(b.c.colorPrimary);
    }

    /* access modifiers changed from: protected */
    public final int D0() {
        return B0(b.c.colorPrimaryVariant);
    }

    /* access modifiers changed from: protected */
    public final int E0(@ColorRes int i10) {
        Context context = getContext();
        if (context != null) {
            a.e G0 = G0();
            Integer valueOf = G0 != null ? Integer.valueOf(G0.b(context, i10)) : null;
            if (valueOf != null) {
                return valueOf.intValue();
            }
        }
        return ContextCompat.getColor(requireContext(), i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Drawable F0(@DrawableRes int i10) {
        Context context = getContext();
        if (context != null) {
            a.e G0 = G0();
            Drawable a10 = G0 != null ? G0.a(context, i10) : null;
            if (a10 != null) {
                return a10;
            }
        }
        return e.a.b(requireContext(), i10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final a.e G0() {
        return (a.e) this.f28071g.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String H0(@StringRes int i10) {
        Context context = getContext();
        if (context != null) {
            a.e G0 = G0();
            String g10 = G0 != null ? G0.g(context, i10) : null;
            if (g10 != null) {
                return g10;
            }
        }
        String string = getString(i10);
        f0.o(string, "getString(\n            resId\n        )");
        return string;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final a.d I0() {
        return (a.d) this.f28070f.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final g7.b J0() {
        return this.f28067c.getValue();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String L0() {
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final T N0() {
        T t10 = this.f28066b;
        if (t10 != null) {
            return t10;
        }
        f0.S("viewBinding");
        return null;
    }

    /* access modifiers changed from: protected */
    public final void O0(@Nullable Class<?> cls) {
        if (getActivity() != null) {
            startActivity(new Intent(getActivity(), cls));
        }
    }

    /* access modifiers changed from: protected */
    public final void P0(@Nullable Class<?> cls) {
        if (getActivity() != null) {
            startActivity(new Intent(getActivity(), cls));
            requireActivity().overridePendingTransition(0, 0);
        }
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean R0() {
        return this.f28068d;
    }

    /* access modifiers changed from: protected */
    public boolean S0() {
        return this.f28069e;
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void T0(@NotNull String str) {
        f0.p(str, "dstUriString");
        W0(this, str, (Bundle) null, (Integer) null, 6, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void U0(@NotNull String str, @Nullable Bundle bundle) {
        f0.p(str, "dstUriString");
        W0(this, str, bundle, (Integer) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void V0(@NotNull String str, @Nullable Bundle bundle, @Nullable Integer num) {
        f0.p(str, "dstUriString");
        try {
            Intent intent = new Intent(M0(), Uri.parse(str));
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
    public final void X0(@NotNull String str, @NotNull String str2) {
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        Z0(this, str, str2, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public void Y0(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        a.c c10;
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        a.d I0 = I0();
        if (I0 != null && (c10 = I0.c()) != null) {
            c10.c(str, str2, str3);
        }
    }

    /* access modifiers changed from: protected */
    public void a1() {
        a.d I0;
        a.c c10;
        String L0 = L0();
        if (L0 != null && (I0 = I0()) != null && (c10 = I0.c()) != null) {
            c10.m(this, L0);
        }
    }

    public boolean b1(@Nullable Intent intent) {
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
    public void c1() {
        a.d I0 = I0();
        if (I0 != null) {
            I0.h(this, new BaseMvvmFragment$onPageDataChanged$1(this));
        }
    }

    /* access modifiers changed from: protected */
    public void d1() {
        if (f.a(this)) {
            return;
        }
        if (getParentFragmentManager().B0() > 0) {
            z0();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e1(@NotNull View view) {
        f0.p(view, "view");
        a.d I0 = I0();
        if (I0 != null) {
            I0.f(view, (gm.a<d1>) null);
        }
    }

    /* access modifiers changed from: protected */
    public void f1() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserInvisible!");
        x0(this, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserVisible!");
        a1();
        y0(this, false);
    }

    /* access modifiers changed from: protected */
    public void h1() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserVisibleFirst!");
    }

    public void handleMessage(@Nullable Message message) {
    }

    public final void i1(@NotNull h hVar, boolean z10) {
        f0.p(hVar, "cb");
        this.f28073i.add(new i(hVar, z10));
        getParentFragmentManager().B1(hVar, z10);
    }

    /* access modifiers changed from: protected */
    public void j1(@Nullable Toolbar toolbar) {
        if (getActivity() instanceof AppCompatActivity) {
            FragmentActivity activity = getActivity();
            f0.n(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            ((AppCompatActivity) activity).f1(toolbar);
            FragmentActivity activity2 = getActivity();
            f0.n(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            ActionBar W0 = ((AppCompatActivity) activity2).W0();
            if (W0 != null) {
                W0.Y(true);
                W0.m0(true);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void k1(@NotNull T t10) {
        f0.p(t10, "<set-?>");
        this.f28066b = t10;
    }

    /* access modifiers changed from: protected */
    public abstract void l1(@Nullable Bundle bundle);

    public boolean m() {
        if (!Q0()) {
            return f.a(this);
        }
        c1();
        return true;
    }

    /* access modifiers changed from: protected */
    public void m1() {
    }

    public final void n1(@NotNull h hVar) {
        f0.p(hVar, "cb");
        synchronized (this.f28073i) {
            int size = this.f28073i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                } else if (f0.g(this.f28073i.get(i10).a(), hVar)) {
                    this.f28073i.remove(i10);
                    break;
                } else {
                    i10++;
                }
            }
            d1 d1Var = d1.f92397a;
        }
        getParentFragmentManager().f2(hVar);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onCreateView!");
        T q02 = q0(layoutInflater, viewGroup, bundle);
        this.f28065a = q02;
        if (q02 == null) {
            return super.onCreateView(layoutInflater, viewGroup, bundle);
        }
        f0.m(q02);
        k1(q02);
        return N0().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (this.f28066b != null) {
            m1();
        }
        this.f28065a = null;
        if (this.f28067c.isInitialized()) {
            J0().removeCallbacksAndMessages((Object) null);
        }
        this.f28073i.clear();
    }

    public void onHiddenChanged(boolean z10) {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onHiddenChanged!");
        super.onHiddenChanged(z10);
        if (z10) {
            v0();
        } else {
            w0();
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        z0();
        return true;
    }

    public void onPause() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onPause!");
        super.onPause();
        v0();
    }

    public void onResume() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onResume!");
        super.onResume();
        w0();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onViewCreated!");
        super.onViewCreated(view, bundle);
        p0();
        l1(bundle);
    }

    /* access modifiers changed from: protected */
    public void p0() {
        a.d I0;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        if (e.c(requireContext) && (getActivity() instanceof BaseMvvmActivity) && this.f28065a != null && (I0 = I0()) != null) {
            T t10 = this.f28065a;
            f0.m(t10);
            View root = t10.getRoot();
            f0.o(root, "_viewBinding!!.root");
            I0.d(root);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract T q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    @NotNull
    public final Intent r0(@NotNull String str, @Nullable Bundle bundle, @Nullable Integer num) {
        f0.p(str, "dstUriString");
        Intent intent = new Intent(M0(), Uri.parse(str));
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

    public void setUserVisibleHint(boolean z10) {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " setUserVisibleHint!");
        super.setUserVisibleHint(z10);
        if (z10) {
            w0();
        } else {
            v0();
        }
    }

    public void z0() {
        J0().post(new d(this));
    }
}
