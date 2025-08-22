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

public final class ef implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81653a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81654b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81655c;

    private ef(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f81653a = constraintLayout;
        this.f81654b = textView;
        this.f81655c = textView2;
    }

    @NonNull
    public static ef a(@NonNull View view) {
        int i10 = R.id.device_firmware_version_tv;
        TextView textView = (TextView) d.a(view, R.id.device_firmware_version_tv);
        if (textView != null) {
            i10 = R.id.device_imei_tv;
            TextView textView2 = (TextView) d.a(view, R.id.device_imei_tv);
            if (textView2 != null) {
                return new ef((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ef c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ef d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_device_firmware_version, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81653a;
    }
}
