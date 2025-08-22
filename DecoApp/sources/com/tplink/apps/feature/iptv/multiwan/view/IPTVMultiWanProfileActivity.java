package com.tplink.apps.feature.iptv.multiwan.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lt7/a;", "Lkotlin/d1;", "n2", "p2", "Landroid/os/Bundle;", "savedInstanceState", "m2", "finish", "e2", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "S", "Lkotlin/p;", "o2", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "mParamViewModel", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "W", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "currentProfile", "<init>", "()V", "X", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVMultiWanProfileActivity extends Hilt_IPTVMultiWanProfileActivity<t7.a> {
    @NotNull
    public static final a X = new a((u) null);
    @NotNull
    public static final String Y = "extras_iptv_current_profile";
    @NotNull
    private final p S = new ViewModelLazy(n0.d(IPTVMultiWanParamViewModel.class), new IPTVMultiWanProfileActivity$special$$inlined$viewModels$default$2(this), new IPTVMultiWanProfileActivity$special$$inlined$viewModels$default$1(this), new IPTVMultiWanProfileActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    /* access modifiers changed from: private */
    @Nullable
    public InternetMultiWanProfile W;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVMultiWanProfileActivity$a;", "", "", "IPTV_CURRENT_PROFILE", "Ljava/lang/String;", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private final void n2() {
        Bundle extras;
        Serializable serializable;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && (serializable = extras.getSerializable(Y)) != null) {
            f0.n(serializable, "null cannot be cast to non-null type com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile");
            this.W = (InternetMultiWanProfile) serializable;
        }
    }

    private final IPTVMultiWanParamViewModel o2() {
        return (IPTVMultiWanParamViewModel) this.S.getValue();
    }

    private final void p2() {
        setTitle(c.C0298c.mp_wl_iptv_profile);
        String simpleName = IPTVMultiWanProfileFragment.class.getSimpleName();
        androidx.fragment.app.f0 u10 = B0().u();
        f0.o(u10, "supportFragmentManager.beginTransaction()");
        Fragment s02 = B0().s0(simpleName);
        if (s02 == null || !s02.isAdded()) {
            u10.D(c.a.iptv_container, IPTVMultiWanProfileFragment.f31744w.a(this.W), simpleName);
        } else {
            u10.T(s02);
        }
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
        o2().k().j(this, new n0(new IPTVMultiWanProfileActivity$subscribeViewModel$1(this)));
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
