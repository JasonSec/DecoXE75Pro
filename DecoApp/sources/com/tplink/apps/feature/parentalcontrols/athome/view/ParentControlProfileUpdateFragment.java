package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.v3;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.y3;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlProfileUpdateViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import dagger.hilt.android.AndroidEntryPoint;
import g8.z1;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class ParentControlProfileUpdateFragment extends a0<z1> {
    private v3 O2;
    /* access modifiers changed from: private */
    public ParentControlProfileUpdateViewModel V2;

    /* renamed from: w3  reason: collision with root package name */
    private c f36240w3;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public final List<ClientSampleModel> f36241x2 = new ArrayList();

    /* renamed from: y2  reason: collision with root package name */
    private y3 f36242y2;

    class a implements v3.a {
        a() {
        }

        public void a(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, List<ClientSampleModel> list) {
            ParentControlProfileUpdateFragment.this.f36241x2.clear();
            ParentControlProfileUpdateFragment.this.f36241x2.addAll(list);
            ParentControlProfileUpdateFragment.this.V2.I1(aVar, list);
        }

        public void b(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
            Context requireContext = ParentControlProfileUpdateFragment.this.requireContext();
            ParentControlProfileUpdateFragment parentControlProfileUpdateFragment = ParentControlProfileUpdateFragment.this;
            b.k(requireContext, (Integer) null, parentControlProfileUpdateFragment.getString(c.h.family_care_owner_max_allowed, Integer.valueOf(parentControlProfileUpdateFragment.V2.U())));
        }
    }

    private void D3() {
        List<ProfileUpdateBean> s12 = this.V2.s1();
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        y3 y3Var = new y3(this.V2.B1(s12));
        this.f36242y2 = y3Var;
        y3Var.k(new p0(this));
        v3 v3Var = new v3(s12, this.V2.E1(), this.V2.U());
        this.O2 = v3Var;
        v3Var.u(new a());
        concatAdapter.f(this.f36242y2);
        concatAdapter.f(this.O2);
        ((z1) this.Y).f47764b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f36240w3 == null) {
            this.f36240w3 = new sb.c();
        }
        if (!this.f36240w3.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/ParentControlProfileUpdateFragment", "lambda$initView$2", new Object[]{view}))) {
            startActivity(new Intent(requireContext(), ParentControlRandomMacActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(List list) {
        this.V2.C1(requireContext());
        this.O2.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public void H3(Pair<com.tplink.apps.data.parentalcontrols.athome.model.a, Boolean> pair) {
        if (pair != null) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = (com.tplink.apps.data.parentalcontrols.athome.model.a) pair.first;
            Boolean bool = (Boolean) pair.second;
            if (aVar != null && bool != null) {
                if (bool.booleanValue()) {
                    this.V2.K1(this.f36241x2);
                    List<ProfileUpdateBean> s12 = this.V2.s1();
                    if (s12.size() > 0) {
                        this.O2.z(s12);
                        this.O2.s();
                        this.f36242y2.l(this.V2.B1(s12));
                        return;
                    }
                    dismiss();
                    return;
                }
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.family_care_owner_devices)), ((z1) this.Y).getRoot());
                this.O2.s();
            }
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C3 */
    public z1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return z1.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(c.h.m6_setting_setting_parent_control));
        r2(Boolean.FALSE);
        u2(Integer.valueOf(c.C0330c.svg_parental_control_profile_update));
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.e.sheet_parent_control_profile_update));
        V1(new q0(this));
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
            int r1 = pb.b.h.design_bottom_sheet
            android.view.View r0 = r0.findViewById(r1)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x001d
            android.view.View r0 = r0.getChildAt(r1)
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            goto L_0x001e
        L_0x001d:
            r0 = r2
        L_0x001e:
            if (r0 == 0) goto L_0x0027
            android.view.View r0 = r0.getChildAt(r1)
            r2 = r0
            com.tplink.design.card.TPConstraintCardView r2 = (com.tplink.design.card.TPConstraintCardView) r2
        L_0x0027:
            if (r2 == 0) goto L_0x0036
            android.content.res.Resources r0 = r3.getResources()
            int r1 = pb.b.e.tpds_color_bottom_sheet_background
            int r0 = r0.getColor(r1)
            r2.setCardBackgroundColor((int) r0)
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlProfileUpdateFragment.onStart():void");
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        ParentControlProfileUpdateViewModel parentControlProfileUpdateViewModel = (ParentControlProfileUpdateViewModel) new w0(requireActivity()).a(ParentControlProfileUpdateViewModel.class);
        this.V2 = parentControlProfileUpdateViewModel;
        parentControlProfileUpdateViewModel.z1().j(getViewLifecycleOwner(), new n0(this));
        this.V2.w1().j(getViewLifecycleOwner(), new o0(this));
        this.V2.C1(requireContext());
        D3();
    }
}
