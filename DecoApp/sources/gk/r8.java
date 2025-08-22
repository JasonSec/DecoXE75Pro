package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84954a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f84955b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84956c;

    private r8(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f84954a = linearLayout;
        this.f84955b = recyclerView;
        this.f84956c = textView;
    }

    @NonNull
    public static r8 a(@NonNull View view) {
        int i10 = R.id.cell_lock_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.cell_lock_rv);
        if (recyclerView != null) {
            i10 = R.id.list_sheet_title_tv;
            TextView textView = (TextView) d.a(view, R.id.list_sheet_title_tv);
            if (textView != null) {
                return new r8((LinearLayout) view, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_cell_lock_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84954a;
    }
}
