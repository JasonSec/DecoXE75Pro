package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class is implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82755a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f82756b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f82757c;

    private is(@NonNull NestedScrollView nestedScrollView, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f82755a = nestedScrollView;
        this.f82756b = tPBlankView;
        this.f82757c = recyclerView;
    }

    @NonNull
    public static is a(@NonNull View view) {
        int i10 = R.id.empty_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.empty_bv);
        if (tPBlankView != null) {
            i10 = R.id.save_result_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.save_result_rv);
            if (recyclerView != null) {
                return new is((NestedScrollView) view, tPBlankView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static is c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static is d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_saved_locations, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82755a;
    }
}
