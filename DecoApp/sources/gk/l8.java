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

public final class l8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83425a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83426b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83427c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83428d;

    private l8(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f83425a = constraintLayout;
        this.f83426b = textView;
        this.f83427c = imageView;
        this.f83428d = textView2;
    }

    @NonNull
    public static l8 a(@NonNull View view) {
        int i10 = R.id.antivirus_content;
        TextView textView = (TextView) d.a(view, R.id.antivirus_content);
        if (textView != null) {
            i10 = R.id.antivirus_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.antivirus_iv);
            if (imageView != null) {
                i10 = R.id.antivirus_title;
                TextView textView2 = (TextView) d.a(view, R.id.antivirus_title);
                if (textView2 != null) {
                    return new l8((ConstraintLayout) view, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_antivirus_introduction, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83425a;
    }
}
