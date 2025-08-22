package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51792a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f51793b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f51794c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f51795d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51796e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f51797f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51798g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f51799h;

    private u(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull Button button) {
        this.f51792a = tPConstraintCardView;
        this.f51793b = barrier;
        this.f51794c = tPConstraintCardView2;
        this.f51795d = imageView;
        this.f51796e = textView;
        this.f51797f = imageView2;
        this.f51798g = textView2;
        this.f51799h = button;
    }

    @NonNull
    public static u a(@NonNull View view) {
        int i10 = c.C0342c.barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
            i10 = c.C0342c.tip_close_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0342c.tip_content_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0342c.tip_iv;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.C0342c.tip_title_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.C0342c.upgrade_btn;
                            Button button = (Button) d.a(view, i10);
                            if (button != null) {
                                return new u(tPConstraintCardView, barrier, tPConstraintCardView, imageView, textView, imageView2, textView2, button);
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
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_tips, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51792a;
    }
}
