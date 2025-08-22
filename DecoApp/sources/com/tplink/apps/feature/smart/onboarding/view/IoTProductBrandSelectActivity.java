package com.tplink.apps.feature.smart.onboarding.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i;
import b.b;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.onboarding.adapter.q0;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.bean.IotBrandProfileBean;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTProductBrandSelectViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import y8.e;

@AndroidEntryPoint
public class IoTProductBrandSelectActivity extends g<e> {

    /* renamed from: v2  reason: collision with root package name */
    private static final int f40998v2 = 0;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f40999w2 = 1;
    private IoTProductBrandSelectViewModel S;
    private final g<Intent> V1 = t2();
    private q0 W;
    private final List<IotBrandProfileBean> X = new ArrayList();
    private EnumIotModuleType Y = null;
    private IotBrandProfileBean Z;

    /* renamed from: b1  reason: collision with root package name */
    private int f41000b1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    private final g<Intent> f41001b2 = s2();

    /* renamed from: i1  reason: collision with root package name */
    private final g<Intent> f41002i1 = u2();

    /* renamed from: i2  reason: collision with root package name */
    private c f41003i2;

    /* renamed from: v1  reason: collision with root package name */
    private final g<Intent> f41004v1 = t2();

    /* renamed from: x1  reason: collision with root package name */
    private final g<Intent> f41005x1 = t2();

