package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85245a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f85246b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f85247c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85248d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f85249e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85250f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f85251g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f85252h;

    private sa(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull g gVar) {
        this.f85245a = constraintLayout;
        this.f85246b = tPUnderlineButton;
        this.f85247c = constraintLayout2;
        this.f85248d = textView;
        this.f85249e = imageView;
        this.f85250f = tPTextView;
        this.f85251g = button;
        this.f85252h = gVar;
    }

    @NonNull
    public static sa a(@NonNull View view) {
        int i10 = R.id.create_button;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.create_button);
        if (tPUnderlineButton != null) {
            i10 = R.id.error_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.error_cl);
            if (constraintLayout != null) {
                i10 = R.id.error_content;
                TextView textView = (TextView) d.a(view, R.id.error_content);
                if (textView != null) {
                    i10 = R.id.error_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.error_iv);
                    if (imageView != null) {
                        i10 = R.id.error_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.error_title);
                        if (tPTextView != null) {
                            i10 = R.id.retry_button;
                            Button button = (Button) d.a(view, R.id.retry_button);
                            if (button != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new sa((ConstraintLayout) view, tPUnderlineButton, constraintLayout, textView, imageView, tPTextView, button, g.a(a10));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static sa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_config_backup_error, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85245a;
    }
}
