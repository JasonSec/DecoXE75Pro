package com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.oldfirmware;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.EnumIotScanStatus;
import com.tplink.apps.data.iot.client.model.base.IotBrandVendor;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.IoTDeviceUnableConnectFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceSearchViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import org.libpag.PAGFile;
import sb.c;
import sb.d;
import y8.b0;

@AndroidEntryPoint
public class IoTDeviceSearchFragment extends a<b0, IoTDeviceSearchViewModel> {

    /* renamed from: y  reason: collision with root package name */
    private static final String f41556y = "pag/iotonboarding/smart_iot_onboarding_search.pag";

    /* renamed from: s  reason: collision with root package name */
    private b0 f41557s;

    /* renamed from: t  reason: collision with root package name */
    private long f41558t = 0;

    /* renamed from: u  reason: collision with root package name */
    private int f41559u = 60;

    /* renamed from: v  reason: collision with root package name */
    private int f41560v = 80;

    /* renamed from: w  reason: collision with root package name */
    private b f41561w;

    /* renamed from: x  reason: collision with root package name */
    private c f41562x;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41563a;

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
                f41563a = r0
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41563a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41563a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.HUE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41563a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.BLE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41563a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.ZIGBEE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.oldfirmware.IoTDeviceSearchFragment.a.<clinit>():void");
        }
    }

    private void G1(boolean z10) {
        HueBridgeBean v10 = ((IoTDeviceSearchViewModel) this.f41092j).v();
        if (this.f41095m != null && v10 != null) {
            v10.setInet_status(z10 ? EnumIotInetStatus.RESET : EnumIotInetStatus.OFFLINE);
            this.f41095m.g(IoTDeviceHueBridgeOfflineFragment.J1(this.f41094l, v10, new h(this)), IoTDeviceHueBridgeOfflineFragment.class.getSimpleName());
        }
    }

    private void H1() {
        if (IoTOnboardingDeviceModel.IotCategory.HUEBRIDGE.equals(this.f41093k.getCategoryType())) {
            if (this.f41094l.b().getHueBridgeId() == null || this.f41094l.b().getHueBridgeId().isEmpty()) {
                this.f41559u = 5;
                return;
            }
        } else if (!"light".equals(this.f41093k.getCategoryType())) {
            return;
        }
        this.f41559u = 50;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f41562x == null) {
            this.f41562x = new c();
        }
        if (!this.f41562x.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/searchdevice/oldfirmware/IoTDeviceSearchFragment", "lambda$initView$0", new Object[]{view}))) {
            Q1();
            ((IoTDeviceSearchViewModel) this.f41092j).J();
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.l();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(Long l10) throws Exception {
        R1(k.a(null, (Throwable) null));
    }

    private void K1() {
        Q1();
        e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
        if (eVar != null) {
            eVar.l();
        }
        V v10 = this.f41092j;
        if (v10 != null && !((IoTDeviceSearchViewModel) v10).A()) {
            ((IoTDeviceSearchViewModel) this.f41092j).J();
        }
    }

    public static IoTDeviceSearchFragment L1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceSearchFragment ioTDeviceSearchFragment = new IoTDeviceSearchFragment();
        ioTDeviceSearchFragment.setArguments(bundle);
        return ioTDeviceSearchFragment;
    }

    private void M1(int i10) {
        this.f41557s.f52744d.setText(getString(c.i.mp_iot_smart_iot_found_device_choose_tip, Integer.valueOf(i10), Integer.valueOf((int) (((long) this.f41559u) - ((System.currentTimeMillis() - this.f41558t) / 1000)))));
    }

    private void N1() {
        ((b0) this.f28066b).f52745e.setComposition(PAGFile.Load(getResources().getAssets(), f41556y));
        ((b0) this.f28066b).f52745e.setRepeatCount(0);
        ((b0) this.f28066b).f52745e.play();
    }

    /* access modifiers changed from: private */
    public void O1() {
        ((IoTDeviceSearchViewModel) this.f41092j).H();
        this.f41558t = System.currentTimeMillis();
        P1();
    }

    private void P1() {
        Q1();
        this.f41561w = z.timer((long) this.f41560v, TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.a.c()).subscribe(new j(this));
    }

    private void Q1() {
        b bVar = this.f41561w;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41561w.dispose();
            this.f41561w = null;
        }
    }

    /* access modifiers changed from: private */
    public void R1(k<c5.d> kVar) {
        c5.d c10 = kVar.c();
        if (!kVar.j()) {
            Throwable d10 = kVar.d();
            if (d10 instanceof IoTOnboardingException) {
                IoTOnboardingException ioTOnboardingException = (IoTOnboardingException) d10;
                if ("need_update_iot_firmware".equals(ioTOnboardingException.getMessage()) && this.f41095m != null) {
                    Q1();
                    this.f41095m.g(IoTDeviceUnableConnectFragment.Y1(this.f41094l, (IoTDeviceUnableConnectFragment.b) null, 2), IoTDeviceUnableConnectFragment.class.getSimpleName());
                    return;
                } else if (-3004 == ioTOnboardingException.getErrCode() && this.f41095m != null) {
                    this.f41094l.b().setCoordinatorReset(true);
                    this.f41095m.V(this.f41094l);
                }
            }
        } else if (EnumIotScanStatus.SCANNING == c10.b()) {
            if (this.f41093k.getModule() == EnumIotModuleType.ZIGBEE && !((IoTDeviceSearchViewModel) this.f41092j).t().isEmpty()) {
                this.f41557s.f52743c.setVisibility(0);
                this.f41557s.f52743c.setClickable(true);
                M1(((IoTDeviceSearchViewModel) this.f41092j).t().size());
                return;
            }
            return;
        }
        K1();
    }

    /* access modifiers changed from: private */
    public void S1(k<Integer> kVar) {
        boolean z10;
        int intValue = kVar.c().intValue();
        if (!kVar.j()) {
            Q1();
            ((IoTDeviceSearchViewModel) this.f41092j).J();
            if (!EnumIotModuleType.HUE.equals(this.f41093k.getModule()) || !"light".equals(this.f41093k.getCategoryType())) {
                e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
                if (eVar != null) {
                    eVar.l();
                    return;
                }
                return;
            }
            if (intValue == -3002) {
                z10 = false;
            } else if (intValue == -3201) {
                z10 = true;
            } else {
                return;
            }
            G1(z10);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public b0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        b0 d10 = b0.d(layoutInflater, viewGroup, false);
        this.f41557s = d10;
        j1(d10.f52746f);
        return this.f41557s;
    }

    public void onDestroy() {
        super.onDestroy();
        V v10 = this.f41092j;
        if (v10 != null && !((IoTDeviceSearchViewModel) v10).A()) {
            ((IoTDeviceSearchViewModel) this.f41092j).J();
        }
        Q1();
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceSearchViewModel> p1() {
        return IoTDeviceSearchViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        int i10;
        IoTOnboardingDeviceModel ioTOnboardingDeviceModel = this.f41093k;
        if (ioTOnboardingDeviceModel != null) {
            int i11 = a.f41563a[ioTOnboardingDeviceModel.getModule().ordinal()];
            if (i11 == 1 || i11 == 2) {
                i10 = 30;
            } else if (i11 != 3) {
                i10 = i11 != 4 ? 180 : 60;
            } else {
                H1();
                this.f41560v = this.f41559u + 20;
            }
            this.f41559u = i10;
            this.f41560v = this.f41559u + 20;
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        this.f41557s.f52743c.setOnClickListener(new i(this));
        this.f41557s.f52743c.setVisibility(4);
        this.f41557s.f52743c.setClickable(false);
        if (this.f41093k.getBrandVendor() == IotBrandVendor.OTHER) {
            this.f41557s.f52744d.setText(c.i.mp_iot_iot_lights_searching_other_device);
        } else {
            this.f41557s.f52744d.setText(getString(c.i.mp_iot_iot_lights_searching_common_hint, String.valueOf(this.f41559u)));
        }
        N1();
        O1();
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceSearchViewModel) this.f41092j).u().j(this, new k(this));
        ((IoTDeviceSearchViewModel) this.f41092j).y().j(this, new l(this));
    }
}
