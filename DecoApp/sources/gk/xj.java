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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86450a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86451b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86452c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86453d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ek f86454e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86455f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f86456g;

    private xj(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ek ekVar, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull g gVar) {
        this.f86450a = constraintLayout;
        this.f86451b = textView;
        this.f86452c = imageView;
        this.f86453d = textView2;
        this.f86454e = ekVar;
        this.f86455f = tPIndeterminateProgressButton;
        this.f86456g = gVar;
    }

    @NonNull
    public static xj a(@NonNull View view) {
        int i10 = R.id.internet_backup_description;
        TextView textView = (TextView) d.a(view, R.id.internet_backup_description);
        if (textView != null) {
            i10 = R.id.introduce_image;
            ImageView imageView = (ImageView) d.a(view, R.id.introduce_image);
            if (imageView != null) {
                i10 = R.id.introduce_title;
                TextView textView2 = (TextView) d.a(view, R.id.introduce_title);
                if (textView2 != null) {
                    i10 = R.id.manager_note_layout;
                    View a10 = d.a(view, R.id.manager_note_layout);
                    if (a10 != null) {
                        ek a11 = ek.a(a10);
                        i10 = R.id.setup_button;
                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.setup_button);
                        if (tPIndeterminateProgressButton != null) {
                            i10 = R.id.toolbar;
                            View a12 = d.a(view, R.id.toolbar);
                            if (a12 != null) {
                                return new xj((ConstraintLayout) view, textView, imageView, textView2, a11, tPIndeterminateProgressButton, g.a(a12));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_internet_backup_introduction, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86450a;
    }
}
