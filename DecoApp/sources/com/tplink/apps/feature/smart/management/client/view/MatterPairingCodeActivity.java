package com.tplink.apps.feature.smart.management.client.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.util.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.bean.analysis.IotManagementAnalysisBean;
import com.tplink.apps.feature.smart.management.client.viewmodel.PairingCodeViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import v8.e;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/smart/management/client/view/MatterPairingCodeActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lv8/e;", "", "titleSrc", "Lkotlin/d1;", "B2", "A2", "x2", "y2", "D2", "", "loadStatus", "H2", "C2", "Landroid/os/Bundle;", "savedInstanceState", "w2", "e2", "S", "Lv8/e;", "mBinding", "Lcom/tplink/apps/feature/smart/management/client/viewmodel/PairingCodeViewModel;", "W", "Lcom/tplink/apps/feature/smart/management/client/viewmodel/PairingCodeViewModel;", "mViewModel", "", "X", "J", "mNodeId", "Y", "Z", "mFirstShowCode", "<init>", "()V", "a", "management_release"}, k = 1, mv = {1, 7, 1})
public final class MatterPairingCodeActivity extends Hilt_MatterPairingCodeActivity<e> {
    @NotNull
    public static final a Z = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    public static final String f40164b1 = n0.d(MatterPairingCodeActivity.class).t();

