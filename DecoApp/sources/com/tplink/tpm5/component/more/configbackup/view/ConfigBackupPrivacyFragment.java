package com.tplink.tpm5.component.more.configbackup.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import gk.pn;
import sb.c;
import sb.d;
import sg.x;

public class ConfigBackupPrivacyFragment extends BaseMvvmModalSheet<pn> {
    private boolean V1 = false;

    /* renamed from: b2  reason: collision with root package name */
    private x f61931b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f61932i2;

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(TPModalBottomSheet tPModalBottomSheet) {
        this.f61931b2.r0(false);
        this.V1 = true;
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f61932i2 == null) {
            this.f61932i2 = new c();
        }
        if (!this.f61932i2.b(d.b("com/tplink/tpm5/component/more/configbackup/view/ConfigBackupPrivacyFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            this.f61931b2.r0(true);
            this.V1 = true;
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.svg_config_backup_privacy));
        S1(Integer.valueOf(R.layout.sheet_config_backup_privacy));
        V1(new o(this));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (!this.V1) {
            this.f61931b2.r0(false);
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f61931b2 = (x) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(x.class);
        ((pn) this.Y).f84499b.setOnClickListener(new p(this));
        g.x(W0(), ((pn) this.Y).f84501d);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public pn G2(@NonNull View view, @Nullable Bundle bundle) {
        return pn.a(view);
    }
}
