package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class p0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47495a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47496b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f47497c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f47498d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f47499e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47500f;

    private p0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f47495a = constraintLayout;
        this.f47496b = textView;
        this.f47497c = tPTextView;
        this.f47498d = tPConstraintCardView;
        this.f47499e = imageView;
        this.f47500f = textView2;
    }

    @NonNull
    public static p0 a(@NonNull View view) {
        int i10 = c.d.profile_update_content;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.profile_update_title;
            TPTextView tPTextView = (TPTextView) d.a(view, i10);
            if (tPTextView != null) {
                i10 = c.d.random_mac_disable_guide_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.d.random_mac_disable_guide_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.d.random_mac_disable_guide_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new p0((ConstraintLayout) view, textView, tPTextView, tPConstraintCardView, imageView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_profile_update_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47495a;
    }
}
