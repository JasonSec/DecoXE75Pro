package com.tplink.tpm5.component.more.usb.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.usb.repository.bo.AuthenticationBean;
import com.tplink.tpm5.component.more.usb.viewmodel.l;
import gk.bt;
import sb.c;
import sb.d;

public class TimeMachinePageFragment extends BaseFragment<bt> {

    /* renamed from: q  reason: collision with root package name */
    public static final String f65676q = "page_state";

    /* renamed from: r  reason: collision with root package name */
    public static final int f65677r = 0;

    /* renamed from: s  reason: collision with root package name */
    public static final int f65678s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final int f65679t = 2;

    /* renamed from: l  reason: collision with root package name */
    private int f65680l = 0;

    /* renamed from: m  reason: collision with root package name */
    private String f65681m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f65682n = false;

    /* renamed from: o  reason: collision with root package name */
    private l f65683o;

    /* renamed from: p  reason: collision with root package name */
    private c f65684p;

    public static TimeMachinePageFragment A1(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("page_state", i10);
        TimeMachinePageFragment timeMachinePageFragment = new TimeMachinePageFragment();
        timeMachinePageFragment.setArguments(bundle);
        return timeMachinePageFragment;
    }

    private void t1() {
        if (getArguments() != null) {
            this.f65680l = getArguments().getInt("page_state");
        }
    }

    private void u1() {
        g.g(((bt) this.f21616j).f80841d).h(new s(this)).r(new t(this));
    }

    private void v1() {
        TPConstraintCardView tPConstraintCardView;
        int i10;
        ImageView imageView;
        int i11 = this.f65680l;
        int i12 = 8;
        if (i11 == 0) {
            ((bt) this.f21616j).f80844g.setText(R.string.m6_shortcut_alexa_tip_step_one);
            ((bt) this.f21616j).f80843f.setText(R.string.usb_time_machine_1_context);
            imageView = ((bt) this.f21616j).f80842e;
            i10 = R.mipmap.ill_usb_time_machine_step1;
        } else if (i11 == 1) {
            ((bt) this.f21616j).f80844g.setText(R.string.m6_shortcut_alexa_tip_step_two);
            ((bt) this.f21616j).f80843f.setText(R.string.usb_time_machine_2_context);
            imageView = ((bt) this.f21616j).f80842e;
            i10 = R.mipmap.ill_usb_time_machine_step2;
        } else if (i11 == 2) {
            ((bt) this.f21616j).f80844g.setText(R.string.m6_shortcut_alexa_tip_step_third);
            ((bt) this.f21616j).f80843f.setText(R.string.usb_time_machine_3_context);
            ((bt) this.f21616j).f80842e.setImageResource(R.mipmap.ill_usb_time_machine_step3);
            tPConstraintCardView = ((bt) this.f21616j).f80840c;
            i12 = 0;
            tPConstraintCardView.setVisibility(i12);
            ((bt) this.f21616j).f80845h.setVisibility(i12);
        } else {
            return;
        }
        imageView.setImageResource(i10);
        tPConstraintCardView = ((bt) this.f21616j).f80840c;
        tPConstraintCardView.setVisibility(i12);
        ((bt) this.f21616j).f80845h.setVisibility(i12);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w1() {
        return getString(this.f65682n ? R.string.wireless_network_password_hide_hint : R.string.wireless_network_password_show_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x1() {
        if (this.f65682n) {
            return ((bt) this.f21616j).f80841d.getTitle().getText().toString();
        }
        return g.s(getString(R.string.common_password), getString(R.string.wireless_hidden_network_new));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        TPSingleLineItemView tPSingleLineItemView;
        String str;
        if (this.f65684p == null) {
            this.f65684p = new c();
        }
        if (!this.f65684p.b(d.b("com/tplink/tpm5/component/more/usb/view/TimeMachinePageFragment", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            boolean z10 = !this.f65682n;
            this.f65682n = z10;
            if (z10) {
                ((bt) this.f21616j).f80841d.setEndIcon((int) R.drawable.svg_design_ic_visibility);
                tPSingleLineItemView = ((bt) this.f21616j).f80841d;
                str = String.format("%s:%s", new Object[]{getString(R.string.common_password), this.f65681m});
            } else {
                ((bt) this.f21616j).f80841d.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
                tPSingleLineItemView = ((bt) this.f21616j).f80841d;
                str = String.format("%s:%s", new Object[]{getString(R.string.common_password), this.f65681m.replaceAll("\\w", "•")});
            }
            tPSingleLineItemView.setTitleText(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(k kVar) {
        if (kVar != null && kVar.c() != null) {
            if (((AuthenticationBean) kVar.c()).getUsername() != null) {
                TPSingleLineItemView tPSingleLineItemView = ((bt) this.f21616j).f80839b;
                Object[] objArr = new Object[2];
                objArr[0] = getString(R.string.common_username);
                objArr[1] = ((AuthenticationBean) kVar.c()).getUsername() == null ? getString(R.string.usb_admin) : ((AuthenticationBean) kVar.c()).getUsername();
                tPSingleLineItemView.setTitleText(String.format("%s:%s", objArr));
            }
            if (((AuthenticationBean) kVar.c()).getPassword() != null) {
                this.f65681m = ((AuthenticationBean) kVar.c()).getPassword() == null ? getString(R.string.usb_admin) : ((AuthenticationBean) kVar.c()).getPassword();
                ((bt) this.f21616j).f80841d.setTitleText(String.format("%s:%s", new Object[]{getString(R.string.common_password), this.f65681m.replaceAll("\\w", "•")}));
                ((bt) this.f21616j).f80841d.setEndIcon((int) R.drawable.svg_design_ic_visibility_off);
                ((bt) this.f21616j).f80841d.setOnClickListener(new r(this));
                u1();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65683o = (l) new w0((a1) this, (w0.b) new i((Fragment) this)).a(l.class);
        t1();
        v1();
        g.g(((bt) this.f21616j).f80844g).t();
        this.f65683o.k().j(getViewLifecycleOwner(), new q(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: s1 */
    public bt q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bt.d(layoutInflater, viewGroup, false);
    }
}
