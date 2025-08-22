package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import b.b;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.adapter.NortonTabEntryAdapter;
import com.tplink.apps.feature.security.norton.analysis.NortonAnalysis;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.NortonTabViewModel;
import com.tplink.apps.feature.subscription.view.BillingPage;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p8.d;
import q8.i;
import sb.c;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\bD\u0010EJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J$\u0010 \u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\"\u001a\u00020\u0003H\u0014J\b\u0010#\u001a\u00020\u0003H\u0014R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\"\u00104\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u000100000/8\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010@¨\u0006H"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/NortonTabFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lq8/i;", "Lkotlin/d1;", "Z1", "S1", "R1", "P1", "O1", "N1", "e2", "W1", "X1", "Q1", "p2", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "bean", "o2", "n2", "h2", "i2", "l2", "j2", "m2", "k2", "g2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "J1", "l1", "f1", "g1", "Lcom/tplink/apps/feature/security/norton/view/a;", "o", "Lkotlin/p;", "K1", "()Lcom/tplink/apps/feature/security/norton/view/a;", "horizontalSpaceItemDecoration", "Lcom/tplink/apps/feature/security/norton/view/b2;", "p", "L1", "()Lcom/tplink/apps/feature/security/norton/view/b2;", "verticalSpaceItemDecoration", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "q", "Landroidx/activity/result/g;", "nortonSecurityLauncher", "Lcom/tplink/apps/feature/security/norton/viewmodel/NortonTabViewModel;", "r", "M1", "()Lcom/tplink/apps/feature/security/norton/viewmodel/NortonTabViewModel;", "viewModel", "Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter;", "s", "Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter;", "nortonTabEntryAdapter", "", "t", "Z", "isScanInfoNull", "u", "isUserCloseTips", "<init>", "()V", "v", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonTabFragment extends Hilt_NortonTabFragment<i> {
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final a f39786v = new a((u) null);

    /* renamed from: w  reason: collision with root package name */
    private static final float f39787w = 11.0f;

    /* renamed from: x  reason: collision with root package name */
    private static final float f39788x = 12.0f;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private static final String f39789y = "subscription_norton_success";

    /* renamed from: z  reason: collision with root package name */
    private static c f39790z;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f39791o = r.a(new NortonTabFragment$horizontalSpaceItemDecoration$2(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f39792p = r.a(new NortonTabFragment$verticalSpaceItemDecoration$2(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final g<Intent> f39793q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p f39794r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private NortonTabEntryAdapter f39795s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f39796t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f39797u;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/NortonTabFragment$a;", "", "", "HORIZON_SPACE", "F", "", "SUBSCRIPTION_STATE", "Ljava/lang/String;", "VERTICAL_SPACE", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/security/norton/view/NortonTabFragment$b", "Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$b;", "Lp8/d;", "entry", "Lkotlin/d1;", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements NortonTabEntryAdapter.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NortonTabFragment f39798a;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f39799a;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    com.tplink.apps.feature.security.norton.bean.NortonTabEntryType[] r0 = com.tplink.apps.feature.security.norton.bean.NortonTabEntryType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.tplink.apps.feature.security.norton.bean.NortonTabEntryType r1 = com.tplink.apps.feature.security.norton.bean.NortonTabEntryType.OPEN_PORT_CHECKER     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.tplink.apps.feature.security.norton.bean.NortonTabEntryType r1 = com.tplink.apps.feature.security.norton.bean.NortonTabEntryType.PUBLIC_IP_LOOKUP     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.tplink.apps.feature.security.norton.bean.NortonTabEntryType r1 = com.tplink.apps.feature.security.norton.bean.NortonTabEntryType.MAC_LOOKUP     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.tplink.apps.feature.security.norton.bean.NortonTabEntryType r1 = com.tplink.apps.feature.security.norton.bean.NortonTabEntryType.REALTIME_PROTECTION     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    f39799a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.view.NortonTabFragment.b.a.<clinit>():void");
            }
        }

        b(NortonTabFragment nortonTabFragment) {
            this.f39798a = nortonTabFragment;
        }

        public void a(@NotNull d dVar) {
            String str;
            String str2;
            NortonTabFragment nortonTabFragment;
            f0.p(dVar, "entry");
            int i10 = a.f39799a[dVar.j().ordinal()];
            if (i10 == 1) {
                BaseMvvmFragment.W0(this.f39798a, "tplink://modular.platform/feature/security/norton/portchecker", (Bundle) null, (Integer) null, 6, (Object) null);
                nortonTabFragment = this.f39798a;
                str2 = "N360";
                str = NortonAnalysis.ACTION_CLICK_OPEN_PORT_CHECKER;
            } else if (i10 == 2) {
                BaseMvvmFragment.W0(this.f39798a, "tplink://modular.platform/feature/security/norton/publiciplookup", (Bundle) null, (Integer) null, 6, (Object) null);
                nortonTabFragment = this.f39798a;
                str2 = "N360";
                str = NortonAnalysis.ACTION_CLICK_PUBLIC_IP_LOOK_UP;
            } else if (i10 == 3) {
                BaseMvvmFragment.W0(this.f39798a, "tplink://modular.platform/feature/security/norton/maclookup", (Bundle) null, (Integer) null, 6, (Object) null);
                BaseMvvmFragment.Z0(this.f39798a, "N360", NortonAnalysis.ACTION_CLICK_MAC_LOOK_UP, (String) null, 4, (Object) null);
                return;
            } else if (i10 == 4) {
                this.f39798a.M1().w();
                this.f39798a.N1();
                NortonTabFragment nortonTabFragment2 = this.f39798a;
                nortonTabFragment2.Y0("N360", NortonAnalysis.ACTION_CLICK_PURCHASE_WEB, nortonTabFragment2.M1().j());
                return;
            } else {
                return;
            }
            BaseMvvmFragment.Z0(nortonTabFragment, str2, str, (String) null, 4, (Object) null);
        }
    }

    public NortonTabFragment() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new c0(this));
        f0.o(registerForActivityResult, "registerForActivityResul…        }\n        }\n    }");
        this.f39793q = registerForActivityResult;
        this.f39794r = FragmentViewModelLazyKt.h(this, n0.d(NortonTabViewModel.class), new NortonTabFragment$special$$inlined$activityViewModels$default$1(this), new NortonTabFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new NortonTabFragment$special$$inlined$activityViewModels$default$3(this));
        this.f39796t = true;
    }

    public static final /* synthetic */ i D1(NortonTabFragment nortonTabFragment) {
        return (i) nortonTabFragment.N0();
    }

    private final a K1() {
        return (a) this.f39791o.getValue();
    }

    private final b2 L1() {
        return (b2) this.f39792p.getValue();
    }

    /* access modifiers changed from: private */
    public final NortonTabViewModel M1() {
        return (NortonTabViewModel) this.f39794r.getValue();
    }

    /* access modifiers changed from: private */
    public final void N1() {
        String str = M1().q() ? BillingPage.HOME_PAGE_NORTON : BillingPage.NORTON;
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, str);
        BaseMvvmFragment.W0(this, "tplink://modular.platform/feature/account/subscription/billing", bundle, (Integer) null, 4, (Object) null);
    }

    private final void O1() {
        M1().w();
        N1();
        NortonTabEntryAdapter nortonTabEntryAdapter = this.f39795s;
        if (nortonTabEntryAdapter != null) {
            nortonTabEntryAdapter.k(M1().m());
        }
        BaseMvvmFragment.Z0(this, "N360", NortonAnalysis.ACTION_CLICK_ON_THE_GO_AD_SUBSCRIBE, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void P1() {
        M1().h();
        ((i) N0()).f51710q.setVisibility(8);
        BaseMvvmFragment.Z0(this, "N360", NortonAnalysis.ACTION_CLICK_ON_THE_GO_AD_CLOSE, (String) null, 4, (Object) null);
    }

    private final void Q1() {
        ((i) N0()).f51717x.setVisibility(8);
        this.f39797u = true;
    }

    private final void R1() {
        Class<NortonSecurityActivity> cls = NortonSecurityActivity.class;
        if (this.f39796t) {
            Intent intent = new Intent(requireContext(), cls);
            intent.putExtra(NortonSecurityActivity.f39779x1, true);
            this.f39793q.b(intent);
            BaseMvvmFragment.Z0(this, "N360", NortonAnalysis.ACTION_CLICK_SCAN, (String) null, 4, (Object) null);
            return;
        }
        Intent intent2 = new Intent(requireContext(), cls);
        intent2.putExtra(NortonSecurityActivity.f39779x1, false);
        this.f39793q.b(intent2);
    }

    private final void S1() {
        TextView textView = ((i) N0()).f51707n;
        f0.o(textView, "viewBinding.scanSubscriptionTipTv");
        com.tplink.design.util.accessibility.g.g(textView).t();
        TPConstraintCardView tPConstraintCardView = ((i) N0()).f51717x;
        f0.o(tPConstraintCardView, "viewBinding.securityTipsCl");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView).g();
        TPConstraintCardView tPConstraintCardView2 = ((i) N0()).f51713t;
        f0.o(tPConstraintCardView2, "viewBinding.securityScanCl");
        com.tplink.design.util.accessibility.g.g(tPConstraintCardView2).g().r(new NortonTabFragment$initAccessibility$1(this));
        TPConstraintCardView tPConstraintCardView3 = ((i) N0()).f51710q;
        f0.o(tPConstraintCardView3, "viewBinding.securityAntivirusCv");
        com.tplink.design.util.accessibility.d r10 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView3).g().r(new NortonTabFragment$initAccessibility$2(this));
        int i10 = c.g.mp_hs_security_norton_ada_dismiss;
        String string = getString(i10);
        f0.o(string, "getString(R.string.mp_hs…urity_norton_ada_dismiss)");
        r10.q(i10, string, new NortonTabFragment$initAccessibility$3(this));
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        if (com.tplink.design.util.accessibility.g.q(requireContext)) {
            ((i) N0()).f51717x.setOnClickListener(new u(this));
            ((i) N0()).f51704k.setClickable(false);
            ((i) N0()).f51713t.setOnClickListener(new v(this));
            ((i) N0()).f51695b.setClickable(false);
            ((i) N0()).f51710q.setOnClickListener(new w(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(NortonTabFragment nortonTabFragment, View view) {
        if (f39790z == null) {
            f39790z = new sb.c();
        }
        if (!f39790z.b(sb.d.b("com/tplink/apps/feature/security/norton/view/NortonTabFragment", "initAccessibility$lambda$5", new Object[]{view}))) {
            f0.p(nortonTabFragment, "this$0");
            nortonTabFragment.Q1();
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(NortonTabFragment nortonTabFragment, View view) {
        if (f39790z == null) {
            f39790z = new sb.c();
        }
        if (!f39790z.b(sb.d.b("com/tplink/apps/feature/security/norton/view/NortonTabFragment", "initAccessibility$lambda$6", new Object[]{view}))) {
            f0.p(nortonTabFragment, "this$0");
            nortonTabFragment.R1();
        }
    }

    /* access modifiers changed from: private */
    public static final void V1(NortonTabFragment nortonTabFragment, View view) {
        if (f39790z == null) {
            f39790z = new sb.c();
        }
        if (!f39790z.b(sb.d.b("com/tplink/apps/feature/security/norton/view/NortonTabFragment", "initAccessibility$lambda$7", new Object[]{view}))) {
            f0.p(nortonTabFragment, "this$0");
            nortonTabFragment.O1();
        }
    }

    private final void W1() {
        ((i) N0()).f51696c.d(new NortonTabFragment$initAppBarStateListener$listener$1(this));
    }

    private final void X1() {
        p2();
        ((i) N0()).f51718y.setOnClickListener(new x(this));
    }

    /* access modifiers changed from: private */
    public static final void Y1(NortonTabFragment nortonTabFragment, View view) {
        if (f39790z == null) {
            f39790z = new sb.c();
        }
        if (!f39790z.b(sb.d.b("com/tplink/apps/feature/security/norton/view/NortonTabFragment", "initTipsView$lambda$9", new Object[]{view}))) {
            f0.p(nortonTabFragment, "this$0");
            nortonTabFragment.Q1();
        }
    }

    private final void Z1() {
        j1(((i) N0()).B);
        W1();
        X1();
        S1();
        ((i) N0()).f51704k.setOnClickListener(new y(this));
        if (M1().r()) {
            BaseMvvmFragment.Z0(this, "N360", NortonAnalysis.ACTION_SHOW_ON_THE_GO_AD, (String) null, 4, (Object) null);
            ((i) N0()).f51710q.setVisibility(0);
        } else {
            ((i) N0()).f51710q.setVisibility(8);
        }
        ((i) N0()).f51708o.setOnClickListener(new z(this));
        ((i) N0()).f51695b.setOnClickListener(new a0(this));
        this.f39795s = new NortonTabEntryAdapter(M1().m(), M1().q());
        ((i) N0()).f51700g.setLayoutManager(new LinearLayoutManager(getContext()));
        ((i) N0()).f51700g.setAdapter(this.f39795s);
        NortonTabEntryAdapter nortonTabEntryAdapter = this.f39795s;
        if (nortonTabEntryAdapter != null) {
            nortonTabEntryAdapter.j(new b(this));
        }
        Bundle arguments = getArguments();
        if (f0.g(arguments != null ? Boolean.valueOf(arguments.getBoolean(f39789y)) : null, Boolean.TRUE)) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.putBoolean(f39789y, false);
            }
            g2();
        }
        Y0("N360", "PurchaseState", M1().l());
    }

    /* access modifiers changed from: private */
    public static final void a2(NortonTabFragment nortonTabFragment, View view) {
        if (f39790z == null) {
            f39790z = new sb.c();
        }
        if (!f39790z.b(sb.d.b("com/tplink/apps/feature/security/norton/view/NortonTabFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(nortonTabFragment, "this$0");
            nortonTabFragment.R1();
        }
    }

    /* access modifiers changed from: private */
    public static final void b2(NortonTabFragment nortonTabFragment, View view) {
        if (f39790z == null) {
            f39790z = new sb.c();
        }
        if (!f39790z.b(sb.d.b("com/tplink/apps/feature/security/norton/view/NortonTabFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(nortonTabFragment, "this$0");
            nortonTabFragment.P1();
        }
    }

    /* access modifiers changed from: private */
    public static final void c2(NortonTabFragment nortonTabFragment, View view) {
        if (f39790z == null) {
            f39790z = new sb.c();
        }
        if (!f39790z.b(sb.d.b("com/tplink/apps/feature/security/norton/view/NortonTabFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(nortonTabFragment, "this$0");
            nortonTabFragment.O1();
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(NortonTabFragment nortonTabFragment, ActivityResult activityResult) {
        NortonSecurityScanInfo nortonSecurityScanInfo;
        f0.p(nortonTabFragment, "this$0");
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null && (nortonSecurityScanInfo = (NortonSecurityScanInfo) b10.getParcelableExtra(NortonSecurityActivity.f39778v1)) != null) {
            nortonTabFragment.o2(nortonSecurityScanInfo);
        }
    }

    private final void e2() {
        M1().n().j(getViewLifecycleOwner(), new b0(new NortonTabFragment$setViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void f2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void g2() {
        new x2.b(requireContext()).L(c.d.mp_hs_security_norton_dialog_message).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private final void h2(NortonSecurityScanInfo nortonSecurityScanInfo) {
        if (nortonSecurityScanInfo.X()) {
            i2();
            return;
        }
        if (nortonSecurityScanInfo.H() != 0 && M1().q()) {
            l2(nortonSecurityScanInfo);
        } else if (nortonSecurityScanInfo.H() == 0 && M1().q()) {
            j2();
        } else if (nortonSecurityScanInfo.H() == 0 || M1().q()) {
            k2();
        } else {
            m2(nortonSecurityScanInfo);
        }
        ((i) N0()).f51704k.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_details));
        this.f39796t = false;
    }

    private final void i2() {
        ((i) N0()).f51715v.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_no_risk);
        ((i) N0()).f51714u.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_first));
        ((i) N0()).f51714u.setActivated(false);
        ((i) N0()).f51704k.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_now));
        this.f39796t = true;
    }

    private final void j2() {
        ((i) N0()).f51715v.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_no_risk);
        ((i) N0()).f51714u.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_result));
        ((i) N0()).f51714u.setActivated(false);
    }

    private final void k2() {
        TextView textView;
        String string;
        ((i) N0()).f51715v.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_no_risk);
        if (M1().o() == 0) {
            textView = ((i) N0()).f51714u;
            string = getString(c.g.mp_hs_security_norton_tab_security_scan_result);
        } else if (M1().o() == 1) {
            textView = ((i) N0()).f51714u;
            string = getString(c.g.mp_hs_security_norton_tab_security_scan_tip_result, Integer.valueOf(M1().o()));
        } else {
            textView = ((i) N0()).f51714u;
            string = getString(c.g.mp_hs_security_norton_tab_security_scan_tips_result, Integer.valueOf(M1().o()));
        }
        textView.setText(string);
        ((i) N0()).f51714u.setActivated(false);
    }

    private final void l2(NortonSecurityScanInfo nortonSecurityScanInfo) {
        ((i) N0()).f51715v.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_risk);
        if (nortonSecurityScanInfo.H() == 1) {
            ((i) N0()).f51714u.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_risk_result, 1));
        } else {
            ((i) N0()).f51714u.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_risks_result, Integer.valueOf(nortonSecurityScanInfo.H())));
        }
        ((i) N0()).f51714u.setActivated(true);
    }

    private final void m2(NortonSecurityScanInfo nortonSecurityScanInfo) {
        ((i) N0()).f51715v.setImageResource(c.b.mp_hs_security_norton_svg_norton_security_risk);
        if (nortonSecurityScanInfo.H() == 1) {
            ((i) N0()).f51714u.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_risk_result, 1));
        } else {
            ((i) N0()).f51714u.setText(getString(c.g.mp_hs_security_norton_tab_security_scan_risks_result, Integer.valueOf(nortonSecurityScanInfo.H())));
        }
        ((i) N0()).f51714u.setActivated(true);
    }

    private final void n2(NortonSecurityScanInfo nortonSecurityScanInfo) {
        ImageView imageView;
        int i10;
        TextView textView;
        int i11;
        ImageView imageView2;
        int i12;
        if (nortonSecurityScanInfo.H() != 0 && M1().q()) {
            ((i) N0()).f51701h.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_risk_bg);
            imageView2 = ((i) N0()).f51705l;
            i12 = c.b.mp_hs_security_norton_svg_norton_security_scan_result_risks;
        } else if (nortonSecurityScanInfo.H() != 0 || !M1().q()) {
            if (nortonSecurityScanInfo.H() == 0 || M1().q()) {
                ((i) N0()).f51701h.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_no_risk_bg);
                imageView = ((i) N0()).f51705l;
                i10 = c.b.mp_hs_security_norton_svg_norton_security_scan_result;
            } else {
                ((i) N0()).f51701h.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_risk_bg);
                imageView = ((i) N0()).f51705l;
                i10 = c.b.mp_hs_security_norton_svg_norton_security_scan_result_risks;
            }
            imageView.setImageResource(i10);
            ((i) N0()).f51703j.setVisibility(4);
            textView = ((i) N0()).f51707n;
            i11 = c.g.mp_hs_security_norton_tab_security_no_subscription_content;
            textView.setText(getString(i11));
        } else {
            ((i) N0()).f51701h.setBackgroundResource(c.b.mp_hs_security_norton_shape_rect_no_risk_bg);
            imageView2 = ((i) N0()).f51705l;
            i12 = c.b.mp_hs_security_norton_svg_norton_security_scan_result;
        }
        imageView2.setImageResource(i12);
        ((i) N0()).f51703j.setVisibility(0);
        textView = ((i) N0()).f51707n;
        i11 = c.g.mp_hs_security_norton_tab_security_subscription_content;
        textView.setText(getString(i11));
    }

    /* access modifiers changed from: private */
    public final void o2(NortonSecurityScanInfo nortonSecurityScanInfo) {
        n2(nortonSecurityScanInfo);
        p2();
        h2(nortonSecurityScanInfo);
    }

    private final void p2() {
        if (!M1().y() || this.f39797u) {
            ((i) N0()).f51717x.setVisibility(8);
            return;
        }
        ((i) N0()).f51717x.setVisibility(0);
        ((i) N0()).A.setText(getString(c.g.mp_hs_security_norton_security_tips, Integer.valueOf(M1().k())));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: J1 */
    public i q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        i d10 = i.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        BaseMvvmFragment.Z0(this, "N360", NortonAnalysis.ACTION_NORTON_SECURITY, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        NortonTabEntryAdapter nortonTabEntryAdapter = this.f39795s;
        if (nortonTabEntryAdapter != null) {
            nortonTabEntryAdapter.l(M1().q());
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        Z1();
        e2();
    }
}
