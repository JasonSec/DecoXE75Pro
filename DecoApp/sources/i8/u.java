package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48147a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48148b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f48149c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48150d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f48151e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48152f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48153g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48154h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48155i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextView f48156j;

    private u(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView5, @NonNull TPTextView tPTextView) {
        this.f48147a = nestedScrollView;
        this.f48148b = textView;
        this.f48149c = tPConstraintCardView;
        this.f48150d = textView2;
        this.f48151e = imageView;
        this.f48152f = textView3;
        this.f48153g = textView4;
        this.f48154h = tPIndeterminateProgressButton;
        this.f48155i = textView5;
        this.f48156j = tPTextView;
    }

    @NonNull
    public static u a(@NonNull View view) {
        int i10 = c.C0331c.delete_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0331c.device_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.C0331c.device_info_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0331c.device_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.C0331c.device_name_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.C0331c.note_tv;
                            TextView textView4 = (TextView) d.a(view, i10);
                            if (textView4 != null) {
                                i10 = c.C0331c.setup_complete_btn;
                                TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                                if (tPIndeterminateProgressButton != null) {
                                    i10 = c.C0331c.start_over_note_tv;
                                    TextView textView5 = (TextView) d.a(view, i10);
                                    if (textView5 != null) {
                                        i10 = c.C0331c.title_tv;
                                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                        if (tPTextView != null) {
                                            return new u((NestedScrollView) view, textView, tPConstraintCardView, textView2, imageView, textView3, textView4, tPIndeterminateProgressButton, textView5, tPTextView);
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
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_kid_shield_continue_setup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48147a;
    }
}
