package com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.wire.switchs.threeway;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.view.flow.content.b;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.design.view.flow.template.g;
import com.tplink.apps.feature.smart.onboarding.view.step.installguide.tplink.newfirmware.CommonWebViewFragment;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import sb.c;
import sb.d;
import y8.h0;

public class UnExpectedWiresDeadEndFragment extends BaseMvvmFragment<h0> implements g {

    /* renamed from: m  reason: collision with root package name */
    private static final String f41351m = "UnExpectedWiresDeadEndFragment";

    /* renamed from: n  reason: collision with root package name */
    public static final String f41352n = "INCOMPATIBLE_WIRING";

    /* renamed from: o  reason: collision with root package name */
    public static final String f41353o = "UNUSUAL_WIRING";

    /* renamed from: p  reason: collision with root package name */
    public static final String f41354p = "INCOMPATIBLE_VOLTAGE";

    /* renamed from: q  reason: collision with root package name */
    public static final String f41355q = "NOT_A_THREE_WAY";

    /* renamed from: r  reason: collision with root package name */
    public static final String f41356r = "TOO_MANY_WIRES";

    /* renamed from: s  reason: collision with root package name */
    public static final String f41357s = "NEUTRAL_REQUIRED";

    /* renamed from: t  reason: collision with root package name */
    private static final String f41358t;

    /* renamed from: j  reason: collision with root package name */
    private e f41359j;

    /* renamed from: k  reason: collision with root package name */
    private String f41360k;

    /* renamed from: l  reason: collision with root package name */
    private c f41361l;

    static {
        String simpleName = UnExpectedWiresDeadEndFragment.class.getSimpleName();
        f41358t = simpleName + ".EXTRA_EXTERNAL_URL";
    }

    private IoTPageViewModel s1() {
        IoTPageViewModel ioTPageViewModel = (IoTPageViewModel) b.b(getArguments(), "EXTRA_PAGE_VIEW_MODEL", IoTPageViewModel.class);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f41358t;
            if (arguments.containsKey(str)) {
                this.f41360k = getArguments().getString(str);
            }
        }
        return ioTPageViewModel;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(View view) {
        if (this.f41361l == null) {
            this.f41361l = new c();
        }
        if (!this.f41361l.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/UnExpectedWiresDeadEndFragment", "lambda$subscribeViewModel$0", new Object[]{view})) && !TextUtils.isEmpty(this.f41360k)) {
            Bundle bundle = new Bundle();
            bundle.putString(CommonWebViewFragment.f41302l, this.f41360k);
            CommonWebViewFragment r12 = CommonWebViewFragment.r1(bundle);
            r12.F(this.f41359j);
            this.f41359j.g(r12, CommonWebViewFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(View view) {
        if (this.f41361l == null) {
            this.f41361l = new c();
        }
        if (!this.f41361l.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/UnExpectedWiresDeadEndFragment", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            this.f41359j.e();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(View view) {
        if (this.f41361l == null) {
            this.f41361l = new c();
        }
        if (!this.f41361l.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/installguide/tplink/newfirmware/wire/switchs/threeway/UnExpectedWiresDeadEndFragment", "lambda$subscribeViewModel$2", new Object[]{view}))) {
            this.f41359j.s();
        }
    }

    public static UnExpectedWiresDeadEndFragment w1(IoTPageViewModel ioTPageViewModel, String str) {
        Bundle bundle = new Bundle();
        b.e(bundle, "EXTRA_PAGE_VIEW_MODEL", ioTPageViewModel);
        bundle.putString(f41358t, str);
        UnExpectedWiresDeadEndFragment unExpectedWiresDeadEndFragment = new UnExpectedWiresDeadEndFragment();
        unExpectedWiresDeadEndFragment.setArguments(bundle);
        return unExpectedWiresDeadEndFragment;
    }

    public void F(e eVar) {
        this.f41359j = eVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        IoTPageViewModel s12 = s1();
        if (s12 != null) {
            new com.tplink.apps.feature.smart.onboarding.view.template.e(((h0) this.f28066b).getRoot()).c(new IoTPageViewModel.b(s12).U(1).b0(new a(this)).h0(new b(this)).W(new c(this)).I());
        }
    }

    public boolean m() {
        this.f41359j.e();
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: r1 */
    public h0 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return h0.d(layoutInflater, viewGroup, false);
    }
}
