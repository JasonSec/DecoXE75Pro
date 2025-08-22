package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48071a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48072b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f48073c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48074d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48075e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f48076f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48077g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48078h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final FragmentContainerView f48079i;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull FragmentContainerView fragmentContainerView) {
        this.f48071a = constraintLayout;
        this.f48072b = textView;
        this.f48073c = constraintLayout2;
        this.f48074d = tPIndeterminateProgressButton;
        this.f48075e = textView2;
        this.f48076f = imageView;
        this.f48077g = textView3;
        this.f48078h = textView4;
        this.f48079i = fragmentContainerView;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = c.C0331c.address_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0331c.bottom_sheet;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
            if (constraintLayout != null) {
                i10 = c.C0331c.btn_locate;
                TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                if (tPIndeterminateProgressButton != null) {
                    i10 = c.C0331c.device_name_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0331c.error_iv;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            i10 = c.C0331c.location_history_tv;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.C0331c.location_time_1_tv;
                                TextView textView4 = (TextView) d.a(view, i10);
                                if (textView4 != null) {
                                    i10 = c.C0331c.map_fragment;
                                    FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, i10);
                                    if (fragmentContainerView != null) {
                                        return new k((ConstraintLayout) view, textView, constraintLayout, tPIndeterminateProgressButton, textView2, imageView, textView3, textView4, fragmentContainerView);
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
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_location_map, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48071a;
    }
}
