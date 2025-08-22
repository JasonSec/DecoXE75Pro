package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class os implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84267a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f84268b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f84269c;

    private os(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f84267a = linearLayout;
        this.f84268b = tPBlankView;
        this.f84269c = recyclerView;
    }

    @NonNull
    public static os a(@NonNull View view) {
        int i10 = R.id.history_empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.history_empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.speed_test_result_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.speed_test_result_list_rv);
            if (recyclerView != null) {
                return new os((LinearLayout) view, tPBlankView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static os c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static os d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_speed_test_log, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84267a;
    }
}
