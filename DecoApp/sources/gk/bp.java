package gk;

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

public final class bp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80811a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f80812b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f80813c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f80814d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f80815e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f80816f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80817g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f80818h;

    private bp(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f80811a = constraintLayout;
        this.f80812b = imageView;
        this.f80813c = tPUnderlineButton;
        this.f80814d = button;
        this.f80815e = textView;
        this.f80816f = imageView2;
        this.f80817g = textView2;
        this.f80818h = tPTextView;
    }

    @NonNull
    public static bp a(@NonNull View view) {
        int i10 = R.id.close_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.close_iv);
        if (imageView != null) {
            i10 = R.id.continue_button;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.continue_button);
            if (tPUnderlineButton != null) {
                i10 = R.id.grant_button;
                Button button = (Button) d.a(view, R.id.grant_button);
                if (button != null) {
                    i10 = R.id.note_tv;
                    TextView textView = (TextView) d.a(view, R.id.note_tv);
                    if (textView != null) {
                        i10 = R.id.permission_iv;
                        ImageView imageView2 = (ImageView) d.a(view, R.id.permission_iv);
                        if (imageView2 != null) {
                            i10 = R.id.subtitle_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.subtitle_tv);
                            if (textView2 != null) {
                                i10 = R.id.title_tv;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                                if (tPTextView != null) {
                                    return new bp((ConstraintLayout) view, imageView, tPUnderlineButton, button, textView, imageView2, textView2, tPTextView);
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
    public static bp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_grant_location_permission, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80811a;
    }
}
