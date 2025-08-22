package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82453a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82454b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82455c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82456d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82457e;

    private hj(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f82453a = constraintLayout;
        this.f82454b = textView;
        this.f82455c = textView2;
        this.f82456d = textView3;
        this.f82457e = textView4;
    }

    @NonNull
    public static hj a(@NonNull View view) {
        int i10 = R.id.change_owner_tv;
        TextView textView = (TextView) d.a(view, R.id.change_owner_tv);
        if (textView != null) {
            i10 = R.id.device_gateway_set_tv;
            TextView textView2 = (TextView) d.a(view, R.id.device_gateway_set_tv);
            if (textView2 != null) {
                i10 = R.id.network_delete_tv;
                TextView textView3 = (TextView) d.a(view, R.id.network_delete_tv);
                if (textView3 != null) {
                    i10 = R.id.reboot_devices_tv;
                    TextView textView4 = (TextView) d.a(view, R.id.reboot_devices_tv);
                    if (textView4 != null) {
                        return new hj((ConstraintLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_device_menu_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82453a;
    }
}
