package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.m;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.base.q;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.ui.pingTest.TPTagAdapter;
import com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestViewModel;
import ec.a;
import gm.a;
import ic.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/pingTest/Situation")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\"\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0013\u001a\u00020\u0003H\u0014J\b\u0010\u0014\u001a\u00020\u0003H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u0003H\u0014R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010#¨\u0006+"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSituationActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/l;", "Lkotlin/d1;", "j3", "i3", "k3", "d3", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/TPTagAdapter;", "tagAdapter", "", "info", "infoDescription", "b3", "h3", "Landroid/os/Bundle;", "savedInstanceState", "c3", "e2", "onResume", "onPause", "", "O1", "Z1", "W", "Ljava/lang/String;", "targetHost", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "X", "Lkotlin/p;", "g3", "()Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestViewModel;", "mViewModel", "Y", "e3", "()Lcom/tplink/lib/networktoolsbox/ui/pingTest/TPTagAdapter;", "ipv4TagAdapter", "Z", "f3", "ipv6TagAdapter", "<init>", "()V", "RTTChangeListener", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestSituationActivity extends BaseActivity<l> {
    @Nullable
    private String W;
    @NotNull
    private final p X = r.a(new PingTestSituationActivity$mViewModel$2(this));
    @NotNull
    private final p Y = r.a(new PingTestSituationActivity$ipv4TagAdapter$2(this));
    @NotNull
    private final p Z = r.a(new PingTestSituationActivity$ipv6TagAdapter$2(this));

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016J(\u0010\n\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J0\u0010\r\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J(\u0010\u000e\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J(\u0010\u000f\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestSituationActivity$RTTChangeListener;", "Landroidx/databinding/m$a;", "Landroidx/databinding/ObservableArrayList;", "Lcom/tplink/base/entity/ping/PingResult;", "sender", "Lkotlin/d1;", "k", "", "positionStart", "itemCount", "o", "fromPosition", "toPosition", "n", "m", "l", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestShowView;", "a", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestShowView;", "pingTestShowView", "Landroid/content/Context;", "b", "Landroid/content/Context;", "j", "()Landroid/content/Context;", "context", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestShowView;Landroid/content/Context;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private static final class RTTChangeListener extends m.a<ObservableArrayList<PingResult>> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final PingTestShowView f54529a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Context f54530b;

        public RTTChangeListener(@NotNull PingTestShowView pingTestShowView, @NotNull Context context) {
            f0.p(pingTestShowView, "pingTestShowView");
            f0.p(context, "context");
            this.f54529a = pingTestShowView;
            this.f54530b = context;
        }

        @NotNull
        public final Context j() {
            return this.f54530b;
        }

        /* renamed from: k */
        public void a(@Nullable ObservableArrayList<PingResult> observableArrayList) {
        }

        /* renamed from: l */
        public void f(@Nullable ObservableArrayList<PingResult> observableArrayList, int i10, int i11) {
        }

        /* renamed from: m */
        public void g(@Nullable ObservableArrayList<PingResult> observableArrayList, int i10, int i11) {
            String t10;
            d g10;
            a pingTestSituationActivity$RTTChangeListener$onItemRangeInserted$1$2;
            if (observableArrayList != null) {
                ArrayList arrayList = new ArrayList();
                int size = observableArrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    Boolean success = ((PingResult) observableArrayList.get(i12)).getSuccess();
                    Boolean bool = Boolean.TRUE;
                    if (f0.g(success, bool)) {
                        arrayList.add(((PingResult) observableArrayList.get(i12)).getRtt());
                        String string = this.f54530b.getString(c.r.tools_common_ping);
                        f0.o(string, "context.getString(R.string.tools_common_ping)");
                        String string2 = this.f54530b.getString(c.r.tools_wifi_interfer_ada_milliseconds);
                        f0.o(string2, "context.getString(R.stri…nterfer_ada_milliseconds)");
                        t10 = g.t(new String[]{string, String.valueOf(((PingResult) observableArrayList.get(i12)).getRtt()), string2}, bool);
                        g10 = g.g(this.f54529a);
                        pingTestSituationActivity$RTTChangeListener$onItemRangeInserted$1$2 = new PingTestSituationActivity$RTTChangeListener$onItemRangeInserted$1$1(t10);
                    } else if (f0.g(success, Boolean.FALSE)) {
                        arrayList.add(Float.valueOf(0.0f));
                        String string3 = this.f54530b.getString(c.r.tools_common_ping);
                        f0.o(string3, "context.getString(R.string.tools_common_ping)");
                        String string4 = this.f54530b.getString(c.r.tools_ping_timeout);
                        f0.o(string4, "context.getString(R.string.tools_ping_timeout)");
                        t10 = g.t(new String[]{string3, string4}, bool);
                        g10 = g.g(this.f54529a);
                        pingTestSituationActivity$RTTChangeListener$onItemRangeInserted$1$2 = new PingTestSituationActivity$RTTChangeListener$onItemRangeInserted$1$2(t10);
                    }
                    g10.r(pingTestSituationActivity$RTTChangeListener$onItemRangeInserted$1$2);
                    this.f54529a.announceForAccessibility(t10);
                }
                this.f54529a.setRTTList(arrayList);
            }
        }

        /* renamed from: n */
        public void h(@Nullable ObservableArrayList<PingResult> observableArrayList, int i10, int i11, int i12) {
        }

        /* renamed from: o */
        public void i(@Nullable ObservableArrayList<PingResult> observableArrayList, int i10, int i11) {
        }
    }

    public static final /* synthetic */ l a3(PingTestSituationActivity pingTestSituationActivity) {
        return (l) pingTestSituationActivity.J1();
    }

    /* access modifiers changed from: private */
    public final void b3(TPTagAdapter tPTagAdapter, String str, String str2) {
        if (str == null) {
            str = "";
        }
        tPTagAdapter.j(new Pair(str, str2));
        tPTagAdapter.e();
    }

    private final void d3() {
        sk.c k10;
        String str;
        this.W = getIntent().getStringExtra("targetHost");
        String stringExtra = getIntent().getStringExtra("targetType");
        if (stringExtra == null || stringExtra.length() == 0) {
            stringExtra = "custom";
        }
        g3().setTargetType(stringExtra);
        String stringExtra2 = getIntent().getStringExtra("from");
        if (stringExtra2 != null) {
            if (f0.g(stringExtra2, "camera detect")) {
                k10 = sk.c.k();
                str = "fromDetectCamera";
            } else if (f0.g(stringExtra2, "device scan")) {
                k10 = sk.c.k();
                str = "fromScanDevices";
            } else {
                return;
            }
            k10.v(a.b.f66006l, "ActionEnter", str);
        }
    }

    /* access modifiers changed from: private */
    public final TPTagAdapter e3() {
        return (TPTagAdapter) this.Y.getValue();
    }

    /* access modifiers changed from: private */
    public final TPTagAdapter f3() {
        return (TPTagAdapter) this.Z.getValue();
    }

    /* access modifiers changed from: private */
    public final PingTestViewModel g3() {
        return (PingTestViewModel) this.X.getValue();
    }

    private final void h3() {
        Layer layer = ((l) J1()).f66511c;
        f0.o(layer, "viewBinding.clAveragePing");
        g.g(layer).r(new PingTestSituationActivity$initAccessibility$1(this));
        Layer layer2 = ((l) J1()).f66513e;
        f0.o(layer2, "viewBinding.clPacketLost");
        g.g(layer2).r(new PingTestSituationActivity$initAccessibility$2(this));
        Layer layer3 = ((l) J1()).f66510b;
        f0.o(layer3, "viewBinding.clAverageIpv6Ping");
        g.g(layer3).r(new PingTestSituationActivity$initAccessibility$3(this));
        Layer layer4 = ((l) J1()).f66512d;
        f0.o(layer4, "viewBinding.clIpv6PacketLost");
        g.g(layer4).r(new PingTestSituationActivity$initAccessibility$4(this));
    }

    private final void i3() {
        f1(((l) J1()).f66529u);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
    }

    private final void j3() {
        ((l) J1()).f66520l.setAdapter(e3());
        ((l) J1()).f66524p.setAdapter(f3());
        i3();
    }

    private final void k3() {
        g3().initPingModule(this);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        ObservableArrayList<PingResult> pingResultArray = g3().getPingResultArray();
        PingTestShowView pingTestShowView = ((l) J1()).f66528t;
        f0.o(pingTestShowView, "viewBinding.showView");
        pingResultArray.addOnListChangedCallback(new RTTChangeListener(pingTestShowView, this));
        ObservableArrayList<PingResult> ipv6PingResultArray = g3().getIpv6PingResultArray();
        PingTestShowView pingTestShowView2 = ((l) J1()).f66527s;
        f0.o(pingTestShowView2, "viewBinding.showIPv6View");
        ipv6PingResultArray.addOnListChangedCallback(new RTTChangeListener(pingTestShowView2, this));
        g3().getPingError().j(this, new o(new PingTestSituationActivity$subscribeToViewModel$1(this)));
        g3().getAverageRTT().j(this, new p(new PingTestSituationActivity$subscribeToViewModel$2(this)));
        g3().getIpv6AverageRTT().j(this, new q(new PingTestSituationActivity$subscribeToViewModel$3(this)));
        g3().getPacketLoss().j(this, new r(new PingTestSituationActivity$subscribeToViewModel$4(this)));
        g3().getIpv6PacketLoss().j(this, new s(new PingTestSituationActivity$subscribeToViewModel$5(this)));
        g3().getPingIP().j(this, new t(new PingTestSituationActivity$subscribeToViewModel$6(objectRef, this)));
        g3().getIpv6PingIP().j(this, new u(new PingTestSituationActivity$subscribeToViewModel$7(objectRef2, this)));
        g3().getIpIsp().j(this, new v(new PingTestSituationActivity$subscribeToViewModel$8(objectRef4, this)));
        g3().getIpLocation().j(this, new w(new PingTestSituationActivity$subscribeToViewModel$9(objectRef3, this)));
    }

    /* access modifiers changed from: private */
    public static final void l3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return (g3().isTesting() && ((l) J1()).f66518j.getVisibility() == 0) || (g3().isIPv6Testing() && ((l) J1()).f66522n.getVisibility() == 0);
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        TpToolsErrMsg b10 = TpToolsErrMsg.a.b(TpToolsErrMsg.Companion, this, TpToolsErrorCode.ERROR_CODE_PING_TEST_QUIT, new PingTestSituationActivity$onPageDataChanged$msg$1(this), (gm.a) null, 8, (Object) null);
        q.f54007a.s(this, b10.getTitle(), b10.getErrMsg(), b10.getNegtiveStr(), b10.getPositiveStr(), b10.getPositiveAction(), b10.getNegtiveAction());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: c3 */
    public l t1(@Nullable Bundle bundle) {
        l c10 = l.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        j3();
        k3();
        d3();
        h3();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        g3().stopPingTest();
        g3().stopIPv6PingTest();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        String str = this.W;
        if (str != null && !g3().getFinishTest()) {
            g3().startPingTest(str);
        }
    }
}
