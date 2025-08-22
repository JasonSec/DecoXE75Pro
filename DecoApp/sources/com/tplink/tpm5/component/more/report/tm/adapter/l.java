package com.tplink.tpm5.component.more.report.tm.adapter;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import b7.a;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;

public class l extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientSampleModel> f64490a;

    public l(List<ClientSampleModel> list) {
        this.f64490a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        ClientSampleModel clientSampleModel = this.f64490a.get(i10);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 == this.f64490a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        ExtensionsKt.h0(clientSampleModel, a.d(clientSampleModel.c0(), clientSampleModel.X()), eVar.T());
        if (Boolean.TRUE.equals(clientSampleModel.H())) {
            eVar.T().setLabelText((int) R.string.common_me);
        } else {
            eVar.T().setLabelText((String) null);
        }
        String string = TextUtils.isEmpty(clientSampleModel.V()) ? eVar.T().getContext().getString(R.string.common_unknown) : clientSampleModel.V();
        eVar.T().setTitleText(string);
        eVar.T().setContentText(clientSampleModel.T());
        g.g(eVar.T()).r(new k(string, eVar));
    }

    public int getItemCount() {
        List<ClientSampleModel> list = this.f64490a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }
}
