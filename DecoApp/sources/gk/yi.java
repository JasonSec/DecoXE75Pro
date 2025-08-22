package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class yi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86716a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86717b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86718c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86719d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f86720e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86721f;

    private yi(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView2) {
        this.f86716a = constraintLayout;
        this.f86717b = textView;
        this.f86718c = imageView;
        this.f86719d = button;
        this.f86720e = button2;
        this.f86721f = textView2;
    }

    @NonNull
    public static yi a(@NonNull View view) {
        int i10 = R.id.client_list_failed_description_tv;
        TextView textView = (TextView) d.a(view, R.id.client_list_failed_description_tv);
        if (textView != null) {
            i10 = R.id.client_list_failed_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.client_list_failed_iv);
            if (imageView != null) {
                i10 = R.id.client_list_failed_reboot_btn;
                Button button = (Button) d.a(view, R.id.client_list_failed_reboot_btn);
                if (button != null) {
                    i10 = R.id.client_list_failed_reboot_schedule_btn;
                    Button button2 = (Button) d.a(view, R.id.client_list_failed_reboot_schedule_btn);
                    if (button2 != null) {
                        i10 = R.id.client_list_failed_title_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.client_list_failed_title_tv);
                        if (textView2 != null) {
                            return new yi((ConstraintLayout) view, textView, imageView, button, button2, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_client_list_failed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86716a;
    }
}
