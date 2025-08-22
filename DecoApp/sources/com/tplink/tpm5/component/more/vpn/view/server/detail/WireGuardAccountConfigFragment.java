package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.g;
import androidx.core.view.s1;
import androidx.fragment.app.FragmentActivity;
import b.b;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.media.o;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import gk.bu;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u001a\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/WireGuardAccountConfigFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/bu;", "Lkotlin/d1;", "O3", "P3", "T3", "H3", "S3", "E3", "K3", "Landroidx/activity/result/g;", "Landroid/net/Uri;", "L3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "D3", "q3", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "V1", "Lkotlin/p;", "N3", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "viewModel", "", "b2", "Ljava/lang/String;", "config", "i2", "Landroidx/activity/result/g;", "directoryLauncher", "<init>", "()V", "v2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class WireGuardAccountConfigFragment extends BaseMvvmModalSheet<bu> {
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public static final a f69998v2 = new a((u) null);
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    private static final String f69999w2 = "ACCOUNT_CONFIG";

    /* renamed from: x2  reason: collision with root package name */
    private static c f70000x2;
    @NotNull
    private final p V1 = r.a(new WireGuardAccountConfigFragment$viewModel$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public String f70001b2 = "";
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    private final g<Uri> f70002i2 = L3();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/WireGuardAccountConfigFragment$a;", "", "", "config", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/WireGuardAccountConfigFragment;", "a", "ACCOUNT_CONFIG", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WireGuardAccountConfigFragment a(@NotNull String str) {
            f0.p(str, "config");
            WireGuardAccountConfigFragment wireGuardAccountConfigFragment = new WireGuardAccountConfigFragment();
            Bundle bundle = new Bundle();
            bundle.putString(WireGuardAccountConfigFragment.f69999w2, str);
            wireGuardAccountConfigFragment.setArguments(bundle);
            return wireGuardAccountConfigFragment;
        }
    }

    private final void E3() {
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        new o.a(requireActivity).b(N3().z1()).g(true).f(new u0(this)).e(new v0(this)).a();
    }

    /* access modifiers changed from: private */
    public static final void F3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment) {
        f0.p(wireGuardAccountConfigFragment, "this$0");
        wireGuardAccountConfigFragment.N3().s2();
    }

    /* access modifiers changed from: private */
    public static final void G3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment) {
        f0.p(wireGuardAccountConfigFragment, "this$0");
        wireGuardAccountConfigFragment.K3();
    }

    private final void H3() {
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        new o.a(requireActivity).b(N3().z1()).g(true).f(new s0(this)).e(new t0(this)).a();
    }

    /* access modifiers changed from: private */
    public static final void I3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment) {
        f0.p(wireGuardAccountConfigFragment, "this$0");
        wireGuardAccountConfigFragment.N3().s2();
    }

    /* access modifiers changed from: private */
    public static final void J3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment) {
        f0.p(wireGuardAccountConfigFragment, "this$0");
        wireGuardAccountConfigFragment.S3();
    }

    private final void K3() {
        if (Build.VERSION.SDK_INT >= 29) {
            VPNServerViewModel N3 = N3();
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            Uri uri = Uri.EMPTY;
            f0.o(uri, "EMPTY");
            N3.q2(requireContext, uri, this.f70001b2);
            return;
        }
        VPNServerViewModel N32 = N3();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        Uri J0 = N32.J0(requireContext2);
        if (J0 != null) {
            this.f70002i2.b(J0);
        }
    }

    private final g<Uri> L3() {
        g<Uri> registerForActivityResult = registerForActivityResult(new b.g(), new q0(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void M3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment, Uri uri) {
        f0.p(wireGuardAccountConfigFragment, "this$0");
        if (uri != null) {
            VPNServerViewModel N3 = wireGuardAccountConfigFragment.N3();
            Context requireContext = wireGuardAccountConfigFragment.requireContext();
            f0.o(requireContext, "requireContext()");
            N3.q2(requireContext, uri, wireGuardAccountConfigFragment.f70001b2);
        }
    }

    /* access modifiers changed from: private */
    public final VPNServerViewModel N3() {
        return (VPNServerViewModel) this.V1.getValue();
    }

    private final void O3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(f69999w2, "");
            f0.o(string, "bundle.getString(ACCOUNT_CONFIG, \"\")");
            this.f70001b2 = string;
        }
    }

    private final void P3() {
        Bitmap n10 = f7.b.n(this.f70001b2, getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_180), (String) null, (String) null, (String) null, 0, 0, (Bitmap) null, (Bitmap) null, 0.0f, s1.f9989v, (Object) null);
        ((bu) Y2()).f80855j.setImageBitmap(n10);
        ((bu) Y2()).f80857l.setOnClickListener(new o0(this, n10));
        ((bu) Y2()).f80849d.setText(this.f70001b2);
        ((bu) Y2()).f80852g.setOnClickListener(new p0(this));
        TextView textView = ((bu) Y2()).f80856k;
        f0.o(textView, "viewBinding.qrCodeTitle");
        com.tplink.design.util.accessibility.g.g(textView).t();
        TextView textView2 = ((bu) Y2()).f80851f;
        f0.o(textView2, "viewBinding.configFileTitle");
        com.tplink.design.util.accessibility.g.g(textView2).t();
        TextView textView3 = ((bu) Y2()).f80849d;
        f0.o(textView3, "viewBinding.configFileDetail");
        com.tplink.design.util.accessibility.g.g(textView3).r(new WireGuardAccountConfigFragment$initView$3(this));
    }

    /* access modifiers changed from: private */
    public static final void Q3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment, Bitmap bitmap, View view) {
        if (f70000x2 == null) {
            f70000x2 = new c();
        }
        if (!f70000x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/server/detail/WireGuardAccountConfigFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(wireGuardAccountConfigFragment, "this$0");
            wireGuardAccountConfigFragment.H3();
            sk.c.k().v(a.b.O0, "ActionShare", a.c.F3);
        }
    }

    /* access modifiers changed from: private */
    public static final void R3(WireGuardAccountConfigFragment wireGuardAccountConfigFragment, View view) {
        if (f70000x2 == null) {
            f70000x2 = new c();
        }
        if (!f70000x2.b(d.b("com/tplink/tpm5/component/more/vpn/view/server/detail/WireGuardAccountConfigFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(wireGuardAccountConfigFragment, "this$0");
            wireGuardAccountConfigFragment.E3();
            sk.c.k().v(a.b.O0, "ActionShare", "file");
        }
    }

    private final void S3() {
        Bitmap n10 = f7.b.n(this.f70001b2, getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_180), (String) null, (String) null, (String) null, 0, 0, (Bitmap) null, (Bitmap) null, 0.0f, s1.f9989v, (Object) null);
        VPNServerViewModel N3 = N3();
        FragmentActivity requireActivity = requireActivity();
        f0.o(requireActivity, "requireActivity()");
        N3.r2(requireActivity, n10);
    }

    private final void T3() {
        N3().x1().j(getViewLifecycleOwner(), new r0(new WireGuardAccountConfigFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void U3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D3 */
    public bu G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        bu a10 = bu.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.vpn_server_wire_guard_connect_server));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_wire_guard_account_config));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        O3();
        P3();
        T3();
    }
}
