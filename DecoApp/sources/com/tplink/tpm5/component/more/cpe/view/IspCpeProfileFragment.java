package com.tplink.tpm5.component.more.cpe.view;

import android.app.Dialog;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import gk.jp;
import sb.c;
import sb.d;

public class IspCpeProfileFragment extends TPModalBottomSheet {

    /* renamed from: i1  reason: collision with root package name */
    private static final String f62081i1 = "cpe_profile";
    private jp X;
    private CpeProfileBean Y;
    private boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f62082b1;

    private int J2(String str) {
        return "dynamic".equals(str) ? R.string.common_dynamic : R.string.common_static;
    }

    private int K2(String str) {
        return CpeProfileBean.AuthenticationType.PAP.equals(str) ? R.string.cpe_profile_authentication_type_pap : CpeProfileBean.AuthenticationType.CHAP.equals(str) ? R.string.cpe_profile_authentication_type_chap : R.string.m6_iot_space_detail_display_none;
    }

    private int L2(String str) {
        return CpeProfileBean.PdpType.IPV4.equals(str) ? R.string.advanced_ipv4 : CpeProfileBean.PdpType.IPV6.equals(str) ? R.string.advanced_ipv6 : R.string.cpe_profile_pdp_type_dual;
    }

    private void M2() {
        if (getArguments() != null) {
            this.Y = (CpeProfileBean) getArguments().getParcelable(f62081i1);
        }
    }

    private void N2() {
        g.g(this.X.f83041f).h(new o1(this)).r(new p1(this));
    }

    private void O2() {
        CpeProfileBean cpeProfileBean = this.Y;
        if (cpeProfileBean != null) {
            D2(cpeProfileBean.getName());
            this.X.f83040e.setContentText(this.Y.getName());
            this.X.f83042g.setContentText(L2(this.Y.getPdpType()));
            this.X.f83038c.setContentText(J2(this.Y.getApnType()));
            this.X.f83037b.setContentText(this.Y.getApn());
            this.X.f83043h.setContentText(this.Y.getUsername());
            this.X.f83041f.setContentText(this.Y.getPassword());
            this.X.f83041f.getContent().setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.X.f83041f.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
            this.X.f83041f.setOnClickListener(new n1(this));
            N2();
            this.X.f83039d.setContentText(K2(this.Y.getAuthenticationType()));
            this.X.f83037b.setVisibility("dynamic".equals(this.Y.getApnType()) ? 8 : 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P2() {
        return getString(this.Z ? R.string.wireless_network_password_hide_hint : R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q2() {
        if (this.Z) {
            return g.s(getString(R.string.common_password), this.X.f83041f.getContent().getText().toString());
        }
        return g.s(getString(R.string.common_password), getString(R.string.wireless_hidden_network_new));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        TextView textView;
        TransformationMethod transformationMethod;
        if (this.f62082b1 == null) {
            this.f62082b1 = new c();
        }
        if (!this.f62082b1.b(d.b("com/tplink/tpm5/component/more/cpe/view/IspCpeProfileFragment", "lambda$initView$0", new Object[]{view}))) {
            boolean z10 = !this.Z;
            this.Z = z10;
            if (z10) {
                this.X.f83041f.setEndIcon((int) R.drawable.svg_design_ic_visibility);
                textView = this.X.f83041f.getContent();
                transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                this.X.f83041f.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
                textView = this.X.f83041f.getContent();
                transformationMethod = PasswordTransformationMethod.getInstance();
            }
            textView.setTransformationMethod(transformationMethod);
        }
    }

    public static IspCpeProfileFragment S2(CpeProfileBean cpeProfileBean) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(f62081i1, cpeProfileBean);
        IspCpeProfileFragment ispCpeProfileFragment = new IspCpeProfileFragment();
        ispCpeProfileFragment.setArguments(bundle);
        return ispCpeProfileFragment;
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        requireActivity().getWindow().addFlags(8192);
        this.X = jp.a(view);
        M2();
        O2();
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        S1(Integer.valueOf(R.layout.sheet_isp_cpe_profile));
        return super.onCreateDialog(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        requireActivity().getWindow().clearFlags(8192);
    }
}
