package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.view.DpiQosInitContainerFragment;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.util.accessibility.g;
import gm.l;
import k8.h;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosIntroductionFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/h;", "Lkotlin/d1;", "D1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C1", "l1", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosIntroductionFragment extends DpiQosBaseFragment<h> {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosIntroductionFragment$a", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onClick", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosIntroductionFragment f38476a;

        /* renamed from: b  reason: collision with root package name */
        private c f38477b;

        a(DpiQosIntroductionFragment dpiQosIntroductionFragment) {
            this.f38476a = dpiQosIntroductionFragment;
        }

        public void onClick(@Nullable View view) {
            if (this.f38477b == null) {
                this.f38477b = new c();
            }
            if (!this.f38477b.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosIntroductionFragment$initView$1", "onClick", new Object[]{view}))) {
                if (this.f38476a.t1().q()) {
                    DpiQosIntroductionFragment dpiQosIntroductionFragment = this.f38476a;
                    ConstraintLayout b10 = DpiQosIntroductionFragment.A1(dpiQosIntroductionFragment).getRoot();
                    f0.o(b10, "viewBinding.root");
                    dpiQosIntroductionFragment.e1(b10);
                    return;
                }
                this.f38476a.t1().J(true);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosIntroductionFragment$b", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onClick", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosIntroductionFragment f38478a;

        /* renamed from: b  reason: collision with root package name */
        private c f38479b;

        b(DpiQosIntroductionFragment dpiQosIntroductionFragment) {
            this.f38478a = dpiQosIntroductionFragment;
        }

        public void onClick(@Nullable View view) {
            if (this.f38479b == null) {
                this.f38479b = new c();
            }
            if (!this.f38479b.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosIntroductionFragment$initView$2", "onClick", new Object[]{view}))) {
                DpiQosIntroductionFragment.A1(this.f38478a).f48448b.O();
                if (this.f38478a.t1().q()) {
                    DpiQosIntroductionFragment dpiQosIntroductionFragment = this.f38478a;
                    ConstraintLayout b10 = DpiQosIntroductionFragment.A1(dpiQosIntroductionFragment).getRoot();
                    f0.o(b10, "viewBinding.root");
                    dpiQosIntroductionFragment.e1(b10);
                    return;
                }
                DpiQosInitContainerFragment b11 = DpiQosInitContainerFragment.a.b(DpiQosInitContainerFragment.E3, c.f.nav_qos_init_graph, false, 2, (Object) null);
                FragmentManager childFragmentManager = this.f38478a.getChildFragmentManager();
                f0.o(childFragmentManager, "childFragmentManager");
                b11.show(childFragmentManager, DpiQosInitContainerFragment.class.getSimpleName());
            }
        }
    }

    public static final /* synthetic */ h A1(DpiQosIntroductionFragment dpiQosIntroductionFragment) {
        return (h) dpiQosIntroductionFragment.N0();
    }

    private final void D1() {
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        View.OnClickListener bVar;
        ((h) N0()).f48448b.O();
        if (t1().q()) {
            ((h) N0()).f48452f.setVisibility(0);
        }
        com.tplink.apps.data.qos.dpi.model.b j10 = t1().j();
        Boolean valueOf = j10 != null ? Boolean.valueOf(j10.s()) : null;
        if (f0.g(valueOf, Boolean.TRUE)) {
            ((h) N0()).f48454h.f22378b.setTitle(c.g.qos_title);
            ((h) N0()).f48453g.setVisibility(8);
            ((h) N0()).f48449c.setVisibility(0);
            ((h) N0()).f48450d.setVisibility(8);
            tPIndeterminateProgressButton = ((h) N0()).f48448b;
            bVar = new a(this);
        } else if (f0.g(valueOf, Boolean.FALSE)) {
            ((h) N0()).f48454h.f22378b.setTitle("");
            ((h) N0()).f48453g.setVisibility(0);
            ((h) N0()).f48449c.setVisibility(8);
            ((h) N0()).f48450d.setVisibility(0);
            tPIndeterminateProgressButton = ((h) N0()).f48448b;
            bVar = new b(this);
        } else {
            return;
        }
        tPIndeterminateProgressButton.setOnClickListener(bVar);
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C1 */
    public h q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        h d10 = h.d(getLayoutInflater(), viewGroup, false);
        f0.o(d10, "inflate(layoutInflater, container, false)");
        j1(d10.f48454h.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        t1().l().j(getViewLifecycleOwner(), new r0(new DpiQosIntroductionFragment$subscribeViewModel$1(this)));
        D1();
        TextView textView = ((h) N0()).f48453g;
        f0.o(textView, "viewBinding.titleTv");
        g.g(textView).t();
    }
}
