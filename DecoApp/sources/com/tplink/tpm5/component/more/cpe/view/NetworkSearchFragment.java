package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.adapter.j;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkSelection;
import com.tplink.tpm5.component.more.cpe.repository.bo.OperatorBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.NetworkSearchResult;
import com.tplink.tpm5.component.more.cpe.viewmodel.j1;
import gk.uq;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;

public class NetworkSearchFragment extends BaseMvvmModalSheet<uq> {
    private j V1;

    /* renamed from: b2  reason: collision with root package name */
    private j1 f62083b2;

    /* renamed from: i2  reason: collision with root package name */
    private OperatorBean f62084i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f62085v2 = false;

    /* renamed from: w2  reason: collision with root package name */
    private DialogInterface.OnDismissListener f62086w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f62087x2;

    private void D3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_network_search));
        C2(Integer.valueOf(R.string.cpe_profile_carrier));
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_done));
        h2(bool);
        V1(new c2(this));
    }

    private void E3() {
        j jVar = new j();
        this.V1 = jVar;
        jVar.setHasStableIds(true);
        this.V1.j(new z1(this));
        ((uq) this.Y).f85783d.setAdapter(this.V1);
        ((uq) this.Y).f85785f.setOnClickListener(new a2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(TPModalBottomSheet tPModalBottomSheet) {
        N3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f62087x2 == null) {
            this.f62087x2 = new c();
        }
        if (!this.f62087x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/NetworkSearchFragment", "lambda$initView$1", new Object[]{view}))) {
            OperatorBean operatorBean = (OperatorBean) view.getTag();
            this.f62084i2 = operatorBean;
            this.V1.i(operatorBean);
            h2(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(View view) {
        if (this.f62087x2 == null) {
            this.f62087x2 = new c();
        }
        if (!this.f62087x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/NetworkSearchFragment", "lambda$initView$2", new Object[]{view}))) {
            P3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(DialogInterface dialogInterface, int i10) {
        Q3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(CpeInternetInfoBean cpeInternetInfoBean) {
        if (cpeInternetInfoBean != null) {
            if (cpeInternetInfoBean.getNetworkSelection() != null && !cpeInternetInfoBean.getNetworkSelection().isAuto()) {
                this.f62084i2 = cpeInternetInfoBean.getNetworkSelection().getOperator();
            }
            if (Boolean.TRUE.equals(a1())) {
                b.d();
                dismiss();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view) {
        if (this.f62087x2 == null) {
            this.f62087x2 = new c();
        }
        if (!this.f62087x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/NetworkSearchFragment", "lambda$updateNetworkSearchEmptyView$4", new Object[]{view}))) {
            Q3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.f62087x2 == null) {
            this.f62087x2 = new c();
        }
        if (!this.f62087x2.b(d.b("com/tplink/tpm5/component/more/cpe/view/NetworkSearchFragment", "lambda$updateNetworkSearchFailedView$5", new Object[]{view}))) {
            Q3();
        }
    }

    private void N3() {
        NetworkSelection networkSelection = new NetworkSelection();
        networkSelection.setAuto(false);
        networkSelection.setOperator(this.f62084i2);
        b.n(requireContext(), (Integer) null, (CharSequence) null);
        this.f62083b2.A(networkSelection);
    }

    private void P3() {
        if (this.f62085v2) {
            Q3();
            return;
        }
        new x2.b(requireContext()).m(R.string.advanced_internet_network_search_without_disable_tips).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.iot_lights_device_not_compatible_continue_text, new d2(this)).d(true).O();
        this.f62085v2 = true;
    }

    private void Q3() {
        this.f62083b2.B();
        W3();
    }

    private void R3() {
        this.f62083b2.o().j(this, new x1(this));
        this.f62083b2.m().j(this, new y1(this));
    }

    private void S3(NetworkSearchResult networkSearchResult) {
        if (networkSearchResult.getOperationList() == null || networkSearchResult.getOperationList().isEmpty()) {
            T3();
        } else {
            X3(networkSearchResult.getOperationList());
        }
    }

    private void T3() {
        h2(Boolean.FALSE);
        ((uq) this.Y).f85781b.setVisibility(0);
        ((uq) this.Y).f85781b.setLoading(false);
        ((uq) this.Y).f85781b.setBlankLabelVisibility(true);
        ((uq) this.Y).f85781b.setBlankLabel((int) R.string.internet_searching_carriers_result_empty_tips);
        ((uq) this.Y).f85781b.setBlankActionTextVisibility(true);
        ((uq) this.Y).f85781b.setBlankActionClickListener(new b2(this));
        ((uq) this.Y).f85782c.setVisibility(8);
        ((uq) this.Y).f85784e.setVisibility(8);
    }

    private void U3() {
        h2(Boolean.FALSE);
        ((uq) this.Y).f85781b.setVisibility(0);
        ((uq) this.Y).f85781b.setLoading(false);
        ((uq) this.Y).f85781b.setBlankLabelVisibility(true);
        ((uq) this.Y).f85781b.setBlankLabel((int) R.string.advanced_internet_network_search_failed_tips);
        ((uq) this.Y).f85781b.setBlankActionTextVisibility(true);
        ((uq) this.Y).f85781b.setBlankActionClickListener(new w1(this));
        ((uq) this.Y).f85782c.setVisibility(8);
        ((uq) this.Y).f85784e.setVisibility(8);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0028, code lost:
        if (r0.equals("searching") == false) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void V3(com.tplink.tpm5.component.more.cpe.repository.bo.results.NetworkSearchResult r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x00ce
            T r0 = r4.Y
            gk.uq r0 = (gk.uq) r0
            com.tplink.design.blank.TPBlankView r0 = r0.f85781b
            r1 = 8
            r0.setVisibility(r1)
            com.tplink.design.dialog.b.d()
            java.lang.String r0 = r5.getStatus()
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = -1
            switch(r2) {
                case -2133278113: goto L_0x0078;
                case -1869930878: goto L_0x006d;
                case -1648012146: goto L_0x0062;
                case -1402931637: goto L_0x0057;
                case -1281977283: goto L_0x004c;
                case -909413638: goto L_0x0041;
                case -384158375: goto L_0x0036;
                case 109211271: goto L_0x002b;
                case 1778217274: goto L_0x0022;
                default: goto L_0x001f;
            }
        L_0x001f:
            r1 = r3
            goto L_0x0082
        L_0x0022:
            java.lang.String r2 = "searching"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0082
            goto L_0x001f
        L_0x002b:
            java.lang.String r1 = "saved"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0034
            goto L_0x001f
        L_0x0034:
            r1 = 7
            goto L_0x0082
        L_0x0036:
            java.lang.String r1 = "register_failed"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003f
            goto L_0x001f
        L_0x003f:
            r1 = 6
            goto L_0x0082
        L_0x0041:
            java.lang.String r1 = "saving"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x004a
            goto L_0x001f
        L_0x004a:
            r1 = 5
            goto L_0x0082
        L_0x004c:
            java.lang.String r1 = "failed"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0055
            goto L_0x001f
        L_0x0055:
            r1 = 4
            goto L_0x0082
        L_0x0057:
            java.lang.String r1 = "completed"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0060
            goto L_0x001f
        L_0x0060:
            r1 = 3
            goto L_0x0082
        L_0x0062:
            java.lang.String r1 = "illegal_sim"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x006b
            goto L_0x001f
        L_0x006b:
            r1 = 2
            goto L_0x0082
        L_0x006d:
            java.lang.String r1 = "registered"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0076
            goto L_0x001f
        L_0x0076:
            r1 = 1
            goto L_0x0082
        L_0x0078:
            java.lang.String r1 = "registering"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0081
            goto L_0x001f
        L_0x0081:
            r1 = 0
        L_0x0082:
            switch(r1) {
                case 0: goto L_0x00c9;
                case 1: goto L_0x00c9;
                case 2: goto L_0x00c5;
                case 3: goto L_0x00bc;
                case 4: goto L_0x00a2;
                case 5: goto L_0x00c9;
                case 6: goto L_0x0089;
                case 7: goto L_0x00c9;
                case 8: goto L_0x00c9;
                default: goto L_0x0085;
            }
        L_0x0085:
            r5 = 2131951969(0x7f130161, float:1.9540368E38)
            goto L_0x008c
        L_0x0089:
            r5 = 2131951968(0x7f130160, float:1.9540365E38)
        L_0x008c:
            java.lang.String r5 = r4.getString(r5)
            T r0 = r4.Y
            gk.uq r0 = (gk.uq) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            android.view.View r0 = r0.getRootView()
            nk.b.D(r5, r0)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L_0x00cb
        L_0x00a2:
            r5 = 2131951965(0x7f13015d, float:1.954036E38)
            java.lang.String r5 = r4.getString(r5)
            T r0 = r4.Y
            gk.uq r0 = (gk.uq) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            android.view.View r0 = r0.getRootView()
            nk.b.D(r5, r0)
            r4.U3()
            goto L_0x00ce
        L_0x00bc:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.h2(r0)
            r4.S3(r5)
            goto L_0x00ce
        L_0x00c5:
            r5 = 2131951966(0x7f13015e, float:1.9540361E38)
            goto L_0x008c
        L_0x00c9:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L_0x00cb:
            r4.h2(r5)
        L_0x00ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.cpe.view.NetworkSearchFragment.V3(com.tplink.tpm5.component.more.cpe.repository.bo.results.NetworkSearchResult):void");
    }

    private void W3() {
        h2(Boolean.FALSE);
        ((uq) this.Y).f85781b.setVisibility(0);
        ((uq) this.Y).f85781b.setLoading(true);
        ((uq) this.Y).f85781b.setLoadingLabel((int) R.string.internet_searching_carriers);
        ((uq) this.Y).f85781b.setBlankLabelVisibility(false);
        ((uq) this.Y).f85781b.setBlankActionTextVisibility(false);
        ((uq) this.Y).f85784e.setVisibility(8);
        ((uq) this.Y).f85782c.setVisibility(8);
    }

    private void X3(List<OperatorBean> list) {
        h2(Boolean.FALSE);
        Collections.sort(list, new e2());
        this.V1.k(this.f62084i2, list);
        ((uq) this.Y).f85782c.setVisibility(0);
        ((uq) this.Y).f85784e.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: B3 */
    public uq G2(@NonNull View view, @Nullable Bundle bundle) {
        return uq.a(view);
    }

    /* access modifiers changed from: protected */
    public Class<? extends j1> C3() {
        return j1.class;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D3();
    }

    public void O3(DialogInterface.OnDismissListener onDismissListener) {
        this.f62086w2 = onDismissListener;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f62086w2;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(getDialog());
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f62083b2 = (j1) new w0((a1) this, (w0.b) new i((Fragment) this)).a(C3());
        E3();
        R3();
        Q3();
    }
}
