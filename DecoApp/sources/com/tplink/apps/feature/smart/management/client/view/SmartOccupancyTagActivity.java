package com.tplink.apps.feature.smart.management.client.view;

import android.view.View;
import android.widget.TextView;
import com.tplink.apps.data.iot.client.model.base.IotOccupancyTagBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import dagger.hilt.android.AndroidEntryPoint;
import sb.c;
import sb.d;
import v8.g;
import v8.i0;

@AndroidEntryPoint
public class SmartOccupancyTagActivity extends m {
    private c V1;

    /* renamed from: x1  reason: collision with root package name */
    private i0 f40241x1;

    /* renamed from: y1  reason: collision with root package name */
    private IotOccupancyTagBean f40242y1;

    private void L2() {
        if (s2() instanceof IotOccupancyTagBean) {
            this.f40242y1 = (IotOccupancyTagBean) s2();
        }
    }

    private void M2() {
        F2();
        O2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartOccupancyTagActivity", "lambda$setListener$0", new Object[]{view}))) {
            v2();
        }
    }

    private void O2() {
        this.f40241x1.f52297b.setOnClickListener(new g3(this));
    }

    private void P2() {
        int i10;
        TextView textView;
        if (this.f40242y1 == null || !z2() || this.f40242y1.getDetail() == null) {
            ((g) this.J).getRoot().setBackgroundResource(0);
            this.f40241x1.f52298c.setImageResource(c.g.mp_iot_ill_smart_occupancy_tag_off);
            textView = this.f40241x1.f52299d;
            i10 = c.k.common_offline;
        } else if (this.f40242y1.is_arrival()) {
            ((g) this.J).getRoot().setBackgroundResource(c.d.mp_iot_bitmap_smart_client_common_bg);
            this.f40241x1.f52298c.setImageResource(c.g.mp_iot_ill_smart_occupancy_tag_on);
            textView = this.f40241x1.f52299d;
            i10 = c.h.mp_iot_smart_device_occupancy_tag_at_home;
        } else {
            ((g) this.J).getRoot().setBackgroundResource(0);
            this.f40241x1.f52298c.setImageResource(c.g.mp_iot_ill_smart_occupancy_tag_off);
            textView = this.f40241x1.f52299d;
            i10 = c.h.mp_iot_smart_device_occupancy_tag_leave_home;
        }
        textView.setText(getString(i10));
    }

    /* access modifiers changed from: protected */
    public void F2() {
        L2();
        P2();
    }

    /* access modifiers changed from: protected */
    public int q2() {
        return c.f.mp_iot_layout_smart_client_detail_occupancy_tag;
    }

    /* access modifiers changed from: protected */
    public void y2() {
        this.f40241x1 = i0.a(p2());
        M2();
    }
}
