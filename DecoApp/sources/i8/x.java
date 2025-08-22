package i8;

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
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48187a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f48188b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f48189c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f48190d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48191e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final NestedScrollView f48192f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f48193g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48194h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f48195i;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f48187a = constraintLayout;
        this.f48188b = tPUnderlineButton;
        this.f48189c = constraintLayout2;
        this.f48190d = imageView;
        this.f48191e = textView;
        this.f48192f = nestedScrollView;
        this.f48193g = button;
        this.f48194h = textView2;
        this.f48195i = tPTextView;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = c.C0331c.copy_tv;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
        if (tPUnderlineButton != null) {
            i10 = c.C0331c.create_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
            if (constraintLayout != null) {
                i10 = c.C0331c.divider;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0331c.link_tv;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.C0331c.scroll_view;
                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                        if (nestedScrollView != null) {
                            i10 = c.C0331c.share_btn;
                            Button button = (Button) d.a(view, i10);
                            if (button != null) {
                                i10 = c.C0331c.share_content_tv;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    i10 = c.C0331c.share_title_tv;
                                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                    if (tPTextView != null) {
                                        return new x((ConstraintLayout) view, tPUnderlineButton, constraintLayout, imageView, textView, nestedScrollView, button, textView2, tPTextView);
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
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_kid_shield_share_link, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48187a;
    }
}
