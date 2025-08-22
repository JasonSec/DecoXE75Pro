package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import t1.c;
import t1.d;

public final class w1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47702a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f47703b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47704c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47705d;

    private w1(@NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f47702a = nestedScrollView;
        this.f47703b = imageView;
        this.f47704c = textView;
        this.f47705d = textView2;
    }

    @NonNull
    public static w1 a(@NonNull View view) {
        int i10 = c.d.guide_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.guide_tips_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.guide_title_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new w1((NestedScrollView) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_guide_page, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47702a;
    }
}
