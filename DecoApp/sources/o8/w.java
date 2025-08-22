package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49452a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f49453b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f49454c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f49455d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f49456e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f49457f;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPBlankView tPBlankView, @NonNull NestedScrollView nestedScrollView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView) {
        this.f49452a = constraintLayout;
        this.f49453b = tPSingleLineItemView;
        this.f49454c = tPBlankView;
        this.f49455d = nestedScrollView;
        this.f49456e = materialCardView;
        this.f49457f = recyclerView;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.C0341c.add_website_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.C0341c.blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.C0341c.list_scroll_view;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                if (nestedScrollView != null) {
                    i10 = c.C0341c.text_file_cv;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                    if (materialCardView != null) {
                        i10 = c.C0341c.web_list;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            return new w((ConstraintLayout) view, tPSingleLineItemView, tPBlankView, nestedScrollView, materialCardView, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_security_allowed_websites, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49452a;
    }
}
