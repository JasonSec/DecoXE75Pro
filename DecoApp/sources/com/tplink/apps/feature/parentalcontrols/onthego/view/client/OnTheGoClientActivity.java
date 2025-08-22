package com.tplink.apps.feature.parentalcontrols.onthego.view.client;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b7.a;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.nbu.bean.kidshield.TerminalType;
import dagger.hilt.android.AndroidEntryPoint;
import i8.c;

@AndroidEntryPoint
public class OnTheGoClientActivity extends a<c> {
    private OnTheGoProfileDetailViewModel S;
    private String W;

    private void l2() {
        if (getIntent() != null && getIntent().getStringExtra(AtHomeBaseActivity.S) != null) {
            this.W = getIntent().getStringExtra(AtHomeBaseActivity.S);
        }
    }

    private void m2() {
        ((c) this.J).f48012g.f22378b.setTitle(c.k.smart_iot_device_info);
        n2();
    }

    private void n2() {
        ProfileSummaryBean P4 = this.S.P4(this.W);
        if (P4 != null) {
            ((i8.c) this.J).f48009d.setStartIcon(a.c(TerminalType.PAD.equals(P4.getTerminalType()) ? "tablet" : "phone"));
            ((i8.c) this.J).f48009d.setTitleText(P4.getTerminalName());
            ((i8.c) this.J).f48010e.setContentText(P4.getTerminalModel());
            ((i8.c) this.J).f48011f.setContentText(P4.getTerminalSystemVersion());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        l2();
        this.S = (OnTheGoProfileDetailViewModel) new w0(this).a(OnTheGoProfileDetailViewModel.class);
        m2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: k2 */
    public i8.c t1(@Nullable Bundle bundle) {
        return i8.c.c(getLayoutInflater());
    }
}
