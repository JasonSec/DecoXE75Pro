package com.tplink.tpm5.component.more.cpe.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import java.util.List;
import sb.d;

public class h extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private Integer f61974a;

    /* renamed from: b  reason: collision with root package name */
    private List<CpeProfileBean> f61975b;

    /* renamed from: c  reason: collision with root package name */
    private b f61976c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f61977d = true;

    /* renamed from: e  reason: collision with root package name */
    private Context f61978e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f61979f;

    private interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f61980a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f61981b = 1;
    }

    public interface b {
        void a();

        void b(View view);

        void c(View view);
    }

    public h() {
    }

    public h(Integer num, List<CpeProfileBean> list) {
        this.f61974a = num;
        this.f61975b = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        if (this.f61979f == null) {
            this.f61979f = new sb.c();
        }
        if (!this.f61979f.b(d.b("com/tplink/tpm5/component/more/cpe/adapter/CpeProfileAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f61976c.c(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        if (this.f61979f == null) {
            this.f61979f = new sb.c();
        }
        if (!this.f61979f.b(d.b("com/tplink/tpm5/component/more/cpe/adapter/CpeProfileAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            this.f61976c.b(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        if (this.f61979f == null) {
            this.f61979f = new sb.c();
        }
        if (!this.f61979f.b(d.b("com/tplink/tpm5/component/more/cpe/adapter/CpeProfileAdapter", "lambda$onBindViewHolder$2", new Object[]{view}))) {
            this.f61976c.a();
        }
    }

    public int getItemCount() {
        List<CpeProfileBean> list = this.f61975b;
        int i10 = 0;
        if (list != null) {
            i10 = 0 + list.size();
        }
        return this.f61977d ? i10 + 1 : i10;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        List<CpeProfileBean> list = this.f61975b;
        return (list != null && i10 < list.size()) ? 1 : 0;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        View.OnClickListener onClickListener;
        View view;
        boolean z10 = true;
        if (cVar.o() == 1) {
            TPSingleLineItemView T = cVar.T();
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T.K(z10);
            CpeProfileBean cpeProfileBean = this.f61975b.get(i10);
            cVar.T().setEndIcon((int) R.drawable.svg_info);
            cVar.T().getEndIcon().setContentDescription(this.f61978e.getString(R.string.common_edit));
            cVar.T().getActionRadio().setClickable(false);
            cVar.T().getActionRadio().setChecked(cpeProfileBean.getId().equals(this.f61974a));
            cVar.T().getTitle().setText(cpeProfileBean.getName());
            cVar.T().getTitle().setTextColor(ContextCompat.getColorStateList(this.f61978e, R.color.tpds_text_color_primary));
            if (this.f61976c != null) {
                cVar.f13134a.setTag(cpeProfileBean);
                cVar.f13134a.setOnClickListener(new e(this));
                cVar.T().getEndIcon().setTag(cpeProfileBean);
                view = cVar.T().getEndIcon();
                onClickListener = new f(this);
            } else {
                return;
            }
        } else {
            cVar.T().setEndIcon((Drawable) null);
            cVar.T().getTitle().setText(R.string.cpe_profile_create_new_profile);
            TextViewCompat.E(cVar.T().getTitle(), 2132018641);
            cVar.T().K(false);
            if (this.f61976c != null) {
                cVar.f13134a.setTag((Object) null);
                view = cVar.f13134a;
                onClickListener = new g(this);
            } else {
                return;
            }
        }
        view.setOnClickListener(onClickListener);
    }

    @NonNull
    /* renamed from: l */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f61978e = viewGroup.getContext();
        c S = c.S(viewGroup);
        if (i10 != 0) {
            S.T().setActionMode(1);
        }
        return S;
    }

    public void m(int i10, List<CpeProfileBean> list) {
        boolean z10 = false;
        int i11 = 0;
        for (CpeProfileBean type : list) {
            if ("custom".equals(type.getType())) {
                i11++;
            }
        }
        if (i11 < i10) {
            z10 = true;
        }
        this.f61977d = z10;
        this.f61975b = list;
        notifyDataSetChanged();
    }

    public void n(Integer num) {
        this.f61974a = num;
        notifyDataSetChanged();
    }

    public void o(b bVar) {
        this.f61976c = bVar;
    }

    public void p(boolean z10) {
        this.f61977d = z10;
    }
}
