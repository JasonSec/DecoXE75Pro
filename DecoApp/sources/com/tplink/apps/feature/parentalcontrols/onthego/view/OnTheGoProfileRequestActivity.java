package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.data.parentalcontrols.onthego.model.CloudMessagePushBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.nbu.bean.kidshield.MessagePushBean;
import dagger.hilt.android.AndroidEntryPoint;
import i8.d;
import kotlin.d1;

@AndroidEntryPoint
public class OnTheGoProfileRequestActivity extends b<d> {

    class a extends BaseTransientBottomBar.BaseCallback<Snackbar> {
        a() {
        }

        /* renamed from: c */
        public void a(Snackbar snackbar, int i10) {
            super.a(snackbar, i10);
            OnTheGoProfileRequestActivity.this.finish();
        }
    }

    private void n2() {
        if (getIntent() == null) {
            finish();
            return;
        }
        OnTheGoProfileRequestFragment I3 = OnTheGoProfileRequestFragment.I3((CloudMessagePushBean) getIntent().getSerializableExtra("cloud_message_bean"));
        I3.J3(new f0(this));
        I3.show(B0(), OnTheGoProfileRequestFragment.class.getSimpleName());
        I3.K3(new g0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(boolean z10, boolean z11, MessagePushBean.TimeMessageData timeMessageData) {
        String str;
        int i10;
        if (!z10 || timeMessageData == null) {
            i10 = c.k.common_failed;
        } else if (z11) {
            String profileName = timeMessageData.getProfileName();
            if (MessagePushBean.RequestType.ADJUST_TIME_LIMIT.equals(timeMessageData.getRequestType())) {
                Long adjustTime = timeMessageData.getAdjustTime();
                int i11 = c.f.kid_shield_request_screen_time_approve_tip;
                Object[] objArr = new Object[2];
                int i12 = c.k.family_care_min_plural;
                Object[] objArr2 = new Object[1];
                objArr2[0] = adjustTime == null ? "0" : adjustTime.toString();
                objArr[0] = getString(i12, objArr2);
                objArr[1] = profileName;
                str = getString(i11, objArr);
            } else {
                str = getString(c.f.kid_shield_unlock_device_approve_tip, new Object[]{profileName});
            }
            q2(str);
        } else {
            i10 = c.f.kid_shield_request_screen_time_reject_tip;
        }
        str = getString(i10);
        q2(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 p2(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        aVar.D(Integer.valueOf(c.f.mp_svg_nav_cross_surface));
        return null;
    }

    private void q2(CharSequence charSequence) {
        TPSnackBar.p(((d) this.J).getRoot(), charSequence, new e0()).u(new a());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        n2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: m2 */
    public d t1(@Nullable Bundle bundle) {
        return d.c(getLayoutInflater());
    }
}
