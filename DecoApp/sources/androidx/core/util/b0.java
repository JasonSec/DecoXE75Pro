package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Size;
import android.util.SizeF;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0000H\n\u001a\r\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\n\u001a\r\u0010\u0007\u001a\u00020\u0005*\u00020\u0004H\n\u001a\r\u0010\t\u001a\u00020\u0005*\u00020\bH\n\u001a\r\u0010\n\u001a\u00020\u0005*\u00020\bH\n¨\u0006\u000b"}, d2 = {"Landroid/util/Size;", "", "c", "f", "Landroid/util/SizeF;", "", "a", "d", "Landroidx/core/util/a0;", "b", "e", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
@SuppressLint({"ClassVerificationFailure"})
public final class b0 {
    @RequiresApi(21)
    public static final float a(@NotNull SizeF sizeF) {
        f0.p(sizeF, "<this>");
        return sizeF.getWidth();
    }

    public static final float b(@NotNull a0 a0Var) {
        f0.p(a0Var, "<this>");
        return a0Var.b();
    }

    @RequiresApi(21)
    public static final int c(@NotNull Size size) {
        f0.p(size, "<this>");
        return size.getWidth();
    }

    @RequiresApi(21)
    public static final float d(@NotNull SizeF sizeF) {
        f0.p(sizeF, "<this>");
        return sizeF.getHeight();
    }

    public static final float e(@NotNull a0 a0Var) {
        f0.p(a0Var, "<this>");
        return a0Var.a();
    }

    @RequiresApi(21)
    public static final int f(@NotNull Size size) {
        f0.p(size, "<this>");
        return size.getHeight();
    }
}
