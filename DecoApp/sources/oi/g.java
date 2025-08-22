package oi;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;
import sb.d;

public class g extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private List<Integer> f67527a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f67528b;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f67529c;

    public g(List<Integer> list, Integer num) {
        this.f67527a = list;
        this.f67528b = num;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(Integer num, View view) {
        if (this.f67529c == null) {
            this.f67529c = new sb.c();
        }
        if (!this.f67529c.b(d.b("com/tplink/tpm5/component/more/vlan/adapter/VlanCommonAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f67528b = num;
            notifyDataSetChanged();
        }
    }

    public Integer f() {
        return this.f67528b;
    }

    public int getItemCount() {
        List<Integer> list = this.f67527a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        Integer num = this.f67527a.get(i10);
        cVar.T().getTitle().setText(num.intValue());
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setActionChecked(num.equals(this.f67528b));
        cVar.T().setTag(num);
        cVar.T().setOnClickListener(new f(this, num));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }
}
