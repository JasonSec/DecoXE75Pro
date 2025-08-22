package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83808a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83809b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83810c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83811d;

    private mt(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f83808a = constraintLayout;
        this.f83809b = recyclerView;
        this.f83810c = textView;
        this.f83811d = tPConstraintCardView;
    }

    @NonNull
    public static mt a(@NonNull View view) {
        int i10 = R.id.operation_time_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.operation_time_rv);
        if (recyclerView != null) {
            i10 = R.id.operation_time_tv;
            TextView textView = (TextView) d.a(view, R.id.operation_time_tv);
            if (textView != null) {
                i10 = R.id.recycler_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.recycler_card);
                if (tPConstraintCardView != null) {
                    return new mt((ConstraintLayout) view, recyclerView, textView, tPConstraintCardView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static mt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_voip_operation_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83808a;
    }
}
