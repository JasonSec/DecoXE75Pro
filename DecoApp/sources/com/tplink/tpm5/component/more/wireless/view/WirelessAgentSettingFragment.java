package com.tplink.tpm5.component.more.wireless.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.more.wireless.bean.WirelessBandCardBean;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import gk.ie;
import java.util.List;

public class WirelessAgentSettingFragment extends WirelessSettingFragment {
    private void C3(WirelessBandCardBean wirelessBandCardBean) {
        if (wirelessBandCardBean != null && wirelessBandCardBean.getHostBean() != null) {
            WirelessHostBean hostBean = wirelessBandCardBean.getHostBean();
            List<Integer> bands = wirelessBandCardBean.getBands();
            boolean z10 = true;
            if (bands.contains(4) || bands.contains(5)) {
                this.f71218x = 3;
            } else {
                this.f71218x = 1;
            }
            u3(false);
            ((ie) this.f21616j).f82672g.setEnabled(true);
            ((ie) this.f21616j).f82672g.getTitle().setEnabled(true);
            ((ie) this.f21616j).f82679n.setVisibility(8);
            if (this.f71218x == 1) {
                this.f71219y.setEnable2G4(Boolean.valueOf(bands.contains(1)));
                this.f71219y.setEnable5G1(Boolean.valueOf(bands.contains(2)));
                this.f71219y.setEnable5G2(Boolean.valueOf(bands.contains(3)));
            }
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean = this.f71219y;
            if (hostBean == null || !hostBean.isEnableHideSSID()) {
                z10 = false;
            }
            wirelessSettingAdvancedBean.setHideSSID(z10);
            c3(hostBean);
            ((ie) this.f21616j).f82671f.setVisibility(8);
            ((ie) this.f21616j).f82674i.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public boolean f2() {
        return false;
    }

    public boolean m() {
        requireActivity().finish();
        return true;
    }

    /* access modifiers changed from: protected */
    public void o3() {
        if (getArguments() != null) {
            C3((WirelessBandCardBean) getArguments().getSerializable("bandBean"));
        }
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        this.f71210p.setVisible(false);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m();
        return true;
    }
}
