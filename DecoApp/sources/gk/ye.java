package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ye implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86701a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f86702b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86703c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86704d;

    private ye(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull ImageView imageView) {
        this.f86701a = constraintLayout;
        this.f86702b = constraintLayout2;
        this.f86703c = textView;
        this.f86704d = imageView;
    }

    @NonNull
    public static ye a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.client_fing_title;
        TextView textView = (TextView) d.a(view, R.id.client_fing_title);
        if (textView != null) {
            i10 = R.id.client_fing_title_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.client_fing_title_iv);
            if (imageView != null) {
                return new ye(constraintLayout, constraintLayout, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ye c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ye d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_fing_type_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86701a;
    }
}
