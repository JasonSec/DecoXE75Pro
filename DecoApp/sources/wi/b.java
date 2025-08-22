package wi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import java.util.List;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f87480a;

    /* renamed from: b  reason: collision with root package name */
    private int f87481b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f87482c;

    /* renamed from: d  reason: collision with root package name */
    private Context f87483d;

    public b(List<Integer> list, int i10) {
        this.f87480a = list;
        this.f87481b = i10;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f87480a.get(i10) + this.f87483d.getString(R.string.home_care_antivirus_times_second);
        boolean z10 = true;
        cVar.T().K(i10 != this.f87480a.size() - 1);
        cVar.T().getActionRadio().setClickable(false);
        cVar.T().getTitle().setText(str);
        TPSingleLineItemView T = cVar.T();
        if (this.f87481b != this.f87480a.get(i10).intValue()) {
            z10 = false;
        }
        T.setActionChecked(z10);
        cVar.f13134a.setTag(this.f87480a.get(i10));
        cVar.f13134a.setOnClickListener(this.f87482c);
    }

    @NonNull
    /* renamed from: f */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        this.f87483d = viewGroup.getContext();
        return S;
    }

    public void g(View.OnClickListener onClickListener) {
        this.f87482c = onClickListener;
    }

    public int getItemCount() {
        List<Integer> list = this.f87480a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void h(int i10) {
        this.f87481b = i10;
        notifyDataSetChanged();
    }
}
