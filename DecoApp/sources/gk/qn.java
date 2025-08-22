package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84803a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f84804b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84805c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f84806d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f84807e;

    private qn(@NonNull NestedScrollView nestedScrollView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView) {
        this.f84803a = nestedScrollView;
        this.f84804b = tPIndeterminateProgressButton;
        this.f84805c = textView;
        this.f84806d = imageView;
        this.f84807e = tPTextView;
    }

    @NonNull
    public static qn a(@NonNull View view) {
        int i10 = R.id.btn_done;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.btn_done);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.guide_content;
            TextView textView = (TextView) d.a(view, R.id.guide_content);
            if (textView != null) {
                i10 = R.id.guide_image;
                ImageView imageView = (ImageView) d.a(view, R.id.guide_image);
                if (imageView != null) {
                    i10 = R.id.guide_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.guide_title);
                    if (tPTextView != null) {
                        return new qn((NestedScrollView) view, tPIndeterminateProgressButton, textView, imageView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_config_backup_same_ssid, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84803a;
    }
}
