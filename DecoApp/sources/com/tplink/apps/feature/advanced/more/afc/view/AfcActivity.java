package com.tplink.apps.feature.advanced.more.afc.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.apps.feature.advanced.more.afc.adapter.AfcAdapter;
import com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import k7.t;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0012\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\u0012\u0010%\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010&\u001a\u00020\u0003H\u0014J\b\u0010'\u001a\u00020\u0003H\u0014R\u001b\u0010-\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006@"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/view/AfcActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lk7/a;", "Lkotlin/d1;", "V2", "j3", "Lcom/tplink/apps/data/advanced/more/afc/model/b;", "info", "g3", "v3", "w3", "", "hasSetAfc", "e3", "d3", "Z2", "u3", "n3", "a3", "", "S2", "U2", "O2", "i3", "P2", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "Q2", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/os/Bundle;", "savedInstanceState", "N2", "e2", "onStop", "onResume", "Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel;", "S", "Lkotlin/p;", "T2", "()Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel;", "viewModel", "W", "Landroidx/activity/result/g;", "launcher", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter;", "X", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter;", "afcAdapter", "Y", "Landroid/view/MenuItem;", "helpMenuItem", "Lcom/google/android/material/snackbar/Snackbar;", "Z", "Lcom/google/android/material/snackbar/Snackbar;", "topSnackBar", "<init>", "()V", "b1", "a", "more_release"}, k = 1, mv = {1, 7, 1})
public final class AfcActivity extends Hilt_AfcActivity<k7.a> {
    private static c V1 = null;
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final a f29894b1 = new a((u) null);

    /* renamed from: i1  reason: collision with root package name */
    public static final int f29895i1 = 10;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public static final String f29896v1 = "time";
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public static final String f29897x1 = "NAVIGATION_EXTRA";
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    public static final String f29898y1 = "NAVIGATION_NETWORK_6G";
    @NotNull
    private final p S = r.a(new AfcActivity$viewModel$2(this));
    /* access modifiers changed from: private */
    @Nullable
    public g<Intent> W;
    @Nullable
    private AfcAdapter X;
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem Y;
    @Nullable
    private Snackbar Z;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/view/AfcActivity$a;", "", "", "COUNT_DOWN_TIME", "Ljava/lang/String;", "NAVIGATION_EXTRA", "NAVIGATION_NETWORK_6G", "", "TOAST_MAX_LINES", "I", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/advanced/more/afc/view/AfcActivity$b", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter$a;", "", "deviceId", "Lkotlin/d1;", "a", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements AfcAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AfcActivity f29899a;

        b(AfcActivity afcActivity) {
            this.f29899a = afcActivity;
        }

