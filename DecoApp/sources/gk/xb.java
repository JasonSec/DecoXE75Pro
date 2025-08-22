package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86405a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f86406b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86407c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86408d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f86409e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f86410f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86411g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f86412h;

    private xb(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull g gVar) {
        this.f86405a = constraintLayout;
        this.f86406b = recyclerView;
        this.f86407c = textView;
        this.f86408d = imageView;
        this.f86409e = button;
        this.f86410f = tPTextView;
        this.f86411g = textView2;
        this.f86412h = gVar;
    }

    @NonNull
    public static xb a(@NonNull View view) {
        int i10 = R.id.avs_device_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.avs_device_list_rv);
        if (recyclerView != null) {
            i10 = R.id.avs_extend_button;
            TextView textView = (TextView) d.a(view, R.id.avs_extend_button);
            if (textView != null) {
                i10 = R.id.avs_logo;
                ImageView imageView = (ImageView) d.a(view, R.id.avs_logo);
                if (imageView != null) {
                    i10 = R.id.avs_skip_button;
                    Button button = (Button) d.a(view, R.id.avs_skip_button);
                    if (button != null) {
                        i10 = R.id.avs_welcome_text;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.avs_welcome_text);
                        if (tPTextView != null) {
                            i10 = R.id.avs_welcome_tip;
                            TextView textView2 = (TextView) d.a(view, R.id.avs_welcome_tip);
                            if (textView2 != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new xb((ConstraintLayout) view, recyclerView, textView, imageView, button, tPTextView, textView2, g.a(a10));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_avs_login, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86405a;
    }
}
