package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import androidx.recyclerview.widget.n;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.qos.dpi.adapter.SceneSortAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.s;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import java.util.ArrayList;
import k8.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosScenePriorityFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/l;", "Lkotlin/d1;", "E1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "o", "Lkotlin/p;", "D1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosScenePriorityFragment extends DpiQosBaseFragment<l> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38517o = r.a(new DpiQosScenePriorityFragment$mCreateViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosScenePriorityFragment$a", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onClick", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosScenePriorityFragment f38518a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SceneSortAdapter f38519b;

        /* renamed from: c  reason: collision with root package name */
        private c f38520c;

        a(DpiQosScenePriorityFragment dpiQosScenePriorityFragment, SceneSortAdapter sceneSortAdapter) {
            this.f38518a = dpiQosScenePriorityFragment;
            this.f38519b = sceneSortAdapter;
        }

        public void onClick(@Nullable View view) {
            if (this.f38520c == null) {
                this.f38520c = new c();
            }
            if (!this.f38520c.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosScenePriorityFragment$initView$1", "onClick", new Object[]{view}))) {
                if (this.f38518a.D1().V()) {
                    ArrayList<SceneModeAdapterInfo> h02 = this.f38518a.D1().h0();
                    SceneSortAdapter sceneSortAdapter = this.f38519b;
                    h02.clear();
                    h02.addAll(sceneSortAdapter.e());
                    if (this.f38518a.t1().l0()) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean(DpiQosClientInitFragment.f38447s, true);
                        f.a(this.f38518a).W(c.C0337c.action_fragment_qos_scene_select_to_fragment_qos_client_init_high, bundle);
                        return;
                    }
                    f.a(this.f38518a).V(c.C0337c.action_fragmentScenePriority_to_fragmentClientInit);
                    return;
                }
                this.f38518a.D1().E0(this.f38519b.e());
            }
        }
    }

    public static final /* synthetic */ l B1(DpiQosScenePriorityFragment dpiQosScenePriorityFragment) {
        return (l) dpiQosScenePriorityFragment.N0();
    }

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel D1() {
        return (DpiQosCreateViewModel) this.f38517o.getValue();
    }

    private final void E1() {
        SceneSortAdapter sceneSortAdapter = new SceneSortAdapter(D1().h0());
        new n(new s(sceneSortAdapter, (View.OnClickListener) null, 2, (u) null)).k(((l) N0()).f48531c);
        ((l) N0()).f48531c.setAdapter(sceneSortAdapter);
        ((l) N0()).f48530b.setDefaultText(D1().V() ? c.k.common_next : c.k.biometric_complete);
        ((l) N0()).f48530b.setOnClickListener(new a(this, sceneSortAdapter));
    }

    /* access modifiers changed from: private */
    public static final void y1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C1 */
    public l q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l d10 = l.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        D1().z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        D1().A0((String) null);
        D1().y0((String) null);
        SingleLiveEvent<Boolean> W = D1().W();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        W.j(viewLifecycleOwner, new w1(new DpiQosScenePriorityFragment$subscribeViewModel$1(this)));
        E1();
    }
}
