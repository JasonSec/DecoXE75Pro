package com.tplink.tpm5.component.more.doh.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsType;
import com.tplink.tpm5.component.more.doh.viewmodel.g;
import gk.bs;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import sb.c;
import sb.d;
import vg.k;
import x2.b;

public class DnsServerRecommendFragment extends BaseMvvmModalSheet<bs> {
    private static final String O2 = "EXTRA_DNS_TYPE";
    private static final String V2 = "EXTRA_DNS_SERVER_LIST";
    private c0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private List<String> f62567b2;

    /* renamed from: i2  reason: collision with root package name */
    private List<String> f62568i2;

    /* renamed from: v2  reason: collision with root package name */
    private String f62569v2 = DnsType.DOH;

    /* renamed from: w2  reason: collision with root package name */
    private g f62570w2;

    /* renamed from: x2  reason: collision with root package name */
    private k f62571x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f62572y2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f62572y2 == null) {
            this.f62572y2 = new c();
        }
        if (!this.f62572y2.b(d.b("com/tplink/tpm5/component/more/doh/view/DnsServerRecommendFragment", "lambda$initView$1", new Object[]{view}))) {
            String str = (String) view.getTag();
            if (this.f62571x2.C(str)) {
                this.f62571x2.W(str, false);
            } else if (this.f62571x2.u().size() + this.f62568i2.size() >= this.f62570w2.m()) {
                E3();
                return;
            } else {
                this.f62571x2.W(str, true);
            }
            F3();
        }
    }

    @NonNull
    public static DnsServerRecommendFragment C3(String str, List<String> list) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_DNS_TYPE", str);
        bundle.putStringArrayList(V2, (ArrayList) list);
        DnsServerRecommendFragment dnsServerRecommendFragment = new DnsServerRecommendFragment();
        dnsServerRecommendFragment.setArguments(bundle);
        return dnsServerRecommendFragment;
    }

    private void E3() {
        if (getContext() != null) {
            new b(getContext()).n(getString(R.string.advanced_dns_server_limit_message, Integer.valueOf(this.f62570w2.m()))).B(R.string.common_ok, new g()).O();
        }
    }

    private void F3() {
        Boolean bool;
        if (this.f62571x2.u().isEmpty()) {
            o2(Integer.valueOf(R.string.common_add));
            bool = Boolean.FALSE;
        } else {
            n2(String.format(Locale.getDefault(), "%s(%d)", new Object[]{getString(R.string.common_add), Integer.valueOf(this.f62571x2.u().size())}));
            bool = Boolean.TRUE;
        }
        h2(bool);
    }

    private void w3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f62569v2 = arguments.getString("EXTRA_DNS_TYPE", DnsType.DOH);
            this.f62568i2 = (List) arguments.getSerializable(V2);
        }
        if (this.f62568i2 == null) {
            this.f62568i2 = new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.f62570w2.o(this.f62569v2));
        this.f62567b2 = arrayList;
        arrayList.removeAll(this.f62568i2);
    }

    private void x3() {
        S1(Integer.valueOf(R.layout.sheet_recommend_dns_server));
        C2(Integer.valueOf(R.string.advanced_select_dns_server));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_add));
        V1(new f(this));
        h2(Boolean.FALSE);
    }

    private void y3() {
        k kVar = new k(false, true);
        this.f62571x2 = kVar;
        kVar.setHasStableIds(true);
        this.f62571x2.R(new e(this));
        ((bs) this.Y).f80836b.setAdapter(this.f62571x2);
        ((bs) this.Y).f80836b.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f62571x2.z(this.f62567b2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(TPModalBottomSheet tPModalBottomSheet) {
        c0 c0Var = this.V1;
        if (c0Var != null) {
            c0Var.a(this.f62571x2.u());
        }
        tPModalBottomSheet.dismiss();
    }

    public void D3(c0 c0Var) {
        this.V1 = c0Var;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        x3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f62570w2 = (g) new w0((a1) this, (w0.b) new i((Fragment) this)).a(g.class);
        w3();
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public bs G2(@NonNull View view, @Nullable Bundle bundle) {
        return bs.a(view);
    }
}
