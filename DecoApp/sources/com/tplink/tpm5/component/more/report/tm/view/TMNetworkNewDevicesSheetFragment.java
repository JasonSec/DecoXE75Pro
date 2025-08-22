package com.tplink.tpm5.component.more.report.tm.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import ci.u;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.report.tm.adapter.l;
import com.tplink.tpm5.component.more.report.tm.bean.MonthlyNetworkBean;
import m8.c;

public class TMNetworkNewDevicesSheetFragment extends BaseMvvmModalSheet<c> {
    private u V1;

    private void t3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        C2(Integer.valueOf(R.string.homecare_report_new_devices));
        S1(Integer.valueOf(R.layout.fragment_home_care_avira_report_new_device));
        U1(Boolean.FALSE);
    }

    private void u3() {
        if (getArguments() != null && getArguments().getSerializable(TMNetworkFragment.f64522s) != null) {
            MonthlyNetworkBean monthlyNetworkBean = (MonthlyNetworkBean) getArguments().getSerializable(TMNetworkFragment.f64522s);
            if (monthlyNetworkBean.getDailyClientsBean().getNewClientList() != null && !monthlyNetworkBean.getDailyClientsBean().getNewClientList().isEmpty()) {
                ((c) this.Y).f48689b.setAdapter(new l(this.V1.C(monthlyNetworkBean.getDailyClientsBean().getNewClientList())));
            }
        }
    }

    public static TMNetworkNewDevicesSheetFragment v3(MonthlyNetworkBean monthlyNetworkBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(TMNetworkFragment.f64522s, monthlyNetworkBean);
        TMNetworkNewDevicesSheetFragment tMNetworkNewDevicesSheetFragment = new TMNetworkNewDevicesSheetFragment();
        tMNetworkNewDevicesSheetFragment.setArguments(bundle);
        return tMNetworkNewDevicesSheetFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        t3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (u) new w0(requireActivity()).a(u.class);
        u3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: s3 */
    public c G2(@NonNull View view, @Nullable Bundle bundle) {
        return c.a(view);
    }
}
