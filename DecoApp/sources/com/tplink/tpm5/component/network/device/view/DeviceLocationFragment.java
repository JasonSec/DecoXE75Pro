package com.tplink.tpm5.component.network.device.view;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceNickParams;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.DeviceLocationAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.LocationAnalysisBean;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.device.adapter.i0;
import com.tplink.tpm5.component.network.device.viewmodel.b3;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.bean.d;
import gk.h9;
import java.util.ArrayList;
import java.util.List;
import ld.b;
import lj.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import vj.a;

public class DeviceLocationFragment extends TPModalBottomSheet {
    private String V1;
    private final List<d> X = new ArrayList();
    private final List<g> Y = new ArrayList();
    private h9 Z;

    /* renamed from: b1  reason: collision with root package name */
    private b3 f73418b1;

    /* renamed from: b2  reason: collision with root package name */
    private String f73419b2 = null;

    /* renamed from: i1  reason: collision with root package name */
    private String f73420i1;

    /* renamed from: i2  reason: collision with root package name */
    private String f73421i2 = null;

    /* renamed from: v1  reason: collision with root package name */
    private GenericDevice f73422v1 = new GenericDevice();

    /* renamed from: v2  reason: collision with root package name */
    private c f73423v2;

    /* renamed from: x1  reason: collision with root package name */
    private i0 f73424x1;

    /* renamed from: y1  reason: collision with root package name */
    private String f73425y1;

    /* access modifiers changed from: private */
    public void R2() {
        if (V2()) {
            j3();
        } else {
            dismiss();
        }
    }

