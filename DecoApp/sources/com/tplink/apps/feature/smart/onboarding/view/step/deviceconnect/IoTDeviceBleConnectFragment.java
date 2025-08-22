package com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceConnectViewModel;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import y8.p;

public class IoTDeviceBleConnectFragment extends IoTBaseFragment<p, IoTDeviceConnectViewModel> {

    /* renamed from: n  reason: collision with root package name */
    private static final String f41096n = "pag/iotonboarding/smart_iot_onboarding_connect.pag";

    /* renamed from: o  reason: collision with root package name */
    private static final String f41097o = "pag/iotonboarding/smart_iot_onboarding_connected.pag";

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((p) IoTDeviceBleConnectFragment.this.f28066b).f53132d.removeListener(this);
            IoTDeviceBleConnectFragment.this.B1();
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    /* access modifiers changed from: private */
    public void B1() {
        if (this.f41095m != null) {
            H1();
            this.f41095m.l();
        }
    }

    private void C1() {
        if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceUnableConnectFragment.X1(this.f41094l, new c(this)), IoTDeviceUnableConnectFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public void D1(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            G1();
            return;
        }
        ((IoTDeviceConnectViewModel) this.f41092j).x();
        C1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1() {
        ((IoTDeviceConnectViewModel) this.f41092j).i0(requireContext());
    }

    public static IoTDeviceBleConnectFragment F1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        b.g(bundle, cVar);
        IoTDeviceBleConnectFragment ioTDeviceBleConnectFragment = new IoTDeviceBleConnectFragment();
        ioTDeviceBleConnectFragment.setArguments(bundle);
        return ioTDeviceBleConnectFragment;
    }

    private void H1() {
        this.f41094l.b().setIotDeiceMac(((IoTDeviceConnectViewModel) this.f41092j).F());
        this.f41094l.b().setDeviceLocationInfo(((IoTDeviceConnectViewModel) this.f41092j).D());
        if (!((IoTDeviceConnectViewModel) this.f41092j).N() && !((IoTDeviceConnectViewModel) this.f41092j).L()) {
            this.f41094l.b().setDeviceContext(((IoTDeviceConnectViewModel) this.f41092j).C());
        }
        this.f41095m.V(this.f41094l);
    }

    /* access modifiers changed from: protected */
    /* renamed from: A1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((p) this.f28066b).f53131c.setText(c.i.mp_iot_quicksetup_no_bluetooth_found_m5);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), f41097o);
        Load.replaceImage(1, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f41093k.getDeviceImageRes())));
        ((p) this.f28066b).f53132d.stop();
        ((p) this.f28066b).f53132d.setProgress(0.0d);
        ((p) this.f28066b).f53132d.setComposition(Load);
        ((p) this.f28066b).f53132d.setRepeatCount(1);
        ((p) this.f28066b).f53132d.addListener(new a());
        g7.b J0 = J0();
        PAGView pAGView = ((p) this.f28066b).f53132d;
        Objects.requireNonNull(pAGView);
        J0.post(new a(pAGView));
    }

    public void onDestroy() {
        super.onDestroy();
        V v10 = this.f41092j;
        if (v10 != null) {
            ((IoTDeviceConnectViewModel) v10).x();
        }
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceConnectViewModel> p1() {
        return IoTDeviceConnectViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceConnectViewModel) this.f41092j).I(this.f41094l.b(), requireContext());
        ((IoTDeviceConnectViewModel) this.f41092j).i0(requireContext());
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((p) this.f28066b).f53134f);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), f41096n);
        Load.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f41093k.getDeviceImageRes())));
        Load.replaceImage(2, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), c.h.mp_iot_ic_ble_search_device_by_phone)));
        ((p) this.f28066b).f53132d.setComposition(Load);
        ((p) this.f28066b).f53132d.setRepeatCount(0);
        ((p) this.f28066b).f53132d.play();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceConnectViewModel) this.f41092j).B().j(this, new b(this));
    }
}
