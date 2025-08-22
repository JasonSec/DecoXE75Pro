package com.tplink.apps.feature.tss.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.feature.tss.adapter.TssDeviceAdapter;
import com.tplink.apps.feature.tss.c;
import com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel;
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

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014J\b\u0010\t\u001a\u00020\u0005H\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0014J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/tss/view/TssFoundIoTDeviceFragment;", "Lcom/tplink/apps/feature/tss/view/TssBaseMvvmModalSheet;", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "Lkotlin/d1;", "S3", "F3", "J3", "H3", "", "K3", "", "brandType", "y3", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssDevice", "L3", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "E4", "Z", "localDevice", "Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "M4", "Lkotlin/p;", "R3", "()Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "viewModel", "<init>", "()V", "S4", "a", "tss_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class TssFoundIoTDeviceFragment extends Hilt_TssFoundIoTDeviceFragment {
    private static c G5;
    @NotNull
    public static final a S4 = new a((u) null);
    private boolean E4;
    @NotNull
    private final p M4 = r.a(new TssFoundIoTDeviceFragment$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/tss/view/TssFoundIoTDeviceFragment$a;", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "Lcom/tplink/apps/feature/tss/view/TssFoundIoTDeviceFragment;", "a", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TssFoundIoTDeviceFragment a(@NotNull List<TssDeviceBean> list) {
            f0.p(list, "tssDeviceList");
            TssFoundIoTDeviceFragment tssFoundIoTDeviceFragment = new TssFoundIoTDeviceFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(w9.a.f52659c, (Serializable) list);
            tssFoundIoTDeviceFragment.setArguments(bundle);
            return tssFoundIoTDeviceFragment;
        }
    }

    private final TssCloudDeviceViewModel R3() {
        return (TssCloudDeviceViewModel) this.M4.getValue();
    }

    private final void S3(List<TssDeviceBean> list) {
        Bundle bundle = new Bundle();
        bundle.putInt(w9.a.f52661e, 1);
        bundle.putSerializable(w9.a.f52662f, (Serializable) list);
        BaseMvvmModalSheet.e3(this, "tplink://modular.platform/feature/onboarding", bundle, (Integer) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void T3(TssFoundIoTDeviceFragment tssFoundIoTDeviceFragment, View view) {
        if (G5 == null) {
            G5 = new c();
        }
        if (!G5.b(d.b("com/tplink/apps/feature/tss/view/TssFoundIoTDeviceFragment", "initNotShowAgainView$lambda$1", new Object[]{view}))) {
            f0.p(tssFoundIoTDeviceFragment, "this$0");
            tssFoundIoTDeviceFragment.R3().y();
            tssFoundIoTDeviceFragment.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void U3(TssFoundIoTDeviceFragment tssFoundIoTDeviceFragment, boolean z10, View view) {
        List<TssDeviceBean> list;
        if (G5 == null) {
            G5 = new c();
        }
        if (!G5.b(d.b("com/tplink/apps/feature/tss/view/TssFoundIoTDeviceFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(tssFoundIoTDeviceFragment, "this$0");
            if (tssFoundIoTDeviceFragment.E4 || !tssFoundIoTDeviceFragment.R3().q()) {
                tssFoundIoTDeviceFragment.D3();
            } else {
                if (z10) {
                    TssDeviceAdapter z32 = tssFoundIoTDeviceFragment.z3();
                    if (z32 == null || (list = z32.f()) == null) {
                        list = CollectionsKt__CollectionsKt.F();
                    }
                } else {
                    list = tssFoundIoTDeviceFragment.C3();
                }
                tssFoundIoTDeviceFragment.S3(list);
            }
            tssFoundIoTDeviceFragment.dismiss();
        }
    }

    @JvmStatic
    @NotNull
    public static final TssFoundIoTDeviceFragment V3(@NotNull List<TssDeviceBean> list) {
        return S4.a(list);
    }

    /* access modifiers changed from: protected */
    public void F3() {
        super.F3();
        this.E4 = C3().get(0).getLocalDevice();
    }

    /* access modifiers changed from: protected */
    public void H3() {
        int i10;
        TPUnderlineButton tPUnderlineButton;
        if (R3().r()) {
            tPUnderlineButton = ((v9.c) Y2()).f52619e;
            i10 = 0;
        } else {
            tPUnderlineButton = ((v9.c) Y2()).f52619e;
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
        ((v9.c) Y2()).f52619e.setOnClickListener(new s(this));
    }

    /* access modifiers changed from: protected */
    public void J3() {
        super.J3();
        boolean z10 = true;
        if (C3().size() <= 1) {
            z10 = false;
        }
        ((v9.c) Y2()).f52622h.setText(z10 ? c.f.mp_tss_v2_setup_selected_device : c.f.mp_tss_v2_setup_this_device);
        ((v9.c) Y2()).f52622h.setOnClickListener(new r(this, z10));
    }

    /* access modifiers changed from: protected */
    public boolean K3() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void L3(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean) {
        f0.p(imageView, "imageView");
        f0.p(tssResourceBean, "tssDevice");
        R3().x(imageView, tssResourceBean);
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        R3().i();
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void y3(@NotNull String str) {
        f0.p(str, "brandType");
        R3().g(str);
    }
}
