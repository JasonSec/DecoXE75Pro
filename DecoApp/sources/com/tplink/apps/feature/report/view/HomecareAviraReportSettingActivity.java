package com.tplink.apps.feature.report.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.CompoundButton;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.report.c;
import com.tplink.apps.feature.report.viewmodel.HomecareAviraReportSettingViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import m8.b;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
public class HomecareAviraReportSettingActivity extends c<b> {
    private HomecareAviraReportSettingViewModel S;

    private void p2(boolean z10) {
        if (z10) {
            this.S.i(true);
        } else {
            new x2.b(this).m(c.h.home_care_report_mgr_off_message).r(c.k.common_cancel, new m2(this)).B(c.k.advanced_notify_disable, new n2(this)).O();
        }
    }

    private void q2() {
        ((b) this.J).f48687c.f22378b.setTitle(c.k.action_settings);
        ((b) this.J).f48686b.getActionSwitch().setLoadingEnable(true);
        ((b) this.J).f48686b.getActionSwitch().setStateLoading(true);
        ((b) this.J).f48686b.getActionSwitch().setOnUserCheckedChangeListener(new o2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(DialogInterface dialogInterface, int i10) {
        ((b) this.J).f48686b.getActionSwitch().setStateLoading(false);
        ((b) this.J).f48686b.getActionSwitch().setChecked(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(DialogInterface dialogInterface, int i10) {
        this.S.i(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            p2(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(Boolean bool) {
        if (bool != null) {
            ((b) this.J).f48686b.getActionSwitch().setStateLoading(false);
            ((b) this.J).f48686b.getActionSwitch().setChecked(bool.booleanValue());
        }
    }

    private void v2() {
        if (this.S.h() != null) {
            this.S.h().j(this, new l2(this));
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (HomecareAviraReportSettingViewModel) new w0(this).a(HomecareAviraReportSettingViewModel.class);
        q2();
        v2();
        this.S.g();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: o2 */
    public b t1(@androidx.annotation.Nullable Bundle bundle) {
        return b.c(getLayoutInflater());
    }
}
