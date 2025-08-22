package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f84444a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f84445b;

    private pf(@NonNull RelativeLayout relativeLayout, @NonNull TPTextViewDrawable tPTextViewDrawable) {
        this.f84444a = relativeLayout;
        this.f84445b = tPTextViewDrawable;
    }

    @NonNull
    public static pf a(@NonNull View view) {
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.status_message);
        if (tPTextViewDrawable != null) {
            return new pf((RelativeLayout) view, tPTextViewDrawable);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.status_message)));
    }

    @NonNull
    public static pf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_gateway_status_message, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f84444a;
    }
}
