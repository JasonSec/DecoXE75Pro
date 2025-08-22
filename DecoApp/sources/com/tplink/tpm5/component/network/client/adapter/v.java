package com.tplink.tpm5.component.network.client.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.df;
import sb.c;
import sb.d;

public class v extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f72382a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f72383b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f72384c;

    /* renamed from: d  reason: collision with root package name */
    private c f72385d;

    static class a extends RecyclerView.a0 {
        df I;

        a(@NonNull df dfVar) {
            super(dfVar.getRoot());
            this.I = dfVar;
        }
    }

    public v(boolean z10, boolean z11) {
        this.f72382a = z10;
        this.f72383b = z11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        View.OnClickListener onClickListener;
        if (this.f72385d == null) {
            this.f72385d = new c();
        }
        if (!this.f72385d.b(d.b("com/tplink/tpm5/component/network/client/adapter/ClientEmptyAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (onClickListener = this.f72384c) != null) {
            onClickListener.onClick(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TPBlankView tPBlankView;
        int i11;
        ExtensionsKt.g0(aVar, !this.f72382a);
        if (!this.f72382a) {
            if (this.f72383b) {
                aVar.I.getRoot().setBlankLabel((int) R.string.no_allow_clients_tip);
                aVar.I.getRoot().setBlankActionText((int) R.string.add_clients_to_allow_list);
                tPBlankView = aVar.I.getRoot();
                i11 = R.mipmap.mp_ill_list_empty;
            } else {
                aVar.I.getRoot().setBlankLabel((int) R.string.no_block_clients_tip);
                aVar.I.getRoot().setBlankActionText((int) R.string.add_clients_to_block_list);
                tPBlankView = aVar.I.getRoot();
                i11 = R.mipmap.mp_ill_list_client_empty;
            }
            tPBlankView.setBlankImage(i11);
        }
        aVar.I.getRoot().setBlankActionClickListener(new u(this));
    }

    public int getItemCount() {
        return 1;
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(df.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void i(boolean z10) {
        this.f72383b = z10;
    }

    public void j(boolean z10) {
        this.f72382a = z10;
    }

    public void k(View.OnClickListener onClickListener) {
        this.f72384c = onClickListener;
    }
}
