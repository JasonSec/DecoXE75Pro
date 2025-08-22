package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class di implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81338a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPThreeLineItemView f81339b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f81340c;

    private di(@NonNull ConstraintLayout constraintLayout, @NonNull TPThreeLineItemView tPThreeLineItemView, @NonNull ImageView imageView) {
        this.f81338a = constraintLayout;
        this.f81339b = tPThreeLineItemView;
        this.f81340c = imageView;
    }

    @NonNull
    public static di a(@NonNull View view) {
        int i10 = R.id.item_three_line;
        TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) d.a(view, R.id.item_three_line);
        if (tPThreeLineItemView != null) {
            i10 = R.id.voice_tip_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.voice_tip_iv);
            if (imageView != null) {
                return new di((ConstraintLayout) view, tPThreeLineItemView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static di c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static di d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_voice_mail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81338a;
    }
}
