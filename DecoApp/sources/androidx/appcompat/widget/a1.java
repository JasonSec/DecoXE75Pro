package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.d;

public interface a1 extends SpinnerAdapter {

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Context f1370a;

        /* renamed from: b  reason: collision with root package name */
        private final LayoutInflater f1371b;

        /* renamed from: c  reason: collision with root package name */
        private LayoutInflater f1372c;

        public a(@NonNull Context context) {
            this.f1370a = context;
            this.f1371b = LayoutInflater.from(context);
        }

        @NonNull
        public LayoutInflater a() {
            LayoutInflater layoutInflater = this.f1372c;
            return layoutInflater != null ? layoutInflater : this.f1371b;
        }

        @Nullable
        public Resources.Theme b() {
            LayoutInflater layoutInflater = this.f1372c;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        public void c(@Nullable Resources.Theme theme) {
            this.f1372c = theme == null ? null : theme.equals(this.f1370a.getTheme()) ? this.f1371b : LayoutInflater.from(new d(this.f1370a, theme));
        }
    }

    @Nullable
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(@Nullable Resources.Theme theme);
}
