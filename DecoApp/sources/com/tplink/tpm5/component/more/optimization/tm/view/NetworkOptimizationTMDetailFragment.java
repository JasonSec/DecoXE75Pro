package com.tplink.tpm5.component.more.optimization.tm.view;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationDetailFragment;
import com.tplink.tpm5.component.more.optimization.tm.bean.TMScanState;
import com.tplink.tpm5.component.more.optimization.tm.repository.bo.NetworkOptimizeInfoResult;
import com.tplink.tpm5.component.more.optimization.tm.viewmodel.j;

public class NetworkOptimizationTMDetailFragment extends NetworkOptimizationDetailFragment<j> {
    private int A;

    /* renamed from: y  reason: collision with root package name */
    private int f64092y = 0;

    /* renamed from: z  reason: collision with root package name */
    private int f64093z;

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(NetworkOptimizeInfoResult networkOptimizeInfoResult) {
        if (this.f64046n != 0) {
            i2(networkOptimizeInfoResult);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(Integer num) {
        if (this.f64046n != 0) {
            j2(num);
        }
    }

    public static NetworkOptimizationTMDetailFragment g2(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("initializeState", i10);
        NetworkOptimizationTMDetailFragment networkOptimizationTMDetailFragment = new NetworkOptimizationTMDetailFragment();
        networkOptimizationTMDetailFragment.setArguments(bundle);
        return networkOptimizationTMDetailFragment;
    }

    private void h2(String str) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        if ("scanning".equals(str) || "waiting".equals(str)) {
            if (this.f64050r.f85942n.getActionLoading().getVisibility() == 8) {
                this.f64050r.f85942n.getActionLoading().setVisibility(0);
            }
            this.f64050r.f85942n.getEndIcon().setVisibility(8);
            tPTwoLineItemView = this.f64050r.f85942n;
            i10 = R.string.homecare_scan_detecting;
        } else if ("unknown".equals(str)) {
            this.f64050r.f85942n.getActionLoading().setVisibility(8);
            this.f64050r.f85942n.getEndIcon().setVisibility(8);
            tPTwoLineItemView = this.f64050r.f85942n;
            i10 = R.string.security_scan_failed_to_detect;
        } else if (TMScanState.INIT.equals(str)) {
            this.f64050r.f85942n.getActionLoading().setVisibility(8);
            this.f64050r.f85942n.getEndIcon().setVisibility(8);
            tPTwoLineItemView = this.f64050r.f85942n;
            i10 = R.string.common_waiting;
        } else if ("optimizing".equals(str)) {
            this.f64050r.f85942n.getActionLoading().setVisibility(8);
            this.f64050r.f85942n.getEndIcon().setVisibility(8);
            tPTwoLineItemView = this.f64050r.f85942n;
            i10 = R.string.homecare_scan_quality_optimizing;
        } else {
            this.f64050r.f85942n.getActionLoading().setVisibility(8);
            this.f64050r.f85942n.getEndIcon().setVisibility(0);
            ImageView endIcon = this.f64050r.f85942n.getEndIcon();
            Boolean bool = Boolean.TRUE;
            endIcon.setImageResource(bool.equals(this.f64045m) ? R.drawable.mp_svg_warning_ring_error : R.drawable.svg_status_ok);
            this.f64050r.f85942n.setContentText((!bool.equals(this.f64045m) || bool.equals(this.f64044l)) ? (!bool.equals(this.f64044l) || bool.equals(this.f64045m)) ? R.string.common_perfect : R.string.network_optimization_result_well_content : R.string.network_channel_analyze_to_be_optimized);
            return;
        }
        tPTwoLineItemView.setContentText(i10);
    }

    private void i2(NetworkOptimizeInfoResult networkOptimizeInfoResult) {
        if (networkOptimizeInfoResult != null) {
            if (!(networkOptimizeInfoResult.getOptimizeItem() == null || networkOptimizeInfoResult.getOptimizeItem().getChannel() == null || !networkOptimizeInfoResult.getOptimizeItem().getChannel().isNeedOptimize())) {
                this.f64093z = networkOptimizeInfoResult.getOptimizeItem().getChannel().getOptimizeTime();
            }
            if (!(networkOptimizeInfoResult.getOptimizeItem() == null || networkOptimizeInfoResult.getOptimizeItem().getTopology() == null || !networkOptimizeInfoResult.getOptimizeItem().getTopology().isNeedOptimize())) {
                this.A = networkOptimizeInfoResult.getOptimizeItem().getTopology().getOptimizeTime();
            }
            Boolean valueOf = Boolean.valueOf(networkOptimizeInfoResult.isNeedOptimize());
            this.f64045m = valueOf;
            if (Boolean.TRUE.equals(valueOf)) {
                this.f64092y = networkOptimizeInfoResult.getOptimizeTime();
                ((j) this.f64049q).C(3);
            }
            h2("idle");
            this.f64046n = 2;
            Y1(false);
            Q1();
            return;
        }
        h2("unknown");
        W1();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r5.intValue() >= r4.A) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        if (r5.intValue() >= (r4.f64093z + r4.A)) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r5.intValue() >= r4.f64093z) goto L_0x0022;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void j2(java.lang.Integer r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x005c
            int r0 = r4.f64093z
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x0018
            int r3 = r4.A
            if (r3 <= 0) goto L_0x0018
            int r5 = r5.intValue()
            int r0 = r4.f64093z
            int r3 = r4.A
            int r0 = r0 + r3
            if (r5 < r0) goto L_0x0023
            goto L_0x0022
        L_0x0018:
            if (r0 <= 0) goto L_0x0028
            int r5 = r5.intValue()
            int r0 = r4.f64093z
            if (r5 < r0) goto L_0x0023
        L_0x0022:
            r1 = r2
        L_0x0023:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            goto L_0x0037
        L_0x0028:
            int r0 = r4.A
            if (r0 <= 0) goto L_0x0035
            int r5 = r5.intValue()
            int r0 = r4.A
            if (r5 < r0) goto L_0x0023
            goto L_0x0022
        L_0x0035:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
        L_0x0037:
            r4.f64044l = r5
            r5 = 3
            r4.f64046n = r5
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = r4.f64044l
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L_0x005c
            VM r0 = r4.f64049q
            com.tplink.tpm5.component.more.optimization.tm.viewmodel.j r0 = (com.tplink.tpm5.component.more.optimization.tm.viewmodel.j) r0
            r0.h(r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.f64044l = r0
            r4.f64045m = r5
            com.tplink.tpm5.component.analysis.p r5 = com.tplink.tpm5.component.analysis.p.t()
            java.lang.String r0 = "network_optimization"
            r5.p(r0)
        L_0x005c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.optimization.tm.view.NetworkOptimizationTMDetailFragment.j2(java.lang.Integer):void");
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (this.f64046n != 1) {
            this.f64046n = 1;
            ((j) this.f64049q).f0();
        }
        this.f64050r.f85946r.setVisibility(4);
        Q1();
    }

    /* access modifiers changed from: protected */
    public Class<j> B1() {
        return j.class;
    }

    /* access modifiers changed from: protected */
    public void E1() {
        super.E1();
        if (this.f64046n == 1) {
            ((j) this.f64049q).f0();
        }
    }

    /* access modifiers changed from: protected */
    public void O1() {
        this.f64050r.f85946r.setVisibility(4);
        this.f64050r.f85951w.setVisibility(0);
        this.f64050r.f85951w.setText(R.string.security_scan_title);
    }

    /* access modifiers changed from: protected */
    public void b2() {
        String str;
        int i10 = this.f64046n;
        if (i10 == 0) {
            str = TMScanState.INIT;
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    str = "optimizing";
                } else if (i10 != 4) {
                    str = "unknown";
                }
            }
            str = "idle";
        } else {
            str = "scanning";
        }
        h2(str);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        ((j) this.f64049q).T().j(getViewLifecycleOwner(), new a(this));
        ((j) this.f64049q).U().j(getViewLifecycleOwner(), new b(this));
    }

    /* access modifiers changed from: protected */
    public void y1() {
        ((j) this.f64049q).R();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        super.z1();
        ((j) this.f64049q).e0(this.f64092y);
        this.f64046n = 3;
        Q1();
    }
}
