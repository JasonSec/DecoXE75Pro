package com.tplink.tpm5.component.quicksetup.view.ap.step.softap;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshISPInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.hd;
import java.math.BigDecimal;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class MeshISPBindFragment extends MeshConnectBaseFragment {
    private static final String A = "pag/onboarding/wificonnect/mesh_onboarding_wifi_connect_succeed.pag";
    private static final String B = "Vodafone";

    /* renamed from: z  reason: collision with root package name */
    private static final String f77169z = "pag/onboarding/wificonnect/mesh_onboarding_wifi_connecting.pag";

    /* renamed from: x  reason: collision with root package name */
    private MeshISPInfoBean f77170x;

    /* renamed from: y  reason: collision with root package name */
    private c f77171y;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
        }

        public void onAnimationRepeat(PAGView pAGView) {
            MeshISPBindFragment.this.k3(MeshISPBindFragment.A, 1);
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private boolean r3(String str) {
        return "nzvdf".equals(str) || "One NZ".equals(str) || B.equalsIgnoreCase(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(View view) {
        if (this.f77171y == null) {
            this.f77171y = new c();
        }
        if (!this.f77171y.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/softap/MeshISPBindFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f77875o.T();
        }
    }

    @NonNull
    public static MeshISPBindFragment t3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshISPBindFragment meshISPBindFragment = new MeshISPBindFragment();
        meshISPBindFragment.setArguments(bundle);
        return meshISPBindFragment;
    }

    /* access modifiers changed from: protected */
    public void c3(String str) {
        if (str != null) {
            ((hd) this.f21616j).f82405b.O();
            td.a.g("isp_error_code", str);
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2037935840:
                    if (str.equals(j.f75282d)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -306531264:
                    if (str.equals("ERROR_CODE_LOCATION_OFF")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 878721494:
                    if (str.equals("ERROR_CODE_NO_LOCATION_PERMISSION")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1687382475:
                    if (str.equals(t0.M4)) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    M2();
                    return;
                case 1:
                    I2();
                    return;
                case 2:
                    A2();
                    return;
                case 3:
                    E2();
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void k3(String str, int i10) {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), str);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), q1())));
            ((hd) this.f21616j).f82410g.setComposition(R);
            ((hd) this.f21616j).f82410g.setRepeatCount(i10);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((hd) this.f21616j).f82410g;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        }
    }

    /* access modifiers changed from: protected */
    public void m3() {
        if (BigDecimal.valueOf((double) ((hd) this.f21616j).f82410g.getAnimationScale(getContext())).compareTo(BigDecimal.ZERO) == 0) {
            k3(A, 1);
        } else {
            ((hd) this.f21616j).f82410g.addListener(new a());
        }
    }

    /* access modifiers changed from: protected */
    public void t1() {
        super.t1();
        this.f77875o.r3();
        this.f77875o.c3(true);
        this.f77875o.r3();
        this.f77170x = this.f77876p.b().getIspInfoBean();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        String str;
        TextView textView;
        j1(((hd) this.f21616j).f82415l.f22378b);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((hd) this.f21616j).f82408e.setVisibility(8);
        ((hd) this.f21616j).f82406c.setVisibility(0);
        ((hd) this.f21616j).f82406c.setText(R.string.quicksetup_isp_tips);
        ((hd) this.f21616j).f82414k.setVisibility(0);
        ((hd) this.f21616j).f82414k.setText(this.f77170x.getIspSSID());
        if (this.f77170x.getIspDisplayName() == null) {
            if (!TextUtils.isEmpty(this.f77170x.getIspName())) {
                textView = ((hd) this.f21616j).f82407d;
                Object[] objArr = new Object[1];
                objArr[0] = r3(this.f77170x.getIspName()) ? getString(R.string.isp_vodafone) : this.f77170x.getIspName().toUpperCase();
                str = getString(R.string.quicksetup_isp_name, objArr);
            }
            ((hd) this.f21616j).f82407d.setVisibility(8);
            ((hd) this.f21616j).f82405b.setVisibility(0);
            ((hd) this.f21616j).f82405b.setOnClickListener(new k(this));
            k3(f77169z, 0);
            T t10 = this.f21616j;
            g.x(((hd) t10).f82415l.f22378b, ((hd) t10).f82406c);
        }
        if (!this.f77170x.getIspDisplayName().isEmpty()) {
            textView = ((hd) this.f21616j).f82407d;
            str = this.f77170x.getIspDisplayName();
        }
        ((hd) this.f21616j).f82407d.setVisibility(8);
        ((hd) this.f21616j).f82405b.setVisibility(0);
        ((hd) this.f21616j).f82405b.setOnClickListener(new k(this));
        k3(f77169z, 0);
        T t102 = this.f21616j;
        g.x(((hd) t102).f82415l.f22378b, ((hd) t102).f82406c);
        textView.setText(str);
        ((hd) this.f21616j).f82407d.setVisibility(0);
        ((hd) this.f21616j).f82405b.setVisibility(0);
        ((hd) this.f21616j).f82405b.setOnClickListener(new k(this));
        k3(f77169z, 0);
        T t1022 = this.f21616j;
        g.x(((hd) t1022).f82415l.f22378b, ((hd) t1022).f82406c);
    }
}
