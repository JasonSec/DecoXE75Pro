package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f49425a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f49426b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49427c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f49428d;

    private s(@NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f49425a = nestedScrollView;
        this.f49426b = imageView;
        this.f49427c = textView;
        this.f49428d = tPTextView;
    }

    @NonNull
    public static s a(@NonNull View view) {
        int i10 = c.C0341c.antivirus_introduce_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0341c.antivirus_introduce_note_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0341c.antivirus_introduce_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    return new s((NestedScrollView) view, imageView, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_antivirus_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f49425a;
    }
}
