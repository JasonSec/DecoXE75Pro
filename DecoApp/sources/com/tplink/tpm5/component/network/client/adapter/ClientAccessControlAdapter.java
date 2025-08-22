package com.tplink.tpm5.component.network.client.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.se;
import gk.ve;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import sb.d;

public class ClientAccessControlAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private List<kj.b> f72177a;

    /* renamed from: b  reason: collision with root package name */
    private a f72178b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f72179c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f72180d = false;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f72181e;

    private @interface ItemViewType {
        public static final int ITEM = 1;
        public static final int TITLE = 0;
    }

    public interface a {
        void a(View view);

        void b(View view);
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public ve I;

        public b(ve veVar) {
            super(veVar.getRoot());
            this.I = veVar;
        }
    }

    static class c extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final se I;

        public c(se seVar) {
            super(seVar.getRoot());
            this.I = seVar;
        }
    }

    public ClientAccessControlAdapter(Context context, List<kj.b> list) {
        this.f72177a = list;
        this.f72179c = context;
    }

    private void h(b bVar, int i10) {
        ExtensionsKt.g0(bVar, !this.f72180d);
        kj.b bVar2 = this.f72177a.get(i10);
        if (bVar2 != null && bVar2.b() != null) {
            p(bVar, this.f72180d ? 0 : this.f72179c.getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16));
            bVar.I.f85961e.setTag(bVar2);
            bVar.I.f85962f.setTitleText(bVar2.b());
            bVar.I.f85962f.getTitle().setMaxLines(2);
            bVar.I.f85962f.getTitle().setEllipsize(TextUtils.TruncateAt.END);
            bVar.I.f85962f.getTag().setText(jk.a.k(this.f72179c, Long.valueOf(bVar2.c() * 1000)));
            bVar.I.f85962f.getTag().setVisibility(0);
            if (bVar2.d()) {
                bVar.I.f85958b.setInProgress(true);
            } else {
                bVar.I.f85958b.O();
            }
            if (bVar2.e()) {
                bVar.I.f85960d.setInProgress(true);
            } else {
                bVar.I.f85960d.O();
            }
            bVar.I.f85958b.setOnClickListener(new a(this, bVar2, bVar, i10));
            bVar.I.f85960d.setOnClickListener(new b(this, bVar2, bVar, i10));
        }
    }

    private void i(c cVar) {
        ExtensionsKt.g0(cVar, !this.f72180d);
        TextView title = cVar.I.f85290b.getTitle();
        Context context = this.f72179c;
        title.setText(context.getString(R.string.wifi_access_requests, new Object[]{context.getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(getItemCount() - 1)})}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(kj.b bVar, b bVar2, int i10, View view) {
        if (this.f72181e == null) {
            this.f72181e = new sb.c();
        }
        if (!this.f72181e.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientAccessControlAdapter", "lambda$handleItemViewHolder$0", new Object[]{view}))) {
            if (bVar.e()) {
                bVar2.I.f85958b.setInProgress(false);
                return;
            }
            bVar2.I.f85958b.setInProgress(true);
            a aVar = this.f72178b;
            if (aVar != null) {
                aVar.a(bVar2.I.f85961e);
            }
            bVar.f(true);
            notifyItemChanged(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(kj.b bVar, b bVar2, int i10, View view) {
        if (this.f72181e == null) {
            this.f72181e = new sb.c();
        }
        if (!this.f72181e.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientAccessControlAdapter", "lambda$handleItemViewHolder$1", new Object[]{view}))) {
            if (bVar.d()) {
                bVar2.I.f85960d.setInProgress(false);
                return;
            }
            bVar2.I.f85960d.setInProgress(true);
            a aVar = this.f72178b;
            if (aVar != null) {
                aVar.b(bVar2.I.f85961e);
            }
            bVar.i(true);
            notifyItemChanged(i10);
        }
    }

    private void p(b bVar, int i10) {
        bVar.I.f85962f.K(false);
        bVar.I.getRoot().setBackgroundResource(R.drawable.mp_shape_card_background_both_corner);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bVar.I.getRoot().getLayoutParams();
        marginLayoutParams.setMargins(0, 0, 0, i10);
        bVar.I.getRoot().setLayoutParams(marginLayoutParams);
    }

    public List<kj.b> g() {
        return this.f72177a;
    }

    public int getItemCount() {
        List<kj.b> list = this.f72177a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getItemViewType(int i10) {
        return (i10 == 0 && this.f72177a.get(i10).b() == null) ? 0 : 1;
    }

    public void l(boolean z10) {
        if (this.f72180d != z10) {
            this.f72180d = z10;
        }
    }

    public void m(a aVar) {
        this.f72178b = aVar;
    }

    public void n(String str, boolean z10) {
        Iterator<kj.b> it2 = this.f72177a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            kj.b next = it2.next();
            if (Objects.equals(str, next.b())) {
                if (z10) {
                    next.f(false);
                } else {
                    next.i(false);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void o(List<kj.b> list) {
        this.f72177a = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (getItemViewType(i10) != 0) {
            h((b) a0Var, i10);
        } else {
            i((c) a0Var);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 0 ? new b(ve.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new c(se.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }
}
