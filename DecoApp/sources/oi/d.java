package oi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import java.util.List;
import ld.b;
import sb.c;

public class d extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f67515a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f67516b;

    /* renamed from: c  reason: collision with root package name */
    private final GenericDevice f67517c;

    /* renamed from: d  reason: collision with root package name */
    private final DevicePortItem f67518d;

    /* renamed from: e  reason: collision with root package name */
    private a f67519e;

    /* renamed from: f  reason: collision with root package name */
    private c f67520f;

    public interface a {
        void a(View view, boolean z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0061, code lost:
        if (r4 != null) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d(com.tplink.apps.network.manager.model.GenericDevice r4, android.content.Context r5, java.util.List<java.lang.Integer> r6, com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r7) {
        /*
            r3 = this;
            r3.<init>()
            r3.f67515a = r5
            r3.f67516b = r6
            r3.f67517c = r4
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r5 = new com.tplink.tpm5.component.more.vlan.bean.DevicePortItem
            com.tplink.apps.network.manager.model.GenericDevice r0 = r7.getDevice()
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port r1 = r7.getPort()
            r5.<init>((com.tplink.apps.network.manager.model.GenericDevice) r0, (com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean.Port) r1)
            r3.f67518d = r5
            int r0 = r7.getIndex()
            r5.setIndex(r0)
            if (r6 == 0) goto L_0x0081
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L_0x0081
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port r0 = r5.getPort()
            if (r0 != 0) goto L_0x0081
            r0 = 0
            if (r4 == 0) goto L_0x003e
            java.util.List r1 = ld.b.n(r4)
            java.lang.Object r2 = r6.get(r0)
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L_0x0081
        L_0x003e:
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port r1 = new com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port
            r1.<init>()
            if (r4 == 0) goto L_0x005e
            com.tplink.apps.network.manager.model.GenericDevice r2 = r7.getDevice()
            if (r2 == 0) goto L_0x005e
            java.lang.String r2 = r4.getDeviceId()
            com.tplink.apps.network.manager.model.GenericDevice r7 = r7.getDevice()
            java.lang.String r7 = r7.getDeviceId()
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L_0x005e
            goto L_0x0063
        L_0x005e:
            r5.setDevice(r4)
            if (r4 == 0) goto L_0x006a
        L_0x0063:
            java.lang.String r4 = r4.getDeviceId()
            r1.setDeviceId(r4)
        L_0x006a:
            java.lang.Object r4 = r6.get(r0)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r1.setPortId(r4)
            int r4 = r5.getIndex()
            r1.setIndex(r4)
            r5.setPort(r1)
        L_0x0081:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oi.d.<init>(com.tplink.apps.network.manager.model.GenericDevice, android.content.Context, java.util.List, com.tplink.tpm5.component.more.vlan.bean.DevicePortItem):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(e eVar, int i10, View view) {
        a aVar;
        if (this.f67520f == null) {
            this.f67520f = new c();
        }
        if (!this.f67520f.b(sb.d.b("com/tplink/tpm5/component/more/vlan/adapter/IPTVPortSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            eVar.T().setTag(this.f67518d);
            if (eVar.T().I()) {
                k(-1, this.f67517c);
                aVar = this.f67519e;
                if (aVar == null) {
                    return;
                }
            } else if (this.f67518d.getDeviceComboBean() == null || i10 != this.f67518d.getDeviceComboBean().getIndex()) {
                k(i10, this.f67517c);
                aVar = this.f67519e;
                if (aVar == null) {
                    return;
                }
            } else {
                a aVar2 = this.f67519e;
                if (aVar2 != null) {
                    aVar2.a(view, true);
                    return;
                }
                return;
            }
            aVar.a(view, false);
        }
    }

    public DevicePortItem f() {
        return this.f67518d;
    }

    public boolean g() {
        DevicePortItem devicePortItem = this.f67518d;
        return (devicePortItem == null || devicePortItem.getPort() == null || this.f67518d.getDeviceComboBean() == null || this.f67518d.getPort().getPortId() != this.f67518d.getDeviceComboBean().getIndex()) ? false : true;
    }

    public int getItemCount() {
        List<Integer> list = this.f67516b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        TextView textView;
        String str;
        int intValue = this.f67516b.get(i10).intValue();
        boolean z10 = true;
        int i11 = intValue + 1;
        eVar.T().getTitle().setText(this.f67515a.getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i11)}));
        eVar.T().K(i10 + 1 != getItemCount());
        DevicePortItem devicePortItem = this.f67518d;
        if (devicePortItem != null) {
            if (devicePortItem.getDeviceComboBean() == null || intValue != this.f67518d.getDeviceComboBean().getIndex()) {
                textView = eVar.T().getTitle();
                str = this.f67515a.getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i11)});
            } else {
                textView = eVar.T().getTitle();
                str = String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{this.f67515a.getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i11)}), this.f67515a.getString(R.string.iptv_port_combo_port)});
            }
            textView.setText(str);
            GenericDevice genericDevice = this.f67517c;
            if (genericDevice == null || !b.n(genericDevice).contains(Integer.valueOf(intValue))) {
                eVar.T().setContentText((String) null);
                eVar.T().setEnabled(true);
                eVar.T().getActionRadio().setEnabled(true);
                TPTwoLineItemView T = eVar.T();
                if (this.f67518d.getPort() == null || intValue != this.f67518d.getPort().getPortId() || this.f67517c == null || this.f67518d.getDevice() == null || !this.f67517c.getDeviceId().equals(this.f67518d.getDevice().getDeviceId())) {
                    z10 = false;
                }
                T.setActionChecked(z10);
            } else {
                eVar.T().setContentText((int) R.string.advanced_iptv_ethernet_backhaul);
                eVar.T().setEnabled(false);
                eVar.T().getActionRadio().setEnabled(false);
                eVar.T().setActionChecked(false);
            }
            eVar.T().setOnClickListener(new c(this, eVar, intValue));
            eVar.T().getActionRadio().setClickable(false);
        }
    }

    @NonNull
    /* renamed from: j */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void k(int i10, GenericDevice genericDevice) {
        DevicePortItem devicePortItem = this.f67518d;
        if (devicePortItem != null) {
            devicePortItem.setDevice(genericDevice);
            if (-1 == i10) {
                this.f67518d.setPort((IPTVPortBean.Port) null);
                this.f67518d.setPortIds((List<Integer>) null);
            } else if (this.f67518d.getPort() == null) {
                IPTVPortBean.Port port = new IPTVPortBean.Port();
                if (genericDevice != null) {
                    port.setDeviceId(genericDevice.getDeviceId());
                }
                port.setPortId(i10);
                port.setIndex(this.f67518d.getIndex());
                this.f67518d.setPort(port);
            } else {
                this.f67518d.getPort().setPortId(i10);
            }
        }
        notifyDataSetChanged();
    }

    public void l(a aVar) {
        this.f67519e = aVar;
    }
}
