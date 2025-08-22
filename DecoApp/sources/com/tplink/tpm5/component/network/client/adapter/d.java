package com.tplink.tpm5.component.network.client.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import gk.ue;
import sb.c;

public class d extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f72231a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f72232b;

    /* renamed from: c  reason: collision with root package name */
    private c f72233c;

    static class a extends RecyclerView.a0 {
        ue I;

        a(ue ueVar) {
            super(ueVar.getRoot());
            this.I = ueVar;
        }
    }

    public d(boolean z10) {
        this.f72231a = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(a aVar, View view) {
        View.OnClickListener onClickListener;
        if (this.f72233c == null) {
            this.f72233c = new c();
        }
        if (!this.f72233c.b(sb.d.b("com/tplink/tpm5/component/network/client/adapter/ClientAccessItemAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f72232b) != null) {
            onClickListener.onClick(aVar.I.f85716b);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        aVar.I.f85717c.getTitle().setTextSize(14.0f);
        aVar.I.f85717c.getContent().setTextSize(17.0f);
        if (this.f72231a) {
            tPTwoLineItemView = aVar.I.f85717c;
            i11 = R.string.wifi_access_control_allow_list_mode;
        } else {
            tPTwoLineItemView = aVar.I.f85717c;
            i11 = R.string.wifi_access_control_block_list_mode;
        }
        tPTwoLineItemView.setContentText(i11);
        aVar.I.f85717c.setOnClickListener(new c(this, aVar));
    }

    public int getItemCount() {
        return 1;
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        ue d10 = ue.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        d10.f85717c.getTitle().setTextSize(14.0f);
        d10.f85717c.getContent().setTextSize(17.0f);
        return new a(d10);
    }

    public void i(boolean z10) {
        this.f72231a = z10;
    }

    public void j(View.OnClickListener onClickListener) {
        this.f72232b = onClickListener;
    }
}
