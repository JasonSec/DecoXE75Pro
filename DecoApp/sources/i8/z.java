package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48201a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48202b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48203c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48204d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f48205e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f48206f;

    private z(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TPTextView tPTextView) {
        this.f48201a = nestedScrollView;
        this.f48202b = button;
        this.f48203c = imageView;
        this.f48204d = textView;
        this.f48205e = imageView2;
        this.f48206f = tPTextView;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.C0331c.kid_shield_create_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0331c.kid_shield_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0331c.kid_shield_note_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0331c.kid_shield_sample_iv;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.C0331c.kid_shield_title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new z((NestedScrollView) view, button, imageView, textView, imageView2, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_parent_control_avira_guide_info_kid, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48201a;
    }
}
