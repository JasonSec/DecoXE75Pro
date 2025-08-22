package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.adapter.DpiSceneIconAdapter;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import k8.q;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneIconInfoFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/q;", "Lkotlin/d1;", "B1", "D1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "o", "Lkotlin/p;", "C1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "mModifyViewModel", "", "p", "Ljava/lang/String;", "mSceneIcon", "<init>", "()V", "q", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneIconInfoFragment extends DpiQosBaseFragment<q> {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f38502q = new a((u) null);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final String f38503r = "tag_scene_icon";

    /* renamed from: s  reason: collision with root package name */
    private static c f38504s;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38505o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosModifyViewModel.class), new DpiQosSceneIconInfoFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSceneIconInfoFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSceneIconInfoFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private String f38506p = "game";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneIconInfoFragment$a;", "", "", "TAG_SCENE_ICON", "Ljava/lang/String;", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private final void B1() {
        String string = requireArguments().getString(f38503r);
        if (string == null) {
            string = "game";
        }
        this.f38506p = string;
    }

    private final DpiQosModifyViewModel C1() {
        return (DpiQosModifyViewModel) this.f38505o.getValue();
    }

    private final void D1() {
        String w10;
        com.tplink.apps.data.qos.dpi.model.c w11 = C1().w();
        if (!(w11 == null || (w10 = w11.w()) == null)) {
            this.f38506p = w10;
        }
        DpiSceneIconAdapter dpiSceneIconAdapter = new DpiSceneIconAdapter(this.f38506p, false, 2, (u) null);
        dpiSceneIconAdapter.setHasStableIds(true);
        ((q) N0()).f48585c.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((q) N0()).f48585c.setAdapter(dpiSceneIconAdapter);
        dpiSceneIconAdapter.j(new t1(this));
    }

    /* access modifiers changed from: private */
    public static final void E1(DpiQosSceneIconInfoFragment dpiQosSceneIconInfoFragment, View view) {
        if (f38504s == null) {
            f38504s = new c();
        }
        if (!f38504s.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSceneIconInfoFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosSceneIconInfoFragment, "this$0");
            com.tplink.apps.data.qos.dpi.model.c w10 = dpiQosSceneIconInfoFragment.C1().w();
            if (w10 != null) {
                w10.H((String) view.getTag());
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public q q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        q d10 = q.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        d10.f48586d.f22378b.setTitle(c.g.qos_scene_icon);
        j1(d10.f48586d.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        B1();
        D1();
    }
}
