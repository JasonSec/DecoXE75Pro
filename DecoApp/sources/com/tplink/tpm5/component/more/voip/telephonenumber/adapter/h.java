package com.tplink.tpm5.component.more.voip.telephonenumber.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import gk.nh;
import gk.oh;
import gk.ph;
import java.util.List;
import kotlin.d1;
import sb.d;

public class h extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: j  reason: collision with root package name */
    private static final int f68969j = 0;

    /* renamed from: k  reason: collision with root package name */
    private static final int f68970k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f68971l = 2;

    /* renamed from: a  reason: collision with root package name */
    private final List<PhoneNumberBean> f68972a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f68973b;

    /* renamed from: c  reason: collision with root package name */
    private int f68974c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f68975d;

    /* renamed from: e  reason: collision with root package name */
    private View.OnClickListener f68976e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f68977f;

    /* renamed from: g  reason: collision with root package name */
    private View.OnLongClickListener f68978g;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f68979h;

    /* renamed from: i  reason: collision with root package name */
    private sb.c f68980i;

    static class a extends RecyclerView.a0 {
        nh I;

        public a(@NonNull nh nhVar) {
            super(nhVar.getRoot());
            this.I = nhVar;
        }
    }

    static class b extends RecyclerView.a0 {
        oh I;

        public b(@NonNull oh ohVar) {
            super(ohVar.getRoot());
            this.I = ohVar;
        }
    }

    static class c extends RecyclerView.a0 {
        ph I;

        c(@NonNull ph phVar) {
            super(phVar.getRoot());
            this.I = phVar;
        }
    }

    public h(boolean z10, int i10, List<PhoneNumberBean> list) {
        this.f68974c = i10;
        this.f68972a = list;
        this.f68973b = z10;
    }

    private int m(String str) {
        return "online".equals(str) ? R.string.common_online : "offline".equals(str) ? R.string.common_offline : R.string.common_registering;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        View.OnClickListener onClickListener;
        if (this.f68980i == null) {
            this.f68980i = new sb.c();
        }
        if (!this.f68980i.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/adapter/TelephoneNumberAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f68975d) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(c cVar, View view) {
        if (this.f68980i == null) {
            this.f68980i = new sb.c();
        }
        if (!this.f68980i.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/adapter/TelephoneNumberAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f68976e.onClick(cVar.f13134a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean p(c cVar, View view) {
        this.f68978g.onLongClick(cVar.f13134a);
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String r(Context context, c cVar) {
        String[] strArr = {context.getString(R.string.voip_telephone_number), cVar.I.f84455f.getText().toString()};
        Boolean bool = Boolean.TRUE;
        return g.s(g.t(strArr, bool), g.t(new String[]{context.getString(R.string.common_provider), cVar.I.f84451b.getText().toString()}, bool), g.t(new String[]{context.getString(R.string.common_status), cVar.I.f84454e.getText().toString()}, bool));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 s(c cVar) {
        View.OnClickListener onClickListener = this.f68979h;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(cVar.f13134a);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        View.OnClickListener onClickListener;
        if (this.f68980i == null) {
            this.f68980i = new sb.c();
        }
        if (!this.f68980i.b(d.b("com/tplink/tpm5/component/more/voip/telephonenumber/adapter/TelephoneNumberAdapter", "lambda$onBindViewHolder$6", new Object[]{view})) && (onClickListener = this.f68977f) != null) {
            onClickListener.onClick(view);
        }
    }

    public int getItemCount() {
        return Math.min(this.f68972a.size(), this.f68974c) + 1;
    }

    public int getItemViewType(int i10) {
        boolean z10 = this.f68973b;
        if (z10 || i10 != 0) {
            return (!z10 || this.f68972a.size() >= this.f68974c || i10 != 0) ? 1 : 2;
        }
        return 0;
    }

    public int l() {
        List<PhoneNumberBean> list = this.f68972a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        TPSingleLineItemView tPSingleLineItemView;
        View.OnClickListener gVar;
        if (a0Var.o() == 0) {
            tPSingleLineItemView = ((b) a0Var).I.f84211b;
            gVar = new a(this);
        } else if (a0Var.o() == 1) {
            PhoneNumberBean phoneNumberBean = this.f68972a.get(i10 - 1);
            c cVar = (c) a0Var;
            Context context = cVar.f13134a.getContext();
            cVar.I.f84455f.setText(phoneNumberBean.getExtension());
            cVar.I.f84451b.setText("isp".equals(phoneNumberBean.getType()) ? phoneNumberBean.getName() : cVar.f13134a.getContext().getString(R.string.client_type_other));
            cVar.I.f84454e.setText(m(phoneNumberBean.getStatus()));
            if (this.f68976e != null) {
                cVar.f13134a.setTag(phoneNumberBean);
                cVar.f13134a.setOnClickListener(new b(this, cVar));
                cVar.f13134a.setOnLongClickListener(new c(this, cVar));
            }
            g.g(cVar.I.getRoot()).g().h(new d(context)).r(new e(context, cVar)).q(R.string.common_delete, context.getString(R.string.common_delete), new f(this, cVar));
            return;
        } else {
            tPSingleLineItemView = ((a) a0Var).I.f83919b;
            gVar = new g(this);
        }
        tPSingleLineItemView.setOnClickListener(gVar);
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new b(oh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : i10 == 1 ? new c(ph.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new a(nh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void u(View.OnClickListener onClickListener) {
        this.f68979h = onClickListener;
    }

    public void v(View.OnClickListener onClickListener) {
        this.f68977f = onClickListener;
    }

    public void w(View.OnClickListener onClickListener) {
        this.f68975d = onClickListener;
    }

    public void x(View.OnClickListener onClickListener) {
        this.f68976e = onClickListener;
    }

    public void y(View.OnLongClickListener onLongClickListener) {
        this.f68978g = onLongClickListener;
    }

    public void z(int i10, List<PhoneNumberBean> list) {
        this.f68974c = i10;
        this.f68972a.clear();
        this.f68972a.addAll(list);
        notifyDataSetChanged();
    }
}
