package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class in implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82730a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82731b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82732c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f82733d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82734e;

    private in(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f82730a = nestedScrollView;
        this.f82731b = button;
        this.f82732c = tPConstraintCardView;
        this.f82733d = recyclerView;
        this.f82734e = textView;
    }

    @NonNull
    public static in a(@NonNull View view) {
        int i10 = R.id.client_sort_confirm_btn;
        Button button = (Button) d.a(view, R.id.client_sort_confirm_btn);
        if (button != null) {
            i10 = R.id.client_sort_type_ccv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_sort_type_ccv);
            if (tPConstraintCardView != null) {
                i10 = R.id.client_sort_type_recycle_view;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_sort_type_recycle_view);
                if (recyclerView != null) {
                    i10 = R.id.client_sort_type_title;
                    TextView textView = (TextView) d.a(view, R.id.client_sort_type_title);
                    if (textView != null) {
                        return new in((NestedScrollView) view, button, tPConstraintCardView, recyclerView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static in c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static in d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_sort_type, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82730a;
    }
}
