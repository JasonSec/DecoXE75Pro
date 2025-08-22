package com.tplink.tpm5.component.network.device.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import com.tplink.tpm5.util.spannable.d;
import gk.gf;
import java.util.List;
import sb.c;

public class n extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f73247a;

    /* renamed from: b  reason: collision with root package name */
    private GenericDevice f73248b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f73249c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f73250d = false;

    /* renamed from: e  reason: collision with root package name */
    private DeviceSpeedBean f73251e;

    /* renamed from: f  reason: collision with root package name */
    private c f73252f;

    static class a extends RecyclerView.a0 {
        gf I;

        a(gf gfVar) {
            super(gfVar.getRoot());
            this.I = gfVar;
        }
    }

    public n(Context context) {
        this.f73247a = context;
    }

    private int g(List<EnumConnectionType> list, int i10) {
        if (list != null && !list.isEmpty()) {
            if (list.contains(EnumConnectionType.WIRED)) {
                return R.drawable.svg_cable;
            }
            if (list.contains(EnumConnectionType.PLC)) {
                return R.drawable.svg_connection_plc;
            }
            if (b.N(list)) {
                return b.E(i10);
            }
        }
        return -1;
    }

    private int h() {
        GenericDevice genericDevice = this.f73248b;
        return e7.c.d(this.f73247a, (genericDevice == null || ld.b.L(genericDevice) == null || !n()) ? 24 : 20);
    }

    private int i(DeviceSignalBean deviceSignalBean) {
        if (deviceSignalBean == null) {
            return 0;
        }
        int u10 = u(deviceSignalBean.getBand2G4());
        int i10 = -100;
        if (u10 != 0) {
            i10 = Math.max(u10, -100);
        }
        int u11 = u(deviceSignalBean.getBand5G());
        if (u11 != 0) {
            i10 = Math.max(u11, i10);
        }
        int u12 = u(deviceSignalBean.getBand5G1());
        if (u12 != 0) {
            i10 = Math.max(u12, i10);
        }
        int u13 = u(deviceSignalBean.getBand5G2());
        if (u13 != 0) {
            i10 = Math.max(u13, i10);
        }
        int u14 = u(deviceSignalBean.getBand6G());
        if (u14 != 0) {
            i10 = Math.max(u14, i10);
        }
        int u15 = u(deviceSignalBean.getBand6G2());
        return u15 == 0 ? i10 : Math.max(u15, i10);
    }

    private int j(int i10) {
        return i10 != 2 ? i10 != 3 ? R.string.network_client_signal_weak : R.string.homecare_scan_pwd_strength_result_high : R.string.security_scan_pwd_strength_result_medium;
    }

    private int k(List<EnumConnectionType> list, int i10) {
        if (list != null && !list.isEmpty()) {
            if (list.contains(EnumConnectionType.PLC) || list.contains(EnumConnectionType.WIRED)) {
                return R.string.homecare_scan_pwd_strength_result_high;
            }
            if (b.N(list)) {
                return j(i10);
            }
        }
        return j(i10);
    }

    private SpannableString l(int i10, int i11) {
        return d.H().k(this.f73247a, FlowUnitUtils.o(i10), FlowUnitUtils.n((double) i10), "sans-serif-medium", i11);
    }

    private boolean n() {
        if (!this.f73248b.isMasterDevice() || !ld.b.d0(this.f73248b)) {
            return !this.f73248b.isMasterDevice();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(a aVar, View view) {
        if (this.f73252f == null) {
            this.f73252f = new c();
        }
        if (!this.f73252f.b(sb.d.b("com/tplink/tpm5/component/network/device/adapter/DeviceNetworkStateAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f73250d = !this.f73250d;
            t(aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p(a aVar) {
        DeviceSpeedBean deviceSpeedBean = this.f73251e;
        if (deviceSpeedBean == null || deviceSpeedBean.getDownloadSpeed() < 0) {
            return this.f73247a.getString(R.string.speed_refresh_hint);
        }
        return g.s(this.f73247a.getString(R.string.speed_download_rate) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + q7.t(this.f73247a, aVar.I.f82145e.getText().toString()), this.f73247a.getString(R.string.speed_upload_rate) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + q7.t(this.f73247a, aVar.I.f82153m.getText().toString()));
    }

    private void t(@NonNull a aVar) {
        View view;
        TextView textView;
        float f10;
        DeviceSignalBean L = ld.b.L(this.f73248b);
        if (this.f73248b.isAgentDevice()) {
            aVar.I.f82143c.setVisibility(8);
            aVar.I.f82151k.setVisibility(8);
            aVar.I.f82147g.setVisibility(8);
            if (L == null) {
                ExtensionsKt.g0(aVar, false);
                view = aVar.I.f82149i;
            } else {
                aVar.I.f82149i.setVisibility(0);
                int N = ld.b.N(this.f73248b);
                List<EnumConnectionType> c10 = ld.b.c(this.f73248b);
                int g10 = g(c10, N);
                aVar.I.f82149i.setContentText(k(c10, N));
                if (g10 != -1) {
                    aVar.I.f82149i.setEndIcon(g10);
                    return;
                }
                return;
            }
        } else {
            aVar.I.f82143c.setVisibility(this.f73249c ? 0 : 8);
            aVar.I.f82151k.setVisibility(this.f73249c ? 0 : 8);
            aVar.I.f82149i.setVisibility(8);
            DeviceSignalBean M = ld.b.M(this.f73248b);
            if (!this.f73250d || M == null) {
                if (L != null && n()) {
                    aVar.I.f82147g.setVisibility(0);
                    aVar.I.f82148h.setText(k(ld.b.c(this.f73248b), ld.b.N(this.f73248b)));
                    int g11 = g(ld.b.c(this.f73248b), ld.b.N(this.f73248b));
                    if (g11 != -1) {
                        d H = d.H();
                        Context context = this.f73247a;
                        aVar.I.f82150j.setText(H.y(context, context.getString(R.string.common_signal), g11, false));
                    } else {
                        aVar.I.f82150j.setText(R.string.common_signal);
                    }
                    ConstraintLayout constraintLayout = aVar.I.f82147g;
                    constraintLayout.setContentDescription(this.f73247a.getString(R.string.common_signal) + aVar.I.f82148h.getText());
                    textView = aVar.I.f82148h;
                    f10 = 20.0f;
                }
                view = aVar.I.f82147g;
            } else {
                if (n()) {
                    aVar.I.f82147g.setVisibility(0);
                    aVar.I.f82148h.setText(d.H().k(this.f73247a, R.string.common_unit_dbm, String.valueOf(i(M)), "sans-serif-medium", 20));
                    d H2 = d.H();
                    Context context2 = this.f73247a;
                    aVar.I.f82150j.setText(H2.y(context2, context2.getString(R.string.common_signal), b7.a.g(ld.b.N(this.f73248b)), false));
                    ConstraintLayout constraintLayout2 = aVar.I.f82147g;
                    constraintLayout2.setContentDescription(this.f73247a.getString(R.string.common_signal) + aVar.I.f82148h.getText());
                    textView = aVar.I.f82148h;
                    f10 = 14.0f;
                }
                view = aVar.I.f82147g;
            }
            textView.setTextSize(f10);
            return;
        }
        view.setVisibility(8);
    }

    private int u(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            td.a.A("stringToInt NumberFormatException");
            return 0;
        }
    }

    public int getItemCount() {
        return 1;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public boolean m() {
        return this.f73249c;
    }

    /* renamed from: q */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        ExtensionsKt.g0(aVar, this.f73249c);
        DeviceSpeedBean deviceSpeedBean = this.f73251e;
        if (deviceSpeedBean == null) {
            aVar.I.f82145e.setText(R.string.common_speed_no_info);
            aVar.I.f82153m.setText(R.string.common_speed_no_info);
        } else {
            aVar.I.f82145e.setText(deviceSpeedBean.getDownloadSpeed() < 0 ? this.f73247a.getString(R.string.common_speed_no_info) : l(this.f73251e.getDownloadSpeed(), h()));
            aVar.I.f82153m.setText(this.f73251e.getUploadSpeed() < 0 ? this.f73247a.getString(R.string.common_speed_no_info) : l(this.f73251e.getUploadSpeed(), h()));
        }
        if (this.f73248b != null) {
            aVar.I.f82147g.setOnClickListener(new l(this, aVar));
            t(aVar);
            g.g(aVar.I.f82142b).r(new m(this, aVar));
        }
    }

    @NonNull
    /* renamed from: r */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(gf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void s(boolean z10) {
        if (this.f73249c != z10) {
            this.f73249c = z10;
            notifyItemChanged(0);
        }
    }

    public void v(GenericDevice genericDevice) {
        this.f73248b = genericDevice;
        notifyItemChanged(0);
    }

    public void w(DeviceSpeedBean deviceSpeedBean) {
        this.f73251e = deviceSpeedBean;
        notifyItemChanged(0);
    }
}
