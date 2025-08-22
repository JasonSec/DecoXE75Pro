package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48118a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48119b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final NestedScrollView f48120c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48121d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f48122e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48123f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FragmentContainerView f48124g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f48125h;

    private r(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPTextView tPTextView) {
        this.f48118a = constraintLayout;
        this.f48119b = textView;
        this.f48120c = nestedScrollView;
        this.f48121d = textView2;
        this.f48122e = tPConstraintCardView;
        this.f48123f = textView3;
        this.f48124g = fragmentContainerView;
        this.f48125h = tPTextView;
    }

    @NonNull
    public static r a(@NonNull View view) {
        int i10 = c.C0331c.address_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0331c.bottom_sheet;
            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
            if (nestedScrollView != null) {
                i10 = c.C0331c.device_name_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0331c.location_map_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.C0331c.location_time_1_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.C0331c.map_fragment;
                            FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, i10);
                            if (fragmentContainerView != null) {
                                i10 = c.C0331c.title_tv;
                                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                if (tPTextView != null) {
                                    return new r((ConstraintLayout) view, textView, nestedScrollView, textView2, tPConstraintCardView, textView3, fragmentContainerView, tPTextView);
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
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_history_location, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48118a;
    }
}