    private void S2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.iot_location_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        w2(new e3(this));
        m2(new f3(this));
        S1(Integer.valueOf(R.layout.fragment_device_location));
    }

    private void T2() {
        l3();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f73420i1 = arguments.getString("device_id");
        }
    }

    private void U2() {
        i0 i0Var = new i0(this.Y);
        this.f73424x1 = i0Var;
        i0Var.setHasStableIds(true);
        this.f73424x1.i(new a3(this));
        this.Z.f82384e.setAdapter(this.f73424x1);
        this.Z.f82382c.setOnClickListener(new c3(this));
        this.Z.f82382c.getActionRadio().setClickable(false);
        this.Z.f82382c.setActionCheckedChangeListener(new d3(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001c, code lost:
        r0 = r3.f73421i2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean V2() {
        /*
            r3 = this;
            java.lang.String r0 = r3.f73425y1
            r1 = 1
            if (r0 == 0) goto L_0x002b
            java.lang.String r2 = r3.f73419b2
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x002b
            java.lang.String r0 = r3.f73425y1
            r2 = 2131954724(0x7f130c24, float:1.9545955E38)
            java.lang.String r2 = r3.getString(r2)
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0029
            java.lang.String r0 = r3.f73421i2
            if (r0 == 0) goto L_0x0029
            java.lang.String r2 = r3.V1
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r0 = 0
            r1 = r0
        L_0x002b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceLocationFragment.V2():boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        g gVar;
        if (this.f73423v2 == null) {
            this.f73423v2 = new c();
        }
        if (!this.f73423v2.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceLocationFragment", "lambda$initView$0", new Object[]{view})) && (gVar = (g) view.getTag()) != null) {
            this.f73419b2 = gVar.a();
            this.Z.f82382c.setActionChecked(false);
            h3();
            h2(Boolean.valueOf(V2()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f73423v2 == null) {
            this.f73423v2 = new c();
        }
        if (!this.f73423v2.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceLocationFragment", "lambda$initView$1", new Object[]{view}))) {
            i3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f73423v2 == null) {
            this.f73423v2 = new c();
        }
        if (!this.f73423v2.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceLocationFragment", "lambda$initView$2", new Object[]{view}))) {
            this.Z.f82382c.setActionChecked(true);
            this.f73419b2 = getString(R.string.location_data_custom);
            this.f73421i2 = this.Z.f82382c.getTitle().getText().toString();
            h3();
            h2(Boolean.valueOf(V2()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f73423v2 == null) {
            this.f73423v2 = new c();
        }
        if (!this.f73423v2.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceLocationFragment", "lambda$initView$3", new Object[]{view}))) {
            i3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10 || !TextUtils.isEmpty(this.f73421i2)) {
            this.Z.f82382c.setEndIcon((int) R.drawable.mp_svg_edit_highlight);
            this.Z.f82382c.setOnClickListener(new g3(this));
            this.Z.f82382c.getEndIcon().setOnClickListener(new h3(this));
            return;
        }
        this.Z.f82382c.setEndIcon((Drawable) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(String str) {
        this.Z.f82382c.setActionChecked(true);
        this.f73419b2 = getString(R.string.location_data_custom);
        this.f73421i2 = str;
        this.Z.f82382c.getTitle().setText(str);
        h3();
        h2(Boolean.valueOf(V2()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            GenericDevice g10 = genericNetwork.g(this.f73420i1);
            this.f73422v1 = g10;
            if (g10 != null) {
                String H = b.H(g10);
                this.f73425y1 = H;
                if (H != null && H.equals(getString(R.string.location_data_custom))) {
                    this.f73425y1 = EnumDeviceNicknameType.getNicknameFromMagicNickname(OnboardingDeviceModel.fromCloudModelOrDefault(this.f73422v1.getDeviceModel()).isOutdoor(), b.E(this.f73422v1));
                    String deviceNickname = getString(R.string.location_data_custom).equals(this.f73425y1) ? this.f73422v1.getDeviceNickname() : "";
                    this.V1 = deviceNickname;
                    if (this.f73421i2 == null) {
                        this.f73421i2 = deviceNickname;
                    }
                }
                if (this.f73419b2 == null) {
                    this.f73419b2 = this.f73425y1;
                }
                this.Y.clear();
                l3();
                if (getString(R.string.location_data_custom).equals(this.f73425y1)) {
                    this.Z.f82382c.getTitle().setText(this.V1);
                    this.Z.f82382c.setActionChecked(true);
                }
                for (int i10 = 0; i10 < this.X.size(); i10++) {
                    g gVar = new g();
                    gVar.f(getString(this.X.get(i10).a()));
                    gVar.e(this.X.get(i10).b());
                    if (this.X.get(i10).b().equalsIgnoreCase(this.f73425y1)) {
                        gVar.d(true);
                    }
                    this.Y.add(gVar);
                }
                this.f73424x1.notifyDataSetChanged();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(Integer num) {
        dismiss();
    }

    public static DeviceLocationFragment f3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("device_id", str);
        DeviceLocationFragment deviceLocationFragment = new DeviceLocationFragment();
        deviceLocationFragment.setArguments(bundle);
        return deviceLocationFragment;
    }

    /* access modifiers changed from: private */
    public void g3() {
        DeviceNickParams deviceNickParams;
        String str = this.f73419b2;
        if (str != null && !str.isEmpty()) {
            if (this.f73419b2.equals(getString(R.string.location_data_custom))) {
                deviceNickParams = new DeviceNickParams(this.f73420i1, EnumDeviceNicknameType.CUSTOM, this.f73421i2);
            } else if (this.f73418b1.i()) {
                deviceNickParams = new DeviceNickParams(this.f73420i1, EnumDeviceNicknameType.fromString(this.f73419b2));
            } else if (!this.f73418b1.h()) {
                String customNicknameWithMagicIfNeed = EnumDeviceNicknameType.getCustomNicknameWithMagicIfNeed(this.f73419b2);
                this.f73421i2 = customNicknameWithMagicIfNeed;
                deviceNickParams = !TextUtils.isEmpty(customNicknameWithMagicIfNeed) ? new DeviceNickParams(this.f73420i1, EnumDeviceNicknameType.CUSTOM, this.f73421i2) : new DeviceNickParams(this.f73420i1, EnumDeviceNicknameType.fromString(this.f73419b2));
            } else {
                deviceNickParams = new DeviceNickParams(this.f73420i1, EnumDeviceNicknameType.fromString(this.f73419b2));
            }
            this.f73418b1.m(deviceNickParams);
            m3(deviceNickParams);
        }
    }

    private void i3() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        DeviceLocationCustomFragment T2 = DeviceLocationCustomFragment.T2(this.f73421i2);
        T2.setCancelable(false);
        T2.U2(new j3(this));
        T2.show(childFragmentManager, DeviceLocationCustomFragment.class.getName());
    }

    private void j3() {
        new x2.b(getContext()).B(R.string.common_leave, new i3(this)).r(R.string.common_stay, (DialogInterface.OnClickListener) null).m(R.string.advanced_change_alert_message).O();
    }

    private void k3() {
        this.f73418b1.f().j(getViewLifecycleOwner(), new k3(this));
        this.f73418b1.g().j(getViewLifecycleOwner(), new b3(this));
    }

    private void l3() {
        OnboardingDeviceModel fromCloudModelOrDefault = OnboardingDeviceModel.fromCloudModelOrDefault(this.f73422v1.getDeviceModel());
        this.X.clear();
        this.X.addAll(a.b(requireContext(), fromCloudModelOrDefault.isOutdoor(), false, this.f73418b1.i()));
    }

    private void m3(DeviceNickParams deviceNickParams) {
        GenericDevice genericDevice = this.f73422v1;
        if (genericDevice != null && deviceNickParams != null) {
            sk.c.k().v(a.b.f59307p0, a.C0470a.f59140i3, rd.b.a().z(new DeviceLocationAnalysisBean(new LocationAnalysisBean(genericDevice.getDeviceModel(), this.f73422v1.getHardwareVersion(), this.f73422v1.getFirmwareVersion(), new LocationAnalysisBean.NicknameBean(deviceNickParams.getNickname().getName(), deviceNickParams.getCustomNickname())))));
        }
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        this.Z = h9.a(view);
        this.f73418b1 = (b3) new w0((a1) this, (w0.b) new i((Fragment) this)).a(b3.class);
        T2();
        U2();
        k3();
    }

    public void h3() {
        List<g> list = this.Y;
        if (list != null && !list.isEmpty()) {
            for (g next : this.Y) {
                next.d(false);
                if (this.f73419b2.equals(next.a())) {
                    next.d(true);
                }
            }
            this.f73424x1.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        R2();
        return true;
    }

    public void onCreate(@androidx.annotation.Nullable Bundle bundle) {
        super.onCreate(bundle);
        S2();
    }
}
