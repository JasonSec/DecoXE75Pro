package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import t1.c;
import yc.b;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f53635a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53636b;

    private h(@NonNull View view, @NonNull ImageView imageView) {
        this.f53635a = view;
        this.f53636b = imageView;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = b.h.icon;
        ImageView imageView = (ImageView) view.findViewById(i10);
        if (imageView != null) {
            return new h(view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(b.k.layout_loading_indicator, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }

    @NonNull
    public View getRoot() {
        return this.f53635a;
    }
}
