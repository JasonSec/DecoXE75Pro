package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceEthPortInfo;
import com.tplink.libtpnetwork.mesh.repository.bo.device.EthPortStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.device.EthPortType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.Cif;
import java.util.ArrayList;
import java.util.List;

public class p extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DeviceEthPortInfo.EthPortInfoBean> f73255a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f73256b;

    static class a extends RecyclerView.a0 {
        Cif I;

        public a(Cif ifVar) {
            super(ifVar.getRoot());
            this.I = ifVar;
        }
    }

    public p(Context context, List<DeviceEthPortInfo.EthPortInfoBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f73255a = arrayList;
        this.f73256b = context;
        arrayList.addAll(list);
    }

    private String e(String str) {
        Context context;
        int i10;
        if ("unplugged".equals(str)) {
            context = this.f73256b;
            i10 = R.string.device_eth_port_status_unplugged;
        } else {
            context = this.f73256b;
            i10 = R.string.deco_device_status_no_internet;
        }
        return context.getString(i10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String f(java.lang.String r5) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1425378829: goto L_0x0033;
                case 106905: goto L_0x0029;
                case 117476: goto L_0x001f;
                case 3239401: goto L_0x0015;
                case 3625376: goto L_0x000b;
                default: goto L_0x000a;
            }
        L_0x000a:
            goto L_0x003d
        L_0x000b:
            java.lang.String r0 = "voip"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = r2
            goto L_0x003e
        L_0x0015:
            java.lang.String r0 = "iptv"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = r1
            goto L_0x003e
        L_0x001f:
            java.lang.String r0 = "wan"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = 4
            goto L_0x003e
        L_0x0029:
            java.lang.String r0 = "lan"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = r3
            goto L_0x003e
        L_0x0033:
            java.lang.String r0 = "eth_bkhl"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = 0
            goto L_0x003e
        L_0x003d:
            r5 = -1
        L_0x003e:
            if (r5 == 0) goto L_0x0062
            if (r5 == r3) goto L_0x005c
            if (r5 == r2) goto L_0x0056
            if (r5 == r1) goto L_0x0050
            android.content.Context r5 = r4.f73256b
            r0 = 2131953633(0x7f1307e1, float:1.9543743E38)
        L_0x004b:
            java.lang.String r5 = r5.getString(r0)
            return r5
        L_0x0050:
            android.content.Context r5 = r4.f73256b
            r0 = 2131953630(0x7f1307de, float:1.9543736E38)
            goto L_0x004b
        L_0x0056:
            android.content.Context r5 = r4.f73256b
            r0 = 2131953632(0x7f1307e0, float:1.954374E38)
            goto L_0x004b
        L_0x005c:
            android.content.Context r5 = r4.f73256b
            r0 = 2131953631(0x7f1307df, float:1.9543738E38)
            goto L_0x004b
        L_0x0062:
            android.content.Context r5 = r4.f73256b
            r0 = 2131953629(0x7f1307dd, float:1.9543734E38)
            goto L_0x004b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.p.f(java.lang.String):java.lang.String");
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TextView textView;
        String str;
        TPTextViewDrawable tPTextViewDrawable;
        String str2;
        TextView textView2;
        a aVar2 = aVar;
        int i11 = i10;
        Cif ifVar = aVar2.I;
        DeviceEthPortInfo.EthPortInfoBean ethPortInfoBean = this.f73255a.get(i11);
        ArrayList<DeviceEthPortInfo.EthPortStatusBean> arrayList = new ArrayList<>();
        String str3 = "";
        for (DeviceEthPortInfo.EthPortStatusBean next : ethPortInfoBean.getPortsStatusList()) {
            if (!EthPortStatus.WELL.equals(next.getPortStatus())) {
                arrayList.add(next);
            }
            if ("wan".equals(next.getPortType()) || EthPortType.ETHERNET_BACKHAUL.equals(next.getPortType()) || "lan".equals(next.getPortType())) {
                str3 = next.getPortType();
            }
        }
        if (arrayList.size() <= 0) {
            ifVar.f82686c.setVisibility(0);
            ifVar.f82688e.setVisibility(8);
            ifVar.f82699p.setVisibility(8);
            ifVar.f82698o.setVisibility(8);
            ifVar.f82691h.setVisibility(8);
            ifVar.f82690g.setVisibility(8);
            ifVar.f82689f.setVisibility(8);
            if (ethPortInfoBean.getPortSpeed() != null) {
                tPTextViewDrawable = ifVar.f82696m;
                str = this.f73256b.getString(R.string.device_eth_port_speed_suffix, new Object[]{String.format("%.1f", new Object[]{Float.valueOf(ethPortInfoBean.getPortSpeed().floatValue() / 1000.0f)})});
            } else {
                tPTextViewDrawable = ifVar.f82696m;
                Context context = this.f73256b;
                str = context.getString(R.string.device_eth_port_speed_suffix, new Object[]{context.getString(R.string.common_no_info)});
            }
            tPTextViewDrawable.setText(str);
            if (ethPortInfoBean.getBitErrorRate() != null) {
                textView2 = ifVar.f82686c;
                str2 = this.f73256b.getString(R.string.device_eth_port_ber_prefix, new Object[]{String.format("%.1f", new Object[]{Float.valueOf(ethPortInfoBean.getBitErrorRate().floatValue() * 100.0f)})});
            } else {
                textView2 = ifVar.f82686c;
                Context context2 = this.f73256b;
                str2 = context2.getString(R.string.device_eth_port_ber_prefix, new Object[]{context2.getString(R.string.common_no_info)});
            }
            textView2.setText(str2);
            ifVar.f82697n.setText(f(str3));
        } else if (arrayList.size() == 1) {
            ifVar.f82686c.setVisibility(8);
            ifVar.f82688e.setVisibility(0);
            ifVar.f82699p.setVisibility(8);
            ifVar.f82698o.setVisibility(8);
            ifVar.f82691h.setVisibility(8);
            ifVar.f82690g.setVisibility(8);
            ifVar.f82689f.setVisibility(8);
            ifVar.f82696m.setText("");
            ifVar.f82697n.setText(f(((DeviceEthPortInfo.EthPortStatusBean) arrayList.get(0)).getPortType()));
            ifVar.f82692i.setText(e(((DeviceEthPortInfo.EthPortStatusBean) arrayList.get(0)).getPortStatus()));
        } else {
            ifVar.f82686c.setVisibility(8);
            ifVar.f82688e.setVisibility(8);
            ifVar.f82699p.setVisibility(8);
            ifVar.f82698o.setVisibility(8);
            ifVar.f82691h.setVisibility(8);
            ifVar.f82690g.setVisibility(8);
            ifVar.f82689f.setVisibility(8);
            ifVar.f82696m.setText("");
            for (DeviceEthPortInfo.EthPortStatusBean ethPortStatusBean : arrayList) {
                if ("wan".equals(ethPortStatusBean.getPortType())) {
                    ifVar.f82697n.setVisibility(0);
                    ifVar.f82697n.setText(R.string.device_eth_port_type_wan);
                    ifVar.f82691h.setVisibility(0);
                    textView = ifVar.f82695l;
                } else if ("voip".equals(ethPortStatusBean.getPortType())) {
                    ifVar.f82699p.setVisibility(0);
                    ifVar.f82699p.setText(R.string.device_eth_port_type_voip);
                    ifVar.f82690g.setVisibility(0);
                    textView = ifVar.f82694k;
                } else if ("iptv".equals(ethPortStatusBean.getPortType())) {
                    ifVar.f82698o.setVisibility(0);
                    ifVar.f82698o.setText(R.string.device_eth_port_type_iptv);
                    ifVar.f82689f.setVisibility(0);
                    textView = ifVar.f82693j;
                }
                textView.setText(e(ethPortStatusBean.getPortStatus()));
            }
        }
        ifVar.f82696m.setStepNumber(ethPortInfoBean.getPort() + 1);
        if (i11 == getItemCount() - 1) {
            ifVar.f82687d.setVisibility(4);
        }
        ExtensionsKt.U(aVar2, i11, getItemCount(), 0);
    }

    public int getItemCount() {
        return this.f73255a.size();
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(Cif.d(LayoutInflater.from(this.f73256b), viewGroup, false));
    }

    public void i(List<DeviceEthPortInfo.EthPortInfoBean> list) {
        this.f73255a.clear();
        this.f73255a.addAll(list);
        notifyDataSetChanged();
    }
}
