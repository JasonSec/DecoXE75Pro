package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class yt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86765a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86766b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86767c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f86768d;

    private yt(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull Button button, @NonNull TPTextView tPTextView) {
        this.f86765a = nestedScrollView;
        this.f86766b = textView;
        this.f86767c = button;
        this.f86768d = tPTextView;
    }

    @NonNull
    public static yt a(@NonNull View view) {
        int i10 = R.id.guide_description1;
        TextView textView = (TextView) d.a(view, R.id.guide_description1);
        if (textView != null) {
            i10 = R.id.guide_done;
            Button button = (Button) d.a(view, R.id.guide_done);
            if (button != null) {
                i10 = R.id.guide_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.guide_title_tv);
                if (tPTextView != null) {
                    return new yt((NestedScrollView) view, textView, button, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wan_isp_account_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86765a;
    }
}
