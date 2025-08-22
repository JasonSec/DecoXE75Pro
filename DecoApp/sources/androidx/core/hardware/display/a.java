package androidx.core.hardware.display;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.firebase.messaging.Constants;
import java.util.WeakHashMap;

public final class a {

    /* renamed from: b  reason: collision with root package name */
    private static final WeakHashMap<Context, a> f9003b = new WeakHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    public static final String f9004c = "android.hardware.display.category.PRESENTATION";

    /* renamed from: a  reason: collision with root package name */
    private final Context f9005a;

    @RequiresApi(17)
    /* renamed from: androidx.core.hardware.display.a$a  reason: collision with other inner class name */
    static class C0065a {
        private C0065a() {
        }

        @DoNotInline
        static Display a(DisplayManager displayManager, int i10) {
            return displayManager.getDisplay(i10);
        }

        @DoNotInline
        static Display[] b(DisplayManager displayManager) {
            return displayManager.getDisplays();
        }
    }

    private a(Context context) {
        this.f9005a = context;
    }

    @NonNull
    public static a d(@NonNull Context context) {
        a aVar;
        WeakHashMap<Context, a> weakHashMap = f9003b;
        synchronized (weakHashMap) {
            aVar = weakHashMap.get(context);
            if (aVar == null) {
                aVar = new a(context);
                weakHashMap.put(context, aVar);
            }
        }
        return aVar;
    }

    @Nullable
    public Display a(int i10) {
        return C0065a.a((DisplayManager) this.f9005a.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION), i10);
    }

    @NonNull
    public Display[] b() {
        return C0065a.b((DisplayManager) this.f9005a.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION));
    }

    @NonNull
    public Display[] c(@Nullable String str) {
        return C0065a.b((DisplayManager) this.f9005a.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION));
    }
}
