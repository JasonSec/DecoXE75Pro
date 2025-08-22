package ti;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import java.util.List;

public class e extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ContactBean> f87396a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f87397b;

    public e(List<ContactBean> list) {
        this.f87396a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        ContactBean contactBean = this.f87396a.get(i10);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == this.f87396a.size() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().getTitle().setText(contactBean.getFirstName());
        cVar.T().setTag(contactBean);
        cVar.T().setOnClickListener(this.f87397b);
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f87397b = onClickListener;
    }

    public int getItemCount() {
        List<ContactBean> list = this.f87396a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(List<ContactBean> list) {
        this.f87396a.clear();
        this.f87396a.addAll(list);
        notifyDataSetChanged();
    }
}
