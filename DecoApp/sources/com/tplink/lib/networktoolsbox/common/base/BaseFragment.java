package com.tplink.lib.networktoolsbox.common.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t1.c;
import td.a;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\bC\u0010DJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J+\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH$¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH$J\b\u0010\u0013\u001a\u00020\u0005H\u0014J\b\u0010\u0014\u001a\u00020\u0005H\u0014J\b\u0010\u0015\u001a\u00020\u0005H\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0004J\b\u0010\u0018\u001a\u00020\u0016H\u0004J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J&\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u0005H\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0016H\u0016J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0016H\u0016J\b\u0010&\u001a\u00020\u0016H\u0016J\u0016\u0010)\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010'H\u0014J\u0016\u0010*\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010'H\u0014J\u0012\u0010-\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010+H\u0016J\u0012\u00100\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.H\u0014J\b\u00101\u001a\u00020\u0016H\u0014R\u0018\u00104\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010:\u001a\u00028\u00008\u0004@\u0004X.¢\u0006\u0012\n\u0004\b5\u00103\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010B\u001a\u00020\u00198\u0002XD¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lt1/c;", "T", "Landroidx/fragment/app/Fragment;", "Lcom/tplink/lib/networktoolsbox/common/base/s;", "Lkotlin/d1;", "s0", "r0", "q0", "p0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "o0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Lt1/c;", "G0", "C0", "D0", "B0", "", "x0", "y0", "", "t0", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "onPause", "onDestroyView", "hidden", "onHiddenChanged", "isVisibleToUser", "setUserVisibleHint", "m", "Ljava/lang/Class;", "activity", "v0", "w0", "Landroid/content/Intent;", "intent", "A0", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "F0", "z0", "a", "Lt1/c;", "_viewBinding", "b", "u0", "()Lt1/c;", "E0", "(Lt1/c;)V", "mViewBinding", "c", "Z", "mFragmentVisible", "d", "mFragmentVisibleFirst", "e", "Ljava/lang/String;", "logPrefix", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseFragment<T extends c> extends Fragment implements s {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private T f53932a;

    /* renamed from: b  reason: collision with root package name */
    protected T f53933b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f53934c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f53935d = true;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f53936e = "Fragment Action:";

    private final void p0() {
        for (Fragment next : getChildFragmentManager().I0()) {
            if (next instanceof BaseFragment) {
                ((BaseFragment) next).r0();
            }
        }
    }

    private final void q0() {
        for (Fragment next : getChildFragmentManager().I0()) {
            if (next instanceof BaseFragment) {
                ((BaseFragment) next).s0();
            }
        }
    }

    private final void r0() {
        if (this.f53934c) {
            this.f53934c = false;
            B0();
            p0();
        }
    }

    private final void s0() {
        if (getParentFragment() instanceof BaseFragment) {
            Fragment parentFragment = getParentFragment();
            f0.n(parentFragment, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.common.base.BaseFragment<*>");
            if (!((BaseFragment) parentFragment).x0()) {
                return;
            }
        }
        if (isResumed() && !isHidden() && getUserVisibleHint() && !this.f53934c) {
            this.f53934c = true;
            C0();
            if (this.f53935d) {
                this.f53935d = false;
                D0();
            }
            q0();
        }
    }

    public boolean A0(@Nullable Intent intent) {
        List<Fragment> I0 = getChildFragmentManager().I0();
        f0.o(I0, "childFragmentManager.fragments");
        if (!(!I0.isEmpty())) {
            return false;
        }
        for (Fragment next : I0) {
            if ((next instanceof BaseFragment) && ((BaseFragment) next).A0(intent)) {
                return false;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void B0() {
        a.c(this.f53936e + getClass().getSimpleName() + " onUserInvisible!");
    }

    /* access modifiers changed from: protected */
    public void C0() {
        a.c(this.f53936e + getClass().getSimpleName() + " onUserVisible!");
        String t02 = t0();
        if (t02 != null) {
            sk.c.k().y(t02);
        }
    }

    /* access modifiers changed from: protected */
    public void D0() {
        a.c(this.f53936e + getClass().getSimpleName() + " onUserVisibleFirst!");
    }

    /* access modifiers changed from: protected */
    public final void E0(@NotNull T t10) {
        f0.p(t10, "<set-?>");
        this.f53933b = t10;
    }

    /* access modifiers changed from: protected */
    public void F0(@Nullable Toolbar toolbar) {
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
    public abstract void G0(@Nullable Bundle bundle);

    public boolean m() {
        return r.f54016a.a(this);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract T o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle);

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        a.c(this.f53936e + getClass().getSimpleName() + " onCreateView!");
        T o02 = o0(layoutInflater, viewGroup, bundle);
        this.f53932a = o02;
        if (o02 == null) {
            return super.onCreateView(layoutInflater, viewGroup, bundle);
        }
        f0.m(o02);
        E0(o02);
        return u0().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f53932a = null;
    }

    public void onHiddenChanged(boolean z10) {
        a.c(this.f53936e + getClass().getSimpleName() + " onHiddenChanged!");
        super.onHiddenChanged(z10);
        if (z10) {
            r0();
        } else {
            s0();
        }
    }

    public void onPause() {
        a.c(this.f53936e + getClass().getSimpleName() + " onPause!");
        super.onPause();
        r0();
    }

    public void onResume() {
        a.c(this.f53936e + getClass().getSimpleName() + " onResume!");
        super.onResume();
        s0();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        a.c(this.f53936e + getClass().getSimpleName() + " onViewCreated!");
        super.onViewCreated(view, bundle);
        G0(bundle);
    }

    public void setUserVisibleHint(boolean z10) {
        a.c(this.f53936e + getClass().getSimpleName() + " setUserVisibleHint!");
        super.setUserVisibleHint(z10);
        if (z10) {
            s0();
        } else {
            r0();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String t0() {
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final T u0() {
        T t10 = this.f53933b;
        if (t10 != null) {
            return t10;
        }
        f0.S("mViewBinding");
        return null;
    }

    /* access modifiers changed from: protected */
    public void v0(@Nullable Class<?> cls) {
        startActivity(new Intent(getActivity(), cls));
    }

    /* access modifiers changed from: protected */
    public void w0(@Nullable Class<?> cls) {
        if (getActivity() != null) {
            startActivity(new Intent(getActivity(), cls));
            requireActivity().overridePendingTransition(0, 0);
        }
    }

    /* access modifiers changed from: protected */
    public final boolean x0() {
        return this.f53934c;
    }

    /* access modifiers changed from: protected */
    public final boolean y0() {
        return this.f53935d;
    }

    /* access modifiers changed from: protected */
    public boolean z0() {
        if (getActivity() == null) {
            return false;
        }
        Window window = requireActivity().getWindow();
        return ((window.getAttributes().flags & 67108864) == 0 && (window.getDecorView().getSystemUiVisibility() & 1280) == 0) ? false : true;
    }
}
