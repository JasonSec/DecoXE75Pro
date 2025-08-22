package com.tplink.tpm5.component.more.voip.emergency.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import gk.mt;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import wi.b;
import xi.h;

public class OperationTimeFragment extends BaseMvvmModalSheet<mt> {
    private static final int O2 = 3;
    private static final String V2 = "operationTime";
    private final List<Integer> V1 = Arrays.asList(new Integer[]{2, 3, 4, 5, 6, 7, 8});

    /* renamed from: b2  reason: collision with root package name */
    private int f68748b2;

    /* renamed from: i2  reason: collision with root package name */
    private int f68749i2;

    /* renamed from: v2  reason: collision with root package name */
    private b f68750v2;

    /* renamed from: w2  reason: collision with root package name */
    private h f68751w2;

    /* renamed from: x2  reason: collision with root package name */
    private TPTopBar f68752x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f68753y2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f68753y2 == null) {
            this.f68753y2 = new c();
        }
        if (!this.f68753y2.b(d.b("com/tplink/tpm5/component/more/voip/emergency/view/OperationTimeFragment", "lambda$initView$1", new Object[]{view}))) {
            F3(((Integer) view.getTag()).intValue());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(Integer num) {
        int i10 = 0;
        this.f68752x2.setEndOptionLoadingIndicatorVisible(num == null);
        if (num == null) {
            return;
        }
        if (num.equals(0)) {
            dismiss();
        } else if (num.equals(1)) {
            Dialog dialog = getDialog();
            String string = getString(R.string.common_failed);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        }
    }

    public static OperationTimeFragment C3(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(V2, i10);
        OperationTimeFragment operationTimeFragment = new OperationTimeFragment();
        operationTimeFragment.setArguments(bundle);
        return operationTimeFragment;
    }

    private void D3() {
        this.f68751w2.k().j(getViewLifecycleOwner(), new l(this));
        this.f68751w2.l().j(getViewLifecycleOwner(), new m(this));
    }

    /* access modifiers changed from: private */
    public void E3(k<EmergencyBean> kVar) {
        EmergencyBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            this.f68750v2.h(c10.getNoOperationTime().intValue());
        }
    }

    private void F3(int i10) {
        this.f68749i2 = i10;
        h2(Boolean.valueOf(i10 != this.f68748b2));
        this.f68750v2.h(this.f68749i2);
    }

    private void x3() {
        this.f68748b2 = getArguments() != null ? getArguments().getInt(V2) : 3;
    }

    private void y3() {
        x3();
        b bVar = new b(this.V1, this.f68748b2);
        this.f68750v2 = bVar;
        bVar.setHasStableIds(true);
        this.f68750v2.g(new k(this));
        ((mt) this.Y).f83809b.setAdapter(this.f68750v2);
        ((mt) this.Y).f83809b.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3() {
        this.f68751w2.x(this.f68749i2);
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f68752x2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@androidx.annotation.Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.voip_no_operation));
        o2(Integer.valueOf(R.string.common_done));
        h2(bool);
        S1(Integer.valueOf(R.layout.sheet_voip_operation_time));
        m2(new n(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@androidx.annotation.Nullable Bundle bundle) {
        this.f68751w2 = (h) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(h.class);
        y3();
        D3();
        this.f68751w2.m();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public mt G2(@NonNull View view, @androidx.annotation.Nullable Bundle bundle) {
        return mt.a(view);
    }
}