    /* renamed from: i1  reason: collision with root package name */
    private static c f40165i1;
    /* access modifiers changed from: private */
    public e S;
    /* access modifiers changed from: private */
    public PairingCodeViewModel W;
    /* access modifiers changed from: private */
    public long X;
    /* access modifiers changed from: private */
    public boolean Y = true;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/smart/management/client/view/MatterPairingCodeActivity$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "management_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private final void A2() {
        PairingCodeViewModel pairingCodeViewModel = this.W;
        if (pairingCodeViewModel == null) {
            f0.S("mViewModel");
            pairingCodeViewModel = null;
        }
        pairingCodeViewModel.p(this.X);
    }

    private final void B2(int i10) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    private final void C2() {
        e eVar = this.S;
        e eVar2 = null;
        if (eVar == null) {
            f0.S("mBinding");
            eVar = null;
        }
        eVar.f52168h.setVisibility(0);
        e eVar3 = this.S;
        if (eVar3 == null) {
            f0.S("mBinding");
            eVar3 = null;
        }
        eVar3.f52169i.setVisibility(0);
        e eVar4 = this.S;
        if (eVar4 == null) {
            f0.S("mBinding");
            eVar4 = null;
        }
        eVar4.f52165e.setVisibility(0);
        e eVar5 = this.S;
        if (eVar5 == null) {
            f0.S("mBinding");
            eVar5 = null;
        }
        eVar5.f52166f.setVisibility(4);
        e eVar6 = this.S;
        if (eVar6 == null) {
            f0.S("mBinding");
            eVar6 = null;
        }
        eVar6.f52163c.setVisibility(4);
        e eVar7 = this.S;
        if (eVar7 == null) {
            f0.S("mBinding");
        } else {
            eVar2 = eVar7;
        }
        eVar2.f52164d.setVisibility(8);
        A2();
    }

    /* access modifiers changed from: private */
    public final void D2() {
        H2(false);
        PairingCodeViewModel pairingCodeViewModel = this.W;
        e eVar = null;
        if (pairingCodeViewModel == null) {
            f0.S("mViewModel");
            pairingCodeViewModel = null;
        }
        pairingCodeViewModel.u();
        e eVar2 = this.S;
        if (eVar2 == null) {
            f0.S("mBinding");
            eVar2 = null;
        }
        eVar2.f52168h.setVisibility(8);
        e eVar3 = this.S;
        if (eVar3 == null) {
            f0.S("mBinding");
            eVar3 = null;
        }
        eVar3.f52169i.setVisibility(8);
        e eVar4 = this.S;
        if (eVar4 == null) {
            f0.S("mBinding");
            eVar4 = null;
        }
        eVar4.f52165e.setVisibility(8);
        e eVar5 = this.S;
        if (eVar5 == null) {
            f0.S("mBinding");
            eVar5 = null;
        }
        eVar5.f52164d.setVisibility(0);
        e eVar6 = this.S;
        if (eVar6 == null) {
            f0.S("mBinding");
        } else {
            eVar = eVar6;
        }
        eVar.f52164d.setBlankActionClickListener(new q(this));
    }

    /* access modifiers changed from: private */
    public static final void E2(MatterPairingCodeActivity matterPairingCodeActivity, View view) {
        if (f40165i1 == null) {
            f40165i1 = new sb.c();
        }
        if (!f40165i1.b(d.b("com/tplink/apps/feature/smart/management/client/view/MatterPairingCodeActivity", "showErrorView$lambda$4", new Object[]{view}))) {
            f0.p(matterPairingCodeActivity, "this$0");
            matterPairingCodeActivity.C2();
        }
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
    public final void H2(boolean z10) {
        W1("CategorySmart", "ActionMatterPairingCode", new IotManagementAnalysisBean(z10).toString());
    }

    private final void x2() {
        Bundle extras;
        IotClientBean iotClientBean;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null && (iotClientBean = (IotClientBean) extras.getSerializable("iot_device")) != null && (iotClientBean instanceof y4.a)) {
            try {
                this.X = b.c(((y4.a) iotClientBean).getMatterIotNodeId());
            } catch (Throwable th2) {
                String str = f40164b1;
                td.a.g(str, "getIntentData:parse node id fail " + th2);
            }
        }
    }

    private final void y2() {
        e eVar = this.S;
        e eVar2 = null;
        if (eVar == null) {
            f0.S("mBinding");
            eVar = null;
        }
        eVar.f52167g.setOnClickListener(new p(this));
        e eVar3 = this.S;
        if (eVar3 == null) {
            f0.S("mBinding");
        } else {
            eVar2 = eVar3;
        }
        TextView textView = eVar2.f52169i;
        s0 s0Var = s0.f92571a;
        String string = getString(c.h.mp_iot_pairing_code_tips_two);
        f0.o(string, "getString(R.string.mp_iot_pairing_code_tips_two)");
        String format = String.format(string, Arrays.copyOf(new Object[]{0}, 1));
        f0.o(format, "format(format, *args)");
        textView.setText(format);
    }

    /* access modifiers changed from: private */
    public static final void z2(MatterPairingCodeActivity matterPairingCodeActivity, View view) {
        if (f40165i1 == null) {
            f40165i1 = new sb.c();
        }
        if (!f40165i1.b(d.b("com/tplink/apps/feature/smart/management/client/view/MatterPairingCodeActivity", "initView$lambda$1", new Object[]{view}))) {
            f0.p(matterPairingCodeActivity, "this$0");
            e eVar = matterPairingCodeActivity.S;
            e eVar2 = null;
            if (eVar == null) {
                f0.S("mBinding");
                eVar = null;
            }
            if (!TextUtils.isEmpty(eVar.f52163c.getText().toString())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(matterPairingCodeActivity.getString(c.h.mp_iot_matter_share_text_prefix));
                e eVar3 = matterPairingCodeActivity.S;
                if (eVar3 == null) {
                    f0.S("mBinding");
                } else {
                    eVar2 = eVar3;
                }
                sb2.append(eVar2.f52163c.getText());
                com.tplink.libtputility.platform.a.w(matterPairingCodeActivity, "", sb2.toString());
                BaseMvvmActivity.X1(matterPairingCodeActivity, "CategorySmart", "ActionMatterPairingCodeShare", (String) null, 4, (Object) null);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        PairingCodeViewModel pairingCodeViewModel = this.W;
        PairingCodeViewModel pairingCodeViewModel2 = null;
        if (pairingCodeViewModel == null) {
            f0.S("mViewModel");
            pairingCodeViewModel = null;
        }
        pairingCodeViewModel.m().j(this, new r(new MatterPairingCodeActivity$subscribeViewModel$1(this)));
        PairingCodeViewModel pairingCodeViewModel3 = this.W;
        if (pairingCodeViewModel3 == null) {
            f0.S("mViewModel");
        } else {
            pairingCodeViewModel2 = pairingCodeViewModel3;
        }
        pairingCodeViewModel2.n().j(this, new s(new MatterPairingCodeActivity$subscribeViewModel$2(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w2 */
    public e t1(@Nullable Bundle bundle) {
        e c10 = e.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        this.S = c10;
        this.W = (PairingCodeViewModel) new w0(this).a(PairingCodeViewModel.class);
        B2(c.h.mp_iot_matter_pairing_code);
        x2();
        y2();
        A2();
        e eVar = this.S;
        if (eVar != null) {
            return eVar;
        }
        f0.S("mBinding");
        return null;
    }
}
