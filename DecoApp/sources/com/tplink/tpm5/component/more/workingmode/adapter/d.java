package com.tplink.tpm5.component.more.workingmode.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem;
import gk.li;
import java.util.List;
import sb.c;

public class d extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f71935a;

    /* renamed from: b  reason: collision with root package name */
    private final List<WorkingModeItem> f71936b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f71937c = null;

    /* renamed from: d  reason: collision with root package name */
    private c f71938d;

    public static class a extends RecyclerView.a0 {
        li I;

        public a(@NonNull li liVar) {
            super(liVar.getRoot());
            this.I = liVar;
        }
    }

    public d(List<WorkingModeItem> list, boolean z10) {
        this.f71936b = list;
        this.f71935a = z10;
    }

    private void g(View view, WorkingModeItem workingModeItem) {
        if (!this.f71935a) {
            for (WorkingModeItem next : this.f71936b) {
                next.v(false);
                if (next.equals(workingModeItem)) {
                    next.v(true);
                }
            }
            notifyDataSetChanged();
        }
        View.OnClickListener onClickListener = this.f71937c;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(WorkingModeItem workingModeItem, View view) {
        if (this.f71938d == null) {
            this.f71938d = new c();
        }
        if (!this.f71938d.b(sb.d.b("com/tplink/tpm5/component/more/workingmode/adapter/WorkingModeAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            g(view, workingModeItem);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(WorkingModeItem workingModeItem, View view) {
        if (this.f71938d == null) {
            this.f71938d = new c();
        }
        if (!this.f71938d.b(sb.d.b("com/tplink/tpm5/component/more/workingmode/adapter/WorkingModeAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            g(view, workingModeItem);
        }
    }

    public int getItemCount() {
        List<WorkingModeItem> list = this.f71936b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        String str;
        View.OnClickListener onClickListener;
        View view;
        Context context = aVar.f13134a.getContext();
        WorkingModeItem workingModeItem = this.f71936b.get(i10);
        TPSingleLineItemView tPSingleLineItemView = aVar.I.f83514b;
        if (i10 != 0) {
            str = workingModeItem.k();
        } else {
            str = context.getString(R.string.common_brackets_placeholder_format, new Object[]{workingModeItem.k(), context.getString(R.string.telephony_voice_mail_setting_default)});
        }
        tPSingleLineItemView.setTitleText(str);
        aVar.I.f83516d.setText(workingModeItem.i());
        aVar.I.f83515c.setImageResource(workingModeItem.f());
        aVar.I.f83514b.setClickable(false);
        aVar.I.f83514b.getActionRadio().setClickable(false);
        aVar.I.f83514b.getActionRadio().setChecked(workingModeItem.m());
        if (g.q(aVar.f13134a.getContext())) {
            aVar.I.f83514b.setTag(workingModeItem);
            view = aVar.I.f83514b;
            onClickListener = new b(this, workingModeItem);
        } else {
            aVar.f13134a.setTag(workingModeItem);
            view = aVar.f13134a;
            onClickListener = new c(this, workingModeItem);
        }
        view.setOnClickListener(onClickListener);
    }

    @NonNull
    /* renamed from: k */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(li.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void l(View.OnClickListener onClickListener) {
        this.f71937c = onClickListener;
    }
}
