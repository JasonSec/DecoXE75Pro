package com.tplink.apps.feature.telephony.scaffold.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.feature.telephony.c;
import com.tplink.apps.feature.telephony.scaffold.viewmodel.TelephonyViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s9.a;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\r\u001a\u00020\u0003H\u0014R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/telephony/scaffold/view/TelephonyActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ls9/a;", "Lkotlin/d1;", "s2", "Ls6/a;", "itemFeature", "r2", "u2", "Landroid/os/Bundle;", "savedInstanceState", "o2", "e2", "onResume", "Lt9/a;", "S", "Lkotlin/p;", "p2", "()Lt9/a;", "mTelephonyAdapter", "Lcom/tplink/apps/feature/telephony/scaffold/viewmodel/TelephonyViewModel;", "W", "q2", "()Lcom/tplink/apps/feature/telephony/scaffold/viewmodel/TelephonyViewModel;", "mViewModel", "<init>", "()V", "telephony_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class TelephonyActivity extends Hilt_TelephonyActivity<a> {
    private static c X;
    @NotNull
    private final p S = r.a(TelephonyActivity$mTelephonyAdapter$2.f43178a);
    @NotNull
    private final p W = new ViewModelLazy(n0.d(TelephonyViewModel.class), new TelephonyActivity$special$$inlined$viewModels$default$2(this), new TelephonyActivity$special$$inlined$viewModels$default$1(this), new TelephonyActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    /* access modifiers changed from: private */
    public final t9.a p2() {
        return (t9.a) this.S.getValue();
    }

    private final TelephonyViewModel q2() {
        return (TelephonyViewModel) this.W.getValue();
    }

    private final void r2(s6.a aVar) {
        if (!TextUtils.isEmpty(aVar.w())) {
            String w10 = aVar.w();
            f0.m(w10);
            BaseMvvmActivity.T1(this, w10, (Bundle) null, (Integer) null, 6, (Object) null);
        } else if (aVar.v() != null) {
            K1(aVar.v());
        }
    }

    private final void s2() {
        setTitle(q2().i() ? c.C0362c.mp_dsl_common_voip : c.C0362c.mp_dsl_common_telephony);
        p2().h(new c(this));
        ((a) J1()).f51906b.setAdapter(p2());
    }

    /* access modifiers changed from: private */
    public static final void t2(TelephonyActivity telephonyActivity, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(d.b("com/tplink/apps/feature/telephony/scaffold/view/TelephonyActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(telephonyActivity, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.telephony.model.TelephonyFeatureBean");
            telephonyActivity.r2((s6.a) tag);
        }
    }

    private final void u2() {
        q2().g().j(this, new a(new TelephonyActivity$subscribeToViewModel$1(this)));
        q2().h().j(this, new b(new TelephonyActivity$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void v2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        s2();
        u2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o2 */
    public a t1(@Nullable Bundle bundle) {
        a c10 = a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        q2().j();
    }
}
