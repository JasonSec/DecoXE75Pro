package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView;
import t1.c;
import t1.d;

public final class f2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81781a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f81782b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final DeviceDetailTopologyView f81783c;

    private f2(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull DeviceDetailTopologyView deviceDetailTopologyView) {
        this.f81781a = constraintLayout;
        this.f81782b = imageButton;
        this.f81783c = deviceDetailTopologyView;
    }

    @NonNull
    public static f2 a(@NonNull View view) {
        int i10 = R.id.close_iv;
        ImageButton imageButton = (ImageButton) d.a(view, R.id.close_iv);
        if (imageButton != null) {
            i10 = R.id.device_topology_v;
            DeviceDetailTopologyView deviceDetailTopologyView = (DeviceDetailTopologyView) d.a(view, R.id.device_topology_v);
            if (deviceDetailTopologyView != null) {
                return new f2((ConstraintLayout) view, imageButton, deviceDetailTopologyView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_device_full_screen, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81781a;
    }
}
