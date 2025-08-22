package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class y0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f66922a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f66923b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f66924c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66925d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66926e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f66927f;

    private y0(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull MaterialButton materialButton, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f66922a = tPConstraintCardView;
        this.f66923b = materialButton;
        this.f66924c = tPConstraintCardView2;
        this.f66925d = imageView;
        this.f66926e = textView;
        this.f66927f = textView2;
    }

    @NonNull
    public static y0 a(@NonNull View view) {
        int i10 = c.i.btn_option;
        MaterialButton materialButton = (MaterialButton) d.a(view, i10);
        if (materialButton != null) {
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
            i10 = c.i.iv_content;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.i.tv_content;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.i.tv_title;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        return new y0(tPConstraintCardView, materialButton, tPConstraintCardView, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_discover, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f66922a;
    }
}
