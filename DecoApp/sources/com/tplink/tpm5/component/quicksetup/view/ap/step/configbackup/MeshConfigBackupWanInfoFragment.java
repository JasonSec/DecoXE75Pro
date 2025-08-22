package com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wan.b;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import gk.rn;

public class MeshConfigBackupWanInfoFragment extends BaseMvvmModalSheet<rn> {

    /* renamed from: b2  reason: collision with root package name */
    public static final String f76671b2 = "ipv4_wan_bean";
    private IPv4WanBean V1;

    private void u3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.V1 = (IPv4WanBean) arguments.getSerializable(f76671b2);
        }
    }

    private void v3() {
        IPv4WanBean iPv4WanBean = this.V1;
        if (iPv4WanBean != null) {
            ((rn) this.Y).f85052c.setContentText(b.e(iPv4WanBean.getWanConnectType()));
            IPInfoBean ipInfoBean = this.V1.getIpInfoBean();
            String str = "";
            if (ipInfoBean == null) {
                ((rn) this.Y).f85053d.f86215d.setText(str);
                ((rn) this.Y).f85053d.f86217f.setText(str);
                ((rn) this.Y).f85053d.f86213b.setText(str);
                ((rn) this.Y).f85053d.f86214c.setText(str);
                ((rn) this.Y).f85053d.f86216e.setText(str);
                return;
            }
            ((rn) this.Y).f85053d.f86215d.setText(ipInfoBean.getIp() == null ? str : ipInfoBean.getIp());
            ((rn) this.Y).f85053d.f86217f.setText(ipInfoBean.getMask() == null ? str : ipInfoBean.getMask());
            ((rn) this.Y).f85053d.f86213b.setText(ipInfoBean.getGateway() == null ? str : ipInfoBean.getGateway());
            ((rn) this.Y).f85053d.f86214c.setText(ipInfoBean.getPrimaryDNS() == null ? str : ipInfoBean.getPrimaryDNS());
            TPTextField tPTextField = ((rn) this.Y).f85053d.f86216e;
            if (ipInfoBean.getSecondaryDNS() != null) {
                str = ipInfoBean.getSecondaryDNS();
            }
            tPTextField.setText(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    @NonNull
    public static MeshConfigBackupWanInfoFragment x3(IPv4WanBean iPv4WanBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f76671b2, iPv4WanBean);
        MeshConfigBackupWanInfoFragment meshConfigBackupWanInfoFragment = new MeshConfigBackupWanInfoFragment();
        meshConfigBackupWanInfoFragment.setArguments(bundle);
        return meshConfigBackupWanInfoFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        S1(Integer.valueOf(R.layout.sheet_config_backup_wan_info));
        b2(new b0(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        u3();
        v3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public rn G2(@NonNull View view, @Nullable Bundle bundle) {
        return rn.a(view);
    }
}
