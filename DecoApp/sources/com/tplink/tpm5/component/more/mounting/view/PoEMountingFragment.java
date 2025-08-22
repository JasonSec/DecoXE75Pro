package com.tplink.tpm5.component.more.mounting.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.mounting.adapter.b;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;
import gk.bl;
import rh.a;
import sb.c;
import sb.d;

public class PoEMountingFragment extends BaseFragment<bl> {

    /* renamed from: o  reason: collision with root package name */
    private static final String f63992o = "tag_page_content";

    /* renamed from: l  reason: collision with root package name */
    private a f63993l;

    /* renamed from: m  reason: collision with root package name */
    private EnumMountingTag f63994m = EnumMountingTag.TAG_POE_MOUNTING;

    /* renamed from: n  reason: collision with root package name */
    private c f63995n;

    private void q1() {
        if (getArguments() != null && getArguments().containsKey(f63992o)) {
            this.f63994m = (EnumMountingTag) getArguments().getSerializable(f63992o);
        }
    }

    private void r1() {
        ((bl) this.f21616j).f80794c.setVisibility(8);
        ((bl) this.f21616j).f80795d.setVisibility(8);
        b bVar = new b(this.f63994m);
        bVar.k(new d(this));
        ((bl) this.f21616j).f80793b.setAdapter(bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(View view) {
        if (this.f63995n == null) {
            this.f63995n = new c();
        }
        if (!this.f63995n.b(d.b("com/tplink/tpm5/component/more/mounting/view/PoEMountingFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f63993l.h((EnumMountingDetailTag) view.getTag());
        }
    }

    @NonNull
    public static PoEMountingFragment t1(EnumMountingTag enumMountingTag) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f63992o, enumMountingTag);
        PoEMountingFragment poEMountingFragment = new PoEMountingFragment();
        poEMountingFragment.setArguments(bundle);
        return poEMountingFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f63993l = (a) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(a.class);
        q1();
        r1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public bl q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bl.d(getLayoutInflater(), viewGroup, false);
    }
}
