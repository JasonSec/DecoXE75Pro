package com.tplink.apps.feature.parentalcontrols.onthego.view.base;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import t1.c;
import x2.b;

public abstract class OnTheGoBaseActivity<T extends c> extends AtHomeBaseActivity<T, OnTheGoProfileDetailViewModel> {
    protected ProfileSummaryBean W;
    protected String X;
    protected String Y;
    protected MenuItem Z;

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.X = extras.getString(OnTheGoProfileCreateFragment.M3);
            this.Y = extras.getString(OnTheGoBaseFragment.f37725o);
            this.W = ((OnTheGoProfileDetailViewModel) this.M).P4(this.X);
            ((OnTheGoProfileDetailViewModel) this.M).e5(this.Y);
        }
    }

    /* access modifiers changed from: protected */
    public Class<OnTheGoProfileDetailViewModel> j2() {
        return OnTheGoProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q2() {
        new b(this, c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new a(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }
}
