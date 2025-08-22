package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.v3;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.y3;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacActivity;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.o0;
import g8.z1;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class ParentalControlTMProfileUpdateFragment extends BaseMvvmModalSheet<z1> {
    /* access modifiers changed from: private */
    public final List<ClientSampleModel> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private y3 f75900b2;

    /* renamed from: i2  reason: collision with root package name */
    private v3 f75901i2;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public o0 f75902v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f75903w2;

    class a implements v3.a {
        a() {
        }

        public void a(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, List<ClientSampleModel> list) {
            ParentalControlTMProfileUpdateFragment.this.V1.clear();
            ParentalControlTMProfileUpdateFragment.this.V1.addAll(list);
            ParentalControlTMProfileUpdateFragment.this.f75902v2.A(aVar, list);
        }

        public void b(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
            Context requireContext = ParentalControlTMProfileUpdateFragment.this.requireContext();
            ParentalControlTMProfileUpdateFragment parentalControlTMProfileUpdateFragment = ParentalControlTMProfileUpdateFragment.this;
            b.k(requireContext, (Integer) null, parentalControlTMProfileUpdateFragment.getString(R.string.family_care_owner_max_allowed, Integer.valueOf(parentalControlTMProfileUpdateFragment.f75902v2.l())));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f75903w2 == null) {
            this.f75903w2 = new c();
        }
        if (!this.f75903w2.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentalControlTMProfileUpdateFragment", "lambda$initView$1", new Object[]{view}))) {
            startActivity(new Intent(requireContext(), ParentControlRandomMacActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public void B3(Pair<com.tplink.apps.data.parentalcontrols.athome.model.a, Integer> pair) {
        if (pair != null) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = (com.tplink.apps.data.parentalcontrols.athome.model.a) pair.first;
            Integer num = (Integer) pair.second;
            if (aVar != null && num != null) {
                if (num.intValue() == 0) {
                    this.f75902v2.D(this.V1);
                    List<ProfileUpdateBean> h10 = this.f75902v2.h();
                    if (h10.size() > 0) {
                        this.f75901i2.z(h10);
                        this.f75901i2.s();
                        this.f75900b2.l(this.f75902v2.r(h10));
                        return;
                    }
                    dismiss();
                    return;
                }
                if (num.intValue() == -3401) {
                    com.tplink.apps.feature.parentalcontrols.athome.utils.d.v(getDialog(), getString(R.string.parent_control_add_client_range_out));
                } else {
                    com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed_to_save_changes, getString(R.string.family_care_owner_devices)), ((z1) this.Y).getRoot());
                }
                this.f75901i2.s();
            }
        }
    }

    private void y3() {
        List<ProfileUpdateBean> h10 = this.f75902v2.h();
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        y3 y3Var = new y3(this.f75902v2.r(h10));
        this.f75900b2 = y3Var;
        y3Var.k(new n0(this));
        v3 v3Var = new v3(h10, this.f75902v2.u(), this.f75902v2.l());
        this.f75901i2 = v3Var;
        v3Var.u(new a());
        concatAdapter.f(this.f75900b2);
        concatAdapter.f(this.f75901i2);
        ((z1) this.Y).f47764b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.m6_setting_setting_parent_control));
        r2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.svg_parental_control_profile_update));
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.common_close));
        S1(Integer.valueOf(R.layout.sheet_parent_control_profile_update));
        V1(new p0(this));
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onStart() {
        /*
            r3 = this;
            super.onStart()
            android.app.Dialog r0 = r3.getDialog()
            if (r0 != 0) goto L_0x000a
            return
        L_0x000a:
            r1 = 2131298224(0x7f0907b0, float:1.8214415E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x001e
            android.view.View r0 = r0.getChildAt(r1)
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            goto L_0x001f
        L_0x001e:
            r0 = r2
        L_0x001f:
            if (r0 == 0) goto L_0x0028
            android.view.View r0 = r0.getChildAt(r1)
            r2 = r0
            com.tplink.design.card.TPConstraintCardView r2 = (com.tplink.design.card.TPConstraintCardView) r2
        L_0x0028:
            if (r2 == 0) goto L_0x0038
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131100981(0x7f060535, float:1.7814359E38)
            int r0 = r0.getColor(r1)
            r2.setCardBackgroundColor((int) r0)
        L_0x0038:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.ParentalControlTMProfileUpdateFragment.onStart():void");
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        o0 o0Var = (o0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(o0.class);
        this.f75902v2 = o0Var;
        o0Var.p().j(getViewLifecycleOwner(), new o0(this));
        this.f75902v2.s(requireContext());
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public z1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return z1.a(view);
    }
}
