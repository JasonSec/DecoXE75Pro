package ii;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import sb.d;

public class b extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private int f67050a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f67051b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f67052c;

    /* renamed from: d  reason: collision with root package name */
    private sb.c f67053d;

    private String f(Context context, int i10) {
        if (i10 <= 0) {
            return context.getString(R.string.advanced_ipv6_address_type_auto);
        }
        if (i10 < 1000) {
            return context.getString(R.string.negotiation_speed_full_duplex, new Object[]{context.getString(R.string.common_unit_mbps, new Object[]{Integer.toString(i10)})});
        }
        return context.getString(R.string.negotiation_speed_full_duplex, new Object[]{context.getString(R.string.common_unit_gbps, new Object[]{new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format(((double) i10) / 1000.0d)})});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(int i10, View view) {
        if (this.f67053d == null) {
            this.f67053d = new sb.c();
        }
        if (!this.f67053d.b(d.b("com/tplink/tpm5/component/more/speednegotiation/adapter/SpeedNegotiationAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f67050a = i10;
            View.OnClickListener onClickListener = this.f67052c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f67051b.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        int intValue = this.f67051b.get(i10).intValue();
        cVar.T().setTitleText(f(cVar.T().getContext(), intValue));
        boolean z10 = true;
        cVar.T().K(i10 + 1 != getItemCount());
        cVar.T().getActionRadio().setClickable(false);
        TPSingleLineItemView T = cVar.T();
        if (intValue != this.f67050a) {
            z10 = false;
        }
        T.setActionChecked(z10);
        cVar.T().setTag(Integer.valueOf(intValue));
        cVar.T().setOnClickListener(new a(this, intValue));
    }

    @NonNull
    /* renamed from: i */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c S = c.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void j(View.OnClickListener onClickListener) {
        this.f67052c = onClickListener;
    }

    public void k(int i10, List<Integer> list) {
        this.f67050a = i10;
        if (list != null) {
            this.f67051b.clear();
            this.f67051b.add(0);
            this.f67051b.addAll(list);
        }
        notifyDataSetChanged();
    }
}
