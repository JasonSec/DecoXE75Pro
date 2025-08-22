package com.tplink.tpm5.component.account.login.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.RegionAnalysisBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.sn;
import of.o;
import sb.c;
import sb.d;

public class RegionCodeConfirmFragment extends BaseMvvmModalSheet<sn> {
    private o V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f58586b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f58587i2;

    public interface a {
        void onDismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(String str, View view) {
        if (this.f58587i2 == null) {
            this.f58587i2 = new c();
        }
        if (!this.f58587i2.b(d.b("com/tplink/tpm5/component/account/login/view/RegionCodeConfirmFragment", "lambda$initView$0", new Object[]{view}))) {
            w3(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(String str, View view) {
        if (this.f58587i2 == null) {
            this.f58587i2 = new c();
        }
        if (!this.f58587i2.b(d.b("com/tplink/tpm5/component/account/login/view/RegionCodeConfirmFragment", "lambda$initView$1", new Object[]{view})) && y3(str)) {
            this.V1.y(RegionCode.fromSymbol(str));
            this.f58586b2.onDismiss();
            dismiss();
            sk.c.k().v(a.b.f59262a, a.C0470a.R4, new RegionAnalysisBean(str).toString());
        }
    }

    private void w3(String str) {
        AccountRegionChooseFragment accountRegionChooseFragment = new AccountRegionChooseFragment(RegionCode.fromSymbol(str), false);
        accountRegionChooseFragment.show(getChildFragmentManager(), AccountRegionChooseFragment.class.getName());
        accountRegionChooseFragment.H3(new j3(this));
    }

    private void x3(String str) {
        ((sn) this.Y).f85321e.setText(getString(R.string.confirm_region_note, getString(R.string.m6_automation_add_new_task_trigger_complete_security_title)));
        ((sn) this.Y).f85320d.setTitleText(getString(y3(str) ? RegionCode.fromSymbol(str).getResId() : R.string.create_id_select_region));
        ((sn) this.Y).f85320d.setEnabled(y3(str));
        ((sn) this.Y).f85318b.setEnabled(y3(str));
        Drawable b10 = e.a.b(requireContext(), R.drawable.svg_region);
        if (b10 != null) {
            b10.setTint(ContextCompat.getColor(requireContext(), y3(str) ? R.color.tpds_color_text_color_primary : R.color.tpds_color_text_color_secondary));
            ((sn) this.Y).f85320d.setStartIcon(b10);
        }
        ((sn) this.Y).f85320d.setOnClickListener(new k3(this, str));
        ((sn) this.Y).f85318b.setOnClickListener(new l3(this, str));
    }

    private boolean y3(String str) {
        return !TextUtils.isEmpty(str) && RegionCode.fromSymbol(str) != null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(RegionCode regionCode) {
        x3(y3(regionCode.getRegionCode()) ? regionCode.getRegionCode() : "");
    }

    public void C3(a aVar) {
        this.f58586b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_region_locale));
        r2(Boolean.FALSE);
        setCancelable(false);
        a2(false);
        R1(false);
        S1(Integer.valueOf(R.layout.sheet_confirm_region));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (o) new w0(this).a(o.class);
        x3(ExtensionsKt.m(requireContext()));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public sn G2(@NonNull View view, @Nullable Bundle bundle) {
        return sn.a(view);
    }
}
