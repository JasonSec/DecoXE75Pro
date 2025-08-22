package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.viewmodel.z0;
import com.tplink.tpm5.util.spannable.SpanUtils;
import gk.dq;
import nk.b;
import sb.c;
import sb.d;

public class MeshIspProfileUpdateFragment extends BaseMvvmModalSheet<dq> {
    private static final String E3 = "ssid";
    private static final String V2 = "isp_profile_version";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f77262w3 = "retry_times";
    private c O2;
    private z0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private com.tplink.libtpnetwork.mesh.context.c f77263b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f77264i2;

    /* renamed from: v2  reason: collision with root package name */
    private int f77265v2;

    /* renamed from: w2  reason: collision with root package name */
    private String f77266w2;

    /* renamed from: x2  reason: collision with root package name */
    private String f77267x2;

    /* renamed from: y2  reason: collision with root package name */
    private int f77268y2;

    public interface a {
        void a(boolean z10);
    }

    private void A3() {
        int i10;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        if (this.f77268y2 < 3) {
            ((dq) this.Y).f81406f.setVisibility(0);
            tPIndeterminateProgressButton = ((dq) this.Y).f81403c;
            i10 = R.string.quicksetup_isp_profile_download_now;
        } else {
            ((dq) this.Y).f81406f.setVisibility(8);
            tPIndeterminateProgressButton = ((dq) this.Y).f81403c;
            i10 = R.string.quicksetup_no_find_m5_try_again;
        }
        tPIndeterminateProgressButton.setDefaultText((CharSequence) getString(i10));
        ((dq) this.Y).f81403c.setOnClickListener(new z(this));
        g.x(W0(), ((dq) this.Y).f81407g);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshIspProfileUpdateFragment", "lambda$handleIspProfileUpdateEvent$1", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3() {
        FeedBackWebActivity.g4(getActivity());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.O2 == null) {
            this.O2 = new c();
        }
        if (!this.O2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshIspProfileUpdateFragment", "lambda$initView$0", new Object[]{view}))) {
            J3();
        }
    }

    @NonNull
    public static MeshIspProfileUpdateFragment F3(String str, int i10, String str2, com.tplink.libtpnetwork.mesh.context.c cVar) {
        Bundle bundle = new Bundle();
        bundle.putString(V2, str);
        bundle.putInt(f77262w3, i10);
        bundle.putString("ssid", str2);
        MeshIspProfileUpdateFragment meshIspProfileUpdateFragment = new MeshIspProfileUpdateFragment();
        meshIspProfileUpdateFragment.setArguments(bundle);
        meshIspProfileUpdateFragment.G3(cVar);
        return meshIspProfileUpdateFragment;
    }

    private void I3() {
        this.V1.r().j(getViewLifecycleOwner(), new a0(this));
    }

    private void J3() {
        int i10;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        int i11 = this.f77265v2;
        if (i11 == 1 || i11 == -2 || i11 == -3) {
            this.V1.E(this.f77267x2, this.f77266w2);
            tPIndeterminateProgressButton = ((dq) this.Y).f81403c;
            i10 = R.string.firmware_update_upgrading;
        } else {
            this.V1.o(false, this.f77266w2);
            tPIndeterminateProgressButton = ((dq) this.Y).f81403c;
            i10 = R.string.firmware_downloading;
        }
        tPIndeterminateProgressButton.setProgressText((CharSequence) getString(i10));
    }

    /* access modifiers changed from: private */
    public void y3(Integer num) {
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        int i10;
        if (num == null) {
            ((dq) this.Y).f81403c.setInProgress(true);
            return;
        }
        ((dq) this.Y).f81403c.O();
        this.f77265v2 = num.intValue();
        int intValue = num.intValue();
        int i11 = 0;
        if (intValue != -3) {
            if (intValue == -1) {
                ((dq) this.Y).f81406f.setVisibility(0);
                ((dq) this.Y).f81403c.setVisibility(0);
                TPSnackBar.a aVar = new TPSnackBar.a(((dq) this.Y).f81402b, getString(R.string.network_unstable_tip));
                aVar.U(true);
                aVar.a().q();
                tPIndeterminateProgressButton = ((dq) this.Y).f81403c;
                i10 = R.string.quicksetup_isp_profile_download_now;
            } else if (intValue == 1) {
                ((dq) this.Y).f81406f.setVisibility(8);
                ((dq) this.Y).f81403c.setVisibility(0);
                ((dq) this.Y).f81404d.setText(R.string.mesh_onboarding_connect_device_wifi_to_complete_isp_update);
                tPIndeterminateProgressButton = ((dq) this.Y).f81403c;
                i10 = R.string.quicksetup_connect_same_ssid_failed_hint_m4_button;
            } else if (intValue == 2 || intValue == 3) {
                ((dq) this.Y).f81406f.setVisibility(8);
                ((dq) this.Y).f81403c.setVisibility(0);
                ((dq) this.Y).f81403c.setDefaultText((int) R.string.common_done);
                ((dq) this.Y).f81404d.setText(R.string.quicksetup_isp_profile_no_need_update_tips);
                ((dq) this.Y).f81403c.setOnClickListener(new b0(this));
                return;
            } else {
                this.f77268y2++;
                ((dq) this.Y).f81406f.setVisibility(8);
                ((dq) this.Y).f81403c.setVisibility(0);
                ((dq) this.Y).f81403c.setDefaultText((CharSequence) getString(R.string.quicksetup_no_find_m5_try_again));
                SpanUtils.h(getContext(), ((dq) this.Y).f81404d, R.string.mesh_onboarding_cpe_update_profile_contact_us, getString(R.string.mesh_onboarding_cpe_update_profile_technical_support), new d0(this));
                Dialog dialog = getDialog();
                String string = getString(R.string.quicksetup_isp_profile_update_failed_tips);
                if (W0() != null) {
                    i11 = W0().getMeasuredHeight();
                }
                b.B(dialog, string, i11);
                return;
            }
            tPIndeterminateProgressButton.setDefaultText((CharSequence) getString(i10));
            return;
        }
        new x2.b(requireContext()).m(R.string.mesh_onboarding_connect_device_wifi_to_complete_isp_update).B(R.string.common_ok, new c0()).d(false).O();
    }

    private void z3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey(V2)) {
                this.f77266w2 = arguments.getString(V2);
            }
            if (arguments.containsKey(f77262w3)) {
                this.f77268y2 = arguments.getInt(f77262w3);
            }
            if (arguments.containsKey("ssid")) {
                this.f77267x2 = getArguments().getString("ssid");
            }
        }
    }

    public void G3(com.tplink.libtpnetwork.mesh.context.c cVar) {
        this.f77263b2 = cVar;
    }

    public void H3(a aVar) {
        this.f77264i2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_isp_profile_update));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        a aVar = this.f77264i2;
        if (aVar != null) {
            int i10 = this.f77265v2;
            aVar.a(i10 == 3 || i10 == 2);
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (z0) new w0((a1) this, (w0.b) new i((Fragment) this, this.f77263b2)).a(z0.class);
        z3();
        A3();
        I3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public dq G2(@NonNull View view, @Nullable Bundle bundle) {
        return dq.a(view);
    }
}
