package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class re implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f85019a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85020b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85021c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85022d;

    private re(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView) {
        this.f85019a = tPConstraintCardView;
        this.f85020b = imageView;
        this.f85021c = tPConstraintCardView2;
        this.f85022d = textView;
    }

    @NonNull
    public static re a(@NonNull View view) {
        int i10 = R.id.camera_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.camera_iv);
        if (imageView != null) {
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
            TextView textView = (TextView) d.a(view, R.id.camera_name_tv);
            if (textView != null) {
                return new re(tPConstraintCardView, imageView, tPConstraintCardView, textView);
            }
            i10 = R.id.camera_name_tv;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static re c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static re d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_camera_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f85019a;
    }
}
