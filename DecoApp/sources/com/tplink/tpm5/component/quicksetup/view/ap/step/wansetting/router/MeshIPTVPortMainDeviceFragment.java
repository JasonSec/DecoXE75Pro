package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.network.device.view.x4;
import gk.cq;
import oi.d;

public class MeshIPTVPortMainDeviceFragment extends BaseMvvmModalSheet<cq> {
    private DevicePortItem V1;

    /* renamed from: b2  reason: collision with root package name */
    private DevicePortItem f77416b2;

    /* renamed from: i2  reason: collision with root package name */
    private d f77417i2;

    /* renamed from: v2  reason: collision with root package name */
    private a f77418v2;

    public interface a {
        void a(DevicePortItem devicePortItem);
    }

    private void u3() {
        DevicePortItem devicePortItem = this.V1;
        if (devicePortItem != null) {
            ((cq) this.Y).f81114b.setImageResource(x4.c(devicePortItem.getDevice() != null ? this.V1.getDevice().getDeviceModel() : null));
            if (this.f77416b2 == null) {
                this.f77416b2 = new DevicePortItem((GenericDevice) null, (IPTVPortBean.Port) null);
            }
            d dVar = new d(this.V1.getDevice(), getContext(), this.V1.getPortIds(), this.f77416b2);
            this.f77417i2 = dVar;
            dVar.setHasStableIds(true);
            ((cq) this.Y).f81115c.setItemAnimator((RecyclerView.ItemAnimator) null);
            ((cq) this.Y).f81115c.setAdapter(this.f77417i2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(TPModalBottomSheet tPModalBottomSheet) {
        if (this.f77418v2 != null) {
            d dVar = this.f77417i2;
            if (dVar != null) {
                this.f77416b2 = dVar.f();
            }
            this.f77418v2.a(this.f77416b2);
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.port_select_title));
        o2(Integer.valueOf(R.string.common_done));
        V1(new i(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_iptv_port));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        u3();
        g.x(W0(), ((cq) this.Y).f81116d);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public cq G2(@NonNull View view, @Nullable Bundle bundle) {
        return cq.a(view);
    }

    public void w3(DevicePortItem devicePortItem) {
        this.V1 = devicePortItem;
    }

    public void x3(DevicePortItem devicePortItem) {
        this.f77416b2 = devicePortItem;
    }

    public void y3(a aVar) {
        this.f77418v2 = aVar;
    }
}
