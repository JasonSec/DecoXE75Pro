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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83468a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83469b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83470c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83471d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f83472e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f83473f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f83474g;

    private lb(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull g gVar) {
        this.f83468a = constraintLayout;
        this.f83469b = imageView;
        this.f83470c = textView;
        this.f83471d = textView2;
        this.f83472e = tPTextView;
        this.f83473f = button;
        this.f83474g = gVar;
    }

    @NonNull
    public static lb a(@NonNull View view) {
        int i10 = R.id.auto_backup_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.auto_backup_iv);
        if (imageView != null) {
            i10 = R.id.auto_backup_note;
            TextView textView = (TextView) d.a(view, R.id.auto_backup_note);
            if (textView != null) {
                i10 = R.id.auto_backup_note2;
                TextView textView2 = (TextView) d.a(view, R.id.auto_backup_note2);
                if (textView2 != null) {
                    i10 = R.id.auto_backup_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.auto_backup_title);
                    if (tPTextView != null) {
                        i10 = R.id.enable_button;
                        Button button = (Button) d.a(view, R.id.enable_button);
                        if (button != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new lb((ConstraintLayout) view, imageView, textView, textView2, tPTextView, button, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_auto_backup_config, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83468a;
    }
}
