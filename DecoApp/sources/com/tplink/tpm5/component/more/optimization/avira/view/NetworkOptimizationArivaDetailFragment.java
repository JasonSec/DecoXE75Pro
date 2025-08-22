package com.tplink.tpm5.component.more.optimization.avira.view;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.optimization.avira.viewmodel.h;
import com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationDetailFragment;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityBean;

public class NetworkOptimizationArivaDetailFragment extends NetworkOptimizationDetailFragment<h> {
    /* access modifiers changed from: private */
    public /* synthetic */ String g2() {
        String[] strArr = new String[3];
        strArr[0] = this.f64050r.f85942n.getTitle().getText().toString();
        strArr[1] = this.f64050r.f85942n.getContent().getText().toString().replace("...", "");
        strArr[2] = getString(this.f64050r.f85940l.getVisibility() == 0 ? R.string.client_list_title_expanded_value : R.string.client_list_title_collapse_value);
        return g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h2() {
        return getString(this.f64050r.f85940l.getVisibility() == 0 ? R.string.more_system_auto_upgrade_schedule_expanded_hint : R.string.more_network_optimization_detail_congestion_item_collapsed_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(AviraScanResult aviraScanResult) {
        if (this.f64046n != 0) {
            m2(aviraScanResult);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(Boolean bool) {
        if (this.f64046n != 0) {
            Boolean bool2 = Boolean.TRUE;
            if (bool2.equals(bool)) {
                ((h) this.f64049q).h(true);
                this.f64046n = 3;
                this.f64045m = bool2;
                this.f64044l = Boolean.FALSE;
            }
        }
    }

    public static NetworkOptimizationArivaDetailFragment k2(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("initializeState", i10);
        NetworkOptimizationArivaDetailFragment networkOptimizationArivaDetailFragment = new NetworkOptimizationArivaDetailFragment();
        networkOptimizationArivaDetailFragment.setArguments(bundle);
        return networkOptimizationArivaDetailFragment;
    }

    private void l2(String str) {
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
        } else if ("abort".equals(str)) {
            this.f64050r.f85942n.getActionLoading().setVisibility(8);
            this.f64050r.f85942n.getEndIcon().setVisibility(8);
            tPTwoLineItemView = this.f64050r.f85942n;
            i10 = R.string.common_waiting;
        } else {
            this.f64050r.f85942n.getActionLoading().setVisibility(8);
            this.f64050r.f85942n.getEndIcon().setVisibility(0);
            ImageView endIcon = this.f64050r.f85942n.getEndIcon();
            Boolean bool = Boolean.TRUE;
            endIcon.setImageResource(bool.equals(this.f64045m) ? R.drawable.mp_svg_warning_ring_error : R.drawable.svg_status_ok);
            this.f64050r.f85942n.setContentText((!bool.equals(this.f64045m) || bool.equals(this.f64044l)) ? (!bool.equals(this.f64044l) || bool.equals(this.f64045m)) ? R.string.common_perfect : R.string.network_optimization_result_well_content : R.string.network_channel_analyze_to_be_optimized);
            g.g(this.f64050r.f85942n).r(new c(this)).h(new d(this));
        }
        tPTwoLineItemView.setContentText(i10);
        g.g(this.f64050r.f85942n).r(new c(this)).h(new d(this));
    }

    private void m2(AviraScanResult aviraScanResult) {
        if (aviraScanResult != null && aviraScanResult.getNetworkQualityInfo() != null && this.f64046n != 3) {
            NetworkQualityBean networkQualityInfo = aviraScanResult.getNetworkQualityInfo();
            this.f64045m = Boolean.valueOf(((h) this.f64049q).T(networkQualityInfo));
            l2(networkQualityInfo.getScanState());
            boolean equals = "unknown".equals(networkQualityInfo.getScanState());
            if (!networkQualityInfo.isScanning()) {
                this.f64046n = 2;
                if (Boolean.TRUE.equals(this.f64045m)) {
                    ((h) this.f64049q).C(3);
                }
                if (!equals) {
                    Y1(false);
                }
                Q1();
                if (equals) {
                    l2("unknown");
                    W1();
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (this.f64046n != 1) {
            this.f64046n = 1;
            ((h) this.f64049q).R();
        } else {
            this.f64046n = 0;
            ((h) this.f64049q).stopScan();
        }
        Q1();
    }

    /* access modifiers changed from: protected */
    public Class<h> B1() {
        return h.class;
    }

    /* access modifiers changed from: protected */
    public void E1() {
        super.E1();
        if (this.f64046n == 1) {
            ((h) this.f64049q).R();
        }
    }

    /* access modifiers changed from: protected */
    public void O1() {
        this.f64050r.f85946r.setVisibility(0);
        this.f64050r.f85951w.setVisibility(8);
        this.f64050r.f85946r.setText(R.string.thermostat_stop);
    }

    /* access modifiers changed from: protected */
    public void b2() {
        String str;
        int i10 = this.f64046n;
        if (i10 == 0) {
            str = "abort";
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    this.f64050r.f85942n.getActionLoading().setVisibility(8);
                    this.f64050r.f85942n.getEndIcon().setVisibility(8);
                    this.f64050r.f85942n.setContentText((int) R.string.homecare_scan_quality_optimizing);
                    return;
                } else if (i10 != 4) {
                    str = "unknown";
                }
            }
            str = "idle";
        } else {
            str = "scanning";
        }
        l2(str);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        ((h) this.f64049q).Q().j(getViewLifecycleOwner(), new a(this));
        ((h) this.f64049q).S().j(getViewLifecycleOwner(), new b(this));
    }

    /* access modifiers changed from: protected */
    public void y1() {
        ((h) this.f64049q).P();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        super.z1();
        ((h) this.f64049q).a0();
        this.f64046n = 3;
        Q1();
    }
}
