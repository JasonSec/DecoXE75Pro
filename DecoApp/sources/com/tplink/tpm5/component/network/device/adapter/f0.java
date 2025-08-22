package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.list.d;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.view.x4;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nk.b;
import sb.c;

public class f0 extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f73196a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeviceInfoItem> f73197b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f73198c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f73199d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f73200e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f73201f = false;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, String> f73202g = null;

    /* renamed from: h  reason: collision with root package name */
    private final DeviceTopologyHelper f73203h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, Boolean> f73204i;

    /* renamed from: j  reason: collision with root package name */
    private a f73205j;

    /* renamed from: k  reason: collision with root package name */
    private int f73206k;

    /* renamed from: l  reason: collision with root package name */
    private c f73207l;

    public interface a {
        void a(View view);

        void b(DeviceInfoItem deviceInfoItem);
    }

    public f0(Context context, List<DeviceInfoItem> list, boolean z10, Map<String, Boolean> map) {
        HashMap hashMap = new HashMap();
        this.f73204i = hashMap;
        this.f73205j = null;
        this.f73206k = -1;
        this.f73196a = context;
        this.f73199d = z10;
        this.f73203h = new DeviceTopologyHelper(context, (com.tplink.design.util.accessibility.c) null);
        if (map != null) {
            hashMap.clear();
            hashMap.putAll(map);
        }
        B(list);
    }

    private void B(List<DeviceInfoItem> list) {
        this.f73197b.clear();
        this.f73198c = false;
        for (DeviceInfoItem next : list) {
            if (next.isMasterDevice() && !next.isInetAvailable()) {
                this.f73198c = true;
            }
            this.f73197b.add(next);
        }
        Collections.sort(this.f73197b);
    }

    private void D(DeviceInfoItem deviceInfoItem, d dVar, boolean z10, int i10) {
        TextView tag;
        int i11;
        TextView tag2;
        int wirelessSignalLevelIcon;
        dVar.T().getTag().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(this.f73196a, 4.0f));
        if (z10) {
            int connectionTypeResId = deviceInfoItem.getConnectionTypeResId();
            if (connectionTypeResId != -1) {
                dVar.T().getTag().setVisibility(0);
                if (R.string.common_ethernet == connectionTypeResId) {
                    dVar.T().getTag().setText(connectionTypeResId);
                    tag = dVar.T().getTag();
                    i11 = R.drawable.svg_cable;
                } else if (R.string.common_plc == connectionTypeResId) {
                    dVar.T().getTag().setText(connectionTypeResId);
                    tag = dVar.T().getTag();
                    i11 = R.drawable.svg_connection_plc;
                } else {
                    if (R.string.connection_plc_wifi == connectionTypeResId) {
                        dVar.T().getTag().setText(connectionTypeResId);
                        tag2 = dVar.T().getTag();
                        wirelessSignalLevelIcon = deviceInfoItem.getPlcWirelessSignalLevelIcon(deviceInfoItem.getSignalLevel());
                    } else if (R.string.sub_page_iot_detail_connect_type_zigbee == connectionTypeResId) {
                        dVar.T().getTag().setText(connectionTypeResId);
                        tag = dVar.T().getTag();
                        i11 = R.drawable.svg_zigbee;
                    } else if (deviceInfoItem.getSignalLevel() != null) {
                        dVar.T().getTag().setText("");
                        tag2 = dVar.T().getTag();
                        wirelessSignalLevelIcon = deviceInfoItem.getWirelessSignalLevelIcon(deviceInfoItem.getSignalLevel());
                    } else {
                        dVar.T().getTag().setText("");
                        tag = dVar.T().getTag();
                        i11 = R.drawable.svg_network_wifi_strong;
                    }
                    tag2.setCompoundDrawablesRelativeWithIntrinsicBounds(wirelessSignalLevelIcon, 0, R.drawable.mp_svg_arrow_end, 0);
                    return;
                }
                tag.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, 0, R.drawable.mp_svg_arrow_end, 0);
            } else if (deviceInfoItem.isInetBackupOnline()) {
                dVar.T().getTag().setText(deviceInfoItem.getInternetErrorType() == EnumDeviceInternetErrorType.LTE_BACKUP_ONLINE ? R.string.common_3g_4g : R.string.common_4g_5g);
                dVar.T().getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_end, 0);
                dVar.T().getTag().setVisibility(0);
            } else {
                dVar.T().getTag().setVisibility(8);
            }
        } else {
            dVar.T().getTag().setText("");
            dVar.T().getTag().setVisibility(0);
            dVar.T().getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, R.drawable.mp_svg_arrow_end, 0);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004b, code lost:
        if (r3.f73198c != false) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int E(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x000a
            boolean r0 = r4.isBackupDevice()
            if (r0 == 0) goto L_0x000a
            r4 = 5
            goto L_0x004e
        L_0x000a:
            r0 = 3
            if (r4 == 0) goto L_0x0015
            boolean r1 = r4.isWanIPErrorWithISP()
            if (r1 == 0) goto L_0x0015
        L_0x0013:
            r4 = r0
            goto L_0x004e
        L_0x0015:
            r1 = 2
            if (r4 == 0) goto L_0x0020
            boolean r2 = r4.isGroupOffline()
            if (r2 == 0) goto L_0x0020
        L_0x001e:
            r4 = r1
            goto L_0x004e
        L_0x0020:
            if (r4 == 0) goto L_0x0049
            boolean r2 = r4.isInetAvailable()
            if (r2 == 0) goto L_0x0049
            boolean r1 = r3.f73198c
            if (r1 == 0) goto L_0x002d
            goto L_0x0013
        L_0x002d:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r0 = r4.getInternetErrorType()
            boolean r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.isNetworkStatusWeak(r0)
            if (r0 == 0) goto L_0x0039
            r4 = 1
            goto L_0x004e
        L_0x0039:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r4 = r4.getInternetErrorType()
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0047
            r4 = 4
            goto L_0x004e
        L_0x0047:
            r4 = 0
            goto L_0x004e
        L_0x0049:
            boolean r4 = r3.f73198c
            if (r4 == 0) goto L_0x001e
            goto L_0x0013
        L_0x004e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.f0.E(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem):int");
    }

    private void i(d dVar) {
        ConstraintLayout.b bVar = new ConstraintLayout.b(-2, -2);
        bVar.setMargins(0, -com.tplink.libtputility.platform.a.b(this.f73196a, 7.0f), 0, com.tplink.libtputility.platform.a.b(this.f73196a, 10.0f));
        bVar.f7599j = dVar.T().getDetail().getId();
        bVar.f7603l = 0;
        bVar.f7619t = dVar.T().getTitle().getId();
        TextView textView = new TextView(this.f73196a);
        int generateViewId = View.generateViewId();
        this.f73206k = generateViewId;
        textView.setId(generateViewId);
        textView.setLayoutParams(bVar);
        TextViewCompat.E(textView, 2132018654);
        textView.setText(R.string.common_unbound);
        textView.setVisibility(8);
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) dVar.T().getDetail().getLayoutParams();
        bVar2.f7601k = this.f73206k;
        bVar2.bottomMargin = com.tplink.libtputility.platform.a.b(this.f73196a, 10.0f);
        dVar.T().getDetail().setLayoutParams(bVar2);
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) dVar.T().getTitle().getLayoutParams();
        bVar3.topMargin = com.tplink.libtputility.platform.a.b(this.f73196a, 10.0f);
        dVar.T().getTitle().setLayoutParams(bVar3);
        dVar.T().addView(textView);
    }

    private Drawable j(DeviceInfoItem deviceInfoItem) {
        return x4.a(this.f73196a, deviceInfoItem);
    }

    /* access modifiers changed from: private */
    /* renamed from: k */
    public String n(d dVar, DeviceInfoItem deviceInfoItem) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(deviceInfoItem.getDisplayNickname());
        if (deviceInfoItem.isGatewayDeviceAndNotEasyMeshAgent()) {
            sb2.append(", ");
            sb2.append(this.f73196a.getString(R.string.device_topology_main_device));
            sb2.append(", ");
            sb2.append(this.f73196a.getString(R.string.dashboard_unable_connect_deco_title));
        }
        if (dVar.T().getContent().getVisibility() == 0) {
            if (deviceInfoItem.getClientNum() == 0) {
                str = this.f73196a.getString(R.string.network_client_empty);
            } else if (deviceInfoItem.getClientNum() == 1) {
                str = this.f73196a.getString(R.string.device_topology_device_connected_client, new Object[]{1});
            } else {
                str = this.f73196a.getString(R.string.device_topology_device_connected_clients, new Object[]{Integer.valueOf(deviceInfoItem.getClientNum())});
            }
            sb2.append(", ");
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    /* renamed from: l */
    public String o(d dVar, DeviceInfoItem deviceInfoItem, String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(deviceInfoItem.getDisplayNickname());
        if (deviceInfoItem.isGatewayDeviceAndNotEasyMeshAgent()) {
            sb2.append(", ");
            sb2.append(this.f73196a.getString(R.string.device_topology_main_device));
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(", ");
            sb2.append(str);
        }
        String p10 = this.f73203h.p(deviceInfoItem, this.f73197b, this.f73204i);
        if (!TextUtils.isEmpty(p10)) {
            sb2.append(", ");
            sb2.append(p10);
        }
        if (dVar.T().getContent().getVisibility() == 0) {
            if (deviceInfoItem.getClientNum() == 0) {
                str2 = this.f73196a.getString(R.string.network_client_empty);
            } else if (deviceInfoItem.getClientNum() == 1) {
                str2 = this.f73196a.getString(R.string.device_topology_device_connected_client, new Object[]{1});
            } else {
                str2 = this.f73196a.getString(R.string.device_topology_device_connected_clients, new Object[]{Integer.valueOf(deviceInfoItem.getClientNum())});
            }
            sb2.append(", ");
            sb2.append(str2);
        }
        if (dVar.T().getDetail().getVisibility() == 0) {
            String str3 = (String) dVar.T().getDetail().getTag();
            if (!TextUtils.isEmpty(str3)) {
                sb2.append(", ");
                sb2.append(str3);
            }
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(View view) {
        a aVar;
        if (this.f73207l == null) {
            this.f73207l = new c();
        }
        if (!this.f73207l.b(sb.d.b("com/tplink/tpm5/component/network/device/adapter/DevicesListAdapter", "lambda$onBindViewHolder$2", new Object[]{view})) && (aVar = this.f73205j) != null) {
            aVar.a(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(DeviceInfoItem deviceInfoItem, View view) {
        a aVar = this.f73205j;
        if (aVar != null) {
            aVar.b(deviceInfoItem);
        }
    }

    private void s(d dVar) {
        TextView textView = (TextView) dVar.T().findViewById(this.f73206k);
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x012c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void t(com.tplink.design.list.d r12, com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r13, int r14) {
        /*
            r11 = this;
            boolean r0 = r13.isDeviceDisconnected()
            r1 = 8388661(0x800035, float:1.1755018E-38)
            if (r0 == 0) goto L_0x005f
            boolean r14 = r13.isGatewayDeviceAndNotEasyMeshAgent()
            if (r14 == 0) goto L_0x0036
            tb.a r14 = new tb.a
            android.graphics.drawable.Drawable r0 = r11.j(r13)
            android.content.Context r2 = r11.f73196a
            r3 = 2131233793(0x7f080c01, float:1.8083734E38)
            android.graphics.drawable.Drawable r2 = e.a.b(r2, r3)
            android.content.Context r3 = r11.f73196a
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166134(0x7f0703b6, float:1.7946505E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r14.<init>(r0, r2, r3, r1)
            com.tplink.design.list.TPThreeLineItemView r0 = r12.T()
            r0.setStartIcon((android.graphics.drawable.Drawable) r14)
            goto L_0x004e
        L_0x0036:
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            android.graphics.drawable.Drawable r0 = r11.j(r13)
            r14.setStartIcon((android.graphics.drawable.Drawable) r0)
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            android.widget.TextView r14 = r14.getLabel()
            r0 = 8
            r14.setVisibility(r0)
        L_0x004e:
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            com.tplink.design.util.accessibility.d r14 = com.tplink.design.util.accessibility.g.g(r14)
            com.tplink.tpm5.component.network.device.adapter.b0 r0 = new com.tplink.tpm5.component.network.device.adapter.b0
            r0.<init>(r11, r12, r13)
        L_0x005b:
            r14.r(r0)
            return
        L_0x005f:
            r0 = 2131953705(0x7f130829, float:1.9543889E38)
            r2 = -1
            r3 = 2131953826(0x7f1308a2, float:1.9544134E38)
            r4 = 2131953670(0x7f130806, float:1.9543818E38)
            r5 = 2131234078(0x7f080d1e, float:1.8084312E38)
            r6 = 2131234097(0x7f080d31, float:1.808435E38)
            r7 = 2
            r8 = 0
            r9 = 1
            if (r14 == 0) goto L_0x0212
            if (r14 == r9) goto L_0x01b7
            r10 = 4
            if (r14 == r10) goto L_0x01b7
            r10 = 5
            if (r14 == r10) goto L_0x016a
            r0 = 2131953197(0x7f13062d, float:1.9542858E38)
            r2 = 3
            if (r14 != r2) goto L_0x00a2
            boolean r10 = r13.isGatewayDevice()
            if (r10 != 0) goto L_0x00a2
            com.tplink.design.list.TPThreeLineItemView r1 = r12.T()
            android.widget.ImageView r1 = r1.getStartIcon()
            android.graphics.drawable.Drawable r3 = r11.j(r13)
            r1.setImageDrawable(r3)
            android.content.Context r1 = r11.f73196a
            r3 = 2131953572(0x7f1307a4, float:1.9543619E38)
        L_0x009c:
            java.lang.String r1 = r1.getString(r3)
            goto L_0x0122
        L_0x00a2:
            boolean r10 = r11.f73200e
            if (r10 == 0) goto L_0x00c8
            android.graphics.drawable.LayerDrawable r4 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r5 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r7 = r11.j(r13)
            r5[r8] = r7
            android.content.Context r7 = r11.f73196a
            android.graphics.drawable.Drawable r6 = e.a.b(r7, r6)
            r5[r9] = r6
            r4.<init>(r5)
            r4.setLayerGravity(r9, r1)
            com.tplink.design.list.TPThreeLineItemView r1 = r12.T()
            r1.setStartIcon((android.graphics.drawable.Drawable) r4)
            android.content.Context r1 = r11.f73196a
            goto L_0x009c
        L_0x00c8:
            if (r14 == r2) goto L_0x00fa
            boolean r3 = r11.f73201f
            if (r3 == 0) goto L_0x00fa
            boolean r3 = r13.isGatewayDevice()
            if (r3 == 0) goto L_0x00fa
            android.graphics.drawable.LayerDrawable r3 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r6 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r7 = r11.j(r13)
            r6[r8] = r7
            android.content.Context r7 = r11.f73196a
            android.graphics.drawable.Drawable r5 = e.a.b(r7, r5)
            r6[r9] = r5
            r3.<init>(r6)
            r3.setLayerGravity(r9, r1)
            com.tplink.design.list.TPThreeLineItemView r1 = r12.T()
            r1.setStartIcon((android.graphics.drawable.Drawable) r3)
            android.content.Context r1 = r11.f73196a
            java.lang.String r1 = r1.getString(r4)
            goto L_0x0122
        L_0x00fa:
            android.graphics.drawable.LayerDrawable r3 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r4 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r5 = r11.j(r13)
            r4[r8] = r5
            android.content.Context r5 = r11.f73196a
            r6 = 2131234080(0x7f080d20, float:1.8084316E38)
            android.graphics.drawable.Drawable r5 = e.a.b(r5, r6)
            r4[r9] = r5
            r3.<init>(r4)
            r3.setLayerGravity(r9, r1)
            com.tplink.design.list.TPThreeLineItemView r1 = r12.T()
            r1.setStartIcon((android.graphics.drawable.Drawable) r3)
            android.content.Context r1 = r11.f73196a
            java.lang.String r1 = r1.getString(r0)
        L_0x0122:
            if (r14 != r2) goto L_0x012c
            r14 = 2131233310(0x7f080a1e, float:1.8082754E38)
            r11.D(r13, r12, r8, r14)
            goto L_0x0293
        L_0x012c:
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            android.widget.TextView r14 = r14.getLabel()
            r14.setVisibility(r8)
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            android.widget.TextView r14 = r14.getLabel()
            r14.setText(r0)
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            android.widget.TextView r14 = r14.getLabel()
            android.content.Context r0 = r11.f73196a
            int r2 = nk.b.p(r0)
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r2)
            r14.setTextColor(r0)
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            android.widget.TextView r14 = r14.getLabel()
            r0 = 2131232876(0x7f08086c, float:1.8081874E38)
            r14.setBackgroundResource(r0)
        L_0x0165:
            r11.D(r13, r12, r8, r8)
            goto L_0x0293
        L_0x016a:
            android.graphics.drawable.LayerDrawable r14 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r3 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r4 = r11.j(r13)
            r3[r8] = r4
            android.content.Context r4 = r11.f73196a
            boolean r5 = r13.isBackupDevice()
            if (r5 == 0) goto L_0x0186
            boolean r5 = r13.isHotspotBackup()
            if (r5 == 0) goto L_0x0186
            r5 = 2131233797(0x7f080c05, float:1.8083742E38)
            goto L_0x0189
        L_0x0186:
            r5 = 2131233831(0x7f080c27, float:1.808381E38)
        L_0x0189:
            android.graphics.drawable.Drawable r4 = e.a.b(r4, r5)
            r3[r9] = r4
            r14.<init>(r3)
            r14.setLayerGravity(r9, r1)
            com.tplink.design.list.TPThreeLineItemView r1 = r12.T()
            r1.setStartIcon((android.graphics.drawable.Drawable) r14)
            boolean r14 = r13.isGatewayDevice()
            if (r14 == 0) goto L_0x01ac
            boolean r14 = r13.isInetBackupOnline()
            if (r14 != 0) goto L_0x01ac
            r11.D(r13, r12, r8, r8)
            goto L_0x01af
        L_0x01ac:
            r11.D(r13, r12, r9, r2)
        L_0x01af:
            android.content.Context r14 = r11.f73196a
            java.lang.String r1 = r14.getString(r0)
            goto L_0x0293
        L_0x01b7:
            boolean r14 = r11.f73200e
            if (r14 == 0) goto L_0x01d7
            android.graphics.drawable.LayerDrawable r14 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r4 = r11.j(r13)
            r0[r8] = r4
            android.content.Context r4 = r11.f73196a
            android.graphics.drawable.Drawable r4 = e.a.b(r4, r6)
            r0[r9] = r4
            r14.<init>(r0)
            android.content.Context r0 = r11.f73196a
            java.lang.String r0 = r0.getString(r3)
            goto L_0x01f2
        L_0x01d7:
            android.graphics.drawable.LayerDrawable r14 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r3 = r11.j(r13)
            r0[r8] = r3
            android.content.Context r3 = r11.f73196a
            android.graphics.drawable.Drawable r3 = e.a.b(r3, r5)
            r0[r9] = r3
            r14.<init>(r0)
            android.content.Context r0 = r11.f73196a
            java.lang.String r0 = r0.getString(r4)
        L_0x01f2:
            r14.setLayerGravity(r9, r1)
            com.tplink.design.list.TPThreeLineItemView r1 = r12.T()
            r1.setStartIcon((android.graphics.drawable.Drawable) r14)
            boolean r14 = r13.isGatewayDevice()
            if (r14 == 0) goto L_0x020c
            boolean r14 = r13.isInetBackupOnline()
            if (r14 != 0) goto L_0x020c
            r11.D(r13, r12, r8, r8)
            goto L_0x020f
        L_0x020c:
            r11.D(r13, r12, r9, r2)
        L_0x020f:
            r1 = r0
            goto L_0x0293
        L_0x0212:
            boolean r14 = r11.f73200e
            if (r14 == 0) goto L_0x023c
            android.graphics.drawable.LayerDrawable r14 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r4 = r11.j(r13)
            r0[r8] = r4
            android.content.Context r4 = r11.f73196a
            android.graphics.drawable.Drawable r4 = e.a.b(r4, r6)
            r0[r9] = r4
            r14.<init>(r0)
            r14.setLayerGravity(r9, r1)
            com.tplink.design.list.TPThreeLineItemView r0 = r12.T()
            r0.setStartIcon((android.graphics.drawable.Drawable) r14)
            android.content.Context r14 = r11.f73196a
            java.lang.String r14 = r14.getString(r3)
            goto L_0x0281
        L_0x023c:
            boolean r14 = r11.f73201f
            if (r14 == 0) goto L_0x026c
            boolean r14 = r13.isGatewayDevice()
            if (r14 == 0) goto L_0x026c
            android.graphics.drawable.LayerDrawable r14 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r7]
            android.graphics.drawable.Drawable r3 = r11.j(r13)
            r0[r8] = r3
            android.content.Context r3 = r11.f73196a
            android.graphics.drawable.Drawable r3 = e.a.b(r3, r5)
            r0[r9] = r3
            r14.<init>(r0)
            r14.setLayerGravity(r9, r1)
            com.tplink.design.list.TPThreeLineItemView r0 = r12.T()
            r0.setStartIcon((android.graphics.drawable.Drawable) r14)
            android.content.Context r14 = r11.f73196a
            java.lang.String r14 = r14.getString(r4)
            goto L_0x0281
        L_0x026c:
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            android.widget.ImageView r14 = r14.getStartIcon()
            android.graphics.drawable.Drawable r1 = r11.j(r13)
            r14.setImageDrawable(r1)
            android.content.Context r14 = r11.f73196a
            java.lang.String r14 = r14.getString(r0)
        L_0x0281:
            r1 = r14
            boolean r14 = r13.isGatewayDevice()
            if (r14 == 0) goto L_0x0290
            boolean r14 = r13.isInetBackupOnline()
            if (r14 != 0) goto L_0x0290
            goto L_0x0165
        L_0x0290:
            r11.D(r13, r12, r9, r2)
        L_0x0293:
            com.tplink.design.list.TPThreeLineItemView r14 = r12.T()
            com.tplink.design.util.accessibility.d r14 = com.tplink.design.util.accessibility.g.g(r14)
            com.tplink.tpm5.component.network.device.adapter.c0 r0 = new com.tplink.tpm5.component.network.device.adapter.c0
            r0.<init>(r11, r12, r13, r1)
            goto L_0x005b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.f0.t(com.tplink.design.list.d, com.tplink.tpm5.component.network.device.bean.DeviceInfoItem, int):void");
    }

    private void v(d dVar, int i10, int i11) {
        Context context = this.f73196a;
        String string = i10 < 0 ? context.getString(R.string.common_speed_no_info) : context.getString(FlowUnitUtils.o(i10), new Object[]{FlowUnitUtils.n((double) i10)});
        String string2 = i11 < 0 ? this.f73196a.getString(R.string.common_speed_no_info) : this.f73196a.getString(FlowUnitUtils.o(i11), new Object[]{FlowUnitUtils.n((double) i11)});
        dVar.T().getDetail().setText(com.tplink.tpm5.util.spannable.d.H().y(this.f73196a, string, R.drawable.svg_network_download, true).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(com.tplink.tpm5.util.spannable.d.H().y(this.f73196a, string2, R.drawable.svg_network_upload, true)));
        StringBuilder sb2 = new StringBuilder();
        if (i10 >= 0) {
            sb2.append(this.f73196a.getString(R.string.device_topology_download, new Object[]{string}));
        }
        if (i11 >= 0) {
            sb2.append(", ");
            sb2.append(this.f73196a.getString(R.string.device_topology_upload, new Object[]{string2}));
        }
        dVar.T().getDetail().setTag(TextUtils.isEmpty(sb2.toString()) ? this.f73196a.getString(R.string.talkback_refreshing) : sb2.toString());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b0, code lost:
        r7.setText(r8);
        androidx.core.widget.TextViewCompat.E(r7, 2132018654);
        r7.setCompoundDrawablesRelativeWithIntrinsicBounds(com.tplink.tpm5.R.mipmap.ic_isp_bound, 0, 0, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void w(com.tplink.design.list.d r7, com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r8) {
        /*
            r6 = this;
            com.tplink.design.list.TPThreeLineItemView r7 = r7.T()
            int r0 = r6.f73206k
            android.view.View r7 = r7.findViewById(r0)
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00bd
            if (r8 == 0) goto L_0x00bd
            java.lang.String r0 = r8.getDeviceId()
            if (r0 != 0) goto L_0x0018
            goto L_0x00bd
        L_0x0018:
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.f73202g
            java.lang.String r1 = r8.getDeviceId()
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            r7.setVisibility(r1)
            if (r0 == 0) goto L_0x00ba
            android.content.Context r2 = r6.f73196a
            r3 = 1082130432(0x40800000, float:4.0)
            int r2 = com.tplink.libtputility.platform.a.b(r2, r3)
            r7.setCompoundDrawablePadding(r2)
            int r2 = r0.hashCode()
            r3 = 2
            r4 = -1
            switch(r2) {
                case 2038845: goto L_0x0056;
                case 609761893: goto L_0x004b;
                case 1575375518: goto L_0x0040;
                default: goto L_0x003e;
            }
        L_0x003e:
            r0 = r4
            goto L_0x0060
        L_0x0040:
            java.lang.String r2 = "OCCUPIED"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0049
            goto L_0x003e
        L_0x0049:
            r0 = r3
            goto L_0x0060
        L_0x004b:
            java.lang.String r2 = "BINDING"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0054
            goto L_0x003e
        L_0x0054:
            r0 = 1
            goto L_0x0060
        L_0x0056:
            java.lang.String r2 = "BIND"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x005f
            goto L_0x003e
        L_0x005f:
            r0 = r1
        L_0x0060:
            r2 = 2131689717(0x7f0f00f5, float:1.9008457E38)
            r5 = 2132018654(0x7f1405de, float:1.967562E38)
            switch(r0) {
                case 0: goto L_0x00ad;
                case 1: goto L_0x006e;
                case 2: goto L_0x006a;
                default: goto L_0x0069;
            }
        L_0x0069:
            goto L_0x00ba
        L_0x006a:
            r8 = 2131953647(0x7f1307ef, float:1.954377E38)
            goto L_0x00b0
        L_0x006e:
            r8 = 2131953646(0x7f1307ee, float:1.9543769E38)
            r7.setText(r8)
            androidx.core.widget.TextViewCompat.E(r7, r5)
            android.graphics.drawable.Drawable[] r8 = r7.getCompoundDrawablesRelative()
            r8 = r8[r1]
            boolean r8 = r8 instanceof android.graphics.drawable.RotateDrawable
            if (r8 != 0) goto L_0x00bd
            android.content.Context r8 = r6.f73196a
            r0 = 2131233023(0x7f0808ff, float:1.8082172E38)
            android.graphics.drawable.Drawable r8 = e.a.b(r8, r0)
            r0 = 0
            r7.setCompoundDrawablesRelativeWithIntrinsicBounds(r8, r0, r0, r0)
            int[] r7 = new int[r3]
            r7 = {0, 10000} // fill-array
            java.lang.String r0 = "level"
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofInt(r8, r0, r7)
            r0 = 1000(0x3e8, double:4.94E-321)
            r7.setDuration(r0)
            r7.setRepeatCount(r4)
            android.view.animation.LinearInterpolator r8 = new android.view.animation.LinearInterpolator
            r8.<init>()
            r7.setInterpolator(r8)
            r7.start()
            goto L_0x00bd
        L_0x00ad:
            r8 = 2131953034(0x7f13058a, float:1.9542528E38)
        L_0x00b0:
            r7.setText(r8)
            androidx.core.widget.TextViewCompat.E(r7, r5)
            r7.setCompoundDrawablesRelativeWithIntrinsicBounds(r2, r1, r1, r1)
            goto L_0x00bd
        L_0x00ba:
            r6.x(r7, r8)
        L_0x00bd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.adapter.f0.w(com.tplink.design.list.d, com.tplink.tpm5.component.network.device.bean.DeviceInfoItem):void");
    }

    private void x(TextView textView, DeviceInfoItem deviceInfoItem) {
        TextViewCompat.E(textView, 2132018654);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.ic_isp_unbound, 0, 0, 0);
        com.tplink.tpm5.util.spannable.d H = com.tplink.tpm5.util.spannable.d.H();
        Context context = this.f73196a;
        textView.setText(H.p(context, R.string.device_isp_status_unbound, context.getString(R.string.device_isp_status_bind), true, b.s(this.f73196a), b.v(this.f73196a), new d0(this, deviceInfoItem)));
        textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
    }

    public void A(boolean z10) {
        this.f73201f = z10;
        if (!this.f73197b.isEmpty()) {
            notifyDataSetChanged();
        }
    }

    public void C(Map<String, DeviceSpeedBean> map) {
        DeviceSpeedBean deviceSpeedBean;
        if (map != null && !map.isEmpty()) {
            for (DeviceInfoItem next : this.f73197b) {
                String deviceId = next.getDeviceId();
                if (!(deviceId == null || !map.containsKey(deviceId) || map.get(deviceId) == null || (deviceSpeedBean = map.get(deviceId)) == null)) {
                    next.setDownloadSpeed(deviceSpeedBean.getDownloadSpeed());
                    next.setUploadSpeed(deviceSpeedBean.getUploadSpeed());
                }
            }
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f73197b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: q */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        DeviceInfoItem deviceInfoItem = this.f73197b.get(i10);
        dVar.T().setTag(deviceInfoItem);
        int i11 = 1;
        dVar.T().K(i10 != this.f73197b.size() - 1);
        dVar.T().setOnClickListener(new e0(this));
        dVar.T().getStartIcon().setVisibility(0);
        if (deviceInfoItem == null || !deviceInfoItem.isGatewayDeviceAndNotEasyMeshAgent()) {
            dVar.T().getLabel().setVisibility(8);
            i11 = E(deviceInfoItem);
        } else {
            if (deviceInfoItem.isBackupDevice()) {
                i11 = 5;
            } else if (!EnumDeviceInternetErrorType.isNetworkStatusWeak(deviceInfoItem.getInternetErrorType())) {
                if (EnumDeviceInternetErrorType.LOOP.equals(deviceInfoItem.getInternetErrorType())) {
                    i11 = 4;
                } else if (!deviceInfoItem.isInetAvailable() || deviceInfoItem.isWanIPErrorWithISP()) {
                    this.f73198c = true;
                    i11 = 3;
                } else {
                    i11 = 0;
                }
            }
            dVar.T().getLabel().setVisibility(0);
            dVar.T().getLabel().setText(R.string.common_main_deco);
            TextView label = dVar.T().getLabel();
            Context context = this.f73196a;
            label.setTextColor(ContextCompat.getColor(context, b.o(context)));
            dVar.T().getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
        }
        if (deviceInfoItem != null) {
            dVar.T().getTitle().setText(deviceInfoItem.getDisplayNickname());
            t(dVar, deviceInfoItem, i11);
            if (deviceInfoItem.getClientNum() == -1 || deviceInfoItem.isGroupOffline() || !this.f73199d) {
                dVar.T().getContent().setVisibility(8);
            } else {
                dVar.T().getContent().setVisibility(0);
                dVar.T().getContent().setText(String.valueOf(deviceInfoItem.getClientNum()));
                dVar.T().getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(this.f73196a, 4.0f));
                dVar.T().getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(deviceInfoItem.getClientNum() == 0 ? R.drawable.svg_client_number_empty : R.drawable.svg_client_number_no_empty, 0, 0, 0);
            }
            if ((deviceInfoItem.getUploadSpeed() == -1 && deviceInfoItem.getDownloadSpeed() == -1) || i11 == 2 || i11 == 3) {
                dVar.T().getDetail().setVisibility(8);
            } else {
                v(dVar, deviceInfoItem.getDownloadSpeed(), deviceInfoItem.getUploadSpeed());
                dVar.T().getDetail().setVisibility(0);
            }
            if (this.f73202g == null) {
                s(dVar);
            } else {
                w(dVar, deviceInfoItem);
            }
        }
    }

    @NonNull
    /* renamed from: r */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        d S = d.S(viewGroup);
        i(S);
        return S;
    }

    public void u(a aVar) {
        this.f73205j = aVar;
    }

    public void y(List<DeviceInfoItem> list, boolean z10, boolean z11) {
        this.f73199d = z10;
        this.f73200e = z11;
        B(list);
        notifyDataSetChanged();
    }

    public void z(Map<String, String> map) {
        this.f73202g = map;
        notifyDataSetChanged();
    }
}
