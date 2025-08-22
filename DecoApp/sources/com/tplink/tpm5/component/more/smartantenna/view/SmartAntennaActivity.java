package com.tplink.tpm5.component.more.smartantenna.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean;
import fi.a;
import gk.c6;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/tpm5/component/more/smartantenna/view/SmartAntennaActivity;", "Lcom/tplink/tpm5/base/BaseActivity;", "Lgk/c6;", "Lkotlin/d1;", "t2", "v2", "", "type", "x2", "Landroid/os/Bundle;", "savedInstanceState", "r2", "e2", "finish", "Q", "Lgk/c6;", "binding", "Lfi/a;", "S", "Lfi/a;", "adapter", "", "W", "Z", "isDataChanged", "Lgi/a;", "X", "Lkotlin/p;", "s2", "()Lgi/a;", "viewModel", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartAntennaActivity extends BaseActivity<c6> {
    private static c Y;
    @Nullable
    private c6 Q;
    @Nullable
    private a S;
    /* access modifiers changed from: private */
    public boolean W;
    @NotNull
    private final p X = r.a(new SmartAntennaActivity$viewModel$2(this));

    private final gi.a s2() {
        return (gi.a) this.X.getValue();
    }

    private final void t2() {
        String str;
        CoverageTypeBean coverageTypeBean;
        l2(R.string.smart_antenna);
        if (s2().e()) {
            ((c6) J1()).f80954e.getRoot().setVisibility(0);
        }
        k f10 = s2().c().f();
        if (f10 == null || (coverageTypeBean = (CoverageTypeBean) f10.c()) == null || (str = coverageTypeBean.getCoverageType()) == null) {
            str = "auto";
        }
        a aVar = new a(str);
        this.S = aVar;
        aVar.h(new a(this));
        a aVar2 = this.S;
        if (aVar2 != null) {
            aVar2.setHasStableIds(true);
        }
        c6 c6Var = this.Q;
        RecyclerView recyclerView = c6Var != null ? c6Var.f80952c : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.S);
        }
        c6 c6Var2 = this.Q;
        RecyclerView recyclerView2 = c6Var2 != null ? c6Var2.f80952c : null;
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        x2(str);
    }

    /* access modifiers changed from: private */
    public static final void u2(SmartAntennaActivity smartAntennaActivity, View view) {
        if (Y == null) {
            Y = new c();
        }
        if (!Y.b(d.b("com/tplink/tpm5/component/more/smartantenna/view/SmartAntennaActivity", "initView$lambda$0", new Object[]{view}))) {
            f0.p(smartAntennaActivity, "this$0");
            if (smartAntennaActivity.s2().e()) {
                ConstraintLayout b10 = ((c6) smartAntennaActivity.J1()).getRoot();
                f0.o(b10, "viewBinding.getRoot()");
                smartAntennaActivity.onPageReadOnly(b10);
                return;
            }
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type kotlin.String");
            smartAntennaActivity.x2((String) tag);
            smartAntennaActivity.W = true;
        }
    }

    private final void v2() {
        s2().c().j(this, new b(new SmartAntennaActivity$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void w2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void x2(String str) {
        TextView textView;
        int i10;
        a aVar = this.S;
        if (aVar != null) {
            aVar.j(str);
        }
        if (f0.g(str, "vertical")) {
            c6 c6Var = this.Q;
            if (c6Var != null && (textView = c6Var.f80953d) != null) {
                i10 = R.string.smart_antenna_vertical_polarization_description;
            } else {
                return;
            }
        } else if (f0.g(str, "horizontal")) {
            c6 c6Var2 = this.Q;
            if (c6Var2 != null && (textView = c6Var2.f80953d) != null) {
                i10 = R.string.smart_antenna_horizontal_polarization_description;
            } else {
                return;
            }
        } else {
            c6 c6Var3 = this.Q;
            if (c6Var3 != null && (textView = c6Var3.f80953d) != null) {
                i10 = R.string.smart_antenna_auto_descriptions;
            } else {
                return;
            }
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        t2();
        v2();
        k f10 = s2().c().f();
        boolean z10 = false;
        if (f10 != null && f10.j()) {
            z10 = true;
        }
        if (!z10) {
            s2().d();
        }
    }

    public void finish() {
        String str;
        super.finish();
        gi.a s22 = s2();
        a aVar = this.S;
        if (aVar == null || (str = aVar.e()) == null) {
            str = "auto";
        }
        s22.f(str);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r2 */
    public c6 t1(@Nullable Bundle bundle) {
        c6 c10 = c6.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
