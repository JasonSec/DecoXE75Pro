package com.tplink.tpm5.component.more.firewall_ipv6.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.mf;
import java.util.List;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private Context f62769a;

    /* renamed from: b  reason: collision with root package name */
    private List<eh.a> f62770b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f62771c;

    static class a extends RecyclerView.a0 {
        mf I;

        a(mf mfVar) {
            super(mfVar.getRoot());
            this.I = mfVar;
        }
    }

    public b(Context context, List<eh.a> list) {
        this.f62769a = context;
        this.f62770b = list;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void f(a aVar, CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10 && z11) {
            aVar.I.getRoot().performClick();
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        eh.a aVar2 = this.f62770b.get(i10);
        aVar.f13134a.setTag(aVar2);
        aVar.I.getRoot().setActionCheckedChangeListener(new a(aVar));
        aVar.I.getRoot().setActionChecked(aVar2.c());
        String str = null;
        aVar.I.getRoot().setStartIcon(com.tplink.tpm5.util.extensions.b.q(aVar2.a() != null ? aVar2.a().getClientType() : null));
        aVar.I.getRoot().getStartIcon().setImportantForAccessibility(2);
        aVar.I.getRoot().getTitle().setText(aVar2.a() != null ? com.tplink.tpm5.util.extensions.b.n(new ClientBean(aVar2.a().getName(), aVar2.a().getClientType()), aVar.I.getRoot().getContext()) : null);
        if (aVar2.a() != null) {
            str = aVar2.a().getIp();
        }
        String string = str != null ? this.f62769a.getString(R.string.device_detail_ip_format, new Object[]{str}) : "";
        aVar.I.getRoot().getContent().setMaxLines(Integer.MAX_VALUE);
        aVar.I.getRoot().setContentText(string);
        ExtensionsKt.U(aVar, i10, getItemCount(), 0);
        aVar.I.getRoot().setOnClickListener(this.f62771c);
    }

    public int getItemCount() {
        List<eh.a> list = this.f62770b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        mf d10 = mf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        d10.getRoot().getActionRadio().setClickable(false);
        return new a(d10);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f62771c = onClickListener;
    }
}
