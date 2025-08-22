package lh;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;

public class a extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f67281a = null;

    /* renamed from: b  reason: collision with root package name */
    private final List<CharSequence> f67282b;

    /* renamed from: c  reason: collision with root package name */
    private int f67283c = -1;

    public a(List<CharSequence> list) {
        this.f67282b = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        cVar.T().getTitle().setText(this.f67282b.get(i10).toString());
        boolean z10 = false;
        cVar.T().K(i10 + 1 < getItemCount());
        TPSingleLineItemView T = cVar.T();
        if (i10 == this.f67283c) {
            z10 = true;
        }
        T.setActionChecked(z10);
        cVar.T().setTag(Integer.valueOf(i10));
        cVar.T().setOnClickListener(this.f67281a);
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        S.T().getActionRadio().setClickable(false);
        return S;
    }

    public void g(int i10) {
        this.f67283c = i10;
        notifyItemRangeChanged(0, getItemCount());
    }

    public int getItemCount() {
        List<CharSequence> list = this.f67282b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(View.OnClickListener onClickListener) {
        this.f67281a = onClickListener;
    }
}