        public void a(@NotNull String str) {
            f0.p(str, "deviceId");
            this.f29899a.T2().a0(CollectionsKt__CollectionsKt.Q(str));
        }
    }

    public static final /* synthetic */ k7.a G2(AfcActivity afcActivity) {
        return (k7.a) afcActivity.J1();
    }

    private final void O2() {
        if (T2().H()) {
            P2();
            return;
        }
        AfcAdapter afcAdapter = this.X;
        boolean z10 = false;
        if (afcAdapter != null && afcAdapter.t(T2().F())) {
            z10 = true;
        }
        if (z10) {
            i3();
        }
    }

    private final void P2() {
        Snackbar snackbar = this.Z;
        if (snackbar != null) {
            snackbar.A();
        }
        this.Z = null;
    }

    private final g<Intent> Q2() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new e(this));
        f0.o(registerForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void R2(AfcActivity afcActivity, ActivityResult activityResult) {
        f0.p(afcActivity, "this$0");
        if (activityResult.c() == afcActivity.T2().E()) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = afcActivity.getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            ConstraintLayout b10 = ((k7.a) afcActivity.J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
            return;
        }
        afcActivity.d3();
    }

    private final String S2() {
        AfcAdapter afcAdapter = this.X;
        long p10 = afcAdapter != null ? afcAdapter.p() : 0;
        if (p10 > 0) {
            return PlatformUtils.h(this) ? b7.b.f(this, p10) : b7.b.i(this, p10);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final AfcViewModel T2() {
        return (AfcViewModel) this.S.getValue();
    }

    private final void U2() {
        Bundle bundle = new Bundle();
        bundle.putString(f29897x1, f29898y1);
        BaseMvvmActivity.T1(this, "tplink://modular.platform/feature/more/wireless_home", bundle, (Integer) null, 4, (Object) null);
    }

    private final void V2() {
        setTitle(c.g.mp_ad_afc_title);
        ((k7.a) J1()).f33654q.setOnClickListener(new f(this));
        ((k7.a) J1()).f33641d.setOnClickListener(new g(this));
        ((k7.a) J1()).f33659v.setOnClickListener(new h(this));
        AfcAdapter afcAdapter = new AfcAdapter(C1(16842907), C1(b.c.textColorLinkVariant));
        this.X = afcAdapter;
        afcAdapter.x(new b(this));
        AfcAdapter afcAdapter2 = this.X;
        if (afcAdapter2 != null) {
            afcAdapter2.setHasStableIds(true);
        }
        ((k7.a) J1()).f33649l.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((k7.a) J1()).f33649l.setAdapter(this.X);
        ((k7.a) J1()).f33643f.setLoading(true);
        ((k7.a) J1()).f33647j.setVisibility(8);
        ((k7.a) J1()).f33653p.setVisibility(8);
        ((k7.a) J1()).f33660w.setVisibility(8);
        ((k7.a) J1()).f33654q.setVisibility(8);
        ((k7.a) J1()).f33641d.setVisibility(8);
        ((k7.a) J1()).f33661x.setVisibility(8);
        ((k7.a) J1()).f33645h.setVisibility(8);
        ((k7.a) J1()).f33649l.setVisibility(8);
        ((k7.a) J1()).f33651n.setVisibility(8);
        ((k7.a) J1()).f33657t.setVisibility(8);
        ((k7.a) J1()).f33644g.setVisibility(8);
        Layer layer = ((k7.a) J1()).f33639b;
        f0.o(layer, "viewBinding.afcStatusLayer");
        com.tplink.design.util.accessibility.g.g(layer).r(new AfcActivity$initView$5(this));
    }

    /* access modifiers changed from: private */
    public static final void W2(AfcActivity afcActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(afcActivity, "this$0");
            afcActivity.a3();
        }
    }

    /* access modifiers changed from: private */
    public static final void X2(AfcActivity afcActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "initView$lambda$1", new Object[]{view}))) {
            f0.p(afcActivity, "this$0");
            if (afcActivity.T2().I()) {
                ConstraintLayout b10 = ((k7.a) afcActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                afcActivity.onPageReadOnly(b10);
                return;
            }
            afcActivity.u3();
        }
    }

    /* access modifiers changed from: private */
    public static final void Y2(AfcActivity afcActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "initView$lambda$2", new Object[]{view}))) {
            f0.p(afcActivity, "this$0");
            if (afcActivity.T2().I()) {
                ConstraintLayout b10 = ((k7.a) afcActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                afcActivity.onPageReadOnly(b10);
                return;
            }
            ChannelSettingFragment channelSettingFragment = new ChannelSettingFragment();
            FragmentManager B0 = afcActivity.B0();
            f0.o(B0, "supportFragmentManager");
            channelSettingFragment.show(B0, ChannelSettingFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public final void Z2() {
        ((k7.a) J1()).f33641d.O();
        ((k7.a) J1()).f33643f.setLoading(false);
        ((k7.a) J1()).f33652o.getActionLoading().setVisibility(8);
    }

    private final void a3() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().A(c.f.mp_svg_nav_cross).x(c.k.common_close).f(c.d.mp_ad_sheet_afc_work).g(new a(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "AFC Work Guide");
    }

    /* access modifiers changed from: private */
    public static final void b3(AfcActivity afcActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(afcActivity, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        t a10 = t.a(view);
        f0.o(a10, "bind(view)");
        a10.f33781b.setOnClickListener(new o(afcActivity));
    }

    /* access modifiers changed from: private */
    public static final void c3(AfcActivity afcActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "showAfcWorkGuideFragment$lambda$18$lambda$17", new Object[]{view}))) {
            f0.p(afcActivity, "this$0");
            Intent intent = new Intent(afcActivity, CommonWebActivity.class);
            intent.putExtra("url", afcActivity.T2().A());
            afcActivity.startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public final void d3() {
        ((k7.a) J1()).f33655r.setText(c.g.mp_ad_afc_status_loading_content);
        ((k7.a) J1()).f33642e.setVisibility(8);
        ((k7.a) J1()).f33646i.setVisibility(8);
        AfcAdapter afcAdapter = this.X;
        if (afcAdapter != null) {
            afcAdapter.z(true);
        }
        TextView textView = ((k7.a) J1()).f33651n;
        int G = T2().G();
        AfcAdapter afcAdapter2 = this.X;
        int i10 = 0;
        if (G <= (afcAdapter2 != null ? afcAdapter2.getItemCount() : 0)) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        ((k7.a) J1()).f33657t.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void e3(boolean z10) {
        P2();
        AfcAdapter afcAdapter = this.X;
        if (afcAdapter != null) {
            afcAdapter.y(new ArrayList());
        }
        if (z10) {
            ((k7.a) J1()).f33647j.setVisibility(8);
            ((k7.a) J1()).f33653p.setVisibility(8);
            ((k7.a) J1()).f33660w.setVisibility(8);
            ((k7.a) J1()).f33654q.setVisibility(8);
            ((k7.a) J1()).f33641d.setVisibility(8);
            ((k7.a) J1()).f33661x.setVisibility(T2().I() ? 0 : 8);
            ((k7.a) J1()).f33645h.setVisibility(0);
            ((k7.a) J1()).f33656s.setText(c.g.mp_ad_afc_status_off);
            ((k7.a) J1()).f33656s.setVisibility(0);
            ((k7.a) J1()).f33655r.setVisibility(8);
            ((k7.a) J1()).f33648k.setVisibility(8);
            ((k7.a) J1()).f33642e.setVisibility(8);
            ((k7.a) J1()).f33646i.setVisibility(8);
            ((k7.a) J1()).f33649l.setVisibility(8);
            ((k7.a) J1()).f33651n.setVisibility(8);
            ((k7.a) J1()).f33657t.setVisibility(8);
            ((k7.a) J1()).f33644g.setVisibility(0);
            ((k7.a) J1()).f33652o.setTitleText(c.g.mp_ad_afc_turn_on);
            ((k7.a) J1()).f33652o.setOnClickListener(new d(this));
            return;
        }
        ((k7.a) J1()).f33647j.setVisibility(0);
        ((k7.a) J1()).f33653p.setVisibility(0);
        ((k7.a) J1()).f33660w.setVisibility(T2().I() ? 0 : 8);
        ((k7.a) J1()).f33654q.setVisibility(0);
        ((k7.a) J1()).f33641d.setVisibility(0);
        ((k7.a) J1()).f33661x.setVisibility(8);
        ((k7.a) J1()).f33645h.setVisibility(8);
        ((k7.a) J1()).f33649l.setVisibility(8);
        ((k7.a) J1()).f33651n.setVisibility(8);
        ((k7.a) J1()).f33657t.setVisibility(8);
        ((k7.a) J1()).f33644g.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void f3(AfcActivity afcActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "showOffView$lambda$10", new Object[]{view}))) {
            f0.p(afcActivity, "this$0");
            if (afcActivity.T2().I()) {
                ConstraintLayout b10 = ((k7.a) afcActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                afcActivity.onPageReadOnly(b10);
                return;
            }
            afcActivity.u3();
        }
    }

    /* access modifiers changed from: private */
    public final void g3(com.tplink.apps.data.advanced.more.afc.model.b bVar) {
        int i10 = 8;
        ((k7.a) J1()).f33647j.setVisibility(8);
        ((k7.a) J1()).f33653p.setVisibility(8);
        ((k7.a) J1()).f33660w.setVisibility(8);
        ((k7.a) J1()).f33654q.setVisibility(8);
        ((k7.a) J1()).f33641d.setVisibility(8);
        ((k7.a) J1()).f33661x.setVisibility(T2().I() ? 0 : 8);
        ((k7.a) J1()).f33645h.setVisibility(0);
        ((k7.a) J1()).f33648k.setVisibility(0);
        ((k7.a) J1()).f33656s.setText(c.g.mp_ad_afc_status_on);
        ((k7.a) J1()).f33656s.setVisibility(0);
        ((k7.a) J1()).f33655r.setVisibility(0);
        ((k7.a) J1()).f33642e.setVisibility(8);
        ((k7.a) J1()).f33646i.setVisibility(8);
        ((k7.a) J1()).f33649l.setVisibility(0);
        AfcAdapter afcAdapter = this.X;
        if (afcAdapter != null) {
            afcAdapter.y(bVar.f());
        }
        v3();
        TextView textView = ((k7.a) J1()).f33651n;
        int G = T2().G();
        List<com.tplink.apps.data.advanced.more.afc.model.a> f10 = bVar.f();
        if (G > (f10 != null ? f10.size() : 0)) {
            i10 = 0;
        }
        textView.setVisibility(i10);
        ((k7.a) J1()).f33644g.setVisibility(0);
        ((k7.a) J1()).f33652o.setTitleText(c.g.mp_ad_afc_turn_off);
        ((k7.a) J1()).f33652o.setOnClickListener(new p(this));
    }

    /* access modifiers changed from: private */
    public static final void h3(AfcActivity afcActivity, View view) {
        if (V1 == null) {
            V1 = new sb.c();
        }
        if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "showOnView$lambda$6", new Object[]{view}))) {
            f0.p(afcActivity, "this$0");
            if (afcActivity.T2().I()) {
                ConstraintLayout b10 = ((k7.a) afcActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                afcActivity.onPageReadOnly(b10);
                return;
            }
            afcActivity.n3();
        }
    }

    /* access modifiers changed from: private */
    public final void i3() {
        if (this.Z == null) {
            RecyclerView recyclerView = ((k7.a) J1()).f33649l;
            f0.o(recyclerView, "viewBinding.rvDeviceList");
            if (recyclerView.getVisibility() == 0) {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                ConstraintLayout b10 = ((k7.a) J1()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.g.mp_ad_afc_channel_toast);
                f0.o(string, "getString(R.string.mp_ad_afc_channel_toast)");
                this.Z = companion.b(b10, string, AfcActivity$showSwitchAfcChannelToast$1.f29900a);
            }
        }
    }

    private final void j3() {
        T2().z().j(this, new l(new AfcActivity$subscribeToViewModel$1(this)));
        T2().B().j(this, new m(new AfcActivity$subscribeToViewModel$2(this)));
        T2().x().j(this, new n(new AfcActivity$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void k3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void n3() {
        x2.b w02;
        int i10;
        DialogInterface.OnClickListener onClickListener;
        if (T2().K()) {
            w02 = new x2.b(this, c.l.ThemeOverlay_MP_Dialog_Error_Positive).J(c.g.mp_ad_afc_turn_off_title).m(c.g.mp_ad_afc_turn_off_gw_message).B(c.g.mp_ad_afc_turn_off_6g_button, new q(this));
            i10 = c.k.common_cancel;
            new r
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002c: CONSTRUCTOR  (r2v6 ? I:com.tplink.apps.feature.advanced.more.afc.view.r) =  call: com.tplink.apps.feature.advanced.more.afc.view.r.<init>():void type: CONSTRUCTOR in method: com.tplink.apps.feature.advanced.more.afc.view.AfcActivity.n3():void, dex: classes3.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v6 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                this = this;
                com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel r0 = r3.T2()
                boolean r0 = r0.K()
                if (r0 == 0) goto L_0x0037
                x2.b r0 = new x2.b
                int r1 = com.tplink.apps.design.c.l.ThemeOverlay_MP_Dialog_Error_Positive
                r0.<init>(r3, r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off_title
                x2.b r0 = r0.J(r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off_gw_message
                x2.b r0 = r0.m(r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off_6g_button
                com.tplink.apps.feature.advanced.more.afc.view.q r2 = new com.tplink.apps.feature.advanced.more.afc.view.q
                r2.<init>(r3)
                x2.b r0 = r0.B(r1, r2)
                int r1 = com.tplink.apps.design.c.k.common_cancel
                com.tplink.apps.feature.advanced.more.afc.view.r r2 = new com.tplink.apps.feature.advanced.more.afc.view.r
                r2.<init>()
            L_0x002f:
                x2.b r0 = r0.r(r1, r2)
                r0.O()
                goto L_0x008d
            L_0x0037:
                com.tplink.apps.feature.advanced.more.afc.viewmodel.AfcViewModel r0 = r3.T2()
                boolean r0 = r0.L()
                if (r0 == 0) goto L_0x0067
                x2.b r0 = new x2.b
                int r1 = com.tplink.apps.design.c.l.ThemeOverlay_MP_Dialog_Error_Positive
                r0.<init>(r3, r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off_title
                x2.b r0 = r0.J(r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off_re_message
                x2.b r0 = r0.m(r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off
                com.tplink.apps.feature.advanced.more.afc.view.s r2 = new com.tplink.apps.feature.advanced.more.afc.view.s
                r2.<init>(r3)
                x2.b r0 = r0.B(r1, r2)
                int r1 = com.tplink.apps.design.c.k.common_cancel
                com.tplink.apps.feature.advanced.more.afc.view.t r2 = new com.tplink.apps.feature.advanced.more.afc.view.t
                r2.<init>()
                goto L_0x002f
            L_0x0067:
                x2.b r0 = new x2.b
                int r1 = com.tplink.apps.design.c.l.ThemeOverlay_MP_Dialog_Error_Positive
                r0.<init>(r3, r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off_title
                x2.b r0 = r0.J(r1)
                int r1 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_turn_off_message
                x2.b r0 = r0.m(r1)
                int r1 = com.tplink.apps.design.c.k.common_turn_off
                com.tplink.apps.feature.advanced.more.afc.view.b r2 = new com.tplink.apps.feature.advanced.more.afc.view.b
                r2.<init>(r3)
                x2.b r0 = r0.B(r1, r2)
                int r1 = com.tplink.apps.design.c.k.common_cancel
                com.tplink.apps.feature.advanced.more.afc.view.c r2 = new com.tplink.apps.feature.advanced.more.afc.view.c
                r2.<init>()
                goto L_0x002f
            L_0x008d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.afc.view.AfcActivity.n3():void");
        }

        /* access modifiers changed from: private */
        public static final void o3(AfcActivity afcActivity, DialogInterface dialogInterface, int i10) {
            f0.p(afcActivity, "this$0");
            afcActivity.T2().M(false);
            afcActivity.e3(true);
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void p3(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void q3(AfcActivity afcActivity, DialogInterface dialogInterface, int i10) {
            f0.p(afcActivity, "this$0");
            afcActivity.T2().M(false);
            afcActivity.e3(true);
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void r3(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void s3(AfcActivity afcActivity, DialogInterface dialogInterface, int i10) {
            f0.p(afcActivity, "this$0");
            afcActivity.T2().M(false);
            afcActivity.e3(true);
            dialogInterface.dismiss();
        }

        /* access modifiers changed from: private */
        public static final void t3(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }

        private final void u3() {
            T2().M(true);
            ((k7.a) J1()).f33652o.getActionLoading().setVisibility(0);
        }

        /* JADX WARNING: Removed duplicated region for block: B:34:0x0088  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x0098  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x009d  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00a8  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void v3() {
            /*
                r6 = this;
                com.tplink.apps.feature.advanced.more.afc.adapter.AfcAdapter r0 = r6.X
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L_0x000e
                boolean r0 = r0.q()
                if (r0 != r2) goto L_0x000e
                r0 = r2
                goto L_0x000f
            L_0x000e:
                r0 = r1
            L_0x000f:
                if (r0 == 0) goto L_0x0016
                r6.w3()
                goto L_0x0085
            L_0x0016:
                com.tplink.apps.feature.advanced.more.afc.adapter.AfcAdapter r0 = r6.X
                if (r0 == 0) goto L_0x0022
                boolean r0 = r0.r()
                if (r0 != r2) goto L_0x0022
                r0 = r2
                goto L_0x0023
            L_0x0022:
                r0 = r1
            L_0x0023:
                if (r0 == 0) goto L_0x0037
                t1.c r0 = r6.J1()
                k7.a r0 = (k7.a) r0
                android.widget.TextView r0 = r0.f33655r
                int r3 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_status_loading_content
                r0.setText(r3)
                r6.O2()
                r0 = r1
                goto L_0x0086
            L_0x0037:
                com.tplink.apps.feature.advanced.more.afc.adapter.AfcAdapter r0 = r6.X
                if (r0 == 0) goto L_0x0043
                boolean r0 = r0.s()
                if (r0 != r2) goto L_0x0043
                r0 = r2
                goto L_0x0044
            L_0x0043:
                r0 = r1
            L_0x0044:
                if (r0 == 0) goto L_0x0054
                t1.c r0 = r6.J1()
                k7.a r0 = (k7.a) r0
                android.widget.TextView r0 = r0.f33655r
                int r3 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_status_on_content_5
            L_0x0050:
                r0.setText(r3)
                goto L_0x0085
            L_0x0054:
                com.tplink.apps.feature.advanced.more.afc.adapter.AfcAdapter r0 = r6.X
                if (r0 == 0) goto L_0x005d
                int r0 = r0.m()
                goto L_0x005e
            L_0x005d:
                r0 = -1
            L_0x005e:
                if (r0 < 0) goto L_0x007a
                t1.c r3 = r6.J1()
                k7.a r3 = (k7.a) r3
                android.widget.TextView r3 = r3.f33655r
                int r4 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_status_on_content_6
                java.lang.Object[] r5 = new java.lang.Object[r2]
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r5[r1] = r0
                java.lang.String r0 = r6.getString(r4, r5)
                r3.setText(r0)
                goto L_0x0085
            L_0x007a:
                t1.c r0 = r6.J1()
                k7.a r0 = (k7.a) r0
                android.widget.TextView r0 = r0.f33655r
                int r3 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_status_on_content_1
                goto L_0x0050
            L_0x0085:
                r0 = r2
            L_0x0086:
                if (r0 == 0) goto L_0x008b
                r6.P2()
            L_0x008b:
                java.lang.String r0 = r6.S2()
                if (r0 == 0) goto L_0x009a
                int r3 = r0.length()
                if (r3 != 0) goto L_0x0098
                goto L_0x009a
            L_0x0098:
                r3 = r1
                goto L_0x009b
            L_0x009a:
                r3 = r2
            L_0x009b:
                if (r3 == 0) goto L_0x00a8
                t1.c r0 = r6.J1()
                k7.a r0 = (k7.a) r0
                android.widget.TextView r0 = r0.f33657t
                r1 = 8
                goto L_0x00c5
            L_0x00a8:
                t1.c r3 = r6.J1()
                k7.a r3 = (k7.a) r3
                android.widget.TextView r3 = r3.f33657t
                int r4 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_afc_update_time
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r2[r1] = r0
                java.lang.String r0 = r6.getString(r4, r2)
                r3.setText(r0)
                t1.c r0 = r6.J1()
                k7.a r0 = (k7.a) r0
                android.widget.TextView r0 = r0.f33657t
            L_0x00c5:
                r0.setVisibility(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.afc.view.AfcActivity.v3():void");
        }

        private final void w3() {
            Button button;
            View.OnClickListener kVar;
            AfcAdapter afcAdapter = this.X;
            boolean z10 = true;
            if (afcAdapter != null && afcAdapter.o() == 1002) {
                ((k7.a) J1()).f33655r.setText(c.g.mp_ad_afc_status_on_content_2);
                ((k7.a) J1()).f33646i.setVisibility(0);
                return;
            }
            AfcAdapter afcAdapter2 = this.X;
            if (afcAdapter2 != null && afcAdapter2.o() == 1004) {
                ((k7.a) J1()).f33655r.setText(c.g.mp_ad_afc_status_on_content_4);
                ((k7.a) J1()).f33642e.setVisibility(0);
                ((k7.a) J1()).f33642e.setText(c.g.mp_ad_afc_goto_6g_network);
                button = ((k7.a) J1()).f33642e;
                kVar = new i(this);
            } else {
                AfcAdapter afcAdapter3 = this.X;
                if (afcAdapter3 == null || afcAdapter3.o() != 1005) {
                    z10 = false;
                }
                TextView textView = ((k7.a) J1()).f33655r;
                if (z10) {
                    textView.setText(c.g.mp_ad_afc_status_on_content_7);
                    ((k7.a) J1()).f33642e.setVisibility(0);
                    ((k7.a) J1()).f33642e.setText(c.g.mp_ad_afc_update_location);
                    button = ((k7.a) J1()).f33642e;
                    kVar = new j(this);
                } else {
                    textView.setText(c.g.mp_ad_afc_status_on_content_2);
                    ((k7.a) J1()).f33642e.setVisibility(0);
                    ((k7.a) J1()).f33642e.setText(c.g.mp_ad_afc_retry_now);
                    button = ((k7.a) J1()).f33642e;
                    kVar = new k(this);
                }
            }
            button.setOnClickListener(kVar);
        }

        /* access modifiers changed from: private */
        public static final void x3(AfcActivity afcActivity, View view) {
            if (V1 == null) {
                V1 = new sb.c();
            }
            if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "updateAllDeviceFailedView$lambda$7", new Object[]{view}))) {
                f0.p(afcActivity, "this$0");
                afcActivity.U2();
            }
        }

        /* access modifiers changed from: private */
        public static final void y3(AfcActivity afcActivity, View view) {
            if (V1 == null) {
                V1 = new sb.c();
            }
            if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "updateAllDeviceFailedView$lambda$8", new Object[]{view}))) {
                f0.p(afcActivity, "this$0");
                if (afcActivity.T2().I()) {
                    ConstraintLayout b10 = ((k7.a) afcActivity.J1()).getRoot();
                    f0.o(b10, "viewBinding.root");
                    afcActivity.onPageReadOnly(b10);
                    return;
                }
                afcActivity.d3();
                afcActivity.T2().a0((List<String>) null);
            }
        }

        /* access modifiers changed from: private */
        public static final void z3(AfcActivity afcActivity, View view) {
            if (V1 == null) {
                V1 = new sb.c();
            }
            if (!V1.b(d.b("com/tplink/apps/feature/advanced/more/afc/view/AfcActivity", "updateAllDeviceFailedView$lambda$9", new Object[]{view}))) {
                f0.p(afcActivity, "this$0");
                if (afcActivity.T2().I()) {
                    ConstraintLayout b10 = ((k7.a) afcActivity.J1()).getRoot();
                    f0.o(b10, "viewBinding.root");
                    afcActivity.onPageReadOnly(b10);
                    return;
                }
                afcActivity.d3();
                afcActivity.T2().a0((List<String>) null);
            }
        }

        /* access modifiers changed from: protected */
        @NotNull
        /* renamed from: N2 */
        public k7.a t1(@Nullable Bundle bundle) {
            k7.a c10 = k7.a.c(getLayoutInflater());
            f0.o(c10, "inflate(layoutInflater)");
            return c10;
        }

        /* access modifiers changed from: protected */
        public void e2(@Nullable Bundle bundle) {
            this.W = Q2();
            V2();
            j3();
        }

        public boolean onCreateOptionsMenu(@NotNull Menu menu) {
            f0.p(menu, "menu");
            getMenuInflater().inflate(c.i.mp_menu_help, menu);
            MenuItem findItem = menu.findItem(c.g.menu_item_help);
            this.Y = findItem;
            if (findItem != null) {
                com.tplink.apps.data.advanced.more.afc.model.b f10 = T2().z().f();
                boolean z10 = true;
                if (!(f10 != null && f10.g())) {
                    com.tplink.apps.data.advanced.more.afc.model.b f11 = T2().z().f();
                    if (!(f11 != null && f11.h())) {
                        z10 = false;
                    }
                }
                findItem.setVisible(z10);
            }
            return super.onCreateOptionsMenu(menu);
        }

        public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
            f0.p(menuItem, "item");
            if (menuItem.getItemId() != c.g.menu_item_help) {
                return super.onOptionsItemSelected(menuItem);
            }
            a3();
            return true;
        }

        /* access modifiers changed from: protected */
        public void onResume() {
            super.onResume();
            T2().V();
        }

        /* access modifiers changed from: protected */
        public void onStop() {
            T2().Z();
            P2();
            super.onStop();
        }
    }
