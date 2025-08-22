package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ui implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85728a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85729b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85730c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f85731d;

    private ui(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f85728a = constraintLayout;
        this.f85729b = imageView;
        this.f85730c = textView;
        this.f85731d = tPTextView;
    }

    @NonNull
    public static ui a(@NonNull View view) {
        int i10 = R.id.description_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.description_iv);
        if (imageView != null) {
            i10 = R.id.description_tips_tv;
            TextView textView = (TextView) d.a(view, R.id.description_tips_tv);
            if (textView != null) {
                i10 = R.id.description_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.description_title_tv);
                if (tPTextView != null) {
                    return new ui((ConstraintLayout) view, imageView, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ui c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ui d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_backup_error_dlg, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85728a;
    }
}
