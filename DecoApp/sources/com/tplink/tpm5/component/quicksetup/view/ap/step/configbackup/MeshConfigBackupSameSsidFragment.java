package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gk.qn;
import sb.c;
import sb.d;

public class MeshConfigBackupSameSsidFragment extends BaseMvvmModalSheet<qn> {
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f76657b2;

    public interface a {
        void a();
    }

    private void u3() {
        ((qn) this.Y).f84804b.setInProgress(false);
        ((qn) this.Y).f84804b.setEnabled(true);
        a aVar = this.V1;
        if (aVar != null) {
            aVar.a();
        }
        dismiss();
    }

    private void v3() {
        u3();
    }

    private void w3() {
        ((qn) this.Y).f84804b.setOnClickListener(new l(this));
        g.x(W0(), ((qn) this.Y).f84807e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(View view) {
        if (this.f76657b2 == null) {
            this.f76657b2 = new c();
        }
        if (!this.f76657b2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/configbackup/MeshConfigBackupSameSsidFragment", "lambda$initView$0", new Object[]{view}))) {
            v3();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.common_close));
        z2(true);
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_warning_ring_error));
        S1(Integer.valueOf(R.layout.sheet_config_backup_same_ssid));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        w3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public qn G2(@NonNull View view, @Nullable Bundle bundle) {
        return qn.a(view);
    }

    public void y3(a aVar) {
        this.V1 = aVar;
    }
}
