package com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.newfirmware;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceNewFirmwareSearchViewModel;
import io.reactivex.android.schedulers.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import y8.p;

public class IoTDeviceNewFirmwareSearchFragment extends IoTBaseFragment<p, IoTDeviceNewFirmwareSearchViewModel> {

    /* renamed from: o  reason: collision with root package name */
    private static final String f41521o = "pag/iotonboarding/smart_iot_onboarding_communication.pag";

    /* renamed from: p  reason: collision with root package name */
    private static final int f41522p = 50;

    /* renamed from: n  reason: collision with root package name */
    private b f41523n;

    private void A1() {
        B1(1);
    }

    private void B1(int i10) {
        if (this.f41095m != null) {
            IoTDeviceNewFirmwareSearchViewModel ioTDeviceNewFirmwareSearchViewModel = (IoTDeviceNewFirmwareSearchViewModel) this.f41092j;
            Objects.requireNonNull(ioTDeviceNewFirmwareSearchViewModel);
            this.f41095m.g(IoTDeviceUnableConnectDecoFragment.P1(new b(ioTDeviceNewFirmwareSearchViewModel), i10, this.f41094l), IoTDeviceUnableConnectDecoFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public void C1(Boolean bool) {
        if (bool == null) {
            ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).T();
            H1();
        } else if (bool.booleanValue()) {
            this.f41094l.b().setAddedIoTDeviceIdList(((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).t());
            e<IoTOnboardingCriteria, OnboardingStep> eVar = this.f41095m;
            if (eVar != null) {
                eVar.V(this.f41094l);
                this.f41095m.l();
            }
            I1();
            V v10 = this.f41092j;
            if (v10 != null) {
                ((IoTDeviceNewFirmwareSearchViewModel) v10).s();
                if (!((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).I()) {
                    ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).U();
                }
            }
        } else {
            A1();
        }
    }

    /* access modifiers changed from: private */
    public void D1(Integer num) {
        if (num == null) {
            I1();
            ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).s();
            A1();
        } else if (num.intValue() != 0) {
            I1();
            ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).s();
            B1(num.intValue());
        } else if (((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).H()) {
            I1();
            IoTTapoDeviceInheritFragment.Z2(this.f41094l).show(getChildFragmentManager(), IoTTapoDeviceInheritFragment.class.getName());
        } else {
            F1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(Long l10) throws Exception {
        D1(1);
    }

    private void F1() {
        I1();
        if (this.f41095m != null) {
            this.f41094l.b().setFoundDeviceIdList(((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).A());
            this.f41095m.V(this.f41094l);
            this.f41095m.l();
        }
        V v10 = this.f41092j;
        if (v10 != null) {
            ((IoTDeviceNewFirmwareSearchViewModel) v10).s();
            if (!((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).I()) {
                ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).U();
            }
        }
    }

    public static IoTDeviceNewFirmwareSearchFragment G1(c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceNewFirmwareSearchFragment ioTDeviceNewFirmwareSearchFragment = new IoTDeviceNewFirmwareSearchFragment();
        ioTDeviceNewFirmwareSearchFragment.setArguments(bundle);
        return ioTDeviceNewFirmwareSearchFragment;
    }

    private void H1() {
        I1();
        this.f41523n = z.timer(50, TimeUnit.SECONDS).observeOn(a.c()).subscribe(new c(this));
    }

    private void I1() {
        b bVar = this.f41523n;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41523n.dispose();
            this.f41523n = null;
        }
    }

    public void onDestroy() {
        super.onDestroy();
        I1();
        V v10 = this.f41092j;
        if (v10 != null) {
            ((IoTDeviceNewFirmwareSearchViewModel) v10).s();
            if (!((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).I()) {
                ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).U();
            }
        }
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceNewFirmwareSearchViewModel> p1() {
        return IoTDeviceNewFirmwareSearchViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).S();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((p) this.f28066b).f53134f);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), f41521o);
        Load.replaceImage(0, PAGImage.FromBitmap(z8.a.h(requireContext(), this.f41093k.getDeviceImageRes())));
        ((p) this.f28066b).f53132d.setComposition(Load);
        ((p) this.f28066b).f53132d.setRepeatCount(0);
        ((p) this.f28066b).f53132d.play();
        ((p) this.f28066b).f53131c.setText(c.i.mp_iot_quicksetup_connect_to_deco_network);
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).u().j(this, new d(this));
        ((IoTDeviceNewFirmwareSearchViewModel) this.f41092j).x().j(this, new e(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: z1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }
}
