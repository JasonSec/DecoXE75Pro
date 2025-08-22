package com.tplink.tpm5.component.more.speedtest.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.adapter.d;
import com.tplink.tpm5.component.more.speedtest.viewmodel.a;
import gk.os;
import java.util.List;
import sk.c;
import x2.b;

public class SpeedTestLogFragment extends BaseMvvmModalSheet<os> {
    private a V1;

    /* renamed from: b2  reason: collision with root package name */
    private d f65292b2;

    /* renamed from: i2  reason: collision with root package name */
    private com.tplink.tpm5.component.more.speedtest.adapter.a f65293i2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3() {
        if (this.V1.i()) {
            l3(((os) this.Y).getRoot());
            return;
        }
        c.k().v("CategoryButtonClicks", a.C0470a.f59151k0, a.c.H2);
        w3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(List list) {
        if (list.isEmpty()) {
            ((os) this.Y).f84268b.setVisibility(0);
            ((os) this.Y).f84269c.setVisibility(8);
            h2(Boolean.FALSE);
            return;
        }
        ((os) this.Y).f84268b.setVisibility(8);
        ((os) this.Y).f84269c.setVisibility(0);
        h2(Boolean.TRUE);
        this.f65293i2.g(this.V1.g(list));
        this.f65292b2.m(this.V1.e());
    }

    private void C3() {
        ((os) this.Y).f84268b.setBlankLabel(this.V1.h() ? R.string.connectivity_check_history_empty : R.string.m6_speed_test_history_empty_new);
        this.V1.f().j(getViewLifecycleOwner(), new e0(this));
    }

    private void w3() {
        new b(requireContext()).m(this.V1.h() ? R.string.connectivity_check_history_clear_confirm_tip : R.string.speed_test_history_clear_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_clear, new f0(this)).O();
    }

    private void x3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.common_history));
        o2(Integer.valueOf(R.string.common_clear));
        S1(Integer.valueOf(R.layout.sheet_speed_test_log));
        m2(new d0(this));
    }

    private void y3() {
        this.f65293i2 = new com.tplink.tpm5.component.more.speedtest.adapter.a();
        this.f65292b2 = new d();
        ((os) this.Y).f84269c.setAdapter(new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[]{this.f65293i2, this.f65292b2}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(DialogInterface dialogInterface, int i10) {
        this.V1.c();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        x3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (com.tplink.tpm5.component.more.speedtest.viewmodel.a) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(com.tplink.tpm5.component.more.speedtest.viewmodel.a.class);
        C3();
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public os G2(@NonNull View view, @Nullable Bundle bundle) {
        return os.a(view);
    }
}
