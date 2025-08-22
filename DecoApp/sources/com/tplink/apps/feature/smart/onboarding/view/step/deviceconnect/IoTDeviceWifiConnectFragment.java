package com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceConnectViewModel;
import com.tplink.libtpwifi.TPWifiConnectReceiver;
import com.tplink.libtpwifi.c;
import com.tplink.libtpwifi.d;
import com.tplink.libtpwifi.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import y8.p;

public class IoTDeviceWifiConnectFragment extends IoTBaseFragment<p, IoTDeviceConnectViewModel> {
    private static final int A = 30;

    /* renamed from: w  reason: collision with root package name */
    private static final String f41107w = "pag/iotonboarding/smart_iot_onboarding_connect.pag";

    /* renamed from: x  reason: collision with root package name */
    private static final String f41108x = "pag/iotonboarding/smart_iot_onboarding_connected.pag";

    /* renamed from: y  reason: collision with root package name */
    private static final int f41109y = 120;

    /* renamed from: z  reason: collision with root package name */
    private static final int f41110z = 35;

    /* renamed from: n  reason: collision with root package name */
    private io.reactivex.disposables.b f41111n;

    /* renamed from: o  reason: collision with root package name */
    private io.reactivex.disposables.b f41112o;

    /* renamed from: p  reason: collision with root package name */
    private io.reactivex.disposables.b f41113p;

    /* renamed from: q  reason: collision with root package name */
    private io.reactivex.disposables.b f41114q;

    /* renamed from: r  reason: collision with root package name */
    private TPWifiConnectReceiver f41115r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f41116s = false;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public String f41117t = null;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f41118u = false;

    /* renamed from: v  reason: collision with root package name */
    private Context f41119v;

    class a implements c {
        a() {
        }

        public void a(String str) {
            String unused = IoTDeviceWifiConnectFragment.this.f41117t = null;
            boolean unused2 = IoTDeviceWifiConnectFragment.this.f41116s = false;
        }

        public void b(String str, String str2) {
            if (!IoTDeviceWifiConnectFragment.this.f41116s && !d.f57313a.equals(str) && str != null) {
                if (str.equals("\"" + ((IoTDeviceConnectViewModel) IoTDeviceWifiConnectFragment.this.f41092j).G() + "\"")) {
                    boolean unused = IoTDeviceWifiConnectFragment.this.f41116s = true;
                    String unused2 = IoTDeviceWifiConnectFragment.this.f41117t = l.s().r();
                    if (!IoTDeviceWifiConnectFragment.this.R0() || !IoTDeviceWifiConnectFragment.this.isAdded()) {
                        boolean unused3 = IoTDeviceWifiConnectFragment.this.f41118u = true;
                    } else {
                        ((IoTDeviceConnectViewModel) IoTDeviceWifiConnectFragment.this.f41092j).j0(IoTDeviceWifiConnectFragment.this.getContext());
                    }
                }
            }
        }

        public void c(String str) {
            if (!TextUtils.isEmpty(str) && str.equals(IoTDeviceWifiConnectFragment.this.f41117t)) {
                String unused = IoTDeviceWifiConnectFragment.this.f41117t = null;
                boolean unused2 = IoTDeviceWifiConnectFragment.this.f41116s = false;
            }
        }
    }

    class b implements PAGView.PAGViewListener {
        b() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((p) IoTDeviceWifiConnectFragment.this.f28066b).f53132d.removeListener(this);
            IoTDeviceWifiConnectFragment.this.P1();
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private void O1() {
        g2();
        this.f41114q = z.interval(5, 3, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).subscribe(new n(this));
    }

    /* access modifiers changed from: private */
    public void P1() {
        if (this.f41095m != null) {
            m2();
            this.f41095m.l();
        }
    }

    private void Q1() {
        R1(1);
    }

