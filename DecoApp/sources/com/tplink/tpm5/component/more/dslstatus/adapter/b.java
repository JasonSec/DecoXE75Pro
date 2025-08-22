package com.tplink.tpm5.component.more.dslstatus.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import gk.tf;
import java.util.ArrayList;
import java.util.List;

public class b extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f62654b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f62655c = 1;

    /* renamed from: a  reason: collision with root package name */
    private List<xg.a> f62656a = new ArrayList();

    static class a extends RecyclerView.a0 {
        tf I;

        public a(tf tfVar) {
            super(tfVar.getRoot());
            this.I = tfVar;
        }
    }

    public void e(List<xg.a> list) {
        this.f62656a.clear();
        if (list != null) {
            this.f62656a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f62656a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return TextUtils.isEmpty(this.f62656a.get(i10).a()) ? 1 : 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: int} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v2 */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.a0 r6, int r7) {
        /*
            r5 = this;
            java.util.List<xg.a> r0 = r5.f62656a
            java.lang.Object r0 = r0.get(r7)
            xg.a r0 = (xg.a) r0
            boolean r1 = r6 instanceof com.tplink.tpm5.component.more.dslstatus.adapter.b.a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0042
            com.tplink.tpm5.component.more.dslstatus.adapter.b$a r6 = (com.tplink.tpm5.component.more.dslstatus.adapter.b.a) r6
            gk.tf r1 = r6.I
            com.tplink.design.divider.MaterialDivider r1 = r1.f85497c
            int r4 = r5.getItemCount()
            int r4 = r4 - r3
            if (r7 != r4) goto L_0x001d
            r2 = 8
        L_0x001d:
            r1.setVisibility(r2)
            gk.tf r7 = r6.I
            android.widget.TextView r7 = r7.f85498d
            int r1 = r0.c()
            r7.setText(r1)
            gk.tf r7 = r6.I
            android.widget.TextView r7 = r7.f85499e
            java.lang.String r1 = r0.d()
            r7.setText(r1)
            gk.tf r6 = r6.I
            android.widget.TextView r6 = r6.f85496b
            java.lang.String r7 = r0.b()
            r6.setText(r7)
            goto L_0x0069
        L_0x0042:
            com.tplink.design.list.e r6 = (com.tplink.design.list.e) r6
            com.tplink.design.list.TPTwoLineItemView r1 = r6.T()
            int r4 = r5.getItemCount()
            int r4 = r4 - r3
            if (r7 == r4) goto L_0x0050
            r2 = r3
        L_0x0050:
            r1.K(r2)
            com.tplink.design.list.TPTwoLineItemView r7 = r6.T()
            int r1 = r0.c()
            r7.setTitleText((int) r1)
            com.tplink.design.list.TPTwoLineItemView r6 = r6.T()
            java.lang.String r7 = r0.a()
            r6.setContentText((java.lang.String) r7)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.dslstatus.adapter.b.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new a(tf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : e.S(viewGroup);
    }
}
