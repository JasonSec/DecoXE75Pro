package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.data.parentalcontrols.onthego.model.CloudMessagePushBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.nbu.bean.kidshield.MessagePushBean;
import dagger.hilt.android.AndroidEntryPoint;
import i8.b0;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class OnTheGoProfileRequestFragment extends c<b0> {
    private static final String E4 = "kid_shield_request_content";
    private OnTheGoProfileViewModel E3;
    private c M3;
    private a O2;
    private boolean V2;

    /* renamed from: w3  reason: collision with root package name */
    private MessagePushBean.TimeMessageData f37622w3;

    /* renamed from: x2  reason: collision with root package name */
    private CloudMessagePushBean f37623x2;

    /* renamed from: y2  reason: collision with root package name */
    private b f37624y2;

    public interface a {
        void onDismiss();
    }

    public interface b {
        void a(boolean z10, boolean z11, MessagePushBean.TimeMessageData timeMessageData);
    }

    private void A3() {
        ((b0) this.Y).f48002b.O();
        ((b0) this.Y).f48003c.O();
        ((b0) this.Y).f48002b.setClickable(false);
        ((b0) this.Y).f48003c.setClickable(false);
    }

    private void B3() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments.containsKey(E4)) {
                this.f37623x2 = (CloudMessagePushBean) arguments.getSerializable(E4);
            }
            CloudMessagePushBean cloudMessagePushBean = this.f37623x2;
            if (cloudMessagePushBean != null) {
                this.f37622w3 = (MessagePushBean.TimeMessageData) cloudMessagePushBean.getTag();
            }
        }
    }

    private String C3() {
        MessagePushBean.TimeMessageData timeMessageData = (MessagePushBean.TimeMessageData) this.f37623x2.getTag();
        if (timeMessageData == null) {
            return "";
        }
        String profileName = timeMessageData.getProfileName();
        String requestType = timeMessageData.getRequestType();
        requestType.hashCode();
        char c10 = 65535;
        switch (requestType.hashCode()) {
            case -2126641960:
                if (requestType.equals(MessagePushBean.RequestType.RELIEVE_OFF_TIME)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1787112636:
                if (requestType.equals(MessagePushBean.RequestType.UNLOCK)) {
                    c10 = 1;
                    break;
                }
                break;
            case -1440884190:
                if (requestType.equals("RELIEVE_APP_LIMIT")) {
                    c10 = 2;
                    break;
                }
                break;
            case 41865478:
                if (requestType.equals(MessagePushBean.RequestType.RELIEVE_BED_TIME)) {
                    c10 = 3;
                    break;
                }
                break;
            case 275226201:
                if (requestType.equals(MessagePushBean.RequestType.ADJUST_TIME_LIMIT)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return getString(c.f.kid_shield_terminal_skip_schedule, profileName, getString(c.f.family_care_off_time));
            case 1:
                return getString(c.f.kid_shiled_message_unlock_device, profileName);
            case 2:
            case 4:
                long longValue = timeMessageData.getAdjustTime() == null ? 0 : timeMessageData.getAdjustTime().longValue();
                int i10 = c.f.kid_shield_message_ask_time;
                Object[] objArr = new Object[2];
                objArr[0] = profileName;
                objArr[1] = getString(longValue == 1 ? c.f.kid_shield_min : c.f.kid_shield_mins, Long.valueOf(longValue));
                return getString(i10, objArr);
            case 3:
                return getString(c.f.kid_shield_terminal_skip_schedule, profileName, getString(c.f.family_care_bed_time));
            default:
                return "";
        }
    }

    private void D3(boolean z10) {
        this.V2 = z10;
        MessagePushBean.TimeMessageData timeMessageData = this.f37622w3;
        if (timeMessageData != null) {
            this.E3.c0(timeMessageData, z10);
        }
    }

    private void E3() {
        if (this.f37623x2 == null) {
            dismiss();
            return;
        }
        ((b0) this.Y).f48005e.setText(c.f.kid_shield_message_screen_time_request);
        ((b0) this.Y).f48004d.setText(C3());
        ((b0) this.Y).f48002b.setOnClickListener(new j0(this));
        ((b0) this.Y).f48003c.setOnClickListener(new k0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileRequestFragment", "lambda$initView$1", new Object[]{view}))) {
            D3(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        if (!this.M3.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/OnTheGoProfileRequestFragment", "lambda$initView$2", new Object[]{view}))) {
            D3(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            if (this.f37624y2 != null) {
                A3();
                this.f37624y2.a(true, this.V2, this.f37622w3);
            }
        } else if (!Boolean.FALSE.equals(bool)) {
            (this.V2 ? ((b0) this.Y).f48003c : ((b0) this.Y).f48002b).setClickable(false);
        } else if (this.f37624y2 != null) {
            A3();
            this.f37624y2.a(false, this.V2, this.f37622w3);
        }
    }

    public static OnTheGoProfileRequestFragment I3(CloudMessagePushBean cloudMessagePushBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(E4, cloudMessagePushBean);
        OnTheGoProfileRequestFragment onTheGoProfileRequestFragment = new OnTheGoProfileRequestFragment();
        onTheGoProfileRequestFragment.setArguments(bundle);
        return onTheGoProfileRequestFragment;
    }

    public void J3(b bVar) {
        this.f37624y2 = bVar;
    }

    public void K3(a aVar) {
        this.O2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        X1(true);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.b.svg_parent_control_small));
        v2(Integer.valueOf(b.e.tpds_color_text_color_hint));
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        int i10 = c.f.m6_setting_setting_parent_control;
        C2(Integer.valueOf(i10));
        q2(Integer.valueOf(i10));
        R1(false);
        setCancelable(false);
        S1(Integer.valueOf(c.d.sheet_profile_request));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.O2;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        OnTheGoProfileViewModel onTheGoProfileViewModel = (OnTheGoProfileViewModel) new w0(this).a(OnTheGoProfileViewModel.class);
        this.E3 = onTheGoProfileViewModel;
        onTheGoProfileViewModel.W().j(this, new i0(this));
        B3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public b0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return b0.a(view);
    }
}
