package com.tplink.apps.feature.security.homeshield.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusModelDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.i;
import com.tplink.apps.data.security.homeshield.model.o;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.adapter.m0;
import com.tplink.apps.feature.security.homeshield.adapter.y;
import com.tplink.apps.feature.security.homeshield.adapter.z;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.apps.feature.security.homeshield.bean.analysis.SecurityProtectionLocationAnalysisBean;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.layout.AppBarStateChangeListener;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import dagger.hilt.android.AndroidEntryPoint;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o8.b;
import o8.u;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AntivirusSecurityDetailActivity extends r4<b> {
    public static final int E3 = 3;
    private static c M3 = null;
    private static final int O2 = 80;
    public static final int V2 = 1;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f39271w3 = 2;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f39272x2 = 22;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f39273y2 = 23;
    private AntivirusSecurityDetailViewModel S;
    private int V1 = 0;
    private m0 W;
    private m0 X;
    private z Y;
    /* access modifiers changed from: private */
    public MenuItem Z;

    /* renamed from: b1  reason: collision with root package name */
    private RotateAnimation f39274b1;

    /* renamed from: b2  reason: collision with root package name */
    private int f39275b2 = 0;

    /* renamed from: i1  reason: collision with root package name */
    private String f39276i1;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f39277i2 = false;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f39278v1 = true;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f39279v2 = false;

    /* renamed from: w2  reason: collision with root package name */
    private c f39280w2;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f39281x1 = true;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f39282y1 = true;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39284a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39284a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39284a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39284a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.view.AntivirusSecurityDetailActivity.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String A3() {
        String string = getString(((b) this.J).f49245c.getVisibility() == 0 ? c.f.mp_security_expanded : c.f.mp_security_collapsed);
        String charSequence = ((b) this.J).f49263t.getContent().getText().toString();
        if (getString(c.k.homecare_scan_detecting).equals(charSequence)) {
            charSequence = getString(c.f.mp_security_detecting);
        }
        return g.s(((b) this.J).f49263t.getTitle().getText().toString(), charSequence, string);
    }

    private void A4() {
        this.f39278v1 = true;
        ((b) this.J).f49266v1.setVisibility(0);
        ((b) this.J).f49269x1.setVisibility(8);
        ((b) this.J).Z.setVisibility(8);
        ((b) this.J).f49252i1.setText(getString(c.f.security_scan_antivirus_turn_on, new Object[]{getString(c.f.security_scan_web_protection_title)}));
        ((b) this.J).Y.setText(c.f.web_protection_title_disable_note);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B3() {
        return getString(((b) this.J).f49245c.getVisibility() == 0 ? c.f.mp_security_collapsed_details : c.f.mp_security_expanded_details);
    }

    private void B4() {
        int i10;
        Button button;
        if (!this.S.w()) {
            this.f39278v1 = true;
            ((b) this.J).f49266v1.setVisibility(8);
            ((b) this.J).f49269x1.setVisibility(0);
            ((b) this.J).Z.setVisibility(0);
            if (this.S.X()) {
                button = ((b) this.J).f49269x1;
                i10 = this.S.F();
            } else {
                button = ((b) this.J).f49269x1;
                i10 = c.k.home_care_upgrade;
            }
            button.setText(i10);
            ((b) this.J).f49252i1.setText(String.format(G1(this.S.I()), new Object[]{getString(c.f.security_scan_web_protection_title)}));
            ((b) this.J).Y.setText(c.f.security_scan_web_protection_detail);
            return;
        }
        this.f39278v1 = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C3() {
        if (((b) this.J).D.getVisibility() == 8) {
            return ((b) this.J).E.getText().toString();
        }
        return g.s(((b) this.J).E.getText().toString(), ((b) this.J).D.getText().toString());
    }

    private void C4(AntivirusModelDetail antivirusModelDetail) {
        if (antivirusModelDetail == null || antivirusModelDetail.getEnabled()) {
            this.f39278v1 = false;
        } else {
            A4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$11", new Object[]{view}))) {
            b4(AntivirusSecurityType.WEB_PROTECTION, AntivirusAnalysis.CATEGORY_SECURITY_WEB_PROTECTION);
        }
    }

    private void D4(String str) {
        W1(AntivirusAnalysis.CATEGORY_SECURITY_SCAN, AntivirusAnalysis.ACTION_IGNORE, this.S.q(str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$12", new Object[]{view}))) {
            b4(AntivirusSecurityType.INTRUSION_PREVENTION, AntivirusAnalysis.CATEGORY_SECURITY_INTRUSION_PREVENTION);
        }
    }

    private void E4(String str) {
        W1(str, "ActionTurnOn", new SecurityProtectionLocationAnalysisBean(AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_TIPS).toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$13", new Object[]{view}))) {
            b4(AntivirusSecurityType.IOT_PROTECTION, AntivirusAnalysis.CATEGORY_SECURITY_IOT_PROTECTION);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$14", new Object[]{view}))) {
            j3(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$15", new Object[]{view}))) {
            j3(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$16", new Object[]{view}))) {
            j3(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$17", new Object[]{view}))) {
            this.S.r0();
            this.f39278v1 = false;
            w4();
            D4(AntivirusAnalysis.LABEL_SECURITY_PROTECTION_TYPE_WEB);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$18", new Object[]{view}))) {
            this.S.n0();
            this.f39281x1 = false;
            w4();
            D4("intrusionPrevention");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initSecurityTipView$19", new Object[]{view}))) {
            this.S.o0();
            this.f39282y1 = false;
            w4();
            D4(AntivirusAnalysis.LABEL_SECURITY_PROTECTION_TYPE_IOT);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        boolean z10 = true;
        int i10 = 0;
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$0", new Object[]{view}))) {
            if (((b) this.J).H.getVisibility() != 0) {
                z10 = false;
            }
            ((b) this.J).G.getStartIcon().setImageResource(z10 ? c.f.mp_svg_arrow_end_primary : c.f.mp_svg_arrow_down_primary);
            RecyclerView recyclerView = ((b) this.J).H;
            if (z10) {
                i10 = 8;
            }
            recyclerView.setVisibility(i10);
            W1(AntivirusAnalysis.CATEGORY_SECURITY_SCAN, "ActionClick", AntivirusAnalysis.LABEL_SECURITY_DETAIL_ROUTER_SECURITY);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        boolean z10 = true;
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$1", new Object[]{view}))) {
            boolean z11 = ((b) this.J).K.getVisibility() == 0;
            ((b) this.J).J.getStartIcon().setImageResource(z11 ? c.f.mp_svg_arrow_end_primary : c.f.mp_svg_arrow_down_primary);
            ((b) this.J).K.setVisibility(z11 ? 8 : 0);
            TPTwoLineItemView tPTwoLineItemView = ((b) this.J).J;
            if (!this.S.P() && z11) {
                z10 = false;
            }
            tPTwoLineItemView.K(z10);
            W1(AntivirusAnalysis.CATEGORY_SECURITY_SCAN, "ActionClick", AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_SECURITY);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        int i10 = 0;
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$2", new Object[]{view}))) {
            boolean z10 = ((b) this.J).f49245c.getVisibility() == 0;
            ((b) this.J).f49263t.getStartIcon().setImageResource(z10 ? c.f.mp_svg_arrow_end_primary : c.f.mp_svg_arrow_down_primary);
            LinearLayout linearLayout = ((b) this.J).f49245c;
            if (z10) {
                i10 = 8;
            }
            linearLayout.setVisibility(i10);
            ((b) this.J).f49263t.K(!z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$3", new Object[]{view}))) {
            this.f39276i1 = "client_security";
            this.S.stopScan();
            this.f39277i2 = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$4", new Object[]{view}))) {
            this.f39276i1 = "network_security";
            this.S.y();
            j4(true);
            this.f39277i2 = false;
            W1(AntivirusAnalysis.CATEGORY_SECURITY_SCAN, AntivirusAnalysis.ACTION_SCAN_RESULT, rd.b.a().z(this.S.p(this.V1, this.f39275b2, this.W.s(), this.X.s())));
            ((b) this.J).S.sendAccessibilityEvent(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$5", new Object[]{view}))) {
            k3((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$6", new Object[]{view}))) {
            k3((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.f39280w2 == null) {
            this.f39280w2 = new sb.c();
        }
        if (!this.f39280w2.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$initView$7", new Object[]{view}))) {
            g4((n8.c) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void U3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(d.b("com/tplink/apps/feature/security/homeshield/view/AntivirusSecurityDetailActivity", "lambda$showDeviceDetailDlg$8", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(n8.c cVar, i iVar, TPModalBottomSheet tPModalBottomSheet, View view) {
        TextView textView;
        int i10;
        u a10 = u.a(view);
        a10.f49438c.setImageResource(cVar.e());
        a10.f49440e.setText(cVar.c());
        a10.f49439d.setText(iVar.i());
        a10.f49439d.setVisibility(TextUtils.isEmpty(cVar.h()) ? 8 : 0);
        a10.f49437b.setText(iVar.h());
        a10.f49445j.setAdapter(new y(g3(iVar)));
        String f10 = iVar.j() != null ? iVar.j().f() : "normal";
        f10.hashCode();
        char c10 = 65535;
        switch (f10.hashCode()) {
            case -1078030475:
                if (f10.equals("medium")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1039745817:
                if (f10.equals("normal")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3202466:
                if (f10.equals("high")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                a10.f49444i.setVisibility(0);
                a10.f49442g.setVisibility(8);
                textView = a10.f49441f;
                i10 = c.f.security_scan_device_risk_medium_note;
                break;
            case 1:
                a10.f49444i.setVisibility(8);
                a10.f49442g.setVisibility(0);
                break;
            case 2:
                a10.f49444i.setVisibility(0);
                a10.f49442g.setVisibility(8);
                textView = a10.f49441f;
                i10 = c.f.security_scan_device_risk_high_note;
                break;
        }
        textView.setText(i10);
        a10.f49443h.setOnClickListener(new t1(tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(AntivirusSecurityType antivirusSecurityType, String str, boolean z10) {
        if (z10) {
            e3(antivirusSecurityType, str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3() {
        ((b) this.J).M.startAnimation(this.f39274b1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(AntivirusSecurityType antivirusSecurityType, DialogInterface dialogInterface, int i10) {
        com.tplink.design.dialog.b.l(this);
        this.S.q0(antivirusSecurityType);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int Z3(n8.c cVar, n8.c cVar2) {
        return cVar.s() - cVar2.s();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int a4(n8.c cVar, n8.c cVar2) {
        return cVar.C() - cVar2.C();
    }

    private void b4(AntivirusSecurityType antivirusSecurityType, String str) {
        if (this.S.S()) {
            e3(antivirusSecurityType, str);
        } else {
            h4(antivirusSecurityType, str);
        }
    }

    private void c4(String str, int i10, TPTwoLineItemView tPTwoLineItemView, RecyclerView recyclerView) {
        int i11;
        boolean z10 = true;
        int i12 = 0;
        if ("scanning".equals(str) || "waiting".equals(str)) {
            tPTwoLineItemView.getActionLoading().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            i11 = c.k.homecare_scan_detecting;
        } else if ("unknown".equals(str)) {
            tPTwoLineItemView.getActionLoading().setVisibility(8);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            tPTwoLineItemView.setContentText(c.f.security_scan_failed_to_detect);
            tPTwoLineItemView.getContent().setActivated(true);
            return;
        } else if ("abort".equals(str)) {
            tPTwoLineItemView.getActionLoading().setVisibility(8);
            tPTwoLineItemView.getEndIcon().setVisibility(8);
            i11 = c.f.security_scan_to_be_detect;
        } else {
            tPTwoLineItemView.getActionLoading().setVisibility(8);
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(i10 > 0 ? c.f.mp_svg_warning_ring_error : c.b.svg_security_check_safe);
            tPTwoLineItemView.setContentText(h3(i10, 0, true));
            TextView content = tPTwoLineItemView.getContent();
            if (i10 <= 0) {
                z10 = false;
            }
            content.setActivated(z10);
            if (i10 <= 0) {
                i12 = 8;
            }
            recyclerView.setVisibility(i12);
            tPTwoLineItemView.getStartIcon().setImageResource(i10 > 0 ? c.f.mp_svg_arrow_down_primary : c.f.mp_svg_arrow_end_primary);
            return;
        }
        tPTwoLineItemView.setContentText(i11);
        tPTwoLineItemView.getContent().setActivated(false);
    }

    private void d4(ImageView imageView) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) imageView.getLayoutParams();
        bVar.width = com.tplink.libtputility.platform.a.b(this, 24.0f);
        bVar.height = com.tplink.libtputility.platform.a.b(this, 24.0f);
        imageView.setLayoutParams(bVar);
    }

    private void e3(AntivirusSecurityType antivirusSecurityType, String str) {
        if (this.S.O()) {
            com.tplink.design.dialog.b.l(this);
            this.S.q0(antivirusSecurityType);
        } else {
            k4(antivirusSecurityType);
        }
        if (str != null) {
            E4(str);
        }
    }

    private void e4() {
        this.S.x().j(this, new n1(this));
        this.S.D().j(this, new o1(this));
        this.S.B().j(this, new p1(this));
        this.S.v().j(this, new q1(this));
        this.S.A().j(this, new r1(this));
        this.S.E().j(this, new s1(this));
    }

    private String f3(List<String> list) {
        return getString(list.contains("virtual_server") ? c.f.common_virtual_server : c.k.port_forwarding_title);
    }

    /* access modifiers changed from: private */
    public void f4(Boolean bool) {
        Button button;
        int i10;
        if (!Boolean.TRUE.equals(bool) || this.S.a0()) {
            Button button2 = ((b) this.J).f49269x1;
            i10 = c.k.home_care_upgrade;
            button2.setText(i10);
            ((b) this.J).f49251i.setText(i10);
            button = ((b) this.J).f49258o;
        } else {
            ((b) this.J).f49269x1.setText(this.S.F());
            ((b) this.J).f49251i.setText(this.S.F());
            button = ((b) this.J).f49258o;
            i10 = this.S.F();
        }
        button.setText(i10);
    }

    private List<String> g3(i iVar) {
        ArrayList arrayList = new ArrayList();
        if (iVar.j() != null && ("high".equals(iVar.j().f()) || "medium".equals(iVar.j().f()))) {
            List<Integer> h10 = iVar.j().h();
            if (h10 != null) {
                for (int i10 = 0; i10 < h10.size(); i10++) {
                    arrayList.add(String.format(getString(c.f.security_scan_device_risk_port), new Object[]{getString(c.f.homecare_scan_port, new Object[]{h10.get(i10)})}));
                }
            }
            if (iVar.j().h().contains(22) || iVar.j().h().contains(23) || iVar.j().h().contains(80)) {
                arrayList.add(getString(c.f.security_scan_device_psw_weak));
            }
        }
        return arrayList;
    }

    private void g4(n8.c cVar) {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.HALF_SCREEN).h(false).v(false).m(c.f.mp_svg_cross_circle_surface).j(c.k.common_close).f(c.d.sheet_device_security_detail).g(new d2(this, cVar, cVar.u())).L(B0(), "TPModalBottomSheet");
    }

    private String h3(int i10, int i11, boolean z10) {
        int i12;
        if (i10 < 0) {
            i12 = c.f.security_scan_failed_to_detect;
        } else if (i10 == 0) {
            i12 = z10 ? c.f.security_scan_no_found_risks_found : i11 == 0 ? c.f.security_scan_result_network_safe : c.f.security_scan_no_found_risk;
        } else if (i10 == 1) {
            return getString(z10 ? c.f.security_scan_found_risk_content : c.f.security_scan_found_risk);
        } else if (z10) {
            return getString(c.f.security_scan_found_risks_content, new Object[]{String.valueOf(i10)});
        } else {
            return getString(c.f.security_scan_found_risks, new Object[]{String.valueOf(i10)});
        }
        return getString(i12);
    }

    private void h4(AntivirusSecurityType antivirusSecurityType, String str) {
        FragmentManager B0 = B0();
        B0.n0();
        if (B0.s0("showFSecurePpSheet") == null) {
            FSecurePrivacyPolicyFragment H3 = FSecurePrivacyPolicyFragment.H3(false, "ActionSecurity");
            H3.show(B0, "showFSecurePpSheet");
            H3.I3(new u2(this, antivirusSecurityType, str));
        }
    }

    private String i3(int i10) {
        ((b) this.J).D.setVisibility(i10 == 0 ? 8 : 0);
        if (i10 == 0) {
            return "";
        }
        if (i10 == 1) {
            return getString(c.f.security_scan_found_risk_tip);
        }
        return getString(c.f.security_scan_found_risks_tips, new Object[]{String.valueOf(i10)});
    }

    private void i4() {
        Class<SecurityScanNoteSheetFragment> cls = SecurityScanNoteSheetFragment.class;
        if (B0().s0(cls.getName()) == null) {
            SecurityScanNoteSheetFragment.f39311i2.a(new ArrayList(this.S.H()), this.S.P()).show(B0(), cls.getName());
        }
    }

    private void j3(int i10) {
        String str;
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, this.S.z());
        if (this.S.X()) {
            if (i10 == 0) {
                str = AntivirusAnalysis.LABEL_ENTRY_IAP_SECURITY_DETAIL_WEB_PROTECTION_FREE_TRIAL;
            } else if (i10 == 1) {
                str = AntivirusAnalysis.LABEL_ENTRY_IAP_SECURITY_DETAIL_INTRUSION_PREVENTION_FREE_TRIAL;
            } else if (i10 == 2) {
                str = AntivirusAnalysis.LABEL_ENTRY_IAP_SECURITY_DETAIL_IOT_PROTECTION_FREE_TRIAL;
            }
            bundle.putString("label", str);
            bundle.putString("module", "security");
            bundle.putInt("extra_idx", i10);
            bundle.putString("appEntry", "scan");
            R1("tplink://modular.platform/feature/account/subscription/billing", bundle);
        }
        if (i10 == 0) {
            str = AntivirusAnalysis.LABEL_ENTRY_IAP_SECURITY_DETAIL_WEB_PROTECT_UPGRADE;
        } else if (i10 == 1) {
            str = AntivirusAnalysis.LABEL_ENTRY_IAP_SECURITY_DETAIL_INTRUSION_PREVENTION_UPGRADE;
        } else if (i10 == 2) {
            str = AntivirusAnalysis.LABEL_ENTRY_IAP_SECURITY_DETAIL_IOT_PROTECTION_UPGRADE;
        }
        bundle.putString("label", str);
        bundle.putString("module", "security");
        bundle.putInt("extra_idx", i10);
        bundle.putString("appEntry", "scan");
        R1("tplink://modular.platform/feature/account/subscription/billing", bundle);
        str = AntivirusAnalysis.LABEL_ENTRY_IAP_SECURITY_SCAN_DETAIL;
        bundle.putString("label", str);
        bundle.putString("module", "security");
        bundle.putInt("extra_idx", i10);
        bundle.putString("appEntry", "scan");
        R1("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    private void j4(boolean z10) {
        this.f39279v2 = z10;
        int i10 = 8;
        int i11 = 0;
        ((b) this.J).L.setVisibility(z10 ? 0 : 8);
        ((b) this.J).f49268x.setVisibility(z10 ? 8 : 0);
        ((b) this.J).P.setVisibility((!this.S.b0() || !z10) ? 8 : 0);
        ((b) this.J).I.setVisibility((!this.S.b0() || z10) ? 4 : 0);
        ((b) this.J).D.setVisibility((this.S.U() || z10) ? 8 : 0);
        b bVar = (b) this.J;
        if (z10) {
            bVar.f49260q.setBackgroundResource(c.f.mp_shape_rect_enable_bg);
            ((b) this.J).f49260q.setBackgroundResourceHighContrast(c.f.mp_color_primary_high_contrast_bg);
            z1().post(new e2(this));
            T t10 = this.J;
            c4("scanning", 0, ((b) t10).G, ((b) t10).H);
            T t11 = this.J;
            c4("scanning", 0, ((b) t11).J, ((b) t11).K);
            if (this.S.Q()) {
                T t12 = this.J;
                c4("scanning", 0, ((b) t12).f49263t, ((b) t12).f49264u);
                ((b) this.J).f49262s.setBlankImage(c.e.ic_device_security_scanning);
            }
        } else {
            bVar.M.clearAnimation();
            this.f39274b1.reset();
        }
        if (this.S.b0()) {
            ImageView imageView = ((b) this.J).B;
            if (z10) {
                i11 = 8;
            }
            imageView.setVisibility(i11);
            ((b) this.J).A.setVisibility(8);
            return;
        }
        ((b) this.J).B.setVisibility(8);
        ImageView imageView2 = ((b) this.J).A;
        if (!z10) {
            i10 = 0;
        }
        imageView2.setVisibility(i10);
    }

    private void k3(String str) {
        if (str != null) {
            String str2 = "dmz";
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1599450093:
                    if (str.equals("wireless_encryption_iot")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1599446347:
                    if (str.equals("wireless_encryption_mlo")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1448440124:
                    if (str.equals("wireless_encryption")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1255126167:
                    if (str.equals("guest_network_6g")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -1233060629:
                    if (str.equals("wifi_password_6g")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -638425979:
                    if (str.equals("wifi_password")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case -425387273:
                    if (str.equals("virtual_server")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 99601:
                    if (str.equals(str2)) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 182441194:
                    if (str.equals("wan_web_access")) {
                        c10 = 8;
                        break;
                    }
                    break;
                case 369925613:
                    if (str.equals("wan_ping")) {
                        c10 = 9;
                        break;
                    }
                    break;
                case 429875540:
                    if (str.equals("wifi_password_iot")) {
                        c10 = 10;
                        break;
                    }
                    break;
                case 429879286:
                    if (str.equals("wifi_password_mlo")) {
                        c10 = 11;
                        break;
                    }
                    break;
                case 529782471:
                    if (str.equals("guest_network")) {
                        c10 = 12;
                        break;
                    }
                    break;
                case 697948959:
                    if (str.equals("firmware_ver")) {
                        c10 = StringUtil.CARRIAGE_RETURN;
                        break;
                    }
                    break;
                case 838566906:
                    if (str.equals("port_trigger")) {
                        c10 = 14;
                        break;
                    }
                    break;
                case 1056781900:
                    if (str.equals("wireless_encryption_6g")) {
                        c10 = 15;
                        break;
                    }
                    break;
                case 1249592001:
                    if (str.equals("multi_ssid")) {
                        c10 = 16;
                        break;
                    }
                    break;
                case 1461020027:
                    if (str.equals("port_forwarding")) {
                        c10 = 17;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    o3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_ENCRYPTION_IOT;
                    break;
                case 1:
                    n3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_ENCRYPTION_MLO;
                    break;
                case 2:
                    n3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_ENCRYPTION;
                    break;
                case 3:
                    m3();
                    str2 = AntivirusAnalysis.LABEL_SETTINGS_GUEST_NETWORK;
                    break;
                case 4:
                    n3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_PASSWORD_6G;
                    break;
                case 5:
                    n3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_PASSWORD;
                    break;
                case 6:
                case 17:
                    if (this.S.Y()) {
                        Q1("tplink://modular.platform/feature/more/port_forwarding");
                    } else {
                        l3(str);
                    }
                    str2 = "portForwarding";
                    break;
                case 7:
                    if (!this.S.R()) {
                        l3(str);
                        break;
                    } else {
                        Q1("tplink://modular.platform/feature/lan/nat/dmz");
                        break;
                    }
                case 8:
                case 16:
                    l3(str);
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_REMOTE_MANAGEMENT;
                    break;
                case 9:
                    l3(str);
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_PING_FROM_WAN;
                    break;
                case 10:
                    o3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_PASSWORD_IOT;
                    break;
                case 11:
                    n3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_PASSWORD_MLO;
                    break;
                case 12:
                    m3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_GUEST_6G;
                    break;
                case 13:
                    Q1("tplink://modular.platform/feature/more/firmware");
                    str2 = "firmware";
                    break;
                case 14:
                    l3(str);
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_PORT_TRIGGERING;
                    break;
                case 15:
                    n3();
                    str2 = AntivirusAnalysis.LABEL_SECURITY_DETAIL_WIRELESS_ENCRYPTION_6G;
                    break;
                default:
                    str2 = null;
                    break;
            }
            if (str2 != null) {
                W1(AntivirusAnalysis.CATEGORY_SECURITY_SCAN, "ActionClick", str2);
            }
        }
    }

    private void k4(AntivirusSecurityType antivirusSecurityType) {
        String str;
        int i10 = a.f39284a[antivirusSecurityType.ordinal()];
        if (i10 == 1) {
            str = getString(c.f.security_antivirus_turn_on_note_message, new Object[]{getString(c.f.security_scan_web_protection_title), getString(c.f.homecare_guide_item_iot_protection_title)});
        } else if (i10 != 2) {
            str = getString(c.f.security_antivirus_turn_on_note_message, new Object[]{getString(c.f.home_care_antivirus_intrusion_prevention), getString(c.f.homecare_guide_item_iot_protection_title)});
        } else {
            str = getString(c.f.security_antivirus_turn_on_note_message, new Object[]{getString(c.f.security_scan_web_protection_title), getString(c.f.home_care_antivirus_intrusion_prevention)});
        }
        new x2.b(this).n(str).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_turn_on, new f2(this, antivirusSecurityType)).O();
    }

    private void l3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("network_security_type", str);
        R1("tplink://modular.platform/feature/common/web_management", bundle);
    }

    public static void l4(Activity activity, androidx.activity.result.g<Intent> gVar, String str) {
        Intent intent = new Intent(activity, AntivirusSecurityDetailActivity.class);
        intent.putExtra("current_scan_type", str);
        gVar.b(intent);
    }

    private void m3() {
        Q1("tplink://modular.platform/feature/more/wireless_guest");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m4(com.tplink.apps.data.security.homeshield.model.c r6) {
        /*
            r5 = this;
            com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityDetailViewModel r0 = r5.S
            boolean r0 = r0.Q()
            if (r0 == 0) goto L_0x0133
            if (r6 == 0) goto L_0x0133
            java.lang.String r0 = r6.g()
            int r1 = r6.f()
            T r2 = r5.J
            r3 = r2
            o8.b r3 = (o8.b) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f49263t
            o8.b r2 = (o8.b) r2
            androidx.recyclerview.widget.RecyclerView r2 = r2.f49264u
            r5.c4(r0, r1, r3, r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            boolean r1 = r6.i()
            if (r1 == 0) goto L_0x002f
            int r1 = com.tplink.apps.feature.security.homeshield.c.e.ic_device_security_scanning
            goto L_0x0031
        L_0x002f:
            int r1 = com.tplink.apps.design.c.j.mp_ill_list_empty
        L_0x0031:
            r0.setBlankImage((int) r1)
            java.lang.String r0 = r6.g()
            java.lang.String r1 = "unknown"
            boolean r0 = r1.equals(r0)
            r2 = 0
            r3 = 8
            if (r0 == 0) goto L_0x006d
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            r0.setVisibility(r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f49264u
            r0.setVisibility(r3)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f49263t
            int r2 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_failed_to_detect
            r0.setContentText((int) r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            int r2 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_client_failed_try_again
        L_0x0068:
            r0.setBlankLabel((int) r2)
            goto L_0x0115
        L_0x006d:
            java.lang.String r0 = "abort"
            java.lang.String r4 = r6.g()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x009d
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            r0.setVisibility(r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f49264u
            r0.setVisibility(r3)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f49263t
            int r2 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_to_be_detect
        L_0x0093:
            r0.setContentText((int) r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            goto L_0x0068
        L_0x009d:
            boolean r0 = r6.i()
            if (r0 == 0) goto L_0x00be
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            r0.setVisibility(r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f49264u
            r0.setVisibility(r3)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f49263t
            int r2 = com.tplink.apps.design.c.k.homecare_scan_detecting
            goto L_0x0093
        L_0x00be:
            java.util.List r0 = r6.e()
            if (r0 == 0) goto L_0x00e2
            java.util.List r0 = r6.e()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00cf
            goto L_0x00e2
        L_0x00cf:
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            r0.setVisibility(r3)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f49264u
            r0.setVisibility(r2)
            goto L_0x0115
        L_0x00e2:
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            r0.setVisibility(r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f49262s
            int r2 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_client_empty_device
            r0.setBlankLabel((int) r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f49264u
            r0.setVisibility(r3)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f49263t
            r0.setContentText((int) r2)
            T r0 = r5.J
            o8.b r0 = (o8.b) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f49263t
            android.widget.ImageView r0 = r0.getEndIcon()
            r0.setVisibility(r3)
        L_0x0115:
            java.lang.String r0 = r6.g()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0133
            com.tplink.apps.feature.security.homeshield.adapter.z r0 = r5.Y
            com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityDetailViewModel r1 = r5.S
            java.util.List r1 = r1.C(r6)
            r0.g(r1)
            com.tplink.apps.feature.security.homeshield.adapter.z r0 = r5.Y
            java.lang.String r6 = r6.g()
            r0.i(r6)
        L_0x0133:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.view.AntivirusSecurityDetailActivity.m4(com.tplink.apps.data.security.homeshield.model.c):void");
    }

    private void n3() {
        Q1("tplink://modular.platform/feature/more/wireless_home");
    }

    private void n4() {
        this.f39281x1 = true;
        ((b) this.J).f49250h.setVisibility(0);
        ((b) this.J).f49251i.setVisibility(8);
        ((b) this.J).f49247e.setVisibility(8);
        ((b) this.J).f49249g.setText(getString(c.f.security_scan_antivirus_turn_on, new Object[]{getString(c.f.home_care_antivirus_intrusion_prevention)}));
        ((b) this.J).f49246d.setText(c.f.intrusion_prevention_title_disable_note);
    }

    private void o3() {
        Q1("tplink://modular.platform/feature/more/wireless_iot");
    }

    private void o4() {
        int i10;
        Button button;
        if (!this.S.t()) {
            this.f39281x1 = true;
            ((b) this.J).f49250h.setVisibility(8);
            ((b) this.J).f49251i.setVisibility(0);
            ((b) this.J).f49247e.setVisibility(0);
            if (this.S.X()) {
                button = ((b) this.J).f49251i;
                i10 = this.S.F();
            } else {
                button = ((b) this.J).f49251i;
                i10 = c.k.home_care_upgrade;
            }
            button.setText(i10);
            ((b) this.J).f49249g.setText(String.format(G1(this.S.I()), new Object[]{getString(c.f.home_care_antivirus_intrusion_prevention)}));
            ((b) this.J).f49246d.setText(c.f.security_scan_intrusion_prevention_detail);
            return;
        }
        this.f39281x1 = false;
    }

    /* access modifiers changed from: private */
    public void p3(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (Boolean.TRUE.equals(bool)) {
            com.tplink.design.dialog.b.t(this, Integer.valueOf(c.k.common_succeeded));
            return;
        }
        com.tplink.design.dialog.b.d();
        TPSnackBar.u(getString(c.k.advanced_setting_failed), ((b) this.J).getRoot());
    }

    private void p4(AntivirusModelDetail antivirusModelDetail) {
        if (antivirusModelDetail == null || antivirusModelDetail.getEnabled()) {
            this.f39281x1 = false;
        } else {
            n4();
        }
    }

    private void q3() {
        g.g(((b) this.J).G).r(new m1(this)).h(new x1(this));
        g.g(((b) this.J).J).r(new i2(this)).h(new q2(this));
        g.g(((b) this.J).f49263t).r(new r2(this)).h(new s2(this));
        g.g(((b) this.J).f49267w).r(new t2(this)).t();
        g.g(((b) this.J).C.getTitle()).t();
    }

    private void q4() {
        int i10;
        Button button;
        if (!this.S.u()) {
            this.f39282y1 = true;
            ((b) this.J).f49257n.setVisibility(8);
            ((b) this.J).f49258o.setVisibility(0);
            ((b) this.J).f49254k.setVisibility(0);
            if (this.S.X()) {
                button = ((b) this.J).f49251i;
                i10 = this.S.F();
            } else {
                button = ((b) this.J).f49251i;
                i10 = c.k.home_care_upgrade;
            }
            button.setText(i10);
            ((b) this.J).f49256m.setText(String.format(G1(this.S.I()), new Object[]{getString(c.f.homecare_guide_item_iot_protection_title)}));
            ((b) this.J).f49253j.setText(c.f.security_scan_iot_protection_detail);
            return;
        }
        this.f39282y1 = false;
    }

    private void r3() {
        if (this.S.b0()) {
            ((b) this.J).P.setVisibility(0);
            ((b) this.J).M.setImageResource(c.e.ic_network_diagnostics_scanning);
            ((b) this.J).f49263t.getStartIcon().setImageResource(c.f.mp_svg_arrow_end_primary);
            ((b) this.J).f49263t.getEndIcon().setImageResource(c.b.svg_security_check_safe);
            ((b) this.J).f49263t.setEnabled(true);
        } else {
            ((b) this.J).P.setVisibility(8);
            ((b) this.J).M.setImageResource(c.e.ill_circle_scanning);
            ((b) this.J).f49263t.getStartIcon().setImageResource(c.b.svg_upgrade_to_use);
            ((b) this.J).f49263t.getEndIcon().setImageResource(c.f.mp_svg_status_lock);
            ((b) this.J).f49263t.setEnabled(false);
        }
        ((b) this.J).f49263t.setVisibility(this.S.P() ? 0 : 8);
        if (this.S.P()) {
            ((b) this.J).f49262s.setVisibility(0);
            ((b) this.J).f49262s.setBlankLabel(c.f.security_scan_client_empty_device_note);
            ((b) this.J).f49264u.setVisibility(8);
        }
    }

    private void r4() {
        this.f39282y1 = true;
        ((b) this.J).f49257n.setVisibility(0);
        ((b) this.J).f49258o.setVisibility(8);
        ((b) this.J).f49254k.setVisibility(8);
        ((b) this.J).f49256m.setText(getString(c.f.security_scan_antivirus_turn_on, new Object[]{getString(c.f.homecare_guide_item_iot_protection_title)}));
        ((b) this.J).f49253j.setText(c.f.iot_protection_title_disable_note);
    }

    private void s3() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.f39274b1 = rotateAnimation;
        rotateAnimation.setDuration(1800);
        this.f39274b1.setRepeatCount(-1);
        this.f39274b1.setRepeatMode(1);
        this.f39274b1.setInterpolator(new LinearInterpolator());
    }

    private void s4(AntivirusModelDetail antivirusModelDetail) {
        if (antivirusModelDetail == null || antivirusModelDetail.getEnabled()) {
            this.f39282y1 = false;
        } else {
            r4();
        }
    }

    private void t3() {
        if ((this.S.b0() || this.S.a0()) && !this.S.a0()) {
            A4();
            n4();
            r4();
        } else {
            B4();
            o4();
            q4();
        }
        ((b) this.J).f49266v1.setOnClickListener(new g2(this));
        ((b) this.J).f49250h.setOnClickListener(new h2(this));
        ((b) this.J).f49257n.setOnClickListener(new j2(this));
        ((b) this.J).f49269x1.setOnClickListener(new k2(this));
        ((b) this.J).f49251i.setOnClickListener(new l2(this));
        ((b) this.J).f49258o.setOnClickListener(new m2(this));
        ((b) this.J).Z.setOnClickListener(new n2(this));
        ((b) this.J).f49247e.setOnClickListener(new o2(this));
        ((b) this.J).f49254k.setOnClickListener(new p2(this));
    }

    /* access modifiers changed from: private */
    public void t4(com.tplink.apps.data.security.homeshield.model.g gVar) {
        if (gVar != null) {
            String n10 = gVar.n();
            int m10 = gVar.m(this.S.H());
            T t10 = this.J;
            c4(n10, m10, ((b) t10).G, ((b) t10).H);
            String n11 = gVar.n();
            int r10 = gVar.r(this.S.L());
            T t11 = this.J;
            c4(n11, r10, ((b) t11).J, ((b) t11).K);
            List<n8.c> G = this.S.G(gVar);
            Collections.sort(G, new v2());
            this.W.L(G);
            List<n8.c> K = this.S.K(gVar);
            Collections.sort(K, new w2());
            this.X.L(K);
            if (gVar.v() && "network_security".equals(this.f39276i1)) {
                this.f39276i1 = "client_security";
                this.S.t0();
            }
        }
    }

    private void u3() {
        ((b) this.J).f49243b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, @NonNull AppBarStateChangeListener.State state, int i10) {
                int i11;
                MenuItem menuItem;
                float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                if (abs == 0.0f) {
                    ((b) AntivirusSecurityDetailActivity.this.J).X.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
                    ((b) AntivirusSecurityDetailActivity.this.J).X.setTitleTextColor(ContextCompat.getColor(AntivirusSecurityDetailActivity.this, b.e.tpds_color_text_color_primary));
                    if (AntivirusSecurityDetailActivity.this.Z != null) {
                        menuItem = AntivirusSecurityDetailActivity.this.Z;
                        i11 = c.f.mp_svg_nav_help;
                    }
                    ((o8.b) AntivirusSecurityDetailActivity.this.J).W.setAlpha(abs);
                    ((o8.b) AntivirusSecurityDetailActivity.this.J).f49260q.setAlpha(abs);
                    ((o8.b) AntivirusSecurityDetailActivity.this.J).X.setNavigationContentDescription((CharSequence) AntivirusSecurityDetailActivity.this.getString(c.k.talkback_back));
                }
                ((o8.b) AntivirusSecurityDetailActivity.this.J).X.setTitleTextColor(ContextCompat.getColor(AntivirusSecurityDetailActivity.this, b.e.tpds_color_surface));
                ((o8.b) AntivirusSecurityDetailActivity.this.J).X.setNavigationIcon(c.f.mp_svg_nav_arrow_start_surface);
                if (AntivirusSecurityDetailActivity.this.Z != null) {
                    menuItem = AntivirusSecurityDetailActivity.this.Z;
                    i11 = c.f.mp_svg_nav_help_surface;
                }
                ((o8.b) AntivirusSecurityDetailActivity.this.J).W.setAlpha(abs);
                ((o8.b) AntivirusSecurityDetailActivity.this.J).f49260q.setAlpha(abs);
                ((o8.b) AntivirusSecurityDetailActivity.this.J).X.setNavigationContentDescription((CharSequence) AntivirusSecurityDetailActivity.this.getString(c.k.talkback_back));
                menuItem.setIcon(i11);
                ((o8.b) AntivirusSecurityDetailActivity.this.J).W.setAlpha(abs);
                ((o8.b) AntivirusSecurityDetailActivity.this.J).f49260q.setAlpha(abs);
                ((o8.b) AntivirusSecurityDetailActivity.this.J).X.setNavigationContentDescription((CharSequence) AntivirusSecurityDetailActivity.this.getString(c.k.talkback_back));
            }
        });
    }

    private void u4(boolean z10, o oVar) {
        boolean z11 = false;
        j4(false);
        if (z10) {
            this.V1 = -1;
            ((o8.b) this.J).f49260q.setBackgroundResource(c.f.mp_shape_rect_scan_risk_bg);
            ((o8.b) this.J).f49260q.setBackgroundResourceHighContrast(c.f.mp_shape_rect_scan_risk_high_contrast_bg);
            ((o8.b) this.J).f49259p.setActivated(true);
        } else {
            int J = this.S.J(oVar);
            this.V1 = J;
            ((o8.b) this.J).f49260q.setBackgroundResource(J > 0 ? c.f.mp_shape_rect_scan_risk_bg : c.f.mp_shape_rect_enable_bg);
            ((o8.b) this.J).f49260q.setBackgroundResourceHighContrast(this.V1 > 0 ? c.f.mp_shape_rect_scan_risk_high_contrast_bg : c.f.mp_color_primary_high_contrast_bg);
            Button button = ((o8.b) this.J).f49259p;
            if (this.V1 > 0) {
                z11 = true;
            }
            button.setActivated(z11);
        }
        w4();
    }

    private void v3() {
        u3();
        s3();
        r3();
        t3();
        j4(true);
        m0 m0Var = new m0();
        this.W = m0Var;
        ((o8.b) this.J).H.setAdapter(m0Var);
        m0 m0Var2 = new m0();
        this.X = m0Var2;
        ((o8.b) this.J).K.setAdapter(m0Var2);
        z zVar = new z();
        this.Y = zVar;
        ((o8.b) this.J).f49264u.setAdapter(zVar);
        ((o8.b) this.J).G.setOnClickListener(new u1(this));
        ((o8.b) this.J).J.K(this.S.P());
        ((o8.b) this.J).J.setOnClickListener(new v1(this));
        ((o8.b) this.J).f49263t.getContent().setSingleLine(false);
        ((o8.b) this.J).f49263t.setOnClickListener(new w1(this));
        ((o8.b) this.J).Q.setOnClickListener(new y1(this));
        ((o8.b) this.J).f49259p.setOnClickListener(new z1(this));
        d4(((o8.b) this.J).G.getStartIcon());
        d4(((o8.b) this.J).J.getStartIcon());
        d4(((o8.b) this.J).f49263t.getStartIcon());
        this.W.N(new a2(this));
        this.W.O(this.S.Z().booleanValue());
        this.X.N(new b2(this));
        this.X.O(this.S.Z().booleanValue());
        this.Y.h(new c2(this));
    }

    private void v4(boolean z10, o oVar) {
        boolean z11 = false;
        j4(false);
        if (z10) {
            this.V1 = -1;
            ((o8.b) this.J).A.setImageResource(c.e.ic_scan_result_risk);
            ((o8.b) this.J).f49260q.setBackgroundResource(c.f.mp_shape_rect_scan_risk_bg);
            ((o8.b) this.J).f49260q.setBackgroundResourceHighContrast(c.f.mp_shape_rect_scan_risk_high_contrast_bg);
            ((o8.b) this.J).f49259p.setActivated(true);
        } else {
            int J = this.S.J(oVar);
            this.V1 = J;
            ((o8.b) this.J).A.setImageResource(J > 0 ? c.e.ic_scan_result_risk : c.e.ic_scan_result_safety);
            ((o8.b) this.J).f49260q.setBackgroundResource(this.V1 > 0 ? c.f.mp_shape_rect_scan_risk_bg : c.f.mp_shape_rect_enable_bg);
            ((o8.b) this.J).f49260q.setBackgroundResourceHighContrast(this.V1 > 0 ? c.f.mp_shape_rect_scan_risk_high_contrast_bg : c.f.mp_color_primary_high_contrast_bg);
            Button button = ((o8.b) this.J).f49259p;
            if (this.V1 > 0) {
                z11 = true;
            }
            button.setActivated(z11);
        }
        w4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w3() {
        String string = getString(((o8.b) this.J).H.getVisibility() == 0 ? c.f.mp_security_expanded : c.f.mp_security_collapsed);
        String charSequence = ((o8.b) this.J).G.getContent().getText().toString();
        if (getString(c.k.homecare_scan_detecting).equals(charSequence)) {
            charSequence = getString(c.f.mp_security_detecting);
        }
        return g.s(((o8.b) this.J).G.getTitle().getText().toString(), charSequence, string);
    }

    private void w4() {
        this.f39275b2 = 0;
        if (this.f39278v1) {
            this.f39275b2 = 0 + 1;
            ((o8.b) this.J).F.setVisibility(0);
        } else {
            ((o8.b) this.J).F.setVisibility(8);
        }
        if (this.f39281x1) {
            this.f39275b2++;
            ((o8.b) this.J).f49270y.setVisibility(0);
        } else {
            ((o8.b) this.J).f49270y.setVisibility(8);
        }
        if (this.f39282y1) {
            this.f39275b2++;
            ((o8.b) this.J).f49271z.setVisibility(0);
        } else {
            ((o8.b) this.J).f49271z.setVisibility(8);
        }
        ((o8.b) this.J).C.setVisibility(this.f39275b2 == 0 ? 8 : 0);
        TextView title = ((o8.b) this.J).C.getTitle();
        int i10 = this.f39275b2;
        title.setText(i10 == 1 ? getString(c.f.security_scan_one_more_tips_for_you_single) : getString(c.f.security_scan_one_more_tips_for_you, new Object[]{String.valueOf(i10)}));
        ((o8.b) this.J).E.setText(h3(this.V1, this.f39275b2, false));
        ((o8.b) this.J).D.setText(i3(this.f39275b2));
        ((o8.b) this.J).D.setVisibility((this.f39275b2 == 0 || this.f39279v2) ? 8 : 0);
        if (this.S.b0()) {
            if (this.V1 != 0 || this.f39275b2 <= 0) {
                ((o8.b) this.J).I.setVisibility(0);
                ImageView imageView = ((o8.b) this.J).B;
                int i11 = this.V1;
                imageView.setImageResource((i11 > 0 || i11 == -1) ? c.b.svg_scan_risk : c.b.svg_scan_safety);
            } else {
                ((o8.b) this.J).B.setImageResource(c.b.svg_scan_detail_tips);
                ((o8.b) this.J).I.setVisibility(4);
            }
        }
        if (this.S.U()) {
            ((o8.b) this.J).D.setVisibility(8);
            ((o8.b) this.J).C.setVisibility(8);
            ((o8.b) this.J).F.setVisibility(8);
            ((o8.b) this.J).f49270y.setVisibility(8);
            ((o8.b) this.J).f49271z.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x3() {
        return getString(((o8.b) this.J).H.getVisibility() == 0 ? c.f.mp_security_collapsed_details : c.f.mp_security_expanded_details);
    }

    /* access modifiers changed from: private */
    public void x4(AntivirusModel antivirusModel) {
        if ((!this.S.b0() && !this.S.a0()) || this.S.a0()) {
            B4();
            o4();
            q4();
        } else if (antivirusModel != null) {
            C4(antivirusModel.getWebProtection());
            p4(antivirusModel.getIntrusionPrevention());
            s4(antivirusModel.getIotPrevention());
        }
        if (((o8.b) this.J).C.getVisibility() == 0) {
            w4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y3() {
        String string = getString(((o8.b) this.J).K.getVisibility() == 0 ? c.f.mp_security_expanded : c.f.mp_security_collapsed);
        String charSequence = ((o8.b) this.J).J.getContent().getText().toString();
        if (getString(c.k.homecare_scan_detecting).equals(charSequence)) {
            charSequence = getString(c.f.mp_security_detecting);
        }
        return g.s(((o8.b) this.J).J.getTitle().getText().toString(), charSequence, string);
    }

    private void y4(o oVar) {
        boolean z10;
        com.tplink.apps.data.security.homeshield.model.g f10 = oVar.f();
        com.tplink.apps.data.security.homeshield.model.c e10 = oVar.e();
        boolean z11 = true;
        String str = null;
        if (this.S.Q()) {
            if ("unknown".equals(f10 != null ? f10.n() : null)) {
                if (e10 != null) {
                    str = e10.g();
                }
                if ("unknown".equals(str)) {
                    z10 = true;
                }
            }
            z10 = false;
        } else {
            if (f10 != null) {
                str = f10.n();
            }
            z10 = "unknown".equals(str);
        }
        if (this.S.b0()) {
            if ((f10 == null || !f10.u()) && (!this.S.Q() || e10 == null || !e10.i())) {
                z11 = false;
            }
            if (!z11) {
                u4(z10, oVar);
            }
        } else if (f10 == null || !f10.u()) {
            v4(z10, oVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z3() {
        return getString(((o8.b) this.J).K.getVisibility() == 0 ? c.f.mp_security_collapsed_details : c.f.mp_security_expanded_details);
    }

    /* access modifiers changed from: private */
    public void z4(o oVar) {
        if (oVar != null) {
            if (oVar.h()) {
                this.S.l0();
            }
            y4(oVar);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: d3 */
    public o8.b t1(@Nullable Bundle bundle) {
        return o8.b.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        if (getIntent() != null) {
            this.f39276i1 = getIntent().getStringExtra("current_scan_type");
        }
        AntivirusSecurityDetailViewModel antivirusSecurityDetailViewModel = (AntivirusSecurityDetailViewModel) new w0(this).a(AntivirusSecurityDetailViewModel.class);
        this.S = antivirusSecurityDetailViewModel;
        if (this.f39276i1 == null && antivirusSecurityDetailViewModel.V()) {
            this.f39276i1 = "network_security";
            this.S.y();
        }
        this.S.r();
        v3();
        e4();
        q3();
    }

    public void onBackPressed() {
        int i10;
        if (!TextUtils.isEmpty(this.f39276i1) && !"client_security".equals(this.f39276i1) && !this.f39277i2) {
            i10 = 1;
        } else if (this.f39277i2) {
            i10 = 2;
        } else {
            if (this.f39279v2) {
                i10 = 3;
            }
            this.S.s();
            ((o8.b) this.J).M.clearAnimation();
            this.f39274b1.reset();
            finish();
        }
        setResult(i10);
        this.S.s();
        ((o8.b) this.J).M.clearAnimation();
        this.f39274b1.reset();
        finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_help, menu);
        MenuItem findItem = menu.findItem(c.g.menu_item_help);
        this.Z = findItem;
        findItem.setIcon(((o8.b) this.J).W.getAlpha() == 0.0f ? c.f.mp_svg_nav_help : c.f.mp_svg_nav_help_surface);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.g.menu_item_help) {
            i4();
            return true;
        } else if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            onBackPressed();
            return true;
        }
    }
}
