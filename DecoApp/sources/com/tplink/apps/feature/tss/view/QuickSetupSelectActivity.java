package com.tplink.apps.feature.tss.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.tss.c;
import com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import v9.b;
import w9.a;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/apps/feature/tss/view/QuickSetupSelectActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lv9/b;", "Lkotlin/d1;", "L2", "T2", "J2", "M2", "N2", "R2", "P2", "G2", "E2", "D2", "B2", "", "type", "C2", "Landroidx/appcompat/app/c;", "w2", "Landroid/os/Bundle;", "savedInstanceState", "v2", "Landroid/view/View;", "rootBindView", "s1", "e2", "onBackPressed", "", "S", "Z", "decoMeshGroup", "", "W", "Ljava/lang/String;", "deviceType", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "X", "Ljava/util/List;", "tssDeviceList", "Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "Y", "Lkotlin/p;", "A2", "()Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "viewModel", "<init>", "()V", "tss_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class QuickSetupSelectActivity extends Hilt_QuickSetupSelectActivity<b> {
    private static c Z;
    private boolean S;
    @NotNull
    private String W = "TP-Link";
    @NotNull
    private List<TssDeviceBean> X = new ArrayList();
    @NotNull
    private final p Y = r.a(new QuickSetupSelectActivity$viewModel$2(this));

    private final TssCloudDeviceViewModel A2() {
        return (TssCloudDeviceViewModel) this.Y.getValue();
    }

    private final void B2() {
        Intent intent = new Intent(this, DownloadAppGuideActivity.class);
        intent.putExtra(DownloadAppGuideActivity.Y, this.W);
        startActivity(intent);
    }

    private final void C2(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(a.f52661e, i10);
        bundle.putSerializable(a.f52662f, (Serializable) this.X);
        BaseMvvmActivity.T1(this, "tplink://modular.platform/feature/onboarding", bundle, (Integer) null, 4, (Object) null);
    }

    private final void D2() {
        d g10;
        gm.a quickSetupSelectActivity$iniAccessibility$2;
        if (this.X.size() <= 1) {
            TPConstraintCardView tPConstraintCardView = ((b) J1()).f52613o;
            f0.o(tPConstraintCardView, "viewBinding.tssDeviceCv");
            g10 = g.g(tPConstraintCardView);
            quickSetupSelectActivity$iniAccessibility$2 = new QuickSetupSelectActivity$iniAccessibility$1(this);
        } else if (this.S) {
            TPConstraintCardView tPConstraintCardView2 = ((b) J1()).f52613o;
            f0.o(tPConstraintCardView2, "viewBinding.tssDeviceCv");
            g10 = g.g(tPConstraintCardView2);
            quickSetupSelectActivity$iniAccessibility$2 = new QuickSetupSelectActivity$iniAccessibility$2(this);
        } else {
            return;
        }
        g10.r(quickSetupSelectActivity$iniAccessibility$2);
    }

    private final void E2() {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        if (A2().n(this.X) || A2().t(this.X)) {
            ((b) J1()).f52610l.getTitle().setSingleLine(false);
            ((b) J1()).f52610l.setTitleText(c.f.mp_tss_v2_add_to_current_network_title);
            ((b) J1()).f52610l.getContent().setSingleLine(false);
            if (f0.g("Deco", this.W)) {
                tPTwoLineItemView = ((b) J1()).f52610l;
                i10 = this.X.size() <= 1 ? c.f.mp_tss_v2_add_to_current_network_content_5 : c.f.mp_tss_v2_add_to_current_network_content_6;
            } else {
                tPTwoLineItemView = ((b) J1()).f52610l;
                i10 = this.X.size() <= 1 ? c.f.mp_tss_v2_add_to_current_network_content_3 : c.f.mp_tss_v2_add_to_current_network_content_4;
            }
            tPTwoLineItemView.setContentText(i10);
            ((b) J1()).f52610l.setStartIcon(c.b.mp_tss_svg_expand_network);
            ((b) J1()).f52610l.setOnClickListener(new j(this));
            return;
        }
        ((b) J1()).f52610l.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void F2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(sb.d.b("com/tplink/apps/feature/tss/view/QuickSetupSelectActivity", "initAddToCurrentNetworkOption$lambda$6", new Object[]{view}))) {
            f0.p(quickSetupSelectActivity, "this$0");
            quickSetupSelectActivity.C2(6);
        }
    }

    private final void G2() {
        View.OnClickListener onClickListener;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        int i10;
        int i11;
        TPTwoLineItemView tPTwoLineItemView3;
        if (A2().m(this.W)) {
            ((b) J1()).f52609k.setVisibility(8);
            ((b) J1()).f52610l.K(true);
            ((b) J1()).f52611m.setVisibility(0);
            ((b) J1()).f52611m.getTitle().setSingleLine(false);
            ((b) J1()).f52611m.setTitleText(c.f.mp_tss_v2_create_new_network_title);
            ((b) J1()).f52611m.getContent().setSingleLine(false);
            if (f0.g("Deco", this.W)) {
                tPTwoLineItemView3 = ((b) J1()).f52611m;
                i11 = this.X.size() <= 1 ? c.f.mp_tss_v2_create_new_network_content_1 : c.f.mp_tss_v2_create_new_network_content_2;
            } else {
                tPTwoLineItemView3 = ((b) J1()).f52611m;
                i11 = this.X.size() <= 1 ? c.f.mp_tss_v2_create_new_network_content_3 : c.f.mp_tss_v2_create_new_network_content_4;
            }
            tPTwoLineItemView3.setContentText(i11);
            ((b) J1()).f52611m.setStartIcon(c.b.mp_tss_svg_new_network);
            tPTwoLineItemView = ((b) J1()).f52611m;
            onClickListener = new f(this);
        } else {
            ((b) J1()).f52609k.getTitle().setSingleLine(false);
            ((b) J1()).f52609k.setTitleText(c.f.mp_tss_v2_create_new_network_title);
            ((b) J1()).f52609k.getContent().setSingleLine(false);
            if (this.S) {
                tPTwoLineItemView2 = ((b) J1()).f52609k;
                i10 = c.f.mp_tss_v2_create_new_network_content_5;
            } else if (f0.g("Deco", this.W)) {
                tPTwoLineItemView2 = ((b) J1()).f52609k;
                i10 = this.X.size() <= 1 ? c.f.mp_tss_v2_create_new_network_content_1 : c.f.mp_tss_v2_create_new_network_content_2;
            } else {
                tPTwoLineItemView2 = ((b) J1()).f52609k;
                i10 = this.X.size() <= 1 ? c.f.mp_tss_v2_create_new_network_content_3 : c.f.mp_tss_v2_create_new_network_content_4;
            }
            tPTwoLineItemView2.setContentText(i10);
            ((b) J1()).f52609k.setStartIcon(c.b.mp_tss_svg_new_network);
            tPTwoLineItemView = ((b) J1()).f52609k;
            onClickListener = new g(this);
        }
        tPTwoLineItemView.setOnClickListener(onClickListener);
    }

    /* access modifiers changed from: private */
    public static final void H2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(sb.d.b("com/tplink/apps/feature/tss/view/QuickSetupSelectActivity", "initCreateNewNetworkOption$lambda$4", new Object[]{view}))) {
            f0.p(quickSetupSelectActivity, "this$0");
            quickSetupSelectActivity.B2();
        }
    }

    /* access modifiers changed from: private */
    public static final void I2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(sb.d.b("com/tplink/apps/feature/tss/view/QuickSetupSelectActivity", "initCreateNewNetworkOption$lambda$5", new Object[]{view}))) {
            f0.p(quickSetupSelectActivity, "this$0");
            quickSetupSelectActivity.C2(2);
        }
    }

    private final void J2() {
        ((b) J1()).f52606h.setVisibility(8);
        R2();
        P2();
        G2();
        if (A2().s()) {
            E2();
        } else if (A2().u(this.X)) {
            ((b) J1()).f52610l.getTitle().setSingleLine(false);
            ((b) J1()).f52610l.setTitleText(c.f.mp_tss_v2_add_to_current_network_title);
            ((b) J1()).f52610l.getContent().setSingleLine(false);
            ((b) J1()).f52610l.setContentText(c.f.mp_tss_v2_add_to_current_network_content_2);
            ((b) J1()).f52610l.setStartIcon(c.b.mp_tss_svg_expand_network);
            ((b) J1()).f52610l.setOnClickListener(new k(this));
        } else {
            ((b) J1()).f52610l.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final void K2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(sb.d.b("com/tplink/apps/feature/tss/view/QuickSetupSelectActivity", "initDecoMeshGroupView$lambda$0", new Object[]{view}))) {
            f0.p(quickSetupSelectActivity, "this$0");
            quickSetupSelectActivity.C2(3);
        }
    }

    private final void L2() {
        ((b) J1()).f52614p.setText(f0.g("Deco", this.W) ? c.f.mp_tss_v2_how_to_setup_decos : c.f.mp_tss_v2_how_to_setup_devices);
        TssDeviceBean tssDeviceBean = this.X.get(0);
        if (A2().m(this.W)) {
            TssCloudDeviceViewModel A2 = A2();
            ImageView imageView = ((b) J1()).f52600b;
            f0.o(imageView, "viewBinding.deviceIv");
            A2.x(imageView, x9.a.a(tssDeviceBean));
        } else {
            ((b) J1()).f52600b.setImageResource(A2().h(this.X));
        }
        if (this.S) {
            ((b) J1()).f52602d.setText(tssDeviceBean.getDeviceDisplayName());
        } else {
            ((b) J1()).f52602d.setText(getString(f0.g("Deco", this.W) ? c.f.mp_tss_v2_selected_deco_count : c.f.mp_tss_v2_selected_device_count, new Object[]{Integer.valueOf(this.X.size())}));
        }
        ((b) J1()).f52601c.setVisibility(8);
    }

    private final void M2() {
        N2();
        R2();
        P2();
        G2();
        if (!A2().s() && A2().l(this.W)) {
            ((b) J1()).f52610l.setVisibility(8);
        } else {
            E2();
        }
    }

    private final void N2() {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        if (!f0.g(this.W, "Deco") || !A2().u(this.X)) {
            ((b) J1()).f52606h.setVisibility(8);
            return;
        }
        ((b) J1()).f52606h.getTitle().setSingleLine(false);
        ((b) J1()).f52606h.setTitleText(c.f.mp_tss_v2_add_to_current_network_title);
        ((b) J1()).f52606h.getContent().setSingleLine(false);
        if (f0.g("Deco", this.W)) {
            tPTwoLineItemView = ((b) J1()).f52606h;
            i10 = this.X.size() <= 1 ? c.f.mp_tss_v2_add_to_current_network_content_1 : c.f.mp_tss_v2_add_to_current_network_content_2;
        } else {
            tPTwoLineItemView = ((b) J1()).f52606h;
            i10 = this.X.size() <= 1 ? c.f.mp_tss_v2_add_to_current_network_content_3 : c.f.mp_tss_v2_add_to_current_network_content_4;
        }
        tPTwoLineItemView.setContentText(i10);
        ((b) J1()).f52606h.setStartIcon(c.b.mp_tss_svg_expand_network);
        ((b) J1()).f52606h.setOnClickListener(new i(this));
    }

    /* access modifiers changed from: private */
    public static final void O2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(sb.d.b("com/tplink/apps/feature/tss/view/QuickSetupSelectActivity", "initReDeviceOption$lambda$1", new Object[]{view}))) {
            f0.p(quickSetupSelectActivity, "this$0");
            quickSetupSelectActivity.C2(3);
        }
    }

    private final void P2() {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        int i11;
        if (!f0.g(this.W, "Deco") || !A2().v()) {
            ((b) J1()).f52608j.setVisibility(8);
            return;
        }
        ((b) J1()).f52608j.getTitle().setSingleLine(false);
        if (this.X.size() > 1) {
            tPTwoLineItemView = ((b) J1()).f52608j;
            i10 = c.f.mp_tss_v2_replace_current_deco_title;
        } else {
            tPTwoLineItemView = ((b) J1()).f52608j;
            i10 = c.f.mp_tss_v2_replace_main_deco_title;
        }
        tPTwoLineItemView.setTitleText(i10);
        ((b) J1()).f52608j.getContent().setSingleLine(false);
        if (this.S) {
            tPTwoLineItemView2 = ((b) J1()).f52608j;
            i11 = c.f.mp_tss_v2_replace_current_deco_content_2;
        } else {
            tPTwoLineItemView2 = ((b) J1()).f52608j;
            i11 = this.X.size() <= 1 ? c.f.mp_tss_v2_replace_main_deco_content_1 : c.f.mp_tss_v2_replace_current_deco_content_1;
        }
        tPTwoLineItemView2.setContentText(i11);
        ((b) J1()).f52608j.setStartIcon(c.b.mp_tss_svg_replace_gateway);
        ((b) J1()).f52608j.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final void Q2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(sb.d.b("com/tplink/apps/feature/tss/view/QuickSetupSelectActivity", "initReplaceMainDecoOption$lambda$3", new Object[]{view}))) {
            f0.p(quickSetupSelectActivity, "this$0");
            quickSetupSelectActivity.C2(4);
        }
    }

    private final void R2() {
        if (A2().w(this.X)) {
            ((b) J1()).f52607i.getTitle().setSingleLine(false);
            ((b) J1()).f52607i.setTitleText(c.f.mp_tss_v2_replace_router_title);
            ((b) J1()).f52607i.getContent().setSingleLine(false);
            ((b) J1()).f52607i.setContentText(c.f.mp_tss_v2_replace_router_content_1);
            ((b) J1()).f52607i.setStartIcon(c.b.mp_tss_svg_replace_gateway);
            ((b) J1()).f52607i.setOnClickListener(new o(this));
            return;
        }
        ((b) J1()).f52607i.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void S2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(sb.d.b("com/tplink/apps/feature/tss/view/QuickSetupSelectActivity", "initReplaceRouterOption$lambda$2", new Object[]{view}))) {
            f0.p(quickSetupSelectActivity, "this$0");
            quickSetupSelectActivity.C2(5);
        }
    }

    private final void T2() {
        TssDeviceBean tssDeviceBean = this.X.get(0);
        ((b) J1()).f52614p.setText(f0.g("Deco", this.W) ? c.f.mp_tss_v2_how_to_setup_deco : c.f.mp_tss_v2_how_to_setup_device);
        if (A2().m(this.W)) {
            TssCloudDeviceViewModel A2 = A2();
            ImageView imageView = ((b) J1()).f52600b;
            f0.o(imageView, "viewBinding.deviceIv");
            A2.x(imageView, x9.a.a(tssDeviceBean));
        } else {
            ((b) J1()).f52600b.setImageResource(tssDeviceBean.getDeviceImageRes());
        }
        ((b) J1()).f52602d.setText(tssDeviceBean.getDeviceDisplayName());
        ((b) J1()).f52601c.setText(tssDeviceBean.getDeviceDisplayMacAddress());
    }

    public static final /* synthetic */ b u2(QuickSetupSelectActivity quickSetupSelectActivity) {
        return (b) quickSetupSelectActivity.J1();
    }

    private final androidx.appcompat.app.c w2() {
        if (!A2().o()) {
            return null;
        }
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        int i10 = c.f.mp_tss_v2_quit_setup_tip;
        String string = getString(c.f.mp_tss_v2_feedback);
        f0.o(string, "getString(R.string.mp_tss_v2_feedback)");
        androidx.appcompat.app.c a10 = new x2.b(this).J(c.f.mp_tss_v2_quit_title).n(H.r(this, i10, string, true, C1(16842907), C1(b.c.textColorLinkVariant), new l(this))).B(c.f.mp_tss_v2_quit, new m(this)).r(c.k.common_cancel, new n()).a();
        f0.o(a10, "MaterialAlertDialogBuild…                .create()");
        return a10;
    }

    /* access modifiers changed from: private */
    public static final void x2(QuickSetupSelectActivity quickSetupSelectActivity, View view) {
        f0.p(quickSetupSelectActivity, "this$0");
        Bundle bundle = new Bundle();
        bundle.putBoolean("goto_feedback", true);
        bundle.putBoolean("CONTACT_TECHNICAL_SUPPORT", true);
        BaseMvvmActivity.T1(quickSetupSelectActivity, "tplink://modular.platform/feature/account/feedback", bundle, (Integer) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void y2(QuickSetupSelectActivity quickSetupSelectActivity, DialogInterface dialogInterface, int i10) {
        f0.p(quickSetupSelectActivity, "this$0");
        quickSetupSelectActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void z2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        Intent intent = getIntent();
        Collection collection = (List) (intent != null ? intent.getSerializableExtra(a.f52660d) : null);
        boolean z10 = false;
        if (collection == null || collection.isEmpty()) {
            finish();
            return;
        }
        TextView textView = ((v9.b) J1()).f52614p;
        f0.o(textView, "viewBinding.tssDeviceTitle");
        g.g(textView).m(true);
        this.X.addAll(collection);
        this.W = this.X.get(0).getBrandType();
        if (A2().l(this.W) && A2().k(this.X)) {
            z10 = true;
        }
        this.S = z10;
        if (this.X.size() > 1) {
            L2();
        } else {
            T2();
        }
        if (this.S) {
            J2();
        } else {
            M2();
        }
        D2();
    }

    public void onBackPressed() {
        androidx.appcompat.app.c w22 = w2();
        if (w22 != null) {
            w22.show();
            TextView textView = (TextView) w22.findViewById(16908299);
            if (textView != null) {
                textView.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
        g.x(((v9.b) J1()).f52612n.f22378b, ((v9.b) J1()).f52614p);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v2 */
    public v9.b t1(@Nullable Bundle bundle) {
        v9.b c10 = v9.b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
