package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import t1.c;
import t1.d;

public final class d0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47210a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ShapeableImageView f47211b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f47212c;

    private d0(@NonNull ConstraintLayout constraintLayout, @NonNull ShapeableImageView shapeableImageView, @NonNull ImageView imageView) {
        this.f47210a = constraintLayout;
        this.f47211b = shapeableImageView;
        this.f47212c = imageView;
    }

    @NonNull
    public static d0 a(@NonNull View view) {
        int i10 = c.d.owner_avatar_iv;
        ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, i10);
        if (shapeableImageView != null) {
            i10 = c.d.owner_avatar_select_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                return new d0((ConstraintLayout) view, shapeableImageView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_avatar, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47210a;
    }
}
