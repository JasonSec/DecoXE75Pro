package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ec implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81618a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f81619b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81620c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f81621d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f81622e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f81623f;

    private ec(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f81618a = constraintLayout;
        this.f81619b = imageButton;
        this.f81620c = textView;
        this.f81621d = imageView;
        this.f81622e = tPTextView;
        this.f81623f = gVar;
    }

    @NonNull
    public static ec a(@NonNull View view) {
        int i10 = R.id.next_button;
        ImageButton imageButton = (ImageButton) d.a(view, R.id.next_button);
        if (imageButton != null) {
            i10 = R.id.save_network_content;
            TextView textView = (TextView) d.a(view, R.id.save_network_content);
            if (textView != null) {
                i10 = R.id.save_network_image;
                ImageView imageView = (ImageView) d.a(view, R.id.save_network_image);
                if (imageView != null) {
                    i10 = R.id.save_network_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.save_network_title);
                    if (tPTextView != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new ec((ConstraintLayout) view, imageButton, textView, imageView, tPTextView, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ec c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ec d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_save_wifi_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81618a;
    }
}
