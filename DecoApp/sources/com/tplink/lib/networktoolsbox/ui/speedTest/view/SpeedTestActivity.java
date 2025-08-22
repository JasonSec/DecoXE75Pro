package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.animation.Animator;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.m;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.speedTest.SpeedDashboardHelper;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.GameView;
import com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestViewModel;
import ec.a;
import gm.l;
import ic.p;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Route(path = "/speedTest/Main")
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\bS\u0010TJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J \u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001f\u001a\u00020\u0003H\u0002J\u0012\u0010!\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u000fH\u0002J\b\u0010\"\u001a\u00020\u0003H\u0002J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u000fH\u0002J\u0012\u0010'\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\u0012\u0010(\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010%H\u0014J\b\u0010)\u001a\u00020\u000fH\u0014J\b\u0010*\u001a\u00020\u0003H\u0014J\u0012\u0010-\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016J\u0010\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0016J\b\u00101\u001a\u00020\u0003H\u0014R\u0016\u00104\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010<R\u001b\u0010C\u001a\u00020?8BX\u0002¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0002¢\u0006\f\n\u0004\bJ\u00107\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0002¢\u0006\f\n\u0004\bO\u00107\u001a\u0004\bP\u0010Q¨\u0006V"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/p;", "Lkotlin/d1;", "V3", "q3", "Q3", "O3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "modalFragment", "", "tag", "i", "T3", "L3", "", "isRetry", "M3", "X3", "B3", "z3", "A3", "y3", "Y3", "E3", "C3", "", "pingDelay", "uploadSpeed", "downloadSpeed", "U3", "K3", "wifiConnect", "w3", "N3", "isMuted", "e4", "Landroid/os/Bundle;", "savedInstanceState", "p3", "e2", "O1", "Z1", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onPause", "W", "Z", "everTest", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel;", "X", "Lkotlin/p;", "t3", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestViewModel;", "mViewModel", "Y", "Landroid/view/MenuItem;", "mMuteItem", "mUnmuteItem", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestSelectServerFragment;", "b1", "v3", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestSelectServerFragment;", "serverListFragment", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestHistoryFragment;", "i1", "s3", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestHistoryFragment;", "historyFragment", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/GameResultDialog;", "v1", "r3", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/GameResultDialog;", "gameDialog", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u;", "x1", "u3", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/u;", "resultDialog", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestActivity extends BaseActivity<p> {

    /* renamed from: y1  reason: collision with root package name */
    private static sb.c f54657y1;
    /* access modifiers changed from: private */
    public boolean W;
    @NotNull
    private final kotlin.p X = r.a(new SpeedTestActivity$mViewModel$2(this));
    @Nullable
    private MenuItem Y;
    @Nullable
    private MenuItem Z;
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    private final kotlin.p f54658b1 = r.a(SpeedTestActivity$serverListFragment$2.f54669a);
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    private final kotlin.p f54659i1 = r.a(SpeedTestActivity$historyFragment$2.f54665a);
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final kotlin.p f54660v1 = r.a(new SpeedTestActivity$gameDialog$2(this));
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    private final kotlin.p f54661x1 = r.a(new SpeedTestActivity$resultDialog$2(this));

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J(\u0010\n\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J0\u0010\r\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J(\u0010\u000e\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J(\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity$a;", "Landroidx/databinding/m$a;", "Landroidx/databinding/ObservableArrayList;", "", "sender", "Lkotlin/d1;", "j", "", "positionStart", "itemCount", "n", "fromPosition", "toPosition", "m", "l", "k", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private final class a extends m.a<ObservableArrayList<Double>> {
        public a() {
        }

        /* renamed from: j */
        public void a(@Nullable ObservableArrayList<Double> observableArrayList) {
        }

        /* renamed from: k */
        public void f(@Nullable ObservableArrayList<Double> observableArrayList, int i10, int i11) {
        }

        /* renamed from: l */
        public void g(@Nullable ObservableArrayList<Double> observableArrayList, int i10, int i11) {
            if (observableArrayList != null) {
                SpeedTestActivity speedTestActivity = SpeedTestActivity.this;
                ArrayList arrayList = new ArrayList();
                int size = observableArrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList.add(Float.valueOf((float) ((Number) observableArrayList.get(i12)).doubleValue()));
                }
                SpeedTestActivity.g3(speedTestActivity).f66640o.setSpeedList(arrayList);
            }
        }

        /* renamed from: m */
        public void h(@Nullable ObservableArrayList<Double> observableArrayList, int i10, int i11, int i12) {
        }

        /* renamed from: n */
        public void i(@Nullable ObservableArrayList<Double> observableArrayList, int i10, int i11) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpeedTestActivity f54663a;

        b(SpeedTestActivity speedTestActivity) {
            this.f54663a = speedTestActivity;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animation");
            this.f54663a.t3().getAnimViewVisible().q(Boolean.FALSE);
            SpeedTestActivity.g3(this.f54663a).f66629d.s(true);
            this.f54663a.X3();
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animation");
            SpeedTestActivity.g3(this.f54663a).f66642q.setProgress(0.0f);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity$c", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "p0", "Lkotlin/d1;", "onClick", "Landroid/text/TextPaint;", "ds", "updateDrawState", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpeedTestActivity f54664a;

        c(SpeedTestActivity speedTestActivity) {
            this.f54664a = speedTestActivity;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "p0");
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.About.PAGER_COMMON_WEB).withString("toolbar_title", this.f54664a.getString(c.r.tools_privacy_privacy_web_title)).withString("url", "https://www.measurementlab.net/privacy/").navigation();
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
            f0.p(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    private final void A3() {
        f1(((p) J1()).f66643r);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
        E2(false);
    }

    private final void B3() {
        A3();
        z3();
        K3();
        Q3();
    }

    private final void C3() {
        t3().getShowGameResult().j(this, new d(new SpeedTestActivity$observeShowResult$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void D3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void E3() {
        t3().getDownloadSpeed().j(this, new h(new SpeedTestActivity$observeSpeedAndScore$1(this)));
        t3().getUploadSpeed().j(this, new i(new SpeedTestActivity$observeSpeedAndScore$2(this)));
        t3().getBestScore().j(this, new j(new SpeedTestActivity$observeSpeedAndScore$3(this)));
        t3().getCurrentScore().j(this, new k(new SpeedTestActivity$observeSpeedAndScore$4(this)));
        t3().getShowScoreTvGroup().j(this, new l(new SpeedTestActivity$observeSpeedAndScore$5(this)));
    }

    /* access modifiers changed from: private */
    public static final void F3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void K3() {
        super.y2(SpeedTestActivity$observeWifiChange$1.f54666a, new SpeedTestActivity$observeWifiChange$2(this), new SpeedTestActivity$observeWifiChange$3(this), new SpeedTestActivity$observeWifiChange$4(this));
    }

    /* access modifiers changed from: private */
    public final void L3() {
        ((p) J1()).f66640o.d();
        ((p) J1()).f66641p.setVisibility(0);
        t3().getTestServerLayoutStatus().q(0);
        T3();
        ((p) J1()).C.setText(IdManager.DEFAULT_VERSION_NAME);
        ((p) J1()).f66646u.setText(IdManager.DEFAULT_VERSION_NAME);
        ((p) J1()).F.setText(IdManager.DEFAULT_VERSION_NAME);
        ((p) J1()).f66649x.setText("-");
        ((p) J1()).D.setText(getString(c.r.tools_common_download));
        ((p) J1()).f66629d.setVisibility(0);
        ((p) J1()).f66629d.u();
        Boolean f10 = t3().getAnimViewVisible().f();
        f0.m(f10);
        if (!f10.booleanValue()) {
            X3();
        }
    }

    /* access modifiers changed from: private */
    public final void M3(boolean z10) {
        sk.c.k().v(a.b.f66008n, "ActionStart", z10 ? a.c.f66026g0 : a.c.f66024f0);
    }

    private final void N3() {
        if (r3().isShowing()) {
            r3().dismiss();
        }
        if (u3().isShowing()) {
            u3().dismiss();
        }
        ((p) J1()).f66629d.setVisibility(8);
        ((p) J1()).f66641p.setVisibility(8);
        ((p) J1()).C.setText(IdManager.DEFAULT_VERSION_NAME);
        ((p) J1()).f66646u.setText(IdManager.DEFAULT_VERSION_NAME);
        ((p) J1()).F.setText(IdManager.DEFAULT_VERSION_NAME);
        ((p) J1()).f66649x.setText("-");
        ((p) J1()).D.setText(getString(c.r.tools_common_download));
        androidx.lifecycle.f0<Boolean> showTestingBg = t3().getShowTestingBg();
        Boolean bool = Boolean.FALSE;
        showTestingBg.q(bool);
        t3().getShowScoreTvGroup().q(bool);
        t3().getTestServerLayoutStatus().q(1);
    }

    private final void O3() {
        ((p) J1()).f66627b.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void P3(SpeedTestActivity speedTestActivity, View view) {
        if (f54657y1 == null) {
            f54657y1 = new sb.c();
        }
        if (!f54657y1.b(d.b("com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity", "setGoBtnOnClick$lambda$6", new Object[]{view}))) {
            f0.p(speedTestActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                Integer f10 = speedTestActivity.t3().getTestServerLayoutStatus().f();
                if (f10 == null || f10.intValue() != 1) {
                    x3(speedTestActivity, false, 1, (Object) null);
                } else if (speedTestActivity.t3().getFirstEnter()) {
                    speedTestActivity.V3();
                } else {
                    speedTestActivity.M3(false);
                    speedTestActivity.L3();
                }
            }
        }
    }

    private final void Q3() {
        ((p) J1()).f66632g.setOnClickListener(new a(this));
        ((p) J1()).A.setOnClickListener(new g(this));
        O3();
    }

    /* access modifiers changed from: private */
    public static final void R3(SpeedTestActivity speedTestActivity, View view) {
        if (f54657y1 == null) {
            f54657y1 = new sb.c();
        }
        if (!f54657y1.b(d.b("com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity", "setOnClick$lambda$2", new Object[]{view}))) {
            f0.p(speedTestActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                Integer f10 = speedTestActivity.t3().getTestServerLayoutStatus().f();
                if (f10 != null && f10.intValue() == 1 && !speedTestActivity.v3().isAdded()) {
                    speedTestActivity.i(speedTestActivity.v3(), "server_list");
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void S3(SpeedTestActivity speedTestActivity, View view) {
        if (f54657y1 == null) {
            f54657y1 = new sb.c();
        }
        if (!f54657y1.b(d.b("com/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestActivity", "setOnClick$lambda$4", new Object[]{view}))) {
            f0.p(speedTestActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                Integer f10 = speedTestActivity.t3().getTestServerLayoutStatus().f();
                if (f10 != null && f10.intValue() == 1 && !speedTestActivity.v3().isAdded()) {
                    speedTestActivity.i(speedTestActivity.v3(), "server_list");
                }
            }
        }
    }

    private final void T3() {
        if (t3().getFirstEnter()) {
            t3().setFirstEnter(false);
            ((p) J1()).f66629d.s(false);
            androidx.lifecycle.f0<Boolean> showTestingBg = t3().getShowTestingBg();
            Boolean bool = Boolean.TRUE;
            showTestingBg.q(bool);
            t3().getAnimViewVisible().q(bool);
            ((p) J1()).f66642q.i(new b(this));
            ((p) J1()).f66642q.A();
        }
    }

    /* access modifiers changed from: private */
    public final void U3(float f10, float f11, float f12) {
        u3().f(f10, f11, f12);
        if (!u3().isShowing()) {
            u3().show();
        }
    }

    /* access modifiers changed from: private */
    public final void V3() {
        int i10 = c.r.tools_privacy_content;
        String string = getString(i10);
        f0.o(string, "getString(R.string.tools_privacy_content)");
        String string2 = getString(c.r.tools_privacy_policy);
        f0.o(string2, "getString(R.string.tools_privacy_policy)");
        s0 s0Var = s0.f92571a;
        String format = String.format(string, Arrays.copyOf(new Object[]{string2}, 1));
        f0.o(format, "format(format, *args)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        Resources resources = getResources();
        int i11 = c.f.tools_textColorSecondary;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(resources.getColor(i11));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(getResources().getColor(i11));
        ForegroundColorSpan foregroundColorSpan3 = new ForegroundColorSpan(getResources().getColor(c.f.tools_clickable_text_color));
        c cVar = new c(this);
        String string3 = getString(i10, new Object[]{"span-symbol"});
        f0.o(string3, "getString(R.string.tools…y_content, \"span-symbol\")");
        int r32 = StringsKt__StringsKt.r3(string3, "span-symbol", 0, false, 6, (Object) null);
        int i12 = r32 - 1;
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, i12, 17);
        spannableStringBuilder.setSpan(foregroundColorSpan3, i12, string2.length() + r32, 18);
        spannableStringBuilder.setSpan(foregroundColorSpan2, r32 + string2.length(), format.length(), 17);
        spannableStringBuilder.setSpan(cVar, i12, string2.length() + i12, 18);
        x2.b Z2 = new x2.b(this).J(c.r.tools_privacy_privacy_title).n(spannableStringBuilder).B(c.r.tools_agree_and_continue, new f(this)).r(c.r.tools_common_cancel, (DialogInterface.OnClickListener) null).d(false);
        f0.o(Z2, "MaterialAlertDialogBuild…ull).setCancelable(false)");
        androidx.appcompat.app.c a10 = Z2.a();
        f0.o(a10, "dialogBuilder.create()");
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        Button button = (Button) a10.findViewById(16908313);
        Button button2 = (Button) a10.findViewById(16908314);
        if (!(button == null || button2 == null)) {
            Resources resources2 = getResources();
            int i13 = c.f.tools_colorAccent;
            button.setTextColor(resources2.getColor(i13));
            button2.setTextColor(getResources().getColor(i13));
        }
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        GameView gameView = ((p) J1()).f66629d;
    }

    /* access modifiers changed from: private */
    public static final void W3(SpeedTestActivity speedTestActivity, DialogInterface dialogInterface, int i10) {
        f0.p(speedTestActivity, "this$0");
        speedTestActivity.M3(false);
        speedTestActivity.L3();
        speedTestActivity.t3().setEnterSpeedTest();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public final void X3() {
        t3().startSpeedTest();
    }

    private final void Y3() {
        E3();
        C3();
        t3().getAnimViewVisible().j(this, new m(new SpeedTestActivity$subscribeToViewModel$1(this)));
        t3().getShowTestingBg().j(this, new n(new SpeedTestActivity$subscribeToViewModel$2(this)));
        t3().getWifiConnect().j(this, new o(new SpeedTestActivity$subscribeToViewModel$3(this)));
        androidx.lifecycle.f0<String> avgPingStr = t3().getAvgPingStr();
        TextView textView = ((p) J1()).f66649x;
        f0.o(textView, "viewBinding.tvPingDelay");
        avgPingStr.j(this, new b(new SpeedTestActivity$subscribeToViewModel$4(textView)));
        t3().getTestServerLayoutStatus().j(this, new c(new SpeedTestActivity$subscribeToViewModel$5(this)));
    }

    /* access modifiers changed from: private */
    public static final void Z3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void e4(boolean z10) {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setVisible(!z10);
        }
        MenuItem menuItem2 = this.Z;
        if (menuItem2 != null) {
            menuItem2.setVisible(z10);
        }
    }

    public static final /* synthetic */ p g3(SpeedTestActivity speedTestActivity) {
        return (p) speedTestActivity.J1();
    }

    /* access modifiers changed from: private */
    public final void i(TPModalBottomSheet tPModalBottomSheet, String str) {
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        tPModalBottomSheet.show(B0, str);
    }

    /* access modifiers changed from: private */
    public final void q3() {
        setResult(this.W ? -1 : 0);
        super.onBackPressed();
    }

    /* access modifiers changed from: private */
    public final GameResultDialog r3() {
        return (GameResultDialog) this.f54660v1.getValue();
    }

    private final SpeedTestHistoryFragment s3() {
        return (SpeedTestHistoryFragment) this.f54659i1.getValue();
    }

    /* access modifiers changed from: private */
    public final SpeedTestViewModel t3() {
        return (SpeedTestViewModel) this.X.getValue();
    }

    private final u u3() {
        return (u) this.f54661x1.getValue();
    }

    /* access modifiers changed from: private */
    public final SpeedTestSelectServerFragment v3() {
        return (SpeedTestSelectServerFragment) this.f54658b1.getValue();
    }

    /* access modifiers changed from: private */
    public final void w3(boolean z10) {
        N3();
        t3().stopTest();
        t3().getWifiInfo(z10);
    }

    static /* synthetic */ void x3(SpeedTestActivity speedTestActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        speedTestActivity.w3(z10);
    }

    private final void y3() {
        t3().initData(new SpeedTestActivity$initData$1(this));
        t3().getDownloadResultList().addOnListChangedCallback(new a());
        t3().getUploadResultList().addOnListChangedCallback(new a());
        SpeedDashboardHelper.Companion companion = SpeedDashboardHelper.f54634a;
        ImageView imageView = ((p) J1()).f66631f;
        f0.o(imageView, "viewBinding.ivDashboardPointer");
        companion.c(imageView, t3().getSpeedValue(), this);
    }

    private final void z3() {
        ((p) J1()).f66629d.setScoreBlock(new SpeedTestActivity$initGameView$1(this));
        ((p) J1()).f66629d.setCoinCountBlock(new SpeedTestActivity$initGameView$2(this));
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return t3().isTesting();
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(TpToolsErrMsg.Companion, this, TpToolsErrorCode.ERROR_CODE_SPEED_TEST_QUIT, new SpeedTestActivity$onPageDataChanged$msg$1(this), (gm.a) null, 8, (Object) null);
        q.f54007a.s(this, b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        t3().getIsFirstEnter();
        B3();
        y3();
        Y3();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.m.tools_menu_speed_test_bar, menu);
        MenuItem menuItem = null;
        this.Y = menu != null ? menu.findItem(c.i.menu_mute) : null;
        if (menu != null) {
            menuItem = menu.findItem(c.i.menu_unmute);
        }
        this.Z = menuItem;
        ((p) J1()).f66629d.setMuted(t3().isMuted());
        e4(t3().isMuted());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        GameView gameView;
        boolean z10;
        f0.p(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == c.i.menu_history) {
            i(s3(), "history");
        } else {
            if (itemId == c.i.menu_mute) {
                gameView = ((p) J1()).f66629d;
                z10 = true;
            } else if (itemId == c.i.menu_unmute) {
                gameView = ((p) J1()).f66629d;
                z10 = false;
            } else {
                onBackPressed();
            }
            gameView.setMuted(z10);
            e4(z10);
            t3().setSpeedTestMuteSetting(z10);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        if (t3().isTesting()) {
            t3().stopTest();
            N3();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: p3 */
    public p t1(@Nullable Bundle bundle) {
        p c10 = p.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
