package com.tplink.tpm5.component.quicksetup.view.common.alias;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import g7.b;
import gk.yb;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public abstract class MeshDeviceAliasSettingBaseFragment<V extends a> extends MeshOnboardingBaseFragment<yb, V> {

    /* renamed from: r  reason: collision with root package name */
    private static final String f77850r = "pag/onboarding/softap/mesh_onboarding_device_communication.pag";

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: C1 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Bitmap D1() {
        return BitmapFactory.decodeResource(getResources(), E1());
    }

    /* access modifiers changed from: protected */
    public abstract int E1();

    /* access modifiers changed from: protected */
    public void F1() {
        T t10 = this.f28066b;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public abstract void G1();

    /* access modifiers changed from: protected */
    public abstract void H1();

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        PAGFile R = ExtensionsKt.R(requireContext(), f77850r);
        R.replaceImage(0, PAGImage.FromBitmap(D1()));
        ((yb) this.f21616j).f86660e.setComposition(R);
        ((yb) this.f21616j).f86660e.setRepeatCount(0);
        b bVar = this.f21617k;
        PAGView pAGView = ((yb) this.f21616j).f86660e;
        Objects.requireNonNull(pAGView);
        bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        H1();
        G1();
        F1();
    }
}
