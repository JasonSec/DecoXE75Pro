package com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.IotOnBoardingAnalysisBean;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.special.MatterPayloadContainerFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterBleConnectViewModel;
import com.tplink.tpble.c0;
import com.tplink.tpm5.component.analysis.bean.OcrAnalysisBean;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import y8.p;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 @2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001AB\u0007¢\u0006\u0004\b>\u0010?J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J$\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH\u0014J\b\u0010\u001c\u001a\u00020\u0004H\u0014J\b\u0010\u001d\u001a\u00020\u0004H\u0014J\b\u0010\u001e\u001a\u00020\u0004H\u0014J\b\u0010\u001f\u001a\u00020\u0004H\u0014J\b\u0010 \u001a\u00020\u0004H\u0014R\u001c\u0010%\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020!8\u0002XD¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010)\u001a\u00020!8\u0002XD¢\u0006\u0006\n\u0004\b(\u0010$R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00101\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u0016\u00103\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u0016\u00105\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\"\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!07068\u0002@\u0002X.¢\u0006\u0006\n\u0004\b8\u00109R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020;\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00109¨\u0006B"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleConnectFragment;", "Lcom/tplink/apps/feature/smart/onboarding/view/step/IoTBaseFragment;", "Ly8/p;", "Lcom/tplink/apps/feature/smart/onboarding/viewmodel/matter/IoTMatterBleConnectViewModel;", "Lkotlin/d1;", "j2", "t2", "p2", "", "W1", "V1", "U1", "T1", "s2", "g2", "u2", "l2", "b2", "k2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "S1", "Ljava/lang/Class;", "p1", "v1", "r1", "q1", "h1", "g1", "", "kotlin.jvm.PlatformType", "n", "Ljava/lang/String;", "TAG", "o", "PAG_FILE_CONNECT", "p", "PAG_FILE_CONNECTED", "", "q", "Z", "mFragmentVisibleFirst", "r", "mIsConnecting", "s", "mShowingLocationDialog", "t", "mShowingBleDialog", "u", "mRequestingBleOpen", "Landroidx/activity/result/g;", "", "v", "Landroidx/activity/result/g;", "mLauncher", "Landroid/content/Intent;", "w", "mEnableSettingLauncher", "<init>", "()V", "x", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public final class MatterBleConnectFragment extends IoTBaseFragment<p, IoTMatterBleConnectViewModel> {
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final a f41122x = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final String f41123n = MatterBleConnectFragment.class.getSimpleName();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final String f41124o = "pag/iotonboarding/smart_iot_onboarding_connect.pag";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final String f41125p = "pag/iotonboarding/smart_iot_onboarding_connected.pag";

    /* renamed from: q  reason: collision with root package name */
    private boolean f41126q = true;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f41127r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f41128s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f41129t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f41130u;

    /* renamed from: v  reason: collision with root package name */
    private g<String[]> f41131v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private g<Intent> f41132w;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleConnectFragment$a;", "", "Lcom/tplink/apps/design/view/flow/c;", "Lcom/tplink/apps/feature/smart/onboarding/bean/IoTOnboardingCriteria;", "Lcom/tplink/apps/feature/smart/onboarding/view/flow/base/OnboardingStep;", "onboardingContext", "Lcom/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleConnectFragment;", "a", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MatterBleConnectFragment a(@Nullable c<IoTOnboardingCriteria, OnboardingStep> cVar) {
            Bundle bundle = new Bundle();
            com.tplink.apps.design.view.flow.content.b.g(bundle, cVar);
            MatterBleConnectFragment matterBleConnectFragment = new MatterBleConnectFragment();
            matterBleConnectFragment.setArguments(bundle);
            return matterBleConnectFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/smart/onboarding/view/step/deviceconnect/MatterBleConnectFragment$b", "Lorg/libpag/PAGView$PAGViewListener;", "Lorg/libpag/PAGView;", "view", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "onAnimationUpdate", "onboarding_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PAGView.PAGViewListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MatterBleConnectFragment f41133a;

        b(MatterBleConnectFragment matterBleConnectFragment) {
            this.f41133a = matterBleConnectFragment;
        }

        public void onAnimationCancel(@NotNull PAGView pAGView) {
            f0.p(pAGView, "view");
        }

        public void onAnimationEnd(@NotNull PAGView pAGView) {
            f0.p(pAGView, "view");
            MatterBleConnectFragment.O1(this.f41133a).f53132d.removeListener(this);
            e L1 = this.f41133a.f41095m;
            if (L1 != null) {
                L1.l();
            }
        }

        public void onAnimationRepeat(@NotNull PAGView pAGView) {
            f0.p(pAGView, "view");
        }

        public void onAnimationStart(@NotNull PAGView pAGView) {
            f0.p(pAGView, "view");
        }

        public void onAnimationUpdate(@NotNull PAGView pAGView) {
            f0.p(pAGView, "view");
        }
    }

    public static final /* synthetic */ p O1(MatterBleConnectFragment matterBleConnectFragment) {
        return (p) matterBleConnectFragment.N0();
    }

    /* access modifiers changed from: private */
    public final void T1() {
        IoTOnboardingCriteria b10;
        com.tplink.apps.feature.smart.onboarding.bean.b matterOnboardingBean;
        td.a.l(this.f41123n, "checkBLEOpen");
        if (c0.c(requireContext())) {
            td.a.l(this.f41123n, "checkBLEOpen:is open");
            c<IoTOnboardingCriteria, OnboardingStep> cVar = this.f41094l;
            if (cVar != null && (b10 = cVar.b()) != null && (matterOnboardingBean = b10.getMatterOnboardingBean()) != null && matterOnboardingBean.b() != null) {
                s2();
                return;
            }
            return;
        }
        td.a.l(this.f41123n, "checkBLEOpen:request open");
        g2();
    }

    private final void U1() {
        td.a.l(this.f41123n, "checkGPSOpen");
        if (!d.j(requireContext())) {
            td.a.l(this.f41123n, "checkGPSOpen：closed");
            l2();
            return;
        }
        td.a.l(this.f41123n, "checkGPSOpen：opened");
        ((IoTMatterBleConnectViewModel) this.f41092j).r();
    }

    private final int V1() {
        return Build.VERSION.SDK_INT >= 31 ? c.i.mp_iot_matter_nearby_permission_content : c.i.mp_iot_location_access_content;
    }

    private final int W1() {
        return Build.VERSION.SDK_INT >= 31 ? c.i.mp_iot_mesh_onboarding_grand_nearby_devices_find_deco : c.i.mp_iot_location_access_title;
    }

    /* access modifiers changed from: private */
    public static final void X1(MatterBleConnectFragment matterBleConnectFragment, Map map) {
        f0.p(matterBleConnectFragment, "this$0");
        boolean z10 = true;
        for (Boolean booleanValue : map.values()) {
            if (!booleanValue.booleanValue()) {
                z10 = false;
            }
        }
        if (z10) {
            td.a.l(matterBleConnectFragment.f41123n, "grant permission");
            matterBleConnectFragment.U1();
            return;
        }
        matterBleConnectFragment.p2();
    }

    /* access modifiers changed from: private */
    public static final void Y1(MatterBleConnectFragment matterBleConnectFragment, ActivityResult activityResult) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.f41129t = false;
        if (matterBleConnectFragment.f41130u) {
            matterBleConnectFragment.f41130u = false;
            matterBleConnectFragment.J0().post(new t(matterBleConnectFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final void Z1(MatterBleConnectFragment matterBleConnectFragment) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.b2();
    }

    @JvmStatic
    @NotNull
    public static final MatterBleConnectFragment a2(@Nullable com.tplink.apps.design.view.flow.c<IoTOnboardingCriteria, OnboardingStep> cVar) {
        return f41122x.a(cVar);
    }

    private final void b2() {
        td.a.l(this.f41123n, "requestBlueToothPermission");
        String[] strArr = Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        g<String[]> gVar = this.f41131v;
        if (gVar == null) {
            f0.S("mLauncher");
            gVar = null;
        }
        gVar.b(strArr);
    }

    /* access modifiers changed from: private */
    public static final void c2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void g2() {
        if (!this.f41129t) {
            View inflate = LayoutInflater.from(getActivity()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
            f0.o(inflate, "from(activity).inflate(R…yout_top_image_dlg, null)");
            ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(getString(c.i.mp_iot_matter_deco_want_ble));
            ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(getString(c.i.mp_iot_matter_deco_want_ble_tips));
            new x2.b(requireContext()).M(inflate).s(getString(c.i.mp_iot_biometric_permission_navigation), new z(this)).C(getString(c.k.common_allow), new a0(this)).d(false).a().show();
            this.f41129t = true;
        }
    }

    /* access modifiers changed from: private */
    public static final void h2(MatterBleConnectFragment matterBleConnectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.f41129t = false;
        FragmentActivity activity = matterBleConnectFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(MatterBleConnectFragment matterBleConnectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.f41130u = true;
        matterBleConnectFragment.u2();
    }

    /* access modifiers changed from: private */
    public final void j2() {
        ((p) N0()).f53131c.setText(c.i.mp_iot_quicksetup_no_bluetooth_found_m5);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), this.f41125p);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        Load.replaceImage(1, PAGImage.FromBitmap(z8.a.h(requireContext, this.f41093k.getDeviceImageRes())));
        ((p) N0()).f53132d.stop();
        ((p) N0()).f53132d.setProgress(0.0d);
        ((p) N0()).f53132d.setComposition(Load);
        ((p) N0()).f53132d.setRepeatCount(1);
        ((p) N0()).f53132d.addListener(new b(this));
        J0().post(new a(((p) N0()).f53132d));
    }

    /* access modifiers changed from: private */
    public final void k2() {
        this.f41127r = false;
        if (R0()) {
            this.f41095m.g(MatterBleUnableConnectFragment.f41134n.a(this.f41094l), MatterBleUnableConnectFragment.class.getSimpleName());
        }
    }

    private final void l2() {
        if (!this.f41128s) {
            View inflate = LayoutInflater.from(getActivity()).inflate(c.f.mp_iot_layout_top_image_dlg, (ViewGroup) null);
            f0.o(inflate, "from(activity).inflate(R…yout_top_image_dlg, null)");
            ((TextView) inflate.findViewById(c.d.description_title_tv)).setText(c.i.mp_iot_location_access_title);
            ((TextView) inflate.findViewById(c.d.description_tips_tv)).setText(c.i.mp_iot_location_access_content);
            new x2.b(requireContext()).M(inflate).r(c.k.common_cancel, new d0(this)).B(c.i.mp_iot_common_go_to_settings, new e0(this)).y(new s(this)).d(false).a().show();
            this.f41128s = true;
        }
    }

    /* access modifiers changed from: private */
    public static final void m2(MatterBleConnectFragment matterBleConnectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.f41128s = false;
        FragmentActivity activity = matterBleConnectFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void n2(MatterBleConnectFragment matterBleConnectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.requireActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    /* access modifiers changed from: private */
    public static final void o2(MatterBleConnectFragment matterBleConnectFragment, DialogInterface dialogInterface) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.f41128s = false;
    }

    private final void p2() {
        if (!this.f41128s) {
            this.f41128s = true;
            new x2.b(requireContext()).J(W1()).m(V1()).B(c.i.mp_iot_common_go_to_settings, new b0(this)).r(c.k.common_cancel, new c0(this)).d(false).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void q2(MatterBleConnectFragment matterBleConnectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.f41128s = false;
        matterBleConnectFragment.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + matterBleConnectFragment.requireContext().getPackageName())));
    }

    /* access modifiers changed from: private */
    public static final void r2(MatterBleConnectFragment matterBleConnectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(matterBleConnectFragment, "this$0");
        matterBleConnectFragment.f41128s = false;
        FragmentActivity activity = matterBleConnectFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        r0 = (r0 = r0.b()).getMatterOnboardingBean();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void s2() {
        /*
            r6 = this;
            boolean r0 = r6.f41127r
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 1
            r6.f41127r = r0
            java.lang.String r0 = r6.f41123n
            java.lang.String r1 = "tryFindDevice start"
            td.a.e(r0, r1)
            com.tplink.apps.design.view.flow.c<com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria, com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep> r0 = r6.f41094l
            if (r0 == 0) goto L_0x0026
            java.lang.Object r0 = r0.b()
            com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria r0 = (com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria) r0
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.feature.smart.onboarding.bean.b r0 = r0.getMatterOnboardingBean()
            if (r0 == 0) goto L_0x0026
            com.tplink.apps.network.matter.bean.IotMatterInfoBean r0 = r0.b()
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            kotlin.jvm.internal.f0.m(r0)
            V r1 = r6.f41092j
            com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterBleConnectViewModel r1 = (com.tplink.apps.feature.smart.onboarding.viewmodel.matter.IoTMatterBleConnectViewModel) r1
            int r2 = r0.getDiscriminator()
            long r2 = (long) r2
            android.content.Context r4 = r6.requireContext()
            java.lang.String r5 = "requireContext()"
            kotlin.jvm.internal.f0.o(r4, r5)
            boolean r0 = r0.getHasShortDiscriminator()
            r1.t(r2, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.MatterBleConnectFragment.s2():void");
    }

    private final void t2() {
        String str = f0.g(MatterPayloadContainerFragment.f41584o, this.f41094l.b().getMatterOnboardingBean().d()) ? OcrAnalysisBean.QRCODE : OcrAnalysisBean.MANUALLY;
        IotOnBoardingAnalysisBean iotOnBoardingAnalysisBean = new IotOnBoardingAnalysisBean();
        iotOnBoardingAnalysisBean.setPayloadSource(str);
        Y0("CategorySmart", "ActionMatterOnboardingPairDevice", iotOnBoardingAnalysisBean.toString());
    }

    private final void u2() {
        g<Intent> gVar = this.f41132w;
        if (gVar != null) {
            gVar.b(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: S1 */
    public p q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        p d10 = p.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (!this.f41126q && !this.f41128s && !this.f41129t) {
            b2();
        }
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        this.f41126q = false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<IoTMatterBleConnectViewModel> p1() {
        return IoTMatterBleConnectViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        g<String[]> registerForActivityResult = registerForActivityResult(new b.l(), new u(this));
        f0.o(registerForActivityResult, "registerForActivityResul…          }\n            }");
        this.f41131v = registerForActivityResult;
        this.f41132w = registerForActivityResult(new b.n(), new v(this));
        b2();
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((p) N0()).f53134f);
        PAGFile Load = PAGFile.Load(getResources().getAssets(), this.f41124o);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        Load.replaceImage(0, PAGImage.FromBitmap(z8.a.h(requireContext, this.f41093k.getDeviceImageRes())));
        Load.replaceImage(2, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), c.h.mp_iot_ic_ble_search_device_by_phone)));
        ((p) N0()).f53132d.setComposition(Load);
        ((p) N0()).f53132d.setRepeatCount(0);
        ((p) N0()).f53132d.play();
        t2();
    }

    /* access modifiers changed from: protected */
    public void v1() {
        ((IoTMatterBleConnectViewModel) this.f41092j).w().j(this, new r(new MatterBleConnectFragment$setViewModel$1(this)));
        ((IoTMatterBleConnectViewModel) this.f41092j).x().j(this, new w(new MatterBleConnectFragment$setViewModel$2(this)));
        ((IoTMatterBleConnectViewModel) this.f41092j).v().j(this, new x(new MatterBleConnectFragment$setViewModel$3(this)));
        ((IoTMatterBleConnectViewModel) this.f41092j).y().j(this, new y(new MatterBleConnectFragment$setViewModel$4(this)));
    }
}
