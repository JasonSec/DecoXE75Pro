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
import com.tplink.design.dialog.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.ConfigBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import gk.fo;
import sb.c;
import sb.d;
import sg.x;

public class DeleteNetworkBackupFragment extends BaseMvvmModalSheet<fo> {
    private x V1;

    /* renamed from: b2  reason: collision with root package name */
    private a f61933b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f61934i2;

    public interface a {
        void a(boolean z10);

        void onDismiss();
    }

    /* access modifiers changed from: private */
    public void A3(Boolean bool) {
        if (bool != null && !Boolean.TRUE.equals(bool)) {
            I3();
        }
    }

    /* access modifiers changed from: private */
    public void B3(Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                this.V1.v0(true);
                this.V1.A(false);
                return;
            }
            L3();
        }
    }

    private void C3() {
        ((fo) this.Y).f81927b.setOnClickListener(new v(this));
        ((fo) this.Y).f81931f.setOnClickListener(new w(this));
        g.x(W0(), ((fo) this.Y).f81930e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.f61934i2 == null) {
            this.f61934i2 = new c();
        }
        if (!this.f61934i2.b(d.b("com/tplink/tpm5/component/more/configbackup/view/DeleteNetworkBackupFragment", "lambda$initView$2", new Object[]{view}))) {
            this.V1.P();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f61934i2 == null) {
            this.f61934i2 = new c();
        }
        if (!this.f61934i2.b(d.b("com/tplink/tpm5/component/more/configbackup/view/DeleteNetworkBackupFragment", "lambda$initView$3", new Object[]{view}))) {
            a aVar = this.f61933b2;
            if (aVar != null) {
                aVar.a(true);
            }
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(DialogInterface dialogInterface) {
        M3();
    }

    private void I3() {
        new ConfigBackupPrivacyFragment().show(getChildFragmentManager(), ConfigBackupPrivacyFragment.class.getName());
    }

    private void J3() {
        ((fo) this.Y).f81927b.setInProgress(false);
        ((fo) this.Y).f81927b.setEnabled(true);
        ((fo) this.Y).f81931f.setEnabled(true);
        ((fo) this.Y).f81928c.setVisibility(0);
        ((fo) this.Y).f81927b.setDefaultText((int) R.string.config_backup_device_delete_retry_action);
        ((fo) this.Y).f81930e.setText(R.string.config_backup_device_fail_title);
        ((fo) this.Y).f81929d.setText(R.string.config_backup_device_fail_content);
    }

    private void K3() {
        ((fo) this.Y).f81927b.setInProgress(true);
        ((fo) this.Y).f81927b.setEnabled(false);
        ((fo) this.Y).f81931f.setEnabled(false);
        ((fo) this.Y).f81928c.setVisibility(4);
        ((fo) this.Y).f81927b.setDefaultText((CharSequence) null);
        ((fo) this.Y).f81930e.setText(R.string.config_backup_device_title);
        ((fo) this.Y).f81929d.setText(R.string.config_backup_device_content);
    }

    private void L3() {
        ((fo) this.Y).f81927b.setInProgress(false);
        ((fo) this.Y).f81927b.setEnabled(true);
        ((fo) this.Y).f81931f.setEnabled(true);
        ((fo) this.Y).f81928c.setVisibility(4);
        ((fo) this.Y).f81927b.setDefaultText((int) R.string.config_backup_device_delete_backup_action);
        ((fo) this.Y).f81930e.setText(R.string.config_backup_device_title);
        ((fo) this.Y).f81929d.setText(R.string.config_backup_device_content);
    }

    private void M3() {
        ((fo) this.Y).f81927b.setDefaultText((CharSequence) null);
        ((fo) this.Y).f81927b.setEnabled(false);
        ((fo) this.Y).f81931f.setEnabled(false);
        ((fo) this.Y).f81928c.setVisibility(4);
        ((fo) this.Y).f81930e.setText(R.string.config_backup_device_title);
        ((fo) this.Y).f81929d.setText(R.string.config_backup_device_content);
        a aVar = this.f61933b2;
        if (aVar != null) {
            aVar.a(false);
        }
        p.t().G0(this.V1.R(), ConfigBackupAnalysisBean.ConfigBackupEntry.DELETE_NETWORK);
        dismiss();
    }

    /* access modifiers changed from: private */
    public void N3(Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            if (intValue == 0) {
                L3();
            } else if (intValue == 1) {
                K3();
            } else if (intValue == 2) {
                J3();
            } else if (intValue == 3 || intValue == 4) {
                androidx.appcompat.app.c t10 = b.t(requireContext(), Integer.valueOf(R.string.config_backup_success_toast));
                if (t10 != null) {
                    t10.setOnDismissListener(new q(this));
                } else {
                    M3();
                }
            }
        }
    }

    public void H3(a aVar) {
        this.f61933b2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_config_backup_cloud));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        R1(false);
        setCancelable(false);
        a2(false);
        S1(Integer.valueOf(R.layout.sheet_delete_config_backup));
        V1(new u(this));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        this.V1.s0();
        a aVar = this.f61933b2;
        if (aVar != null) {
            aVar.onDismiss();
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        x xVar = (x) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(x.class);
        this.V1 = xVar;
        xVar.J().j(getViewLifecycleOwner(), new r(this));
        this.V1.H().j(getViewLifecycleOwner(), new s(this));
        this.V1.O().j(getViewLifecycleOwner(), new t(this));
        C3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: z3 */
    public fo G2(@NonNull View view, @Nullable Bundle bundle) {
        return fo.a(view);
    }
}
