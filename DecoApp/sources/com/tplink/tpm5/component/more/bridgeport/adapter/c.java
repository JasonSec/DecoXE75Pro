package com.tplink.tpm5.component.more.bridgeport.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.bridgeport.repository.bo.BridgePortBean;
import gk.fh;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import sb.d;

public class c extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<BridgePortBean.PortBean> f61414a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private int f61415b = -1;

    /* renamed from: c  reason: collision with root package name */
    private boolean f61416c = true;

    /* renamed from: d  reason: collision with root package name */
    private final DecimalFormat f61417d = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US));

    /* renamed from: e  reason: collision with root package name */
    private final Context f61418e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f61419f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f61420g;

    static class a extends RecyclerView.a0 {
        fh I;

        a(fh fhVar) {
            super(fhVar.getRoot());
            this.I = fhVar;
        }
    }

    public c(Context context) {
        this.f61418e = context;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(BridgePortBean.PortBean portBean, View view) {
        if (this.f61420g == null) {
            this.f61420g = new sb.c();
        }
        if (!this.f61420g.b(d.b("com/tplink/tpm5/component/more/bridgeport/adapter/BridgePortListAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            if (portBean != null) {
                this.f61415b = portBean.getPort().intValue();
                notifyDataSetChanged();
            }
            View.OnClickListener onClickListener = this.f61419f;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int f() {
        return this.f61415b;
    }

    public int getItemCount() {
        return this.f61414a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.getRoot().getActionRadio().setClickable(false);
        aVar.I.getRoot().K(i10 != getItemCount() - 1);
        aVar.I.getRoot().setEnabled(this.f61416c);
        BridgePortBean.PortBean portBean = this.f61414a.get(i10);
        if (portBean != null) {
            if (portBean.getPort() != null) {
                aVar.I.getRoot().setTitleText(this.f61418e.getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(portBean.getPort().intValue() + 1)}));
                aVar.I.getRoot().getActionRadio().setChecked(this.f61415b == portBean.getPort().intValue());
            }
            if (portBean.getSpeed() != null) {
                aVar.I.getRoot().setContentText(this.f61418e.getString(R.string.common_unit_gbps, new Object[]{this.f61417d.format(((double) portBean.getSpeed().intValue()) / 1000.0d)}));
            }
        }
        aVar.I.getRoot().setOnClickListener(new a(this, portBean));
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        fh d10 = fh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        d10.getRoot().setActionMode(1);
        return new a(d10);
    }

    public void j(List<BridgePortBean.PortBean> list, Integer num) {
        if (list != null) {
            Collections.sort(list, new b());
            this.f61414a.clear();
            this.f61414a.addAll(list);
        }
        if (num != null) {
            this.f61415b = num.intValue();
        }
        notifyDataSetChanged();
    }

    public void k(boolean z10) {
        this.f61416c = z10;
        notifyDataSetChanged();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f61419f = onClickListener;
    }
}
