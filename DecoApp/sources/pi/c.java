package pi;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.NumberBean;
import java.util.List;
import sb.d;

public class c extends RecyclerView.Adapter<com.tplink.design.list.c> {

    /* renamed from: a  reason: collision with root package name */
    private List<NumberBean> f87268a;

    /* renamed from: b  reason: collision with root package name */
    private a f87269b;

    /* renamed from: c  reason: collision with root package name */
    private sb.c f87270c;

    public interface a extends View.OnClickListener, View.OnLongClickListener {
    }

    public c(List<NumberBean> list) {
        this.f87268a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        a aVar;
        if (this.f87270c == null) {
            this.f87270c = new sb.c();
        }
        if (!this.f87270c.b(d.b("com/tplink/tpm5/component/more/voip/callblocking/adapter/SpecifyNumberAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (aVar = this.f87269b) != null) {
            aVar.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean h(View view) {
        a aVar = this.f87269b;
        if (aVar == null) {
            return true;
        }
        aVar.onLongClick(view);
        return true;
    }

    public int getItemCount() {
        List<NumberBean> list = this.f87268a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull com.tplink.design.list.c cVar, int i10) {
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (this.f87268a.size() - 1 == i10) {
            z10 = false;
        }
        T.K(z10);
        NumberBean numberBean = this.f87268a.get(i10);
        cVar.T().getTitle().setText(numberBean.getNumber());
        cVar.f13134a.setTag(numberBean);
        cVar.f13134a.setOnClickListener(new a(this));
        cVar.f13134a.setOnLongClickListener(new b(this));
    }

    @NonNull
    /* renamed from: j */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    public void k(List<NumberBean> list) {
        this.f87268a = list;
        notifyDataSetChanged();
    }

    public void l(a aVar) {
        this.f87269b = aVar;
    }
}
