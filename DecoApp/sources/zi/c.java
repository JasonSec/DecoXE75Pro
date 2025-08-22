package zi;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import java.util.Collections;
import java.util.List;
import kotlin.d1;

public class c extends RecyclerView.Adapter<com.tplink.design.list.c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ContactBean> f87548a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f87549b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f87550c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f87551d;

    public c(List<ContactBean> list) {
        this.f87548a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 g(com.tplink.design.list.c cVar) {
        View.OnClickListener onClickListener = this.f87551d;
        if (onClickListener == null) {
            return null;
        }
        onClickListener.onClick(cVar.T());
        return null;
    }

    public int getItemCount() {
        List<ContactBean> list = this.f87548a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull com.tplink.design.list.c cVar, int i10) {
        ContactBean contactBean = this.f87548a.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f87548a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText(contactBean.getFirstName());
        cVar.T().setTag(contactBean);
        cVar.T().setOnClickListener(this.f87549b);
        cVar.T().setOnLongClickListener(this.f87550c);
        g.g(cVar.T()).q(R.string.common_delete, cVar.T().getRootView().getContext().getString(R.string.common_delete), new b(this, cVar));
    }

    @NonNull
    /* renamed from: j */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    public void k(View.OnLongClickListener onLongClickListener) {
        this.f87550c = onLongClickListener;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f87551d = onClickListener;
    }

    public void m(View.OnClickListener onClickListener) {
        this.f87549b = onClickListener;
    }

    public void n(List<ContactBean> list) {
        this.f87548a.clear();
        this.f87548a.addAll(list);
        Collections.sort(this.f87548a, new a());
        notifyDataSetChanged();
    }
}
