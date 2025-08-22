package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.d;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class h0 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<d> f76363a;

    /* renamed from: b  reason: collision with root package name */
    private int f76364b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76365c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f76366d;

    /* renamed from: e  reason: collision with root package name */
    private sb.c f76367e;

    public h0(List<d> list) {
        ArrayList arrayList = new ArrayList();
        this.f76363a = arrayList;
        this.f76364b = -1;
        arrayList.clear();
        arrayList.addAll(list);
    }

    public h0(List<d> list, QsNickNameBean qsNickNameBean) {
        this(list);
        o(qsNickNameBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        View.OnClickListener onClickListener;
        if (this.f76367e == null) {
            this.f76367e = new sb.c();
        }
        if (!this.f76367e.b(sb.d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshLocationAdapter", "lambda$onBindViewHolder$1", new Object[]{view})) && (onClickListener = this.f76366d) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(d dVar, c cVar, View view) {
        if (this.f76367e == null) {
            this.f76367e = new sb.c();
        }
        if (!this.f76367e.b(sb.d.b("com/tplink/tpm5/component/quicksetup/adapter/MeshLocationAdapter", "lambda$onBindViewHolder$2", new Object[]{view}))) {
            if (dVar.a() != R.string.location_custom || (dVar.b() != null && !dVar.b().isEmpty())) {
                int i10 = this.f76364b;
                this.f76364b = cVar.k();
                notifyItemChanged(i10);
                notifyItemChanged(cVar.k());
            }
            View.OnClickListener onClickListener = this.f76365c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private void o(QsNickNameBean qsNickNameBean) {
        if (qsNickNameBean != null && qsNickNameBean.getNickname() != null && !qsNickNameBean.getNickname().isEmpty()) {
            int i10 = 0;
            if (qsNickNameBean.getNickname().equals("custom")) {
                while (i10 < this.f76363a.size()) {
                    if (this.f76363a.get(i10).a() == R.string.location_custom) {
                        this.f76363a.get(i10).f(qsNickNameBean.getCustomNickname());
                        this.f76364b = i10;
                    }
                    i10++;
                }
                return;
            }
            while (i10 < this.f76363a.size()) {
                if (qsNickNameBean.getNickname().equals(this.f76363a.get(i10).b())) {
                    this.f76364b = i10;
                }
                i10++;
            }
        }
    }

    public int getItemCount() {
        return this.f76363a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: k */
    public void onBindViewHolder(@NotNull @NonNull c cVar, int i10) {
        Context context = cVar.T().getContext();
        d dVar = this.f76363a.get(i10);
        boolean z10 = false;
        cVar.T().setActionChecked(this.f76364b == i10);
        TPSingleLineItemView T = cVar.T();
        if (i10 != this.f76363a.size() - 1) {
            z10 = true;
        }
        T.K(z10);
        if (dVar.a() == R.string.location_custom) {
            if (dVar.b() == null || dVar.b().isEmpty()) {
                cVar.T().setTitleText(context.getString(R.string.location_custom));
                cVar.T().setEndIcon((Drawable) null);
                g.g(cVar.T()).r(new d0(context));
            } else {
                cVar.T().setTitleText(dVar.b());
                cVar.T().setEndIcon((int) R.drawable.mp_svg_edit_highlight);
                cVar.T().getEndIcon().setTag(dVar);
                cVar.T().getEndIcon().setOnClickListener(new e0(this));
                cVar.T().getEndIcon().setContentDescription(context.getString(R.string.ada_onboarding_set_custom_name));
                g.g(cVar.T()).r(new f0(dVar));
            }
            TextViewCompat.E(cVar.T().getTitle(), 2132018641);
        } else {
            TextViewCompat.E(cVar.T().getTitle(), 2132018650);
            cVar.T().setTitleText(context.getString(dVar.a()));
            cVar.T().setEndIcon((Drawable) null);
        }
        cVar.T().setTag(dVar);
        cVar.T().setOnClickListener(new g0(this, dVar, cVar));
    }

    @NotNull
    /* renamed from: l */
    public c onCreateViewHolder(@NotNull @NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void m(View.OnClickListener onClickListener) {
        this.f76366d = onClickListener;
    }

    public void n(View.OnClickListener onClickListener) {
        this.f76365c = onClickListener;
    }

    public void p(String str) {
        int i10 = this.f76364b;
        for (int i11 = 0; i11 < this.f76363a.size(); i11++) {
            if (this.f76363a.get(i11).a() == R.string.location_custom) {
                this.f76363a.get(i11).f(str);
                this.f76364b = i11;
            }
        }
        notifyItemChanged(i10);
        notifyItemChanged(this.f76364b);
    }

    public void q(List<d> list, QsNickNameBean qsNickNameBean) {
        this.f76363a.clear();
        this.f76363a.addAll(list);
        o(qsNickNameBean);
        notifyDataSetChanged();
    }
}
