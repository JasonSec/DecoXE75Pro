package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import sb.d;

public class i extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f72271a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f72272b = null;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f72273c;

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        View.OnClickListener onClickListener;
        if (this.f72273c == null) {
            this.f72273c = new sb.c();
        }
        if (!this.f72273c.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientAllowListAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f72272b) != null) {
            onClickListener.onClick(view);
        }
    }

    public void f(String str) {
        this.f72271a.add(0, str);
        notifyDataSetChanged();
    }

    public List<String> g() {
        return new ArrayList(new HashSet(this.f72271a));
    }

    public int getItemCount() {
        return this.f72271a.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f72271a.get(i10);
        cVar.T().getEndIcon().setTag(str);
        cVar.T().setEndIcon((int) R.drawable.svg_remove);
        cVar.T().setTitleText(str);
        cVar.T().getEndIcon().setOnClickListener(new h(this));
    }

    @NonNull
    /* renamed from: j */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void k(String str) {
        Iterator<String> it2 = this.f72271a.iterator();
        while (true) {
            if (it2.hasNext()) {
                String next = it2.next();
                if (next != null && next.equalsIgnoreCase(str)) {
                    it2.remove();
                    break;
                }
            } else {
                break;
            }
        }
        notifyDataSetChanged();
    }

    public void l(View.OnClickListener onClickListener) {
        this.f72272b = onClickListener;
    }
}
