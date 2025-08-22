package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48108a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f48109b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48110c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48111d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48112e;

    private o(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48108a = tPConstraintCardView;
        this.f48109b = tPConstraintCardView2;
        this.f48110c = imageView;
        this.f48111d = textView;
        this.f48112e = textView2;
    }

    @NonNull
    public static o a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = c.C0331c.advanced_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0331c.advanced_note_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0331c.advanced_title_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new o(tPConstraintCardView, tPConstraintCardView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.layout_kid_shield_advance_card_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48108a;
    }
}
