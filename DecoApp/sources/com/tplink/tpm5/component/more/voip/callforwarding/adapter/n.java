package com.tplink.tpm5.component.more.voip.callforwarding.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sb.d;

public class n extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<ri.a> f68618a;

    /* renamed from: b  reason: collision with root package name */
    private b f68619b;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f68620c;

    private interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f68621a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f68622b = 1;
    }

    public interface b extends View.OnClickListener, View.OnLongClickListener {
    }

    public n(List<ri.a> list) {
        this.f68618a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        b bVar;
        if (this.f68620c == null) {
            this.f68620c = new sb.c();
        }
        if (!this.f68620c.b(d.b("com/tplink/tpm5/component/more/voip/callforwarding/adapter/SpecifyPersonAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (bVar = this.f68619b) != null) {
            bVar.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean i(View view) {
        b bVar = this.f68619b;
        if (bVar == null) {
            return true;
        }
        bVar.onLongClick(view);
        return true;
    }

    public void g(ri.a aVar) {
        if (this.f68618a == null) {
            this.f68618a = new ArrayList();
        }
        this.f68618a.add(aVar);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        List<ri.a> list = this.f68618a;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    public int getItemViewType(int i10) {
        List<ri.a> list = this.f68618a;
        return (list == null || list.isEmpty() || i10 >= this.f68618a.size()) ? 0 : 1;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        if (cVar.o() == 0) {
            cVar.T().K(false);
            cVar.T().setStartIcon((int) R.drawable.mp_svg_add);
            cVar.T().getTitle().setText(R.string.common_add);
            cVar.f13134a.setTag((Object) null);
            cVar.f13134a.setOnClickListener(new l(this));
            cVar.f13134a.setOnLongClickListener((View.OnLongClickListener) null);
            return;
        }
        ri.a aVar = this.f68618a.get(i10);
        cVar.T().setStartIcon((Drawable) null);
        cVar.T().getTitle().setText(aVar.a());
        cVar.T().K(true);
        cVar.f13134a.setTag(aVar);
        cVar.f13134a.setOnClickListener((View.OnClickListener) null);
        cVar.f13134a.setOnLongClickListener(new m(this));
    }

    @NonNull
    /* renamed from: k */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        ExtensionsKt.n0(S.T(), Integer.valueOf(nk.b.i(viewGroup.getContext())), (Integer) null);
        return S;
    }

    public void l(ri.a aVar) {
        Iterator<ri.a> it2 = this.f68618a.iterator();
        while (it2.hasNext()) {
            if (it2.next().b().equals(aVar.b())) {
                it2.remove();
            }
        }
        notifyDataSetChanged();
    }

    public void m(b bVar) {
        this.f68619b = bVar;
    }

    public void n(List<ri.a> list) {
        this.f68618a = list;
        notifyDataSetChanged();
    }
}
