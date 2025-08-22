package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class va implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85905a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85906b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f85907c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f85908d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85909e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85910f;

    private va(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull g gVar, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f85905a = constraintLayout;
        this.f85906b = imageView;
        this.f85907c = tPIndeterminateProgressButton;
        this.f85908d = gVar;
        this.f85909e = textView;
        this.f85910f = tPTextView;
    }

    @NonNull
    public static va a(@NonNull View view) {
        int i10 = R.id.content_view_stub;
        ImageView imageView = (ImageView) d.a(view, R.id.content_view_stub);
        if (imageView != null) {
            i10 = R.id.next_button;
            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.next_button);
            if (tPIndeterminateProgressButton != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    g a11 = g.a(a10);
                    i10 = R.id.tv_guide_tip;
                    TextView textView = (TextView) d.a(view, R.id.tv_guide_tip);
                    if (textView != null) {
                        i10 = R.id.tv_guide_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.tv_guide_title);
                        if (tPTextView != null) {
                            return new va((ConstraintLayout) view, imageView, tPIndeterminateProgressButton, a11, textView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static va c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static va d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_config_backup_setup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85905a;
    }
}
