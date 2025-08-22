package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.we;
import sb.c;
import sb.d;

public class g extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f72258a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f72259b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f72260c;

    /* renamed from: d  reason: collision with root package name */
    private int f72261d;

    /* renamed from: e  reason: collision with root package name */
    private Context f72262e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f72263f;

    /* renamed from: g  reason: collision with root package name */
    private c f72264g;

    static class a extends RecyclerView.a0 {
        we I;

        a(we weVar) {
            super(weVar.getRoot());
            this.I = weVar;
        }
    }

    public g(Context context, boolean z10, boolean z11, boolean z12, int i10) {
        this.f72262e = context;
        this.f72259b = z10;
        this.f72260c = z11;
        this.f72258a = z12;
        this.f72261d = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        View.OnClickListener onClickListener;
        if (this.f72264g == null) {
            this.f72264g = new c();
        }
        if (!this.f72264g.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientAccessSectionAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f72263f) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        View.OnClickListener onClickListener;
        if (this.f72264g == null) {
            this.f72264g = new c();
        }
        if (!this.f72264g.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientAccessSectionAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f72263f) != null) {
            onClickListener.onClick(view);
        }
    }

    public int getItemCount() {
        return 1;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TextView textView;
        String str;
        ExtensionsKt.g0(aVar, !this.f72260c);
        if (!this.f72259b) {
            aVar.I.f86172b.setVisibility(0);
            TextViewCompat.E(aVar.I.f86173c, 2132018655);
            if (this.f72258a) {
                textView = aVar.I.f86173c;
                Context context = this.f72262e;
                str = context.getString(R.string.clients_in_allow_list, new Object[]{context.getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(this.f72261d)})});
            } else {
                textView = aVar.I.f86173c;
                Context context2 = this.f72262e;
                str = context2.getString(R.string.wifi_access_control_blocked_clients, new Object[]{context2.getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(this.f72261d)})});
            }
            textView.setText(str);
            aVar.I.f86172b.setOnClickListener(new f(this));
            aVar.I.f86173c.setOnClickListener((View.OnClickListener) null);
            if (this.f72261d == 0) {
                aVar.I.f86172b.setVisibility(8);
            } else {
                aVar.I.f86172b.setVisibility(0);
            }
        } else if (!this.f72260c) {
            aVar.I.f86172b.setVisibility(8);
            aVar.I.f86173c.setText(R.string.parent_control_insights_show_more);
            TextViewCompat.E(aVar.I.f86173c, 2132018639);
            aVar.I.f86173c.setOnClickListener(new e(this));
            aVar.I.f86172b.setOnClickListener((View.OnClickListener) null);
        }
        com.tplink.design.util.accessibility.g.g(aVar.I.f86173c).t();
        com.tplink.design.util.accessibility.g.g(aVar.I.f86172b).g();
    }

    @NonNull
    /* renamed from: j */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(we.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void k(boolean z10) {
        this.f72258a = z10;
    }

    public void l(int i10) {
        this.f72261d = i10;
    }

    public void m(boolean z10) {
        if (this.f72260c != z10) {
            this.f72260c = z10;
        }
    }

    public void n(View.OnClickListener onClickListener) {
        this.f72263f = onClickListener;
    }
}
