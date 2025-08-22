package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f49374a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f49375b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49376c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49377d;

    private m(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f49374a = tPConstraintCardView;
        this.f49375b = imageView;
        this.f49376c = textView;
        this.f49377d = textView2;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.C0341c.background_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0341c.subtitle_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0341c.title_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new m((TPConstraintCardView) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_unsubscribe_security_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f49374a;
    }
}
