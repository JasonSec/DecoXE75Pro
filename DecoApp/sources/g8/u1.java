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
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class u1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47650a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47651b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f47652c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f47653d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f47654e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47655f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f47656g;

    private u1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull ImageView imageView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f47650a = constraintLayout;
        this.f47651b = textView;
        this.f47652c = button;
        this.f47653d = imageView;
        this.f47654e = nestedScrollView;
        this.f47655f = textView2;
        this.f47656g = tPTextView;
    }

    @NonNull
    public static u1 a(@NonNull View view) {
        int i10 = c.d.first_tips_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.next_btn;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.d.pag_view;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.d.scroll_view;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                    if (nestedScrollView != null) {
                        i10 = c.d.second_tips_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.d.title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, i10);
                            if (tPTextView != null) {
                                return new u1((ConstraintLayout) view, textView, button, imageView, nestedScrollView, textView2, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_family_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47650a;
    }
}