    /* renamed from: y1  reason: collision with root package name */
    private final g<Intent> f41006y1 = t2();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41007a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotModuleType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41007a = r0
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41007a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41007a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.HUE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41007a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.OTHER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41007a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.MATTER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.IoTProductBrandSelectActivity.a.<clinit>():void");
        }
    }

    private void A2(IotBrandProfileBean iotBrandProfileBean) {
        EnumIotModuleType moduleType = iotBrandProfileBean.getModuleType();
        this.Y = moduleType;
        int i10 = a.f41007a[moduleType.ordinal()];
        if (i10 == 1 || i10 == 2) {
            z2(iotBrandProfileBean);
        } else if (i10 == 3) {
            x2();
        } else if (i10 == 4) {
            y2(this.f41006y1, IoTOtherDeviceCategoryActivity.class, this.Y);
        } else if (i10 == 5) {
            this.S.o();
            C2();
        }
    }

    private void B2() {
        com.tplink.design.util.accessibility.g.g(((e) this.J).f52833c).m(true);
        ((e) this.J).f52832b.setLayoutManager(new LinearLayoutManager(this));
        ((e) this.J).f52832b.setItemAnimator(new i());
        q0 q0Var = new q0(this.X);
        this.W = q0Var;
        q0Var.setHasStableIds(true);
        ((e) this.J).f52832b.setAdapter(this.W);
        this.S.v();
        this.W.i(new x0(this));
    }

    private void C2() {
        String str;
        Intent intent = new Intent(this, IoTWifiCheckPreparedActivity.class);
        Bundle bundle = new Bundle();
        if (!this.S.B()) {
            M2();
            return;
        }
        if (!this.S.C()) {
            str = IoTWifiCheckPreparedActivity.f41015b1;
        } else if (!this.S.J()) {
            str = IoTWifiCheckPreparedActivity.f41016i1;
        } else if (this.S.I()) {
            w2();
            return;
        } else {
            v2();
            return;
        }
        bundle.putString(IoTWifiCheckPreparedActivity.Z, str);
        intent.putExtras(bundle);
        this.f41002i1.b(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(ActivityResult activityResult) {
        if (activityResult.c() == IoTOnboardingActivity.f40991v2) {
            v2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10) {
            setResult(i10);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            EnumIotModuleType enumIotModuleType = this.Y;
            if (enumIotModuleType != EnumIotModuleType.MATTER) {
                y2(this.f41004v1, IoTTPLinkDeviceCategoryActivity.class, enumIotModuleType);
            } else if (this.S.I()) {
                w2();
            } else {
                v2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.f41003i2 == null) {
            this.f41003i2 = new c();
        }
        if (!this.f41003i2.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTProductBrandSelectActivity", "lambda$initView$3", new Object[]{view}))) {
            IotBrandProfileBean iotBrandProfileBean = (IotBrandProfileBean) view.getTag();
            this.Z = iotBrandProfileBean;
            this.f41000b1 = 0;
            A2(iotBrandProfileBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(List list) {
        this.X.clear();
        this.X.addAll(list);
        this.W.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(k kVar) {
        b.d();
        if (kVar == null || !kVar.j()) {
            TPSnackBar.u(getString(c.k.common_failed), ((e) this.J).getRoot());
        } else {
            L2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(Boolean bool) {
        b.d();
        IotBrandProfileBean iotBrandProfileBean = this.Z;
        if (iotBrandProfileBean != null && K2(iotBrandProfileBean.getModuleType())) {
            A2(this.Z);
        }
    }

    private boolean K2(EnumIotModuleType enumIotModuleType) {
        return enumIotModuleType == EnumIotModuleType.TPRA || enumIotModuleType == EnumIotModuleType.TAPO || enumIotModuleType == EnumIotModuleType.MATTER;
    }

    private void L2() {
        int i10 = this.f41000b1;
        if (i10 != 0) {
            if (i10 == 1) {
                A2(this.Z);
            }
            this.f41000b1 = 0;
        }
    }

    private void M2() {
        b.n(this, Integer.valueOf(c.k.common_waiting), (CharSequence) null);
    }

    private g<Intent> s2() {
        return registerForActivityResult(new b.n(), new w0(this));
    }

    private g<Intent> t2() {
        return registerForActivityResult(new b.n(), new v0(this));
    }

    private g<Intent> u2() {
        return registerForActivityResult(new b.n(), new u0(this));
    }

    private void v2() {
        V1("CategorySmart", "ActionMatterOnboardingEntrance");
        IoTOnboardingActivity.r2(this, this.V1, IoTOnboardingDeviceModel.MATTER);
    }

    private void w2() {
        Intent intent = new Intent(this, IotWhiteListAddActivity.class);
        intent.putExtra(IoTOnboardingActivity.f40990v1, IoTOnboardingDeviceModel.MATTER);
        this.f41001b2.b(intent);
    }

    private void x2() {
        g5.c r10 = this.S.r();
        if (r10 == null || r10.c().isEmpty()) {
            IoTOnboardingActivity.r2(this, this.f41005x1, IoTOnboardingDeviceModel.PHILIPS_BRIDGE);
        } else {
            y2(this.f41005x1, IoTHueBridgeListActivity.class, this.Y);
        }
    }

    private void y2(g<Intent> gVar, Class cls, EnumIotModuleType enumIotModuleType) {
        Intent intent = new Intent(this, cls);
        intent.putExtra(IoTTPLinkDeviceCategoryActivity.f41008x1, enumIotModuleType);
        gVar.b(intent);
    }

    private void z2(IotBrandProfileBean iotBrandProfileBean) {
        String str;
        Class<IoTTPLinkDeviceCategoryActivity> cls = IoTTPLinkDeviceCategoryActivity.class;
        if (iotBrandProfileBean.getBadgeNumber() > 0) {
            y2(this.f41004v1, cls, this.Y);
            return;
        }
        Intent intent = new Intent(this, IoTWifiCheckPreparedActivity.class);
        Bundle bundle = new Bundle();
        if (!this.S.B()) {
            M2();
            return;
        }
        if (!this.S.C()) {
            str = IoTWifiCheckPreparedActivity.f41015b1;
        } else if (!this.S.J()) {
            str = IoTWifiCheckPreparedActivity.f41016i1;
        } else {
            y2(this.f41004v1, cls, this.Y);
            return;
        }
        bundle.putString(IoTWifiCheckPreparedActivity.Z, str);
        intent.putExtras(bundle);
        this.f41002i1.b(intent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        IoTProductBrandSelectViewModel ioTProductBrandSelectViewModel = (IoTProductBrandSelectViewModel) new w0(this).a(IoTProductBrandSelectViewModel.class);
        this.S = ioTProductBrandSelectViewModel;
        ioTProductBrandSelectViewModel.s();
        B2();
        this.S.p().j(this, new r0(this));
        this.S.u().j(this, new s0(this));
        this.S.w().j(this, new t0(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r2 */
    public e t1(@Nullable Bundle bundle) {
        return e.c(getLayoutInflater());
    }
}
