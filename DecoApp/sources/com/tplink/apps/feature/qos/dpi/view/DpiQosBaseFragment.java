package com.tplink.apps.feature.qos.dpi.view;

import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;
import t1.c;
import yb.g;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004:\u0001/B\u0007¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0014J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\b\u0010\u0019\u001a\u00020\nH\u0004R\u001b\u0010\u001f\u001a\u00020\u001a8DX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010+¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lt1/c;", "T", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/u2;", "Landroid/view/LayoutInflater;", "inflater", "r1", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "l1", "", "m", "d1", "Landroid/view/MotionEvent;", "ev", "c0", "onGetLayoutInflater", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "j1", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment$a;", "theme", "u1", "x1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "j", "Lkotlin/p;", "t1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "mViewModel", "Landroid/view/MenuItem;", "k", "Landroid/view/MenuItem;", "s1", "()Landroid/view/MenuItem;", "v1", "(Landroid/view/MenuItem;)V", "mMenuItem", "l", "Z", "isPageEnabled", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment$a;", "mInflateCustomTheme", "<init>", "()V", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public abstract class DpiQosBaseFragment<T extends c> extends BaseMvvmFragment<T> implements u2 {

    /* renamed from: n  reason: collision with root package name */
    private static sb.c f38430n;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f38431j = FragmentViewModelLazyKt.h(this, n0.d(DpiQosViewModel.class), new DpiQosBaseFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosBaseFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosBaseFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private MenuItem f38432k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f38433l = true;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private a f38434m;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment$a;", "", "", "a", "()Ljava/lang/Integer;", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        @Nullable
        Integer a();
    }

    private final LayoutInflater r1(LayoutInflater layoutInflater) {
        Integer a10;
        LayoutInflater cloneInContext;
        String str;
        a aVar = this.f38434m;
        if (aVar == null || (a10 = aVar.a()) == null) {
            return layoutInflater;
        }
        int intValue = a10.intValue();
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        if (g.f53357a.f()) {
            TypedArray obtainStyledAttributes = requireActivity.obtainStyledAttributes(intValue, new int[]{b.c.highContrastThemeOverlay});
            f0.o(obtainStyledAttributes, "obtainStyledAttributes(resourceId, attrs)");
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            if (resourceId > 0) {
                cloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(requireActivity, resourceId));
                str = "inflater.cloneInContext(…                        )";
                f0.o(cloneInContext, str);
                return cloneInContext;
            }
            obtainStyledAttributes.recycle();
        }
        cloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(requireActivity, intValue));
        str = "inflater.cloneInContext(wrapper)";
        f0.o(cloneInContext, str);
        return cloneInContext;
    }

    /* access modifiers changed from: private */
    public static final void w1(DpiQosBaseFragment dpiQosBaseFragment, View view) {
        if (f38430n == null) {
            f38430n = new sb.c();
        }
        if (!f38430n.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment", "setSupportActionBar$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosBaseFragment, "this$0");
            dpiQosBaseFragment.m();
        }
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public boolean c0(@Nullable MotionEvent motionEvent) {
        return R0() && !this.f38433l;
    }

    /* access modifiers changed from: protected */
    public void d1() {
        if (isAdded() && !f.a(this).s0()) {
            requireActivity().finish();
        }
    }

    /* access modifiers changed from: protected */
    public void j1(@Nullable Toolbar toolbar) {
        super.j1(toolbar);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(new m(this));
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        t1().l().j(getViewLifecycleOwner(), new n(new DpiQosBaseFragment$subscribeViewModel$1(this)));
    }

    public boolean m() {
        if (Q0()) {
            c1();
            return true;
        }
        if (isAdded() && !f.a(this).s0()) {
            requireActivity().finish();
        }
        return true;
    }

    @NotNull
    public LayoutInflater onGetLayoutInflater(@Nullable Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        f0.o(onGetLayoutInflater, "super.onGetLayoutInflater(savedInstanceState)");
        return r1(onGetLayoutInflater);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final MenuItem s1() {
        return this.f38432k;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final DpiQosViewModel t1() {
        return (DpiQosViewModel) this.f38431j.getValue();
    }

    public final void u1(@Nullable a aVar) {
        this.f38434m = aVar;
    }

    /* access modifiers changed from: protected */
    public final void v1(@Nullable MenuItem menuItem) {
        this.f38432k = menuItem;
    }

    /* access modifiers changed from: protected */
    public final void x1() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        String string = getString(c.k.common_save_failed);
        f0.o(string, "getString(R.string.common_save_failed)");
        View root = N0().getRoot();
        f0.o(root, "viewBinding.root");
        companion.h(string, root);
    }
}
