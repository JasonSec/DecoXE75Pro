package oi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import e.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class b extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f67507a;

    /* renamed from: b  reason: collision with root package name */
    private GenericDevice f67508b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f67509c;

    /* renamed from: d  reason: collision with root package name */
    private final List<DevicePortItem> f67510d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f67511e;

    public b(Context context, List<DevicePortItem> list, GenericDevice genericDevice) {
        this.f67507a = context;
        this.f67508b = genericDevice;
        for (DevicePortItem next : list) {
            if (next.getDevice().isMasterDevice() && !ld.b.s0(next.getDevice())) {
                this.f67509c = true;
            }
            this.f67510d.add(next);
        }
        Collections.sort(this.f67510d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f(d dVar) {
        return g.s(dVar.T().getTitle().getText().toString(), dVar.T().getLabel().getText().toString(), dVar.T().getContent().getText().toString(), this.f67507a.getString(R.string.mp_report_mac_address, new Object[]{dVar.T().getDetail().getText().toString().replace("-", "")}), dVar.T().getTag().getText().toString());
    }

    private void i(d dVar, GenericDevice genericDevice) {
        if (genericDevice == null || !ld.b.l0(genericDevice)) {
            dVar.T().getLabel().setVisibility(8);
            return;
        }
        dVar.T().getLabel().setVisibility(0);
        dVar.T().getLabel().setText(R.string.common_main_deco);
        dVar.T().getLabel().setTextColor(nk.b.o(this.f67507a));
        dVar.T().getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
    }

    private void j(d dVar, GenericDevice genericDevice) {
        TextView textView;
        int i10;
        int i11;
        Context context;
        String str;
        if (genericDevice == null || !genericDevice.isMasterDevice()) {
            if (genericDevice == null || !ld.b.F0(genericDevice)) {
                if (genericDevice != null && !ld.b.q0(genericDevice)) {
                    dVar.T().getContent().setTextColor(a.a(this.f67507a, R.color.tpds_red));
                    textView = dVar.T().getContent();
                    i10 = R.string.deco_device_status_re_disconnected;
                } else if (genericDevice == null || !ld.b.s0(genericDevice)) {
                    dVar.T().getContent().setTextColor(a.a(this.f67507a, R.color.tpds_red));
                    boolean z10 = this.f67509c;
                    textView = dVar.T().getContent();
                    if (!z10) {
                        i10 = R.string.common_offline;
                    }
                    textView.setText(R.string.deco_device_status_no_internet);
                } else if (!this.f67509c) {
                    dVar.T().getContent().setTextColor(a.a(this.f67507a, R.color.tpds_text_color_primary));
                    dVar.T().getContent().setText(R.string.common_online);
                    return;
                }
                textView.setText(i10);
                return;
            }
        } else if (ld.b.s0(genericDevice) && !ld.b.F0(genericDevice)) {
            dVar.T().getContent().setTextColor(a.a(this.f67507a, R.color.tpds_text_color_primary));
            if (EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE == ld.b.t(genericDevice)) {
                context = this.f67507a;
                i11 = R.string.common_3g_4g;
            } else {
                context = this.f67507a;
                i11 = R.string.common_4g_5g;
            }
            String string = context.getString(i11);
            TextView content = dVar.T().getContent();
            if (ld.b.t0(genericDevice)) {
                Context context2 = this.f67507a;
                str = context2.getString(R.string.common_brackets_placeholder_format, new Object[]{context2.getString(R.string.common_online), string});
            } else {
                str = dVar.T().getContext().getString(R.string.common_online);
            }
            content.setText(str);
            return;
        }
        dVar.T().getContent().setTextColor(a.a(this.f67507a, R.color.tpds_red));
        textView = dVar.T().getContent();
        textView.setText(R.string.deco_device_status_no_internet);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0094  */
    /* renamed from: g */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull com.tplink.design.list.d r7, int r8) {
        /*
            r6 = this;
            java.util.List<com.tplink.tpm5.component.more.vlan.bean.DevicePortItem> r0 = r6.f67510d
            java.lang.Object r0 = r0.get(r8)
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r0 = (com.tplink.tpm5.component.more.vlan.bean.DevicePortItem) r0
            com.tplink.design.list.TPThreeLineItemView r1 = r7.T()
            r1.setTag(r0)
            com.tplink.design.list.TPThreeLineItemView r1 = r7.T()
            r2 = 1
            int r8 = r8 + r2
            int r3 = r6.getItemCount()
            r4 = 0
            if (r8 == r3) goto L_0x001e
            r8 = r2
            goto L_0x001f
        L_0x001e:
            r8 = r4
        L_0x001f:
            r1.K(r8)
            com.tplink.design.list.TPThreeLineItemView r8 = r7.T()
            android.view.View$OnClickListener r1 = r6.f67511e
            r8.setOnClickListener(r1)
            com.tplink.design.list.TPThreeLineItemView r8 = r7.T()
            android.widget.ImageView r8 = r8.getStartIcon()
            r8.setVisibility(r4)
            com.tplink.apps.network.manager.model.GenericDevice r8 = r0.getDevice()
            r6.j(r7, r8)
            r6.i(r7, r8)
            com.tplink.apps.network.manager.model.GenericDevice r1 = r6.f67508b
            r3 = 0
            if (r1 == 0) goto L_0x0084
            if (r8 == 0) goto L_0x0084
            java.lang.String r1 = r1.getDeviceId()
            java.lang.String r5 = r8.getDeviceId()
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x0084
            com.tplink.design.list.TPThreeLineItemView r1 = r7.T()
            r1.setActionChecked(r2)
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port r1 = r0.getPort()
            if (r1 == 0) goto L_0x008b
            com.tplink.design.list.TPThreeLineItemView r1 = r7.T()
            android.content.Context r3 = r6.f67507a
            java.lang.Object[] r5 = new java.lang.Object[r2]
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port r0 = r0.getPort()
            int r0 = r0.getPortId()
            int r0 = r0 + r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5[r4] = r0
            r0 = 2131954448(0x7f130b10, float:1.9545396E38)
            java.lang.String r0 = r3.getString(r0, r5)
            r1.setTagText((java.lang.String) r0)
            goto L_0x0092
        L_0x0084:
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            r0.setActionChecked(r4)
        L_0x008b:
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            r0.setTagText((java.lang.String) r3)
        L_0x0092:
            if (r8 == 0) goto L_0x00c9
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.TextView r0 = r0.getTitle()
            java.lang.String r1 = r8.getDeviceNickname()
            r0.setText(r1)
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.TextView r0 = r0.getDetail()
            java.lang.String r1 = r8.getDeviceMac()
            r0.setText(r1)
            java.lang.String r8 = r8.getDeviceModel()
            com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r8 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromCloudModelOrDefault(r8)
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.ImageView r0 = r0.getStartIcon()
            int r8 = r8.getCategoryImageResource()
            r0.setImageResource(r8)
        L_0x00c9:
            com.tplink.design.list.TPThreeLineItemView r8 = r7.T()
            com.tplink.design.util.accessibility.d r8 = com.tplink.design.util.accessibility.g.g(r8)
            oi.a r0 = new oi.a
            r0.<init>(r6, r7)
            r8.r(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oi.b.onBindViewHolder(com.tplink.design.list.d, int):void");
    }

    public int getItemCount() {
        return this.f67510d.size();
    }

    @NonNull
    /* renamed from: h */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        d S = d.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f67511e = onClickListener;
    }

    public void l(List<DevicePortItem> list, GenericDevice genericDevice) {
        this.f67510d.clear();
        this.f67509c = false;
        this.f67508b = genericDevice;
        for (DevicePortItem next : list) {
            if (next.getDevice().isMasterDevice() && !ld.b.s0(next.getDevice())) {
                this.f67509c = true;
            }
            this.f67510d.add(next);
        }
        Collections.sort(this.f67510d);
        notifyDataSetChanged();
    }
}
