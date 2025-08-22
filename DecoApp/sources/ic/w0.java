package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.design.text.TPTextView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class w0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f66885a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f66886b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f66887c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialToolbar f66888d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f66889e;

    private w0(@NonNull RelativeLayout relativeLayout, @NonNull ImageButton imageButton, @NonNull RecyclerView recyclerView, @NonNull MaterialToolbar materialToolbar, @NonNull TPTextView tPTextView) {
        this.f66885a = relativeLayout;
        this.f66886b = imageButton;
        this.f66887c = recyclerView;
        this.f66888d = materialToolbar;
        this.f66889e = tPTextView;
    }

    @NonNull
    public static w0 a(@NonNull View view) {
        int i10 = c.i.next_btn;
        ImageButton imageButton = (ImageButton) d.a(view, i10);
        if (imageButton != null) {
            i10 = c.i.places_recyclerview;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.i.toolbar;
                MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                if (materialToolbar != null) {
                    i10 = c.i.tv_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        return new w0((RelativeLayout) view, imageButton, recyclerView, materialToolbar, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_guide_third, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f66885a;
    }
}
