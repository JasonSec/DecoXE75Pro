package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f66882a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialToolbar f66883b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66884c;

    private w(@NonNull View view, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView) {
        this.f66882a = view;
        this.f66883b = materialToolbar;
        this.f66884c = textView;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.i.toolbar;
        MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
        if (materialToolbar != null) {
            i10 = c.i.toolbar_title;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new w(view, materialToolbar, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(c.l.tools_common_toolbar, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }

    @NonNull
    public View getRoot() {
        return this.f66882a;
    }
}
