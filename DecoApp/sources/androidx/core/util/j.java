package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Half;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0003H\b\u001a\r\u0010\u0006\u001a\u00020\u0001*\u00020\u0005H\b\u001a\r\u0010\b\u001a\u00020\u0001*\u00020\u0007H\b¨\u0006\t"}, d2 = {"", "Landroid/util/Half;", "d", "", "b", "", "a", "", "c", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
@SuppressLint({"ClassVerificationFailure"})
public final class j {
    @RequiresApi(26)
    @NotNull
    public static final Half a(double d10) {
        Half a10 = Half.valueOf((float) d10);
        f0.o(a10, "valueOf(this)");
        return a10;
    }

    @RequiresApi(26)
    @NotNull
    public static final Half b(float f10) {
        Half a10 = Half.valueOf(f10);
        f0.o(a10, "valueOf(this)");
        return a10;
    }

    @RequiresApi(26)
    @NotNull
    public static final Half c(@NotNull String str) {
        f0.p(str, "<this>");
        Half a10 = Half.valueOf(str);
        f0.o(a10, "valueOf(this)");
        return a10;
    }

    @RequiresApi(26)
    @NotNull
    public static final Half d(short s10) {
        Half a10 = Half.valueOf(s10);
        f0.o(a10, "valueOf(this)");
        return a10;
    }
}
