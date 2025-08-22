package com.tplink.apps.feature.iptv.wan.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\n\u001a\u00020\u0003H\u0016R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lt7/a;", "Lkotlin/d1;", "n2", "p2", "Landroid/os/Bundle;", "savedInstanceState", "m2", "e2", "finish", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "S", "Lkotlin/p;", "o2", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "mParamViewModel", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/iptv/model/PortItem;", "Lkotlin/collections/ArrayList;", "W", "Ljava/util/ArrayList;", "portItemList", "<init>", "()V", "X", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVPortActivity extends Hilt_IPTVPortActivity<t7.a> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    public static final String Y = "extra_iptv_vlan_port_list";
    @NotNull
    private final p S = new ViewModelLazy(n0.d(IPTVMultiWanParamViewModel.class), new IPTVPortActivity$special$$inlined$viewModels$default$2(this), new IPTVPortActivity$special$$inlined$viewModels$default$1(this), new IPTVPortActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<PortItem> W = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortActivity$a;", "", "", "IPTV_VLAN_PORT_LIST", "Ljava/lang/String;", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private final void n2() {
        Serializable serializableExtra;
        Intent intent = getIntent();
        if (intent != null && (serializableExtra = intent.getSerializableExtra(Y)) != null) {
            ArrayList<PortItem> arrayList = this.W;
            f0.n(serializableExtra, "null cannot be cast to non-null type kotlin.collections.List<com.tplink.apps.data.iptv.model.PortItem>");
            arrayList.addAll((List) serializableExtra);
        }
    }

    private final IPTVMultiWanParamViewModel o2() {
        return (IPTVMultiWanParamViewModel) this.S.getValue();
    }

    private final void p2() {
        setTitle(c.C0298c.mp_wl_common_lan_port);
        androidx.fragment.app.f0 u10 = B0().u();
        f0.o(u10, "supportFragmentManager.beginTransaction()");
        u10.D(c.a.iptv_container, IPTVPortFragment.f31897r.a(this.W), "IPTVPortFragment");
        u10.r();
    }

    /* access modifiers changed from: private */
    public static final void q2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        n2();
        p2();
        o2().g().j(this, new a(new IPTVPortActivity$subscribeViewModel$1(this)));
    }

    public void finish() {
        Intent intent = getIntent();
        intent.putExtra(Y, this.W);
        setResult(-1, intent);
        super.finish();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m2 */
    public t7.a t1(@Nullable Bundle bundle) {
        t7.a c10 = t7.a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
