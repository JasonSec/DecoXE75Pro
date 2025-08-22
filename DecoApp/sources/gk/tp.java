package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85543a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85544b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85545c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f85546d;

    private tp(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout) {
        this.f85543a = nestedScrollView;
        this.f85544b = recyclerView;
        this.f85545c = textView;
        this.f85546d = constraintLayout;
    }

    @NonNull
    public static tp a(@NonNull View view) {
        int i10 = R.id.manage_permission_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.manage_permission_list);
        if (recyclerView != null) {
            i10 = R.id.manager_permission_subTitle;
            TextView textView = (TextView) d.a(view, R.id.manager_permission_subTitle);
            if (textView != null) {
                i10 = R.id.root;
                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.root);
                if (constraintLayout != null) {
                    return new tp((NestedScrollView) view, recyclerView, textView, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_manager_permission, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85543a;
    }
}
