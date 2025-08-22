package androidx.core.widget;

import android.view.View;
import android.widget.PopupMenu;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public final class p {

    @RequiresApi(19)
    static class a {
        private a() {
        }

        @DoNotInline
        static View.OnTouchListener a(PopupMenu popupMenu) {
            return popupMenu.getDragToOpenListener();
        }
    }

    private p() {
    }

    @Nullable
    public static View.OnTouchListener a(@NonNull Object obj) {
        return a.a((PopupMenu) obj);
    }
}
