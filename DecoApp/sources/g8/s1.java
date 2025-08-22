package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class s1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47596a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f47597b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47598c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f47599d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f47600e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f47601f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f47602g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f47603h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f47604i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f47605j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f47606k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final MaterialCardView f47607l;

    private s1(@NonNull NestedScrollView nestedScrollView, @NonNull View view, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull MaterialCardView materialCardView2) {
        this.f47596a = nestedScrollView;
        this.f47597b = view;
        this.f47598c = tPSingleLineItemView;
        this.f47599d = materialCardView;
        this.f47600e = tPSingleLineItemView2;
        this.f47601f = tPSingleLineItemView3;
        this.f47602g = recyclerView;
        this.f47603h = tPSingleLineItemView4;
        this.f47604i = tPConstraintCardView;
        this.f47605j = textView;
        this.f47606k = tPTextView;
        this.f47607l = materialCardView2;
    }

    @NonNull
    public static s1 a(@NonNull View view) {
        int i10 = c.d.anchor_view;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.d.item_weekday_set;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.d.limit_cv;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                if (materialCardView != null) {
                    i10 = c.d.time_limit_custom_item;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView2 != null) {
                        i10 = c.d.time_limit_every_day_item;
                        TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView3 != null) {
                            i10 = c.d.time_limit_rv;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                            if (recyclerView != null) {
                                i10 = c.d.time_limit_weekday_item;
                                TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, i10);
                                if (tPSingleLineItemView4 != null) {
                                    i10 = c.d.time_mode_cv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                                    if (tPConstraintCardView != null) {
                                        i10 = c.d.upgrade_content_tv;
                                        TextView textView = (TextView) d.a(view, i10);
                                        if (textView != null) {
                                            i10 = c.d.upgrade_tv;
                                            TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                            if (tPTextView != null) {
                                                i10 = c.d.weekday_set_cv;
                                                MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, i10);
                                                if (materialCardView2 != null) {
                                                    return new s1((NestedScrollView) view, a10, tPSingleLineItemView, materialCardView, tPSingleLineItemView2, tPSingleLineItemView3, recyclerView, tPSingleLineItemView4, tPConstraintCardView, textView, tPTextView, materialCardView2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_dpi_time_limits, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47596a;
    }
}
