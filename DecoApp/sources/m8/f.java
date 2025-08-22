package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.report.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48698a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48699b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FrameLayout f48700c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f48701d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final FrameLayout f48702e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final FrameLayout f48703f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FrameLayout f48704g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPBlankView f48705h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f48706i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f48707j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48708k;

    private f(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull FrameLayout frameLayout4, @NonNull FrameLayout frameLayout5, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView) {
        this.f48698a = nestedScrollView;
        this.f48699b = button;
        this.f48700c = frameLayout;
        this.f48701d = frameLayout2;
        this.f48702e = frameLayout3;
        this.f48703f = frameLayout4;
        this.f48704g = frameLayout5;
        this.f48705h = tPBlankView;
        this.f48706i = tPConstraintCardView;
        this.f48707j = tPConstraintCardView2;
        this.f48708k = textView;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.e.btn_show_more;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.e.fragment_example_parent_control;
            FrameLayout frameLayout = (FrameLayout) d.a(view, i10);
            if (frameLayout != null) {
                i10 = c.e.fragment_example_security;
                FrameLayout frameLayout2 = (FrameLayout) d.a(view, i10);
                if (frameLayout2 != null) {
                    i10 = c.e.fragment_parent_control;
                    FrameLayout frameLayout3 = (FrameLayout) d.a(view, i10);
                    if (frameLayout3 != null) {
                        i10 = c.e.fragment_protection;
                        FrameLayout frameLayout4 = (FrameLayout) d.a(view, i10);
                        if (frameLayout4 != null) {
                            i10 = c.e.fragment_smart;
                            FrameLayout frameLayout5 = (FrameLayout) d.a(view, i10);
                            if (frameLayout5 != null) {
                                i10 = c.e.layout_report_empty;
                                TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                                if (tPBlankView != null) {
                                    i10 = c.e.rating_container;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                                    if (tPConstraintCardView != null) {
                                        i10 = c.e.subscribe_tip_card;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = c.e.subscribe_tip_tv;
                                            TextView textView = (TextView) d.a(view, i10);
                                            if (textView != null) {
                                                return new f((NestedScrollView) view, button, frameLayout, frameLayout2, frameLayout3, frameLayout4, frameLayout5, tPBlankView, tPConstraintCardView, tPConstraintCardView2, textView);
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
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.fragment_home_care_report_subscribe, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48698a;
    }
}
