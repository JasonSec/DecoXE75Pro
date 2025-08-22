package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49338a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f49339b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f49340c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f49341d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f49342e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49343f;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.f49338a = constraintLayout;
        this.f49339b = tPBlankView;
        this.f49340c = constraintLayout2;
        this.f49341d = imageView;
        this.f49342e = imageView2;
        this.f49343f = textView;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = c.C0341c.empty_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.C0341c.introduce_card_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
            if (constraintLayout != null) {
                i10 = c.C0341c.introduce_close_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0341c.introduce_iv;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.C0341c.introduce_tv;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            return new h((ConstraintLayout) view, tPBlankView, constraintLayout, imageView, imageView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_antivirus_history_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49338a;
    }
}
