package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class n1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47451a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f47452b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f47453c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f47454d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f47455e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f47456f;

    private n1(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPBlankView tPBlankView, @NonNull NestedScrollView nestedScrollView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView) {
        this.f47451a = constraintLayout;
        this.f47452b = tPSingleLineItemView;
        this.f47453c = tPBlankView;
        this.f47454d = nestedScrollView;
        this.f47455e = materialCardView;
        this.f47456f = recyclerView;
    }

    @NonNull
    public static n1 a(@NonNull View view) {
        int i10 = c.d.add_website_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.d.blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.d.list_scroll_view;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                if (nestedScrollView != null) {
                    i10 = c.d.text_file_cv;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                    if (materialCardView != null) {
                        i10 = c.d.web_list;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            return new n1((ConstraintLayout) view, tPSingleLineItemView, tPBlankView, nestedScrollView, materialCardView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_dpi_allowed_websites, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47451a;
    }
}
