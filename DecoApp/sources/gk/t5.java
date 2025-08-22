package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class t5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85435a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85436b;

    private t5(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView) {
        this.f85435a = linearLayout;
        this.f85436b = recyclerView;
    }

    @NonNull
    public static t5 a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.recycle_view);
        if (recyclerView != null) {
            return new t5((LinearLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.recycle_view)));
    }

    @NonNull
    public static t5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_repeat_automation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85435a;
    }
}
