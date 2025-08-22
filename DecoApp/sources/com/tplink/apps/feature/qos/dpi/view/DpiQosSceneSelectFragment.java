package com.tplink.apps.feature.qos.dpi.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.y;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import java.util.ArrayList;
import java.util.List;
import k8.o;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneSelectFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/o;", "Lkotlin/d1;", "H1", "", "content", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "o", "Lkotlin/p;", "G1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "p", "F1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneSelectFragment extends DpiQosBaseFragment<o> {

    /* renamed from: q  reason: collision with root package name */
    private static c f38521q;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38522o = r.a(new DpiQosSceneSelectFragment$mCreateViewModel$2(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38523p = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosSceneSelectFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSceneSelectFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSceneSelectFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosSceneSelectFragment$a", "Lcom/tplink/apps/feature/qos/dpi/adapter/y$b;", "Landroid/view/View;", "v", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "scene", "", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements y.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosSceneSelectFragment f38524a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ y f38525b;

        a(DpiQosSceneSelectFragment dpiQosSceneSelectFragment, y yVar) {
            this.f38524a = dpiQosSceneSelectFragment;
            this.f38525b = yVar;
        }

        public boolean a(@NotNull View view, @Nullable SceneModeAdapterInfo sceneModeAdapterInfo) {
            f0.p(view, "v");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) tag).intValue() == 0) {
                if (this.f38524a.G1().v0()) {
                    DpiQosSceneSelectFragment dpiQosSceneSelectFragment = this.f38524a;
                    String string = dpiQosSceneSelectFragment.getString(c.g.qos_scene_custom_count_max_tip, Integer.valueOf(dpiQosSceneSelectFragment.G1().R()));
                    f0.o(string, "getString(\n             …                        )");
                    dpiQosSceneSelectFragment.J1(string);
                } else {
                    this.f38524a.F1().X(new ArrayList());
                    DpiQosAppViewModel A1 = this.f38524a.F1();
                    List<String> O = this.f38524a.F1().O();
                    f0.n(O, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                    A1.W((ArrayList) O);
                    f.a(this.f38524a).V(c.C0337c.action_fragmentSceneSelect_to_fragmentSelectCategory);
                }
                return true;
            }
            if (!(sceneModeAdapterInfo != null && sceneModeAdapterInfo.isSelected()) || this.f38525b.i() <= this.f38524a.t1().S()) {
                DpiQosSceneSelectFragment.C1(this.f38524a).f48572b.setEnabled(!this.f38525b.j().isEmpty());
                return true;
            }
            DpiQosSceneSelectFragment dpiQosSceneSelectFragment2 = this.f38524a;
            String string2 = dpiQosSceneSelectFragment2.getString(c.g.qos_scene_selected_count_reached, Integer.valueOf(dpiQosSceneSelectFragment2.t1().S()));
            f0.o(string2, "getString(\n             …                        )");
            dpiQosSceneSelectFragment2.J1(string2);
            return false;
        }
    }

    public static final /* synthetic */ o C1(DpiQosSceneSelectFragment dpiQosSceneSelectFragment) {
        return (o) dpiQosSceneSelectFragment.N0();
    }

    /* access modifiers changed from: private */
    public final DpiQosAppViewModel F1() {
        return (DpiQosAppViewModel) this.f38523p.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel G1() {
        return (DpiQosCreateViewModel) this.f38522o.getValue();
    }

    private final void H1() {
        ((o) N0()).f48574d.setText(getString(c.g.qos_scene_select_content, Integer.valueOf(t1().S())));
        DpiQosCreateViewModel G1 = G1();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        y yVar = new y(G1.i0(requireContext));
        ((o) N0()).f48573c.setAdapter(yVar);
        yVar.n(new a(this, yVar));
        ((o) N0()).f48572b.setOnClickListener(new x1(this, yVar));
        ((o) N0()).f48572b.setEnabled(!yVar.j().isEmpty());
    }

    /* access modifiers changed from: private */
    public static final void I1(DpiQosSceneSelectFragment dpiQosSceneSelectFragment, y yVar, View view) {
        if (f38521q == null) {
            f38521q = new sb.c();
        }
        if (!f38521q.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSceneSelectFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(dpiQosSceneSelectFragment, "this$0");
            f0.p(yVar, "$adapter");
            dpiQosSceneSelectFragment.G1().I0(yVar.j());
            f.a(dpiQosSceneSelectFragment).V(c.C0337c.action_fragmentSceneSelect_to_fragmentScenePriority);
        }
    }

    /* access modifiers changed from: private */
    public final void J1(String str) {
        View inflate = getLayoutInflater().inflate(c.d.dialog_alert_custom_title, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(c.C0337c.title);
        if (textView != null) {
            textView.setText(str);
        }
        new b(requireContext()).f(inflate).B(c.k.common_got_it, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E1 */
    public o q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        o d10 = o.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        G1().z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        G1().A0((String) null);
        G1().y0((String) null);
        H1();
    }
}
