package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.text.TPTextView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class r0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66737a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66738b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialButton f66739c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66740d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f66741e;

    private r0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull MaterialButton materialButton, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f66737a = constraintLayout;
        this.f66738b = imageView;
        this.f66739c = materialButton;
        this.f66740d = textView;
        this.f66741e = tPTextView;
    }

    @NonNull
    public static r0 a(@NonNull View view) {
        int i10 = c.i.iv_img;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.next_btn;
            MaterialButton materialButton = (MaterialButton) d.a(view, i10);
            if (materialButton != null) {
                i10 = c.i.tv_content;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.i.tv_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        return new r0((ConstraintLayout) view, imageView, materialButton, textView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_guide_first, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66737a;
    }
}
