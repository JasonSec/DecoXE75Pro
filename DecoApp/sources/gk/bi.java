package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80782a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f80783b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80784c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80785d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ProgressBar f80786e;

    private bi(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ProgressBar progressBar) {
        this.f80782a = constraintLayout;
        this.f80783b = tPSingleLineItemView;
        this.f80784c = textView;
        this.f80785d = textView2;
        this.f80786e = progressBar;
    }

    @NonNull
    public static bi a(@NonNull View view) {
        int i10 = R.id.usb_device_found;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.usb_device_found);
        if (tPSingleLineItemView != null) {
            i10 = R.id.usb_device_space_tv;
            TextView textView = (TextView) d.a(view, R.id.usb_device_space_tv);
            if (textView != null) {
                i10 = R.id.usb_partition_space_tv;
                TextView textView2 = (TextView) d.a(view, R.id.usb_partition_space_tv);
                if (textView2 != null) {
                    i10 = R.id.usb_storage_progress;
                    ProgressBar progressBar = (ProgressBar) d.a(view, R.id.usb_storage_progress);
                    if (progressBar != null) {
                        return new bi((ConstraintLayout) view, tPSingleLineItemView, textView, textView2, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_usb_device_disk, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80782a;
    }
}
