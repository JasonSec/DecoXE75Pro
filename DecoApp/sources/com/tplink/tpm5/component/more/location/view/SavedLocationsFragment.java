package com.tplink.tpm5.component.more.location.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.InternetInfoBean;
import com.tplink.tpm5.component.more.location.adapter.d;
import com.tplink.tpm5.component.more.location.viewmodel.e;
import gk.is;
import java.util.Collections;
import java.util.List;
import sb.c;
import x2.b;

public class SavedLocationsFragment extends BaseMvvmModalSheet<is> {
    private is V1;

    /* renamed from: b2  reason: collision with root package name */
    private e f63722b2;

    /* renamed from: i2  reason: collision with root package name */
    private d f63723i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f63724v2;

    class a implements d.b {
        a() {
        }

        public void onClick(View view) {
            SavedLocationsFragment.this.K3((InternetInfoBean) view.getTag());
        }

        public void onLongClick(View view) {
            InternetInfoBean internetInfoBean = (InternetInfoBean) view.getTag();
            SavedLocationsFragment.this.J3(view, internetInfoBean.getTestTime().longValue(), internetInfoBean.getLocation());
        }
    }

    private void B3() {
        this.V1.f82756b.setBlankLabel((CharSequence) getString(R.string.placement_no_saved_result) + "\n\n" + getString(R.string.placement_no_saved_result_tip));
        this.V1.f82756b.setBlankActionClickListener(new j(this));
        d dVar = new d(requireContext());
        this.f63723i2 = dVar;
        dVar.n(new a());
        this.f63723i2.setHasStableIds(true);
        this.V1.f82757c.setAdapter(this.f63723i2);
        this.V1.f82757c.setItemAnimator((RecyclerView.ItemAnimator) null);
        List<InternetInfoBean> h10 = this.f63722b2.h();
        this.f63723i2.o(h10);
        i2(Boolean.valueOf(h10.isEmpty()));
        int i10 = 0;
        this.V1.f82756b.setVisibility(h10.isEmpty() ? 0 : 8);
        RecyclerView recyclerView = this.V1.f82757c;
        if (h10.isEmpty()) {
            i10 = 8;
        }
        recyclerView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        I3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f63724v2 == null) {
            this.f63724v2 = new c();
        }
        if (!this.f63724v2.b(sb.d.b("com/tplink/tpm5/component/more/location/view/SavedLocationsFragment", "lambda$initView$1", new Object[]{view}))) {
            K3((InternetInfoBean) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(DialogInterface dialogInterface, int i10) {
        this.f63722b2.x();
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(long j10, String str, AdapterView adapterView, View view, int i10, long j11) {
        if (i10 == 0) {
            this.f63722b2.y(j10, str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(List list) {
        Boolean bool;
        if (list == null || list.isEmpty()) {
            this.V1.f82757c.setVisibility(8);
            this.V1.f82756b.setVisibility(0);
            bool = Boolean.TRUE;
        } else {
            this.V1.f82757c.setVisibility(0);
            this.V1.f82756b.setVisibility(8);
            this.f63723i2.o(list);
            bool = Boolean.FALSE;
        }
        i2(bool);
    }

    private void I3() {
        new b(requireActivity(), 2132017987).m(R.string.placement_clear_all_locations).B(R.string.common_clear_all, new k(this)).r(R.string.common_cancel, new l()).O();
    }

    /* access modifiers changed from: private */
    public void J3(View view, long j10, String str) {
        new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), Collections.singletonList(new TPSimplePopupMenuItem((int) R.string.common_remove, 0)))).o(new i(this, j10, str)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public void K3(InternetInfoBean internetInfoBean) {
        (internetInfoBean == null ? new TestSignalStrengthFragment() : TestSignalStrengthFragment.V3(internetInfoBean)).show(getChildFragmentManager(), TestSignalStrengthFragment.class.getName());
    }

    private void L3() {
        this.f63722b2.i().j(getViewLifecycleOwner(), new h(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public is G2(@NonNull View view, @Nullable Bundle bundle) {
        is a10 = is.a(view);
        this.V1 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.placement_saved_locations));
        o2(Integer.valueOf(R.string.common_clear_all));
        i2(Boolean.TRUE);
        S1(Integer.valueOf(R.layout.sheet_saved_locations));
        V1(new g(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63722b2 = (e) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(e.class);
        B3();
        L3();
    }
}
