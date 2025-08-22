package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.d;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.view.x4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nk.b;
import sb.c;

public class j extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f73234a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeviceInfoItem> f73235b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private a f73236c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f73237d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f73238e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f73239f = false;

    /* renamed from: g  reason: collision with root package name */
    private c f73240g;

    public interface a {
        void a(View view);
    }

    public j(Context context) {
        this.f73234a = context;
    }

    private Drawable f(DeviceInfoItem deviceInfoItem) {
        return x4.a(this.f73234a, deviceInfoItem);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        a aVar;
        if (this.f73240g == null) {
            this.f73240g = new c();
        }
        if (!this.f73240g.b(sb.d.b("com/tplink/tpm5/component/network/device/adapter/DeviceInfoListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f73236c) != null) {
            aVar.a(view);
        }
    }

    private void j(d dVar, DeviceInfoItem deviceInfoItem, int i10) {
        if (deviceInfoItem.isDeviceDisconnected()) {
            if (deviceInfoItem.isGatewayDeviceAndNotEasyMeshAgent()) {
                dVar.T().setStartIcon((Drawable) new tb.a(f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_network_disconnect), this.f73234a.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_36), 8388661));
                return;
            }
            dVar.T().setStartIcon(f(deviceInfoItem));
            dVar.T().getLabel().setVisibility(8);
        } else if (i10 == 0) {
            q(deviceInfoItem, dVar);
        } else if (i10 == 1 || i10 == 4) {
            r(deviceInfoItem, dVar);
        } else if (i10 != 5) {
            p(deviceInfoItem, dVar, i10);
        } else {
            o(deviceInfoItem, dVar);
        }
    }

    private void n(List<DeviceInfoItem> list) {
        this.f73235b.clear();
        this.f73237d = false;
        for (DeviceInfoItem next : list) {
            if (next.isMasterDevice() && !next.isInetAvailable()) {
                this.f73237d = true;
            }
            this.f73235b.add(next);
        }
        Collections.sort(this.f73235b);
    }

    private void o(DeviceInfoItem deviceInfoItem, d dVar) {
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = f(deviceInfoItem);
        drawableArr[1] = e.a.b(this.f73234a, (!deviceInfoItem.isBackupDevice() || !deviceInfoItem.isHotspotBackup()) ? R.drawable.svg_network_sim_card : R.drawable.svg_network_hotspot);
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        layerDrawable.setLayerGravity(1, 8388661);
        dVar.T().setStartIcon((Drawable) layerDrawable);
        if (!deviceInfoItem.isGatewayDevice() || deviceInfoItem.isInetBackupOnline()) {
            u(deviceInfoItem, dVar, true, -1);
        } else {
            u(deviceInfoItem, dVar, false, 0);
        }
    }

    private void p(DeviceInfoItem deviceInfoItem, d dVar, int i10) {
        LayerDrawable layerDrawable;
        if (i10 == 3 && !deviceInfoItem.isGatewayDevice()) {
            dVar.T().getStartIcon().setImageDrawable(f(deviceInfoItem));
            layerDrawable = null;
        } else if (this.f73238e) {
            layerDrawable = new LayerDrawable(new Drawable[]{f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_wifi_off_grey_24)});
        } else if (i10 == 3 || !this.f73239f || !deviceInfoItem.isGatewayDevice()) {
            layerDrawable = new LayerDrawable(new Drawable[]{f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_warning_fail)});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_warning)});
        }
        if (layerDrawable != null) {
            layerDrawable.setLayerGravity(1, 8388661);
            dVar.T().setStartIcon((Drawable) layerDrawable);
        }
        if (i10 == 3) {
            u(deviceInfoItem, dVar, false, R.drawable.svg_device_no_internet);
            return;
        }
        dVar.T().getLabel().setVisibility(0);
        dVar.T().getLabel().setText(R.string.common_offline);
        TextView label = dVar.T().getLabel();
        Context context = this.f73234a;
        label.setTextColor(ContextCompat.getColor(context, b.p(context)));
        dVar.T().getLabel().setBackgroundResource(R.drawable.mp_shape_rect_bg_label);
        u(deviceInfoItem, dVar, false, 0);
    }

    private void q(DeviceInfoItem deviceInfoItem, d dVar) {
        LayerDrawable layerDrawable;
        if (this.f73238e) {
            layerDrawable = new LayerDrawable(new Drawable[]{f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_wifi_off_grey_24)});
        } else if (!this.f73239f || !deviceInfoItem.isGatewayDevice()) {
            layerDrawable = null;
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_warning)});
        }
        if (layerDrawable != null) {
            layerDrawable.setLayerGravity(1, 8388661);
            dVar.T().setStartIcon((Drawable) layerDrawable);
        } else {
            dVar.T().getStartIcon().setImageDrawable(f(deviceInfoItem));
        }
        if (!deviceInfoItem.isGatewayDevice() || deviceInfoItem.isInetBackupOnline()) {
            u(deviceInfoItem, dVar, true, -1);
        } else {
            u(deviceInfoItem, dVar, false, 0);
        }
    }

    private void r(DeviceInfoItem deviceInfoItem, d dVar) {
        LayerDrawable layerDrawable;
        if (this.f73238e) {
            layerDrawable = new LayerDrawable(new Drawable[]{f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_wifi_off_grey_24)});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{f(deviceInfoItem), e.a.b(this.f73234a, R.drawable.svg_warning)});
        }
        layerDrawable.setLayerGravity(1, 8388661);
        dVar.T().setStartIcon((Drawable) layerDrawable);
        if (!deviceInfoItem.isGatewayDevice() || deviceInfoItem.isInetBackupOnline()) {
            u(deviceInfoItem, dVar, true, -1);
        } else {
            u(deviceInfoItem, dVar, false, 0);
        }
    }

    private void s(DeviceInfoItem deviceInfoItem, d dVar, int i10) {
        if (deviceInfoItem != null) {
            dVar.T().getTitle().setText(deviceInfoItem.getDisplayNickname());
            j(dVar, deviceInfoItem, i10);
            dVar.T().setContentText(String.format("%s : %s", new Object[]{this.f73234a.getString(R.string.common_mac), deviceInfoItem.getDeviceMac()}));
            if (i10 == 2) {
                dVar.T().getDetail().setVisibility(8);
                return;
            }
            dVar.T().getDetail().setVisibility(0);
            dVar.T().getDetail().setText(String.format("%s : %s", new Object[]{this.f73234a.getString(R.string.common_ip), TextUtils.isEmpty(deviceInfoItem.getDeviceIp()) ? this.f73234a.getString(R.string.common_no_info) : deviceInfoItem.getDeviceIp()}));
        }
    }

    private int t(DeviceInfoItem deviceInfoItem) {
        if (this.f73237d) {
            return 3;
        }
        if (EnumDeviceInternetErrorType.isNetworkStatusWeak(deviceInfoItem.getInternetErrorType())) {
            return 1;
        }
        return EnumDeviceInternetErrorType.LOOP.equals(deviceInfoItem.getInternetErrorType()) ? 4 : 0;
    }

    private void u(DeviceInfoItem deviceInfoItem, d dVar, boolean z10, int i10) {
        dVar.T().getTag().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(this.f73234a, 4.0f));
        if (z10) {
            int connectionTypeResId = deviceInfoItem.getConnectionTypeResId();
            if (connectionTypeResId != -1) {
                dVar.T().getTag().setVisibility(0);
                v(dVar, connectionTypeResId, deviceInfoItem);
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

    private void v(d dVar, int i10, DeviceInfoItem deviceInfoItem) {
        int networkDeviceSignalResource = deviceInfoItem.getNetworkDeviceSignalResource();
        List<EnumConnectionType> c10 = ld.b.c(deviceInfoItem.getDevice());
        dVar.T().getTag().setText((i10 <= 0 || (!c10.isEmpty() && !c10.contains(EnumConnectionType.PLC) && !c10.contains(EnumConnectionType.WIRED) && !c10.contains(EnumConnectionType.ZIGBEE) && deviceInfoItem.getSignalLevel() != null)) ? "" : dVar.T().getContext().getString(i10));
        dVar.T().getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(networkDeviceSignalResource, 0, R.drawable.mp_svg_arrow_end, 0);
    }

    private int w(DeviceInfoItem deviceInfoItem) {
        if (deviceInfoItem != null && deviceInfoItem.isWanIPErrorWithISP()) {
            return 3;
        }
        if (deviceInfoItem == null || !deviceInfoItem.isGroupOffline()) {
            if (deviceInfoItem != null && deviceInfoItem.isInetAvailable()) {
                return t(deviceInfoItem);
            }
            if (this.f73237d) {
                return 3;
            }
        }
        return 2;
    }

    public int getItemCount() {
        return this.f73235b.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        DeviceInfoItem deviceInfoItem = this.f73235b.get(i10);
        dVar.T().setTag(deviceInfoItem);
        int i11 = 1;
        dVar.T().K(i10 != this.f73235b.size() - 1);
        dVar.T().setOnClickListener(new i(this));
        dVar.T().getStartIcon().setVisibility(0);
        if (deviceInfoItem == null || !deviceInfoItem.isGatewayDeviceAndNotEasyMeshAgent()) {
            dVar.T().getLabel().setVisibility(8);
            i11 = w(deviceInfoItem);
        } else {
            if (deviceInfoItem.isHotspotBackup()) {
                i11 = 5;
            } else if (!EnumDeviceInternetErrorType.isNetworkStatusWeak(deviceInfoItem.getInternetErrorType())) {
                if (EnumDeviceInternetErrorType.LOOP.equals(deviceInfoItem.getInternetErrorType())) {
                    i11 = 4;
                } else if (!deviceInfoItem.isInetAvailable() || deviceInfoItem.isWanIPErrorWithISP()) {
                    this.f73237d = true;
                    i11 = 3;
                } else {
                    i11 = 0;
                }
            }
            dVar.T().getLabel().setVisibility(0);
            dVar.T().getLabel().setText(R.string.common_main_deco);
            TextView label = dVar.T().getLabel();
            Context context = this.f73234a;
            label.setTextColor(ContextCompat.getColor(context, b.o(context)));
            dVar.T().getLabel().setBackgroundResource(R.drawable.shape_rect_label_bg);
        }
        s(deviceInfoItem, dVar, i11);
    }

    @NonNull
    /* renamed from: i */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return d.S(viewGroup);
    }

    public void k(a aVar) {
        this.f73236c = aVar;
    }

    public void l(List<DeviceInfoItem> list, boolean z10) {
        this.f73238e = z10;
        n(list);
        notifyDataSetChanged();
    }

    public void m(boolean z10) {
        this.f73239f = z10;
        if (!this.f73235b.isEmpty()) {
            notifyDataSetChanged();
        }
    }
}
