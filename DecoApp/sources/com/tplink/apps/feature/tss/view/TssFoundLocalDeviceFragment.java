package com.tplink.apps.feature.tss.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.feature.tss.adapter.TssDeviceAdapter;
import com.tplink.apps.feature.tss.c;
import com.tplink.apps.feature.tss.viewmodel.TssLocalDeviceViewModel;
import com.tplink.design.button.TPUnderlineButton;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0007H\u0014J\b\u0010\u0014\u001a\u00020\u0007H\u0014J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/tss/view/TssFoundLocalDeviceFragment;", "Lcom/tplink/apps/feature/tss/view/TssBaseMvvmModalSheet;", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "", "tssMeshType", "Lkotlin/d1;", "S3", "", "K3", "", "brandType", "y3", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssDevice", "L3", "J3", "H3", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/apps/feature/tss/viewmodel/TssLocalDeviceViewModel;", "E4", "Lkotlin/p;", "R3", "()Lcom/tplink/apps/feature/tss/viewmodel/TssLocalDeviceViewModel;", "viewModel", "<init>", "()V", "M4", "a", "tss_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class TssFoundLocalDeviceFragment extends Hilt_TssFoundLocalDeviceFragment {
    @NotNull
    public static final a M4 = new a((u) null);
    private static c S4;
    @NotNull
    private final p E4 = r.a(new TssFoundLocalDeviceFragment$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/tss/view/TssFoundLocalDeviceFragment$a;", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "Lcom/tplink/apps/feature/tss/view/TssFoundLocalDeviceFragment;", "a", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TssFoundLocalDeviceFragment a(@NotNull List<TssDeviceBean> list) {
            f0.p(list, "tssDeviceList");
            TssFoundLocalDeviceFragment tssFoundLocalDeviceFragment = new TssFoundLocalDeviceFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(w9.a.f52659c, (Serializable) list);
            tssFoundLocalDeviceFragment.setArguments(bundle);
            return tssFoundLocalDeviceFragment;
        }
    }

    private final TssLocalDeviceViewModel R3() {
        return (TssLocalDeviceViewModel) this.E4.getValue();
    }

    private final void S3(List<TssDeviceBean> list, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(w9.a.f52661e, i10);
        bundle.putSerializable(w9.a.f52662f, (Serializable) list);
        BaseMvvmModalSheet.e3(this, "tplink://modular.platform/feature/onboarding", bundle, (Integer) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void T3(TssFoundLocalDeviceFragment tssFoundLocalDeviceFragment, View view) {
        if (S4 == null) {
            S4 = new c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundLocalDeviceFragment", "initNotShowAgainView$lambda$1", new Object[]{view}))) {
            f0.p(tssFoundLocalDeviceFragment, "this$0");
            tssFoundLocalDeviceFragment.R3().n();
            tssFoundLocalDeviceFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void U3(boolean z10, TssFoundLocalDeviceFragment tssFoundLocalDeviceFragment, View view) {
        List<TssDeviceBean> list;
        int i10;
        if (S4 == null) {
            S4 = new c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/tss/view/TssFoundLocalDeviceFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(tssFoundLocalDeviceFragment, "this$0");
            if (z10) {
                TssDeviceAdapter z32 = tssFoundLocalDeviceFragment.z3();
                if (z32 == null || (list = z32.f()) == null) {
                    list = CollectionsKt__CollectionsKt.F();
                }
            } else {
                list = tssFoundLocalDeviceFragment.C3();
            }
            if (tssFoundLocalDeviceFragment.R3().i(tssFoundLocalDeviceFragment.B3())) {
                i10 = 3;
            } else if (tssFoundLocalDeviceFragment.R3().k(list)) {
                i10 = 6;
            } else {
                tssFoundLocalDeviceFragment.D3();
                tssFoundLocalDeviceFragment.dismiss();
            }
            tssFoundLocalDeviceFragment.S3(list, i10);
            tssFoundLocalDeviceFragment.dismiss();
        }
    }

    @JvmStatic
    @NotNull
    public static final TssFoundLocalDeviceFragment V3(@NotNull List<TssDeviceBean> list) {
        return M4.a(list);
    }

    /* access modifiers changed from: protected */
    public void H3() {
        int i10;
        TPUnderlineButton tPUnderlineButton;
        if (R3().l()) {
            tPUnderlineButton = ((v9.c) Y2()).f52619e;
            i10 = 0;
        } else {
            tPUnderlineButton = ((v9.c) Y2()).f52619e;
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
        ((v9.c) Y2()).f52619e.setOnClickListener(new v(this));
    }

    /* access modifiers changed from: protected */
    public void J3() {
        super.J3();
        boolean z10 = true;
        if (C3().size() <= 1) {
            z10 = false;
        }
        Button button = ((v9.c) Y2()).f52622h;
        boolean g10 = f0.g("Deco", B3());
        button.setText(z10 ? g10 ? c.f.mp_tss_v2_setup_selected_decos : c.f.mp_tss_v2_setup_selected_device : g10 ? c.f.mp_tss_v2_setup_this_deco : c.f.mp_tss_v2_setup_this_device);
        ((v9.c) Y2()).f52622h.setOnClickListener(new u(z10, this));
    }

    /* access modifiers changed from: protected */
    public boolean K3() {
        return R3().j(B3());
    }

    /* access modifiers changed from: protected */
    public void L3(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean) {
        f0.p(imageView, "imageView");
        f0.p(tssResourceBean, "tssDevice");
        R3().m(imageView, tssResourceBean);
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        R3().h();
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void y3(@NotNull String str) {
        f0.p(str, "brandType");
        R3().g(str);
    }
}
