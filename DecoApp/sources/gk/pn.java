package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84498a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84499b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84500c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f84501d;

    private pn(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f84498a = constraintLayout;
        this.f84499b = button;
        this.f84500c = textView;
        this.f84501d = tPTextView;
    }

    @NonNull
    public static pn a(@NonNull View view) {
        int i10 = R.id.auto_backup_bt;
        Button button = (Button) d.a(view, R.id.auto_backup_bt);
        if (button != null) {
            i10 = R.id.privacy_content_tv;
            TextView textView = (TextView) d.a(view, R.id.privacy_content_tv);
            if (textView != null) {
                i10 = R.id.privacy_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.privacy_title_tv);
                if (tPTextView != null) {
                    return new pn((ConstraintLayout) view, button, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_config_backup_privacy, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84498a;
    }
}
