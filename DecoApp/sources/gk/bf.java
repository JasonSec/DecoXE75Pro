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

public final class bf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80766a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f80767b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80768c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f80769d;

    private bf(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2) {
        this.f80766a = constraintLayout;
        this.f80767b = imageView;
        this.f80768c = textView;
        this.f80769d = constraintLayout2;
    }

    @NonNull
    public static bf a(@NonNull View view) {
        int i10 = R.id.client_collection_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.client_collection_iv);
        if (imageView != null) {
            i10 = R.id.client_collection_title;
            TextView textView = (TextView) d.a(view, R.id.client_collection_title);
            if (textView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new bf(constraintLayout, imageView, textView, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_sort_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80766a;
    }
}
