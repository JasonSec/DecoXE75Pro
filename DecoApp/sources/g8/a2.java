package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class a2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47133a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47134b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f47135c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f47136d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47137e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f47138f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f47139g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final NestedScrollView f47140h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f47141i;

    private a2(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView2, @NonNull NestedScrollView nestedScrollView, @NonNull TPTextView tPTextView) {
        this.f47133a = constraintLayout;
        this.f47134b = textView;
        this.f47135c = tPConstraintCardView;
        this.f47136d = imageView;
        this.f47137e = textView2;
        this.f47138f = button;
        this.f47139g = imageView2;
        this.f47140h = nestedScrollView;
        this.f47141i = tPTextView;
    }

    @NonNull
    public static a2 a(@NonNull View view) {
        int i10 = c.d.random_mac_guide_action;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.random_mac_guide_action_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.d.random_mac_guide_action_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.d.random_mac_guide_content;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.d.random_mac_guide_done;
                        Button button = (Button) d.a(view, i10);
                        if (button != null) {
                            i10 = c.d.random_mac_guide_iv;
                            ImageView imageView2 = (ImageView) d.a(view, i10);
                            if (imageView2 != null) {
                                i10 = c.d.random_mac_guide_scroll_view;
                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                                if (nestedScrollView != null) {
                                    i10 = c.d.random_mac_guide_tittle;
                                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                    if (tPTextView != null) {
                                        return new a2((ConstraintLayout) view, textView, tPConstraintCardView, imageView, textView2, button, imageView2, nestedScrollView, tPTextView);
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
    public static a2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_random_mac_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47133a;
    }
}
