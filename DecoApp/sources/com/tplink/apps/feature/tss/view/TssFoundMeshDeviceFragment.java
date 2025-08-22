package com.tplink.apps.feature.tss.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.feature.tss.adapter.TssDeviceAdapter;
import com.tplink.apps.feature.tss.c;
import com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\r\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\u000e\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\b\u0010\u0013\u001a\u00020\u0004H\u0014J\b\u0010\u0014\u001a\u00020\u0004H\u0014J\b\u0010\u0015\u001a\u00020\u0002H\u0014J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0014J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0014J\b\u0010\u001e\u001a\u00020\u0004H\u0014R\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment;", "Lcom/tplink/apps/feature/tss/view/TssBaseMvvmModalSheet;", "", "multiDevices", "Lkotlin/d1;", "j4", "g4", "d4", "b4", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "Y3", "Z3", "a4", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "I3", "G3", "H3", "K3", "", "brandType", "y3", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssDevice", "L3", "E3", "Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "E4", "Lkotlin/p;", "X3", "()Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "viewModel", "<init>", "()V", "M4", "a", "tss_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class TssFoundMeshDeviceFragment extends Hilt_TssFoundMeshDeviceFragment {
    @NotNull
    public static final a M4 = new a((u) null);
    private static c S4;
    @NotNull
    private final p E4 = r.a(new TssFoundMeshDeviceFragment$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment$a;", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "Lcom/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment;", "a", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TssFoundMeshDeviceFragment a(@NotNull List<TssDeviceBean> list) {
            f0.p(list, "tssDeviceList");
            TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment = new TssFoundMeshDeviceFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(w9.a.f52659c, (Serializable) list);
            tssFoundMeshDeviceFragment.setArguments(bundle);
            return tssFoundMeshDeviceFragment;
        }
    }

    public static final /* synthetic */ v9.c W3(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment) {
        return (v9.c) tssFoundMeshDeviceFragment.Y2();
    }

    private final TssCloudDeviceViewModel X3() {
        return (TssCloudDeviceViewModel) this.E4.getValue();
    }

    private final void Y3(List<TssDeviceBean> list) {
        Bundle bundle = new Bundle();
        bundle.putInt(w9.a.f52661e, 3);
        bundle.putSerializable(w9.a.f52662f, (Serializable) list);
        BaseMvvmModalSheet.e3(this, "tplink://modular.platform/feature/onboarding", bundle, (Integer) null, 4, (Object) null);
    }

    private final void Z3(List<TssDeviceBean> list) {
        Bundle bundle = new Bundle();
        bundle.putInt(w9.a.f52661e, 2);
        bundle.putSerializable(w9.a.f52662f, (Serializable) list);
        BaseMvvmModalSheet.e3(this, "tplink://modular.platform/feature/onboarding", bundle, (Integer) null, 4, (Object) null);
    }

    private final void a4(List<TssDeviceBean> list) {
        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), QuickSetupSelectActivity.class);
            intent.putExtra(w9.a.f52660d, (Serializable) list);
            startActivity(intent);
        }
    }

    private final void b4(boolean z10) {
        List<TssDeviceBean> list;
        Button button;
        int i10;
        if (z10) {
            TssDeviceAdapter z32 = z3();
            if (z32 == null || (list = z32.f()) == null) {
                list = CollectionsKt__CollectionsKt.F();
            }
        } else {
            list = C3();
        }
        if (z10) {
            button = ((v9.c) Y2()).f52622h;
            i10 = c.f.mp_tss_v2_setup_selected_device;
        } else {
            button = ((v9.c) Y2()).f52622h;
            i10 = c.f.mp_tss_v2_setup_this_device;
        }
        button.setText(i10);
        ((v9.c) Y2()).f52622h.setOnClickListener(new d0(this, list));
    }

    /* access modifiers changed from: private */
    public static final void c4(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, List list, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment", "initArcherReDeviceView$lambda$6", new Object[]{view}))) {
            f0.p(tssFoundMeshDeviceFragment, "this$0");
            f0.p(list, "$result");
            tssFoundMeshDeviceFragment.Y3(list);
            tssFoundMeshDeviceFragment.dismiss();
        }
    }

    private final void d4() {
        View.OnClickListener onClickListener;
        Button button;
        ((v9.c) Y2()).f52625k.setText(getString(c.f.mp_tss_v2_a_set_of_deco_found, C3().get(0).getDeviceDisplayName()));
        ((v9.c) Y2()).f52624j.setVisibility(8);
        ((v9.c) Y2()).f52616b.setVisibility(0);
        ((v9.c) Y2()).f52618d.setVisibility(0);
        ((v9.c) Y2()).f52617c.setVisibility(4);
        ((v9.c) Y2()).f52620f.setVisibility(8);
        ((v9.c) Y2()).f52616b.setImageResource(X3().h(C3()));
        ((v9.c) Y2()).f52618d.setText(C3().get(0).getDeviceDisplayName());
        if (X3().p(C3())) {
            ((v9.c) Y2()).f52622h.setText(c.f.mp_tss_v2_create_new_network_title);
            button = ((v9.c) Y2()).f52622h;
            onClickListener = new y(this);
        } else {
            ((v9.c) Y2()).f52622h.setText(c.f.mp_tss_v2_setup_these_deco);
            button = ((v9.c) Y2()).f52622h;
            onClickListener = new z(this);
        }
        button.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public static final void e4(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment", "initDecoGroupDevicesView$lambda$4", new Object[]{view}))) {
            f0.p(tssFoundMeshDeviceFragment, "this$0");
            tssFoundMeshDeviceFragment.Z3(tssFoundMeshDeviceFragment.C3());
            tssFoundMeshDeviceFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void f4(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment", "initDecoGroupDevicesView$lambda$5", new Object[]{view}))) {
            f0.p(tssFoundMeshDeviceFragment, "this$0");
            tssFoundMeshDeviceFragment.a4(tssFoundMeshDeviceFragment.C3());
            tssFoundMeshDeviceFragment.dismiss();
        }
    }

    private final void g4(boolean z10) {
        Button button = ((v9.c) Y2()).f52622h;
        boolean g10 = f0.g("Deco", B3());
        button.setText(z10 ? g10 ? c.f.mp_tss_v2_setup_selected_decos : c.f.mp_tss_v2_setup_selected_device : g10 ? c.f.mp_tss_v2_setup_this_deco : c.f.mp_tss_v2_setup_this_device);
        ((v9.c) Y2()).f52622h.setOnClickListener(new x(z10, this));
    }

    /* access modifiers changed from: private */
    public static final void h4(boolean z10, TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, View view) {
        List<TssDeviceBean> list;
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment", "initDiffDeviceView$lambda$3", new Object[]{view}))) {
            f0.p(tssFoundMeshDeviceFragment, "this$0");
            if (z10) {
                TssDeviceAdapter z32 = tssFoundMeshDeviceFragment.z3();
                if (z32 == null || (list = z32.f()) == null) {
                    list = CollectionsKt__CollectionsKt.F();
                }
            } else {
                list = tssFoundMeshDeviceFragment.C3();
            }
            if (tssFoundMeshDeviceFragment.X3().s() || !tssFoundMeshDeviceFragment.X3().n(list)) {
                tssFoundMeshDeviceFragment.D3();
            } else {
                tssFoundMeshDeviceFragment.a4(list);
            }
            tssFoundMeshDeviceFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void i4(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment", "initNotShowAgainView$lambda$0", new Object[]{view}))) {
            f0.p(tssFoundMeshDeviceFragment, "this$0");
            tssFoundMeshDeviceFragment.X3().y();
            tssFoundMeshDeviceFragment.dismiss();
        }
    }

    private final void j4(boolean z10) {
        List<TssDeviceBean> list;
        Button button;
        int i10;
        Button button2;
        View.OnClickListener b0Var;
        if (z10) {
            TssDeviceAdapter z32 = z3();
            if (z32 == null || (list = z32.f()) == null) {
                list = CollectionsKt__CollectionsKt.F();
            }
        } else {
            list = C3();
        }
        if (X3().p(C3())) {
            ((v9.c) Y2()).f52622h.setText(c.f.mp_tss_v2_create_new_network_title);
            button2 = ((v9.c) Y2()).f52622h;
            b0Var = new a0(this, list);
        } else {
            if (z10) {
                button = ((v9.c) Y2()).f52622h;
                i10 = f0.g("Deco", B3()) ? c.f.mp_tss_v2_setup_selected_decos : c.f.mp_tss_v2_setup_selected_device;
            } else {
                button = ((v9.c) Y2()).f52622h;
                i10 = f0.g("Deco", B3()) ? c.f.mp_tss_v2_setup_this_deco : c.f.mp_tss_v2_setup_this_device;
            }
            button.setText(i10);
            button2 = ((v9.c) Y2()).f52622h;
            b0Var = new b0(this, list);
        }
        button2.setOnClickListener(b0Var);
    }

    /* access modifiers changed from: private */
    public static final void k4(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, List list, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment", "initSameDeviceView$lambda$1", new Object[]{view}))) {
            f0.p(tssFoundMeshDeviceFragment, "this$0");
            f0.p(list, "$result");
            tssFoundMeshDeviceFragment.Z3(list);
            tssFoundMeshDeviceFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void l4(TssFoundMeshDeviceFragment tssFoundMeshDeviceFragment, List list, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundMeshDeviceFragment", "initSameDeviceView$lambda$2", new Object[]{view}))) {
            f0.p(tssFoundMeshDeviceFragment, "this$0");
            f0.p(list, "$result");
            tssFoundMeshDeviceFragment.a4(list);
            tssFoundMeshDeviceFragment.dismiss();
        }
    }

    @JvmStatic
    @NotNull
    public static final TssFoundMeshDeviceFragment m4(@NotNull List<TssDeviceBean> list) {
        return M4.a(list);
    }

    /* access modifiers changed from: protected */
    public void E3() {
        super.E3();
        if (X3().k(C3())) {
            ConstraintLayout constraintLayout = ((v9.c) Y2()).f52623i;
            f0.o(constraintLayout, "viewBinding.singleDeviceCv");
            g.g(constraintLayout).r(new TssFoundMeshDeviceFragment$initAccessibility$1(this));
        }
    }

    /* access modifiers changed from: protected */
    public void G3() {
        super.G3();
        if (X3().k(C3())) {
            d4();
        } else if (K3()) {
            g4(true);
        } else if (X3().j(C3())) {
            b4(true);
        } else {
            j4(true);
        }
    }

    /* access modifiers changed from: protected */
    public void H3() {
        int i10;
        TPUnderlineButton tPUnderlineButton;
        if (X3().r()) {
            tPUnderlineButton = ((v9.c) Y2()).f52619e;
            i10 = 0;
        } else {
            tPUnderlineButton = ((v9.c) Y2()).f52619e;
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
        ((v9.c) Y2()).f52619e.setOnClickListener(new c0(this));
    }

    /* access modifiers changed from: protected */
    public void I3() {
        super.I3();
        if (K3()) {
            g4(false);
        } else if (X3().j(C3())) {
            b4(false);
        } else {
            j4(false);
        }
    }

    /* access modifiers changed from: protected */
    public boolean K3() {
        return X3().m(B3());
    }

    /* access modifiers changed from: protected */
    public void L3(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean) {
        f0.p(imageView, "imageView");
        f0.p(tssResourceBean, "tssDevice");
        X3().x(imageView, tssResourceBean);
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        X3().i();
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void y3(@NotNull String str) {
        f0.p(str, "brandType");
        X3().g(str);
    }
}
