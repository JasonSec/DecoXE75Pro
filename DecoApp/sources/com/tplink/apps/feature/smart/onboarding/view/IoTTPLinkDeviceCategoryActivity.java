package com.tplink.apps.feature.smart.onboarding.view;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.h;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.feature.smart.onboarding.adapter.k0;
import com.tplink.apps.feature.smart.onboarding.adapter.y;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean;
import com.tplink.apps.feature.smart.onboarding.bean.LocalDeviceIotTssBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.viewmodel.entrance.IoTTPLinkDeviceCategoryViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;
import y8.k;

@AndroidEntryPoint
public class IoTTPLinkDeviceCategoryActivity extends h<k> {

    /* renamed from: x1  reason: collision with root package name */
    public static final String f41008x1 = "module_type";
    private IoTTPLinkDeviceCategoryViewModel S;
    private final List<IotProfileBean> W = new ArrayList();
    private final g<Intent> X = w2();
    private final g<Intent> Y = w2();
    private EnumIotModuleType Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private y f41009b1;

    /* renamed from: i1  reason: collision with root package name */
    private ObjectAnimator f41010i1;

    /* renamed from: v1  reason: collision with root package name */
    private c f41011v1;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41012a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41012a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41012a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41012a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.IoTTPLinkDeviceCategoryActivity.a.<clinit>():void");
        }
    }

    private void A2(IotProfileBean iotProfileBean) {
        if ((!this.S.z() || !this.S.A()) && (!this.S.B() || !this.S.C())) {
            IoTOnboardingActivity.r2(this, this.Y, v2(s2(iotProfileBean)));
        } else {
            y2(iotProfileBean);
        }
    }

    private boolean B2() {
        for (IotProfileBean badgeNumber : this.W) {
            if (badgeNumber.getBadgeNumber() > 0) {
                return true;
            }
        }
        return false;
    }

    private void C2() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(f41008x1)) {
            this.Z = (EnumIotModuleType) intent.getSerializableExtra(f41008x1);
        }
        this.W.clear();
        this.W.addAll(this.S.v(this.Z, this));
    }

    private void D2() {
        y yVar = new y(new z0(this), this.S.D(), new a1(this));
        this.f41009b1 = yVar;
        yVar.setHasStableIds(true);
        List<x8.a> t22 = t2();
        this.f41009b1.q(t22);
        ((k) this.J).f53000h.setAdapter(this.f41009b1);
        ((k) this.J).f53000h.setPageTransformer(new com.tplink.apps.feature.smart.onboarding.view.widget.c());
        T t10 = this.J;
        ((k) t10).f52994b.setViewPager(((k) t10).f53000h);
        int i10 = 0;
        ((k) this.J).f52994b.setVisibility(this.f41009b1.getItemCount() > 1 ? 0 : 8);
        ((k) this.J).f52998f.setText(String.valueOf(t22.size()));
        TextView textView = ((k) this.J).f52998f;
        if (t22.isEmpty()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    private void E2() {
        com.tplink.design.util.accessibility.g.g(((k) this.J).f52997e).m(true);
        k0 k0Var = new k0(this.W);
        ((k) this.J).f52996d.setAdapter(k0Var);
        k0Var.j(new b1(this));
        if (this.S.E() || B2()) {
            Drawable g10 = h.g(getResources(), c.C0348c.mp_iot_rotate_iot_tss_scan, (Resources.Theme) null);
            ((k) this.J).f52999g.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, g10, (Drawable) null);
            ObjectAnimator duration = ObjectAnimator.ofInt(g10, "level", new int[]{0, 10000}).setDuration(2000);
            this.f41010i1 = duration;
            duration.setRepeatCount(-1);
            this.f41010i1.setRepeatMode(1);
            this.f41010i1.setInterpolator(new LinearInterpolator());
            D2();
            return;
        }
        ((k) this.J).f52999g.setVisibility(8);
        ((k) this.J).f53000h.setVisibility(8);
        ((k) this.J).f52995c.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        int i10 = IoTOnboardingActivity.f40987b2;
        if (c10 == i10 || c10 == IoTOnboardingActivity.f40989i2) {
            setResult(i10);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(ImageView imageView, TssResourceBean tssResourceBean) {
        this.S.N(imageView, tssResourceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(View view) {
        if (this.f41011v1 == null) {
            this.f41011v1 = new sb.c();
        }
        if (!this.f41011v1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTTPLinkDeviceCategoryActivity", "lambda$initTssDevicesView$4", new Object[]{view}))) {
            x8.a aVar = (x8.a) view.getTag();
            if (aVar.b().size() == 1) {
                DeviceIotTssBean deviceIotTssBean = aVar.b().get(0);
                if (deviceIotTssBean instanceof LocalDeviceIotTssBean) {
                    x2(((LocalDeviceIotTssBean) deviceIotTssBean).getProfileBean());
                } else {
                    z2(aVar);
                }
            } else {
                M2(aVar.b());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(View view) {
        IotProfileBean iotProfileBean;
        if (this.f41011v1 == null) {
            this.f41011v1 = new sb.c();
        }
        if (!this.f41011v1.b(d.b("com/tplink/apps/feature/smart/onboarding/view/IoTTPLinkDeviceCategoryActivity", "lambda$initView$2", new Object[]{view})) && (iotProfileBean = (IotProfileBean) view.getTag()) != null) {
            A2(iotProfileBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(List list) {
        z2(new x8.a(list));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K2(int i10) {
        return String.format("%s: %s", new Object[]{((k) this.J).f52999g.getText(), String.valueOf(i10)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(List list) {
        int i10;
        List<x8.a> t22 = t2();
        if (list == null || list.isEmpty()) {
            this.f41009b1.q(t22);
            i10 = t22.size();
        } else {
            list.addAll(t2());
            this.f41009b1.q(list);
            i10 = this.S.w() + t22.size();
        }
        T t10 = this.J;
        ((k) t10).f52994b.setViewPager(((k) t10).f53000h);
        int i11 = 0;
        ((k) this.J).f52994b.setVisibility(this.f41009b1.getItemCount() > 1 ? 0 : 8);
        ((k) this.J).f52998f.setText(String.valueOf(i10));
        TextView textView = ((k) this.J).f52998f;
        if (i10 == 0) {
            i11 = 8;
        }
        textView.setVisibility(i11);
        com.tplink.design.util.accessibility.g.g(((k) this.J).f52999g).r(new f1(this, i10));
    }

    private void M2(List<DeviceIotTssBean> list) {
        IoTMultiTssDevicesFragment z32 = IoTMultiTssDevicesFragment.z3(list);
        z32.A3(new c1(this));
        z32.show(B0(), IoTMultiTssDevicesFragment.class.getSimpleName());
    }

    private String s2(IotProfileBean iotProfileBean) {
        if (iotProfileBean == null || iotProfileBean.getIotDeviceBean() == null || iotProfileBean.getIotDeviceBean().getCategory() == null) {
            return "light";
        }
        int i10 = a.f41012a[iotProfileBean.getIotDeviceBean().getCategory().ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "light" : IoTOnboardingDeviceModel.IotCategory.LIGHT_STRIP;
        }
        return ((iotProfileBean.getIotDeviceBean().getSubcategory() == null ? 0 : iotProfileBean.getIotDeviceBean().getSubcategory().intValue()) & 4) > 0 ? IoTOnboardingDeviceModel.IotCategory.PLUG : IoTOnboardingDeviceModel.IotCategory.SWITCH;
    }

    private List<x8.a> t2() {
        ArrayList arrayList = new ArrayList();
        for (IotProfileBean next : this.W) {
            if (next.getBadgeNumber() > 0) {
                LocalDeviceIotTssBean localDeviceIotTssBean = new LocalDeviceIotTssBean(next);
                localDeviceIotTssBean.initBean(this);
                arrayList.add(new x8.a(Collections.singletonList(localDeviceIotTssBean)));
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel u2(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = 2
            r2 = 1
            switch(r0) {
                case -889473228: goto L_0x0028;
                case 3444110: goto L_0x001e;
                case 102970646: goto L_0x0014;
                case 2123887279: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x0032
        L_0x000a:
            java.lang.String r0 = "light_strip"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0032
            r4 = r1
            goto L_0x0033
        L_0x0014:
            java.lang.String r0 = "light"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0032
            r4 = 3
            goto L_0x0033
        L_0x001e:
            java.lang.String r0 = "plug"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0032
            r4 = 0
            goto L_0x0033
        L_0x0028:
            java.lang.String r0 = "switch"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0032
            r4 = r2
            goto L_0x0033
        L_0x0032:
            r4 = -1
        L_0x0033:
            if (r4 == 0) goto L_0x0042
            if (r4 == r2) goto L_0x003f
            if (r4 == r1) goto L_0x003c
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r4 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.LOCAL_BULB
            return r4
        L_0x003c:
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r4 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.LOCAL_LIGHT_STRIP
            return r4
        L_0x003f:
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r4 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.LOCAL_SWITCH
            return r4
        L_0x0042:
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r4 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.LOCAL_PLUG
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.IoTTPLinkDeviceCategoryActivity.u2(java.lang.String):com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel v2(java.lang.String r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            r1 = -889473228(0xffffffffcafbb734, float:-8248218.0)
            r2 = 1
            if (r0 == r1) goto L_0x0029
            r1 = 3444110(0x348d8e, float:4.826226E-39)
            if (r0 == r1) goto L_0x001f
            r1 = 102970646(0x6233516, float:3.0695894E-35)
            if (r0 == r1) goto L_0x0015
            goto L_0x0033
        L_0x0015:
            java.lang.String r0 = "light"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 2
            goto L_0x0034
        L_0x001f:
            java.lang.String r0 = "plug"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = 0
            goto L_0x0034
        L_0x0029:
            java.lang.String r0 = "switch"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x0033
            r4 = r2
            goto L_0x0034
        L_0x0033:
            r4 = -1
        L_0x0034:
            if (r4 == 0) goto L_0x003e
            if (r4 == r2) goto L_0x003b
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r4 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.TP_LINK_SMART_BULB_OLD_FIRMWARE
            return r4
        L_0x003b:
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r4 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.TP_LINK_SMART_SWITCH_OLD_FIRMWARE
            return r4
        L_0x003e:
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel r4 = com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel.TP_LINK_SMART_PLUG_OLD_FIRMWARE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.IoTTPLinkDeviceCategoryActivity.v2(java.lang.String):com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel");
    }

    private g<Intent> w2() {
        return registerForActivityResult(new b.n(), new d1(this));
    }

    private void x2(IotProfileBean iotProfileBean) {
        IoTOnboardingActivity.r2(this, this.Y, u2(s2(iotProfileBean)));
    }

    private void y2(IotProfileBean iotProfileBean) {
        Bundle bundle = new Bundle();
        bundle.putString(IoTOtherDeviceTypeListActivity.f40995b1, IoTOnboardingDeviceModel.IoTBrand.TP_LINK);
        bundle.putString(IoTOtherDeviceTypeListActivity.f40996i1, s2(iotProfileBean));
        bundle.putSerializable(IoTOtherDeviceTypeListActivity.f40997v1, this.Z);
        Intent intent = new Intent(this, IoTTPLinkDeviceTypeListActivity.class);
        intent.putExtras(bundle);
        this.X.b(intent);
    }

    private void z2(@NonNull x8.a aVar) {
        IoTOnboardingActivity.t2(this, this.Y, aVar.b());
        this.S.T(aVar);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (IoTTPLinkDeviceCategoryViewModel) new w0(this).a(IoTTPLinkDeviceCategoryViewModel.class);
        C2();
        E2();
        this.S.x().j(this, new e1(this));
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.S.Q();
        ObjectAnimator objectAnimator = this.f41010i1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.S.p();
        ObjectAnimator objectAnimator = this.f41010i1;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r2 */
    public k t1(@Nullable Bundle bundle) {
        return k.c(getLayoutInflater());
    }
}
