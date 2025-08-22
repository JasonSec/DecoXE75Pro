package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86001a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86002b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86003c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86004d;

    private vm(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull Button button, @NonNull Button button2) {
        this.f86001a = nestedScrollView;
        this.f86002b = textView;
        this.f86003c = button;
        this.f86004d = button2;
    }

    @NonNull
    public static vm a(@NonNull View view) {
        int i10 = R.id.login_page_setting_logo_tip_tv;
        TextView textView = (TextView) d.a(view, R.id.login_page_setting_logo_tip_tv);
        if (textView != null) {
            i10 = R.id.logo_setting_default_btn;
            Button button = (Button) d.a(view, R.id.logo_setting_default_btn);
            if (button != null) {
                i10 = R.id.logo_setting_picture_btn;
                Button button2 = (Button) d.a(view, R.id.logo_setting_picture_btn);
                if (button2 != null) {
                    return new vm((NestedScrollView) view, textView, button, button2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_captive_portal_logo_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86001a;
    }
}
