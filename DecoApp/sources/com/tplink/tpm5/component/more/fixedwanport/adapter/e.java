package com.tplink.tpm5.component.more.fixedwanport.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import gk.tj;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import sb.c;
import sb.d;

public class e extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private List<FixedWanPortBean.PortBean> f63047a;

    /* renamed from: b  reason: collision with root package name */
    private int f63048b = -1;

    /* renamed from: c  reason: collision with root package name */
    private boolean f63049c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f63050d = true;

    /* renamed from: e  reason: collision with root package name */
    private a f63051e;

    /* renamed from: f  reason: collision with root package name */
    private c f63052f;

    public interface a {
        void a(int i10);

        void b(String str);
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final tj I;

        public b(tj tjVar) {
            super(tjVar.getRoot());
            this.I = tjVar;
        }
    }

    private String j(Context context, int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            return "";
        }
        return context.getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i10 + 1)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(b bVar, View view) {
        if (this.f63052f == null) {
            this.f63052f = new c();
        }
        if (!this.f63052f.b(d.b("com/tplink/tpm5/component/more/fixedwanport/adapter/FixedWanPortAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f63051e.b((String) bVar.I.getRoot().getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(b bVar, View view) {
        if (this.f63052f == null) {
            this.f63052f = new c();
        }
        if (!this.f63052f.b(d.b("com/tplink/tpm5/component/more/fixedwanport/adapter/FixedWanPortAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f63051e.a(((Integer) bVar.I.getRoot().getTag()).intValue());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String m(b bVar, FixedWanPortBean.PortBean portBean) {
        String charSequence = bVar.I.f85513e.getText().toString();
        if (portBean.isIPTV()) {
            charSequence = g.s(charSequence, bVar.I.f85512d.getText().toString());
        }
        if (portBean.getSpeed() == null) {
            return charSequence;
        }
        return g.s(charSequence, bVar.I.f85515g.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean n(FixedWanPortBean.PortBean portBean) {
        return Boolean.valueOf(this.f63048b == portBean.getPort());
    }

    public int getItemCount() {
        List<FixedWanPortBean.PortBean> list = this.f63047a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int i() {
        return this.f63048b;
    }

    /* renamed from: o */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        View.OnClickListener onClickListener;
        ConstraintLayout constraintLayout;
        FixedWanPortBean.PortBean portBean = this.f63047a.get(i10);
        String j10 = j(bVar.I.getRoot().getContext(), portBean.getPort(), this.f63047a.size());
        bVar.I.getRoot().setEnabled(this.f63050d);
        bVar.I.f85513e.setText(j10);
        int i11 = 0;
        bVar.I.f85512d.setVisibility(portBean.isIPTV() ? 0 : 8);
        bVar.I.f85514f.setVisibility(this.f63048b == portBean.getPort() ? 0 : 8);
        if (portBean.getSpeed() != null) {
            bVar.I.f85515g.setVisibility(0);
            bVar.I.f85515g.setText(bVar.I.getRoot().getContext().getString(R.string.common_unit_gbps, new Object[]{new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format(((double) portBean.getSpeed().intValue()) / 1000.0d)}));
        } else {
            bVar.I.f85515g.setVisibility(8);
        }
        if (this.f63051e != null && this.f63049c) {
            if (portBean.isIPTV()) {
                bVar.I.getRoot().setTag(j10);
                constraintLayout = bVar.I.getRoot();
                onClickListener = new a(this, bVar);
            } else {
                bVar.I.getRoot().setTag(Integer.valueOf(portBean.getPort()));
                constraintLayout = bVar.I.getRoot();
                onClickListener = new b(this, bVar);
            }
            constraintLayout.setOnClickListener(onClickListener);
        }
        MaterialDivider materialDivider = bVar.I.f85510b;
        if (i10 == getItemCount() - 1) {
            i11 = 4;
        }
        materialDivider.setVisibility(i11);
        g.g(bVar.I.getRoot()).g().r(new c(bVar, portBean)).f(new d(this, portBean));
    }

    @NonNull
    /* renamed from: p */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(tj.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void q(boolean z10) {
        this.f63049c = z10;
        notifyDataSetChanged();
    }

    public void r(List<FixedWanPortBean.PortBean> list, int i10) {
        this.f63047a = list;
        this.f63048b = i10;
        notifyDataSetChanged();
    }

    public void s(boolean z10) {
        this.f63050d = z10;
        notifyDataSetChanged();
    }

    public void t(int i10) {
        this.f63048b = i10;
        notifyDataSetChanged();
    }

    public void u(a aVar) {
        this.f63051e = aVar;
    }
}
