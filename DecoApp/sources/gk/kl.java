package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83248a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83249b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83250c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83251d;

    private kl(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f83248a = nestedScrollView;
        this.f83249b = textView;
        this.f83250c = textView2;
        this.f83251d = textView3;
    }

    @NonNull
    public static kl a(@NonNull View view) {
        int i10 = R.id.app_version;
        TextView textView = (TextView) d.a(view, R.id.app_version);
        if (textView != null) {
            i10 = R.id.tv_title;
            TextView textView2 = (TextView) d.a(view, R.id.tv_title);
            if (textView2 != null) {
                i10 = R.id.tv_update_info;
                TextView textView3 = (TextView) d.a(view, R.id.tv_update_info);
                if (textView3 != null) {
                    return new kl((NestedScrollView) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_update_app_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83248a;
    }
}