    private void R1(int i10) {
        if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceUnableConnectFragment.Y1(this.f41094l, new l(this), i10), IoTDeviceUnableConnectFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public void S1(Integer num) {
        i2();
        if (num == null) {
            ((IoTDeviceConnectViewModel) this.f41092j).x();
            Q1();
        } else if (num.intValue() == 0) {
            b2();
        } else {
            ((IoTDeviceConnectViewModel) this.f41092j).x();
            R1(num.intValue());
        }
    }

    private void T1() {
        if (this.f41115r == null) {
            TPWifiConnectReceiver tPWifiConnectReceiver = new TPWifiConnectReceiver();
            this.f41115r = tPWifiConnectReceiver;
            tPWifiConnectReceiver.b(new a());
            z8.a.i(this.f41119v, this.f41115r, TPWifiConnectReceiver.a());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(Long l10) throws Exception {
        if (com.tplink.apps.feature.smart.onboarding.bean.d.g(getContext()) && !TextUtils.isEmpty(((IoTDeviceConnectViewModel) this.f41092j).G()) && !com.tplink.apps.feature.smart.onboarding.bean.d.c().equals(((IoTDeviceConnectViewModel) this.f41092j).G())) {
            this.f41116s = false;
            V v10 = this.f41092j;
            ((IoTDeviceConnectViewModel) v10).f0(((IoTDeviceConnectViewModel) v10).G(), (String) null, (String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(Long l10) throws Exception {
        if (!this.f41116s && this.f41095m != null) {
            i2();
            ((IoTDeviceConnectViewModel) this.f41092j).x();
            this.f41094l.b().setScanResults(new ArrayList());
            this.f41095m.V(this.f41094l);
            this.f41095m.t();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(Long l10) throws Exception {
        if (this.f41095m != null) {
            i2();
            ((IoTDeviceConnectViewModel) this.f41092j).x();
            Q1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(Long l10) throws Exception {
        if (this.f41095m != null) {
            i2();
            ((IoTDeviceConnectViewModel) this.f41092j).x();
            Q1();
        }
    }

    public static IoTDeviceWifiConnectFragment Y1(com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        Bundle bundle = new Bundle();
        com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
        IoTDeviceWifiConnectFragment ioTDeviceWifiConnectFragment = new IoTDeviceWifiConnectFragment();
        ioTDeviceWifiConnectFragment.setArguments(bundle);
        return ioTDeviceWifiConnectFragment;
    }

    private void Z1() {
        T1();
        if (l.s().A(((IoTDeviceConnectViewModel) this.f41092j).G())) {
            this.f41116s = true;
            this.f41117t = l.s().r();
            ((IoTDeviceConnectViewModel) this.f41092j).j0(getContext());
            return;
        }
        this.f41116s = false;
        this.f41117t = null;
        c2();
        V v10 = this.f41092j;
        ((IoTDeviceConnectViewModel) v10).y(((IoTDeviceConnectViewModel) v10).G(), (String) null, (String) null);
        O1();
    }

    private void a2() {
        this.f41116s = true;
        this.f41117t = null;
        ((IoTDeviceConnectViewModel) this.f41092j).j0(getContext());
    }

    private void c2() {
        h2();
        this.f41113p = z.timer(30, TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.a.c()).subscribe(new p(this));
    }

    /* access modifiers changed from: private */
    public void d2() {
        f2();
        e2();
        if (!com.tplink.apps.feature.smart.onboarding.bean.d.g(getContext()) || TextUtils.isEmpty(((IoTDeviceConnectViewModel) this.f41092j).G())) {
            a2();
        } else {
            Z1();
        }
    }

    private void e2() {
        j2();
        this.f41112o = z.timer(35, TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.a.c()).subscribe(new q(this));
    }

    private void f2() {
        k2();
        this.f41111n = z.timer(120, TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.a.c()).subscribe(new o(this));
    }

    private void g2() {
        io.reactivex.disposables.b bVar = this.f41114q;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41114q.dispose();
            this.f41114q = null;
        }
    }

    private void h2() {
        io.reactivex.disposables.b bVar = this.f41113p;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41113p.dispose();
            this.f41113p = null;
        }
    }

    private void i2() {
        k2();
        j2();
        h2();
        g2();
    }

    private void j2() {
        io.reactivex.disposables.b bVar = this.f41112o;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41112o.dispose();
            this.f41112o = null;
        }
    }

    private void k2() {
        io.reactivex.disposables.b bVar = this.f41111n;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41111n.dispose();
            this.f41111n = null;
        }
    }

    private void m2() {
        this.f41094l.b().setIotDeiceMac(((IoTDeviceConnectViewModel) this.f41092j).F());
        this.f41094l.b().setDeviceLocationInfo(((IoTDeviceConnectViewModel) this.f41092j).D());
        if (((IoTDeviceConnectViewModel) this.f41092j).N()) {
            this.f41094l.b().setIotDevice(((IoTDeviceConnectViewModel) this.f41092j).E());
        } else {
            this.f41094l.b().setDeviceContext(((IoTDeviceConnectViewModel) this.f41092j).C());
        }
        this.f41095m.V(this.f41094l);
    }

    /* access modifiers changed from: protected */
    /* renamed from: N1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void b2() {
        ((p) this.f28066b).f53131c.setText(c.i.mp_iot_quicksetup_no_bluetooth_found_m5);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), f41108x);
        Load.replaceImage(1, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f41093k.getDeviceImageRes())));
        ((p) this.f28066b).f53132d.stop();
        ((p) this.f28066b).f53132d.setProgress(0.0d);
        ((p) this.f28066b).f53132d.setComposition(Load);
        ((p) this.f28066b).f53132d.setRepeatCount(1);
        ((p) this.f28066b).f53132d.addListener(new b());
        g7.b J0 = J0();
        PAGView pAGView = ((p) this.f28066b).f53132d;
        Objects.requireNonNull(pAGView);
        J0.post(new a(pAGView));
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (this.f41118u) {
            this.f41118u = false;
            ((IoTDeviceConnectViewModel) this.f41092j).j0(getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        ((p) this.f28066b).getRoot().post(new k(this));
    }

    public void l2(Context context) {
        TPWifiConnectReceiver tPWifiConnectReceiver = this.f41115r;
        if (tPWifiConnectReceiver != null) {
            if (context != null) {
                context.unregisterReceiver(tPWifiConnectReceiver);
            }
            this.f41115r = null;
        }
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f41119v = context.getApplicationContext();
    }

    public void onDestroy() {
        super.onDestroy();
        i2();
    }

    public void onDetach() {
        super.onDetach();
        l2(this.f41119v);
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceConnectViewModel> p1() {
        return IoTDeviceConnectViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        ((IoTDeviceConnectViewModel) this.f41092j).I(this.f41094l.b(), requireContext());
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((p) this.f28066b).f53134f);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), f41107w);
        Load.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f41093k.getDeviceImageRes())));
        ((p) this.f28066b).f53132d.setComposition(Load);
        ((p) this.f28066b).f53132d.setRepeatCount(0);
        ((p) this.f28066b).f53132d.play();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTDeviceConnectViewModel) this.f41092j).H().j(this, new m(this));
    }
}
