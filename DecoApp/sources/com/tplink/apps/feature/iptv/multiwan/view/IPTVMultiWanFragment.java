package com.tplink.apps.feature.iptv.multiwan.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel;
import com.tplink.apps.feature.iptv.wan.adapter.b;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortActivity;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import t7.e;
import u7.i;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\bO\u0010PJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0002J\u0010\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0007H\u0002J\b\u0010\u001b\u001a\u00020\u0003H\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\b\u0010\u001d\u001a\u00020\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J$\u0010%\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014J\b\u0010&\u001a\u00020\u0003H\u0014J\u0012\u0010'\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010#H\u0014J\b\u0010(\u001a\u00020\u0007H\u0014R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0002¢\u0006\f\n\u0004\bB\u0010+\u001a\u0004\bC\u0010DR\u001b\u0010I\u001a\u00020F8BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0002¢\u0006\f\n\u0004\bK\u0010+\u001a\u0004\bL\u0010M¨\u0006S"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lt7/e;", "Lkotlin/d1;", "W1", "r2", "C2", "", "success", "k2", "(Ljava/lang/Boolean;)V", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "e2", "c2", "Lcom/tplink/apps/data/internet/wan/model/e;", "iptvInfo", "i2", "l2", "Lcom/tplink/apps/data/iptv/model/b;", "portInfo", "j2", "Landroid/view/View;", "v", "x2", "z2", "w2", "J2", "h2", "g2", "B2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "V1", "g1", "l1", "Q0", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "o", "Lkotlin/p;", "b2", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "mViewModel", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "p", "Z1", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "mParamViewModel", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "q", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "mProfile", "r", "Landroidx/activity/result/g;", "profilesLauncher", "s", "portsLauncher", "", "t", "Ljava/lang/String;", "pageMode", "Lcom/tplink/apps/feature/iptv/wan/adapter/b;", "u", "X1", "()Lcom/tplink/apps/feature/iptv/wan/adapter/b;", "mAdapter", "Lu7/i;", "Y1", "()Lu7/i;", "mAddVendorAdapter", "Lu7/g;", "w", "a2", "()Lu7/g;", "mVendorAdapter", "<init>", "()V", "x", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVMultiWanFragment extends Hilt_IPTVMultiWanFragment<e> {
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final a f31728x = new a((u) null);

    /* renamed from: y  reason: collision with root package name */
    private static c f31729y;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31730o = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanViewModel.class), new IPTVMultiWanFragment$special$$inlined$activityViewModels$default$1(this), new IPTVMultiWanFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new IPTVMultiWanFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f31731p = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanParamViewModel.class), new IPTVMultiWanFragment$special$$inlined$activityViewModels$default$4(this), new IPTVMultiWanFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new IPTVMultiWanFragment$special$$inlined$activityViewModels$default$6(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public InternetMultiWanProfile f31732q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final g<Intent> f31733r = e2();
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final g<Intent> f31734s = c2();
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private String f31735t = IPTVMultiWanActivity.Y;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final p f31736u = r.a(new IPTVMultiWanFragment$mAdapter$2(this));
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final p f31737v = r.a(IPTVMultiWanFragment$mAddVendorAdapter$2.f31740a);
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final p f31738w = r.a(IPTVMultiWanFragment$mVendorAdapter$2.f31741a);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment$a;", "", "", "pageMode", "Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment;", "a", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IPTVMultiWanFragment a(@NotNull String str) {
            f0.p(str, CaptivePortalDetailActivity.f71080i1);
            Bundle bundle = new Bundle();
            bundle.putString(IPTVMultiWanActivity.f31722b1, str);
            IPTVMultiWanFragment iPTVMultiWanFragment = new IPTVMultiWanFragment();
            iPTVMultiWanFragment.setArguments(bundle);
            return iPTVMultiWanFragment;
        }
    }

    /* access modifiers changed from: private */
    public static final boolean A2(View view, IPTVMultiWanFragment iPTVMultiWanFragment, MenuItem menuItem) {
        f0.p(view, "$v");
        f0.p(iPTVMultiWanFragment, "this$0");
        iPTVMultiWanFragment.b2().V((String) view.getTag());
        iPTVMultiWanFragment.a2().m(iPTVMultiWanFragment.b2().z());
        InternetMultiWanProfile internetMultiWanProfile = iPTVMultiWanFragment.f31732q;
        IPTVInfo iptvInfo = internetMultiWanProfile != null ? internetMultiWanProfile.getIptvInfo() : null;
        if (iptvInfo != null) {
            iptvInfo.setVendorIds(iPTVMultiWanFragment.b2().z());
        }
        iPTVMultiWanFragment.J2();
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = r0.m();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void B2() {
        /*
            r5 = this;
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r0 = r5.b2()
            com.tplink.apps.data.internet.wan.model.e r0 = r0.C()
            r1 = 1
            if (r0 == 0) goto L_0x0016
            java.lang.Integer r0 = r0.m()
            if (r0 == 0) goto L_0x0016
            int r0 = r0.intValue()
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            x2.b r2 = new x2.b
            android.content.Context r3 = r5.requireContext()
            int r4 = pb.b.p.ThemeOverlay_TPDesign_Dialog
            r2.<init>(r3, r4)
            int r3 = com.tplink.apps.design.c.k.common_ok
            r4 = 0
            x2.b r2 = r2.B(r3, r4)
            if (r0 <= r1) goto L_0x003b
            int r3 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_vendor_counts_maximum
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r4 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r4] = r0
            java.lang.String r0 = r5.getString(r3, r1)
            goto L_0x0041
        L_0x003b:
            int r0 = com.tplink.apps.feature.iptv.c.C0298c.mp_wl_iptv_vendor_count_maximum
            java.lang.String r0 = r5.getString(r0)
        L_0x0041:
            x2.b r0 = r2.n(r0)
            r0.O()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.B2():void");
    }

    private final void C2() {
        b2().A().j(getViewLifecycleOwner(), new d0(new IPTVMultiWanFragment$subscribeToViewModel$1(this)));
        if (b2().P()) {
            b2().D().j(getViewLifecycleOwner(), new e0(new IPTVMultiWanFragment$subscribeToViewModel$2(this)));
        }
        b2().B().j(getViewLifecycleOwner(), new f0(new IPTVMultiWanFragment$subscribeToViewModel$3(this)));
        Z1().j().j(getViewLifecycleOwner(), new g0(new IPTVMultiWanFragment$subscribeToViewModel$4(this)));
        Z1().k().j(getViewLifecycleOwner(), new h0(new IPTVMultiWanFragment$subscribeToViewModel$5(this)));
        if (b2().P()) {
            Z1().g().j(getViewLifecycleOwner(), new i0(new IPTVMultiWanFragment$subscribeToViewModel$6(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final void D2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void E2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void J2() {
        Z1().l(Boolean.valueOf(w2()));
    }

    public static final /* synthetic */ e O1(IPTVMultiWanFragment iPTVMultiWanFragment) {
        return (e) iPTVMultiWanFragment.N0();
    }

    private final void W1() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(IPTVMultiWanActivity.f31722b1)) != null) {
            f0.o(string, "it");
            this.f31735t = string;
        }
    }

    /* access modifiers changed from: private */
    public final b X1() {
        return (b) this.f31736u.getValue();
    }

    private final i Y1() {
        return (i) this.f31737v.getValue();
    }

    private final IPTVMultiWanParamViewModel Z1() {
        return (IPTVMultiWanParamViewModel) this.f31731p.getValue();
    }

    private final u7.g a2() {
        return (u7.g) this.f31738w.getValue();
    }

    /* access modifiers changed from: private */
    public final IPTVMultiWanViewModel b2() {
        return (IPTVMultiWanViewModel) this.f31730o.getValue();
    }

    private final g<Intent> c2() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new s(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void d2(IPTVMultiWanFragment iPTVMultiWanFragment, ActivityResult activityResult) {
        f0.p(iPTVMultiWanFragment, "this$0");
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            Serializable serializableExtra = b10.getSerializableExtra(IPTVPortActivity.Y);
            f0.n(serializableExtra, "null cannot be cast to non-null type kotlin.collections.List<com.tplink.apps.data.iptv.model.PortItem>");
            iPTVMultiWanFragment.X1().k((List) serializableExtra);
            iPTVMultiWanFragment.J2();
        }
    }

    private final g<Intent> e2() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new b0(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0046, code lost:
        if (r4.j() == true) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0027, code lost:
        r4 = r4.getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void f2(com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r3, androidx.activity.result.ActivityResult r4) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r3, r0)
            int r0 = r4.c()
            android.content.Intent r4 = r4.b()
            r1 = -1
            if (r0 != r1) goto L_0x00b4
            if (r4 == 0) goto L_0x00b4
            java.lang.String r0 = "extras_iptv_current_profile"
            java.io.Serializable r4 = r4.getSerializableExtra(r0)
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = (com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile) r4
            r3.f31732q = r4
            t1.c r0 = r3.N0()
            t7.e r0 = (t7.e) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f35023h
            r1 = 0
            if (r4 == 0) goto L_0x0032
            com.tplink.apps.data.internet.wan.model.ProfileInfo r4 = r4.getProfileInfo()
            if (r4 == 0) goto L_0x0032
            java.lang.String r4 = r4.getProfileName()
            goto L_0x0033
        L_0x0032:
            r4 = r1
        L_0x0033:
            r0.setContentText((java.lang.String) r4)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r4 = r3.b2()
            com.tplink.apps.data.internet.wan.model.e r4 = r4.C()
            r0 = 0
            if (r4 == 0) goto L_0x0049
            boolean r4 = r4.j()
            r2 = 1
            if (r4 != r2) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r2 = r0
        L_0x004a:
            if (r2 == 0) goto L_0x0066
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r3.f31732q
            if (r4 == 0) goto L_0x005a
            com.tplink.apps.data.internet.wan.model.IPTVInfo r4 = r4.getIptvInfo()
            if (r4 == 0) goto L_0x005a
            java.lang.String r1 = r4.getType()
        L_0x005a:
            java.lang.String r4 = "nat"
            boolean r4 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r4 == 0) goto L_0x0066
            r3.l2()
            goto L_0x00b1
        L_0x0066:
            t1.c r4 = r3.N0()
            t7.e r4 = (t7.e) r4
            com.tplink.design.card.TPConstraintCardView r4 = r4.f35017b
            java.lang.String r1 = "viewBinding.mpIptvDhcpOptionCv"
            kotlin.jvm.internal.f0.o(r4, r1)
            r1 = 8
            r4.setVisibility(r1)
            t1.c r4 = r3.N0()
            t7.e r4 = (t7.e) r4
            android.widget.TextView r4 = r4.f35021f
            java.lang.String r2 = "viewBinding.mpIptvLanPortTitle"
            kotlin.jvm.internal.f0.o(r4, r2)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r3.b2()
            boolean r2 = r2.P()
            if (r2 == 0) goto L_0x0091
            r2 = r0
            goto L_0x0092
        L_0x0091:
            r2 = r1
        L_0x0092:
            r4.setVisibility(r2)
            t1.c r4 = r3.N0()
            t7.e r4 = (t7.e) r4
            com.tplink.design.card.TPConstraintCardView r4 = r4.f35019d
            java.lang.String r2 = "viewBinding.mpIptvLanPortCv"
            kotlin.jvm.internal.f0.o(r4, r2)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r3.b2()
            boolean r2 = r2.P()
            if (r2 == 0) goto L_0x00ad
            goto L_0x00ae
        L_0x00ad:
            r0 = r1
        L_0x00ae:
            r4.setVisibility(r0)
        L_0x00b1:
            r3.J2()
        L_0x00b4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.f2(com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment, androidx.activity.result.ActivityResult):void");
    }

    private final void g2() {
        if (f0.g(this.f31735t, IPTVMultiWanActivity.Y)) {
            Intent intent = new Intent(requireActivity(), IPTVPortActivity.class);
            intent.putExtra(IPTVPortActivity.Y, X1().f());
            this.f31734s.b(intent);
            return;
        }
        IPTVMultiWanParamViewModel Z1 = Z1();
        String t10 = n0.d(IPTVPortFragment.class).t();
        f0.m(t10);
        Z1.n(t10);
    }

    private final void h2() {
        if (f0.g(this.f31735t, IPTVMultiWanActivity.Y)) {
            Intent intent = new Intent(requireActivity(), IPTVMultiWanProfileActivity.class);
            intent.putExtra(IPTVMultiWanProfileActivity.Y, this.f31732q);
            this.f31733r.b(intent);
            return;
        }
        IPTVMultiWanParamViewModel Z1 = Z1();
        String t10 = n0.d(IPTVMultiWanProfileFragment.class).t();
        f0.m(t10);
        Z1.n(t10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        r0 = r0.getProfileInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i2(com.tplink.apps.data.internet.wan.model.e r5) {
        /*
            r4 = this;
            boolean r0 = r4.w2()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.n()
            r1 = 0
            if (r0 == 0) goto L_0x0019
            com.tplink.apps.data.internet.wan.model.ProfileInfo r0 = r0.getProfileInfo()
            if (r0 == 0) goto L_0x0019
            java.lang.String r0 = r0.getProfileId()
            goto L_0x001a
        L_0x0019:
            r0 = r1
        L_0x001a:
            r2 = 1
            if (r0 != 0) goto L_0x003d
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r0 = r4.b2()
            java.util.List r0 = r0.G()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 == 0) goto L_0x003d
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r0 = r4.b2()
            java.util.List r0 = r0.G()
            java.lang.Object r0 = kotlin.collections.CollectionsKt___CollectionsKt.w2(r0)
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = (com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile) r0
            goto L_0x0041
        L_0x003d:
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r5.n()
        L_0x0041:
            r4.f31732q = r0
            boolean r5 = r5.j()
            if (r5 == 0) goto L_0x0063
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r5 = r4.f31732q
            if (r5 == 0) goto L_0x0057
            com.tplink.apps.data.internet.wan.model.IPTVInfo r5 = r5.getIptvInfo()
            if (r5 == 0) goto L_0x0057
            java.lang.String r1 = r5.getType()
        L_0x0057:
            java.lang.String r5 = "nat"
            boolean r5 = kotlin.jvm.internal.f0.g(r1, r5)
            if (r5 == 0) goto L_0x0063
            r4.l2()
            goto L_0x00ae
        L_0x0063:
            t1.c r5 = r4.N0()
            t7.e r5 = (t7.e) r5
            com.tplink.design.card.TPConstraintCardView r5 = r5.f35017b
            java.lang.String r0 = "viewBinding.mpIptvDhcpOptionCv"
            kotlin.jvm.internal.f0.o(r5, r0)
            r0 = 8
            r5.setVisibility(r0)
            t1.c r5 = r4.N0()
            t7.e r5 = (t7.e) r5
            android.widget.TextView r5 = r5.f35021f
            java.lang.String r1 = "viewBinding.mpIptvLanPortTitle"
            kotlin.jvm.internal.f0.o(r5, r1)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r1 = r4.b2()
            boolean r1 = r1.P()
            r3 = 0
            if (r1 == 0) goto L_0x008f
            r1 = r3
            goto L_0x0090
        L_0x008f:
            r1 = r0
        L_0x0090:
            r5.setVisibility(r1)
            t1.c r5 = r4.N0()
            t7.e r5 = (t7.e) r5
            com.tplink.design.card.TPConstraintCardView r5 = r5.f35019d
            java.lang.String r1 = "viewBinding.mpIptvLanPortCv"
            kotlin.jvm.internal.f0.o(r5, r1)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r1 = r4.b2()
            boolean r1 = r1.P()
            if (r1 == 0) goto L_0x00ab
            r0 = r3
        L_0x00ab:
            r5.setVisibility(r0)
        L_0x00ae:
            t1.c r5 = r4.N0()
            t7.e r5 = (t7.e) r5
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.getRoot()
            r5.setClickable(r2)
            t1.c r5 = r4.N0()
            t7.e r5 = (t7.e) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f35023h
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r4.f31732q
            if (r0 == 0) goto L_0x00d3
            com.tplink.apps.data.internet.wan.model.ProfileInfo r0 = r0.getProfileInfo()
            if (r0 == 0) goto L_0x00d3
            java.lang.String r0 = r0.getProfileName()
            if (r0 != 0) goto L_0x00d5
        L_0x00d3:
            java.lang.String r0 = ""
        L_0x00d5:
            r5.setContentText((java.lang.String) r0)
            r4.J2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.i2(com.tplink.apps.data.internet.wan.model.e):void");
    }

    /* access modifiers changed from: private */
    public final void j2(com.tplink.apps.data.iptv.model.b bVar) {
        X1().k(b2().H(bVar));
        J2();
    }

    /* access modifiers changed from: private */
    public final void k2(Boolean bool) {
        Z1().l(bool);
        if (bool == null) {
            return;
        }
        if (f0.g(bool, Boolean.TRUE)) {
            if (f0.g(this.f31735t, IPTVMultiWanActivity.Y)) {
                requireActivity().finish();
                return;
            }
            Fragment requireParentFragment = requireParentFragment();
            f0.o(requireParentFragment, "requireParentFragment()");
            if (requireParentFragment instanceof TPModalBottomSheet) {
                ((TPModalBottomSheet) requireParentFragment).dismiss();
            }
        } else if (f0.g(bool, Boolean.FALSE)) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            ConstraintLayout b10 = ((e) N0()).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            companion.b(b10, string, IPTVMultiWanFragment$handleSetInfoEvent$1.f31739a);
            J2();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r1 = r1.getIptvInfo();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l2() {
        /*
            r6 = this;
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r0 = r6.b2()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r6.f31732q
            if (r1 == 0) goto L_0x0013
            com.tplink.apps.data.internet.wan.model.IPTVInfo r1 = r1.getIptvInfo()
            if (r1 == 0) goto L_0x0013
            java.util.List r1 = r1.getVendorIds()
            goto L_0x0014
        L_0x0013:
            r1 = 0
        L_0x0014:
            r0.c0(r1)
            t1.c r0 = r6.N0()
            t7.e r0 = (t7.e) r0
            com.tplink.design.card.TPConstraintCardView r0 = r0.f35017b
            java.lang.String r1 = "viewBinding.mpIptvDhcpOptionCv"
            kotlin.jvm.internal.f0.o(r0, r1)
            r1 = 0
            r0.setVisibility(r1)
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r0 = r6.f31732q
            if (r0 == 0) goto L_0x003d
            com.tplink.apps.data.internet.wan.model.IPTVInfo r0 = r0.getIptvInfo()
            if (r0 == 0) goto L_0x003d
            java.lang.Boolean r0 = r0.getEnableDhcpOption()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            goto L_0x003e
        L_0x003d:
            r0 = r1
        L_0x003e:
            t1.c r2 = r6.N0()
            t7.e r2 = (t7.e) r2
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f35018c
            r2.setActionChecked(r0)
            t1.c r2 = r6.N0()
            t7.e r2 = (t7.e) r2
            com.tplink.design.list.TPSingleLineItemView r2 = r2.f35018c
            r2.K(r0)
            t1.c r2 = r6.N0()
            t7.e r2 = (t7.e) r2
            androidx.recyclerview.widget.RecyclerView r2 = r2.f35024i
            java.lang.String r3 = "viewBinding.mpIptvVendorIdRv"
            kotlin.jvm.internal.f0.o(r2, r3)
            r3 = 8
            if (r0 == 0) goto L_0x0067
            r4 = r1
            goto L_0x0068
        L_0x0067:
            r4 = r3
        L_0x0068:
            r2.setVisibility(r4)
            t1.c r2 = r6.N0()
            t7.e r2 = (t7.e) r2
            android.widget.TextView r2 = r2.f35021f
            java.lang.String r4 = "viewBinding.mpIptvLanPortTitle"
            kotlin.jvm.internal.f0.o(r2, r4)
            r4 = 1
            if (r0 != 0) goto L_0x0087
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r5 = r6.b2()
            boolean r5 = r5.P()
            if (r5 == 0) goto L_0x0087
            r5 = r4
            goto L_0x0088
        L_0x0087:
            r5 = r1
        L_0x0088:
            if (r5 == 0) goto L_0x008c
            r5 = r1
            goto L_0x008d
        L_0x008c:
            r5 = r3
        L_0x008d:
            r2.setVisibility(r5)
            t1.c r2 = r6.N0()
            t7.e r2 = (t7.e) r2
            com.tplink.design.card.TPConstraintCardView r2 = r2.f35019d
            java.lang.String r5 = "viewBinding.mpIptvLanPortCv"
            kotlin.jvm.internal.f0.o(r2, r5)
            if (r0 != 0) goto L_0x00ab
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r0 = r6.b2()
            boolean r0 = r0.P()
            if (r0 == 0) goto L_0x00ab
            r0 = r4
            goto L_0x00ac
        L_0x00ab:
            r0 = r1
        L_0x00ac:
            if (r0 == 0) goto L_0x00af
            r3 = r1
        L_0x00af:
            r2.setVisibility(r3)
            u7.g r0 = r6.a2()
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r2 = r6.b2()
            java.util.List r2 = r2.z()
            r0.m(r2)
            u7.g r0 = r6.a2()
            com.tplink.apps.feature.iptv.multiwan.view.t r2 = new com.tplink.apps.feature.iptv.multiwan.view.t
            r2.<init>(r6)
            r0.k(r2)
            u7.g r0 = r6.a2()
            com.tplink.apps.feature.iptv.multiwan.view.u r2 = new com.tplink.apps.feature.iptv.multiwan.view.u
            r2.<init>(r6)
            r0.l(r2)
            u7.i r0 = r6.Y1()
            com.tplink.apps.feature.iptv.multiwan.view.v r2 = new com.tplink.apps.feature.iptv.multiwan.view.v
            r2.<init>(r6)
            r0.i(r2)
            androidx.recyclerview.widget.ConcatAdapter$Config$a r0 = new androidx.recyclerview.widget.ConcatAdapter$Config$a
            r0.<init>()
            androidx.recyclerview.widget.ConcatAdapter$Config$a r0 = r0.b(r4)
            androidx.recyclerview.widget.ConcatAdapter$Config r0 = r0.a()
            java.lang.String r2 = "Builder().setIsolateViewTypes(true).build()"
            kotlin.jvm.internal.f0.o(r0, r2)
            androidx.recyclerview.widget.ConcatAdapter r2 = new androidx.recyclerview.widget.ConcatAdapter
            androidx.recyclerview.widget.RecyclerView$Adapter[] r1 = new androidx.recyclerview.widget.RecyclerView.Adapter[r1]
            r2.<init>((androidx.recyclerview.widget.ConcatAdapter.Config) r0, (androidx.recyclerview.widget.RecyclerView.Adapter<? extends androidx.recyclerview.widget.RecyclerView.a0>[]) r1)
            u7.g r0 = r6.a2()
            r2.f(r0)
            u7.i r0 = r6.Y1()
            r2.f(r0)
            t1.c r0 = r6.N0()
            t7.e r0 = (t7.e) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f35024i
            r0.setAdapter(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.l2():void");
    }

    /* access modifiers changed from: private */
    public static final void m2(IPTVMultiWanFragment iPTVMultiWanFragment, View view) {
        if (f31729y == null) {
            f31729y = new sb.c();
        }
        if (!f31729y.b(d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment", "initDhcpOpt60View$lambda$16", new Object[]{view}))) {
            f0.p(iPTVMultiWanFragment, "this$0");
            IPTVVendorIdFragment a10 = IPTVVendorIdFragment.f31760w3.a(false, (String) view.getTag());
            a10.G3(new q(iPTVMultiWanFragment));
            FragmentManager childFragmentManager = iPTVMultiWanFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, IPTVVendorIdFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public static final void n2(IPTVMultiWanFragment iPTVMultiWanFragment) {
        f0.p(iPTVMultiWanFragment, "this$0");
        iPTVMultiWanFragment.a2().m(iPTVMultiWanFragment.b2().z());
        InternetMultiWanProfile internetMultiWanProfile = iPTVMultiWanFragment.f31732q;
        IPTVInfo iptvInfo = internetMultiWanProfile != null ? internetMultiWanProfile.getIptvInfo() : null;
        if (iptvInfo != null) {
            iptvInfo.setVendorIds(iPTVMultiWanFragment.b2().z());
        }
        iPTVMultiWanFragment.J2();
    }

    /* access modifiers changed from: private */
    public static final void o2(IPTVMultiWanFragment iPTVMultiWanFragment, View view) {
        if (f31729y == null) {
            f31729y = new sb.c();
        }
        if (!f31729y.b(d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment", "initDhcpOpt60View$lambda$17", new Object[]{view}))) {
            f0.p(iPTVMultiWanFragment, "this$0");
            f0.o(view, "it");
            iPTVMultiWanFragment.z2(view);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x003d, code lost:
        r1 = r1.m();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void p2(com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment r3, android.view.View r4) {
        /*
            sb.c r0 = f31729y
            if (r0 != 0) goto L_0x000b
            sb.c r0 = new sb.c
            r0.<init>()
            f31729y = r0
        L_0x000b:
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r4
            java.lang.String r4 = "com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment"
            java.lang.String r2 = "initDhcpOpt60View$lambda$19"
            sb.d r4 = sb.d.b(r4, r2, r1)
            sb.c r1 = f31729y
            boolean r4 = r1.b(r4)
            if (r4 == 0) goto L_0x0022
            return
        L_0x0022:
            java.lang.String r4 = "this$0"
            kotlin.jvm.internal.f0.p(r3, r4)
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r4 = r3.b2()
            java.util.List r4 = r4.z()
            int r4 = r4.size()
            com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel r1 = r3.b2()
            com.tplink.apps.data.internet.wan.model.e r1 = r1.C()
            if (r1 == 0) goto L_0x0048
            java.lang.Integer r1 = r1.m()
            if (r1 == 0) goto L_0x0048
            int r1 = r1.intValue()
            goto L_0x0049
        L_0x0048:
            r1 = r0
        L_0x0049:
            if (r4 < r1) goto L_0x004f
            r3.B2()
            return
        L_0x004f:
            com.tplink.apps.feature.iptv.multiwan.view.IPTVVendorIdFragment$a r4 = com.tplink.apps.feature.iptv.multiwan.view.IPTVVendorIdFragment.f31760w3
            r1 = 2
            r2 = 0
            com.tplink.apps.feature.iptv.multiwan.view.IPTVVendorIdFragment r4 = com.tplink.apps.feature.iptv.multiwan.view.IPTVVendorIdFragment.a.b(r4, r0, r2, r1, r2)
            com.tplink.apps.feature.iptv.multiwan.view.c0 r0 = new com.tplink.apps.feature.iptv.multiwan.view.c0
            r0.<init>(r3)
            r4.G3(r0)
            androidx.fragment.app.FragmentManager r3 = r3.getChildFragmentManager()
            java.lang.String r0 = "childFragmentManager"
            kotlin.jvm.internal.f0.o(r3, r0)
            java.lang.Class<com.tplink.apps.feature.iptv.multiwan.view.IPTVVendorIdFragment> r0 = com.tplink.apps.feature.iptv.multiwan.view.IPTVVendorIdFragment.class
            java.lang.String r0 = r0.getSimpleName()
            r4.show(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment.p2(com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanFragment, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final void q2(IPTVMultiWanFragment iPTVMultiWanFragment) {
        f0.p(iPTVMultiWanFragment, "this$0");
        iPTVMultiWanFragment.a2().m(iPTVMultiWanFragment.b2().z());
        InternetMultiWanProfile internetMultiWanProfile = iPTVMultiWanFragment.f31732q;
        IPTVInfo iptvInfo = internetMultiWanProfile != null ? internetMultiWanProfile.getIptvInfo() : null;
        if (iptvInfo != null) {
            iptvInfo.setVendorIds(iPTVMultiWanFragment.b2().z());
        }
        iPTVMultiWanFragment.J2();
    }

    private final void r2() {
        ((e) N0()).getRoot().setClickable(false);
        ((e) N0()).f35023h.setTitleText(c.C0298c.mp_wl_iptv_profile);
        ((e) N0()).f35023h.setOnClickListener(new w(this));
        ((e) N0()).f35018c.getActionSwitch().setOnUserCheckedChangeListener(new x(this));
        if (b2().P()) {
            RecyclerView recyclerView = ((e) N0()).f35020e;
            f0.o(recyclerView, "viewBinding.mpIptvLanPortRv");
            recyclerView.setVisibility(0);
            ((e) N0()).f35020e.setAdapter(X1());
            X1().l(new y(this));
            X1().m(new z(this));
        } else {
            RecyclerView recyclerView2 = ((e) N0()).f35020e;
            f0.o(recyclerView2, "viewBinding.mpIptvLanPortRv");
            recyclerView2.setVisibility(8);
        }
        com.tplink.apps.data.internet.wan.model.e C = b2().C();
        if (C != null) {
            i2(C);
        }
    }

    /* access modifiers changed from: private */
    public static final void s2(IPTVMultiWanFragment iPTVMultiWanFragment, View view) {
        if (f31729y == null) {
            f31729y = new sb.c();
        }
        if (!f31729y.b(d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(iPTVMultiWanFragment, "this$0");
            iPTVMultiWanFragment.h2();
        }
    }

    /* access modifiers changed from: private */
    public static final void t2(IPTVMultiWanFragment iPTVMultiWanFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(iPTVMultiWanFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            ((e) iPTVMultiWanFragment.N0()).f35018c.K(z10);
            RecyclerView recyclerView = ((e) iPTVMultiWanFragment.N0()).f35024i;
            f0.o(recyclerView, "viewBinding.mpIptvVendorIdRv");
            int i10 = 8;
            recyclerView.setVisibility(z10 ? 0 : 8);
            TextView textView = ((e) iPTVMultiWanFragment.N0()).f35021f;
            f0.o(textView, "viewBinding.mpIptvLanPortTitle");
            boolean z12 = true;
            textView.setVisibility(!z10 && iPTVMultiWanFragment.b2().P() ? 0 : 8);
            TPConstraintCardView tPConstraintCardView = ((e) iPTVMultiWanFragment.N0()).f35019d;
            f0.o(tPConstraintCardView, "viewBinding.mpIptvLanPortCv");
            if (z10 || !iPTVMultiWanFragment.b2().P()) {
                z12 = false;
            }
            if (z12) {
                i10 = 0;
            }
            tPConstraintCardView.setVisibility(i10);
            InternetMultiWanProfile internetMultiWanProfile = iPTVMultiWanFragment.f31732q;
            IPTVInfo iptvInfo = internetMultiWanProfile != null ? internetMultiWanProfile.getIptvInfo() : null;
            if (iptvInfo != null) {
                iptvInfo.setEnableDhcpOption(Boolean.valueOf(z10));
            }
            iPTVMultiWanFragment.J2();
        }
    }

    /* access modifiers changed from: private */
    public static final void u2(IPTVMultiWanFragment iPTVMultiWanFragment, View view) {
        if (f31729y == null) {
            f31729y = new sb.c();
        }
        if (!f31729y.b(d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(iPTVMultiWanFragment, "this$0");
            iPTVMultiWanFragment.g2();
        }
    }

    /* access modifiers changed from: private */
    public static final boolean v2(IPTVMultiWanFragment iPTVMultiWanFragment, View view) {
        f0.p(iPTVMultiWanFragment, "this$0");
        f0.o(view, "it");
        iPTVMultiWanFragment.x2(view);
        return true;
    }

    private final boolean w2() {
        return b2().O(this.f31732q, X1().f());
    }

    private final void x2(View view) {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        new TPPopupMenu(requireContext, view, c.i.mp_menu_remove).l(new r(view, this)).o();
    }

    /* access modifiers changed from: private */
    public static final boolean y2(View view, IPTVMultiWanFragment iPTVMultiWanFragment, MenuItem menuItem) {
        f0.p(view, "$v");
        f0.p(iPTVMultiWanFragment, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type kotlin.Int");
        iPTVMultiWanFragment.X1().j(((Integer) tag).intValue());
        iPTVMultiWanFragment.J2();
        return true;
    }

    private final void z2(View view) {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        new TPPopupMenu(requireContext, view, c.i.mp_menu_remove).l(new a0(view, this)).o();
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return w2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: V1 */
    public e q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        String str;
        e eVar;
        f0.p(layoutInflater, "inflater");
        if (getParentFragment() instanceof TPModalBottomSheet) {
            eVar = e.d(layoutInflater.cloneInContext(new androidx.appcompat.view.d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
            str = "{\n            val modalI…ntainer, false)\n        }";
        } else {
            eVar = e.d(layoutInflater, viewGroup, false);
            str = "{\n            MpWlFragme…ntainer, false)\n        }";
        }
        f0.o(eVar, str);
        return eVar;
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        J2();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        b2().J();
        W1();
        r2();
        C2();
    }
}
