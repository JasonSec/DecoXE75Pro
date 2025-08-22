package com.tplink.apps.feature.report.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.adapter.d;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import m8.c;

public class HomeCareReportNewDeviceSheetFragment extends BaseMvvmModalSheet<c> {
    private HomecareAviraReportViewModel V1;

    private void t3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.h.homecare_report_new_devices));
        S1(Integer.valueOf(c.f.fragment_home_care_avira_report_new_device));
        U1(Boolean.FALSE);
    }

    private void u3() {
        ((m8.c) this.Y).f48689b.setAdapter(new d(this.V1.f0()));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        t3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (HomecareAviraReportViewModel) new w0(requireActivity()).a(HomecareAviraReportViewModel.class);
        u3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: s3 */
    public m8.c G2(@NonNull View view, @Nullable Bundle bundle) {
        return m8.c.a(view);
    }
}
