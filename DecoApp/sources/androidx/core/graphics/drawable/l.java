package androidx.core.graphics.drawable;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\b\u001a\r\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\b¨\u0006\b"}, d2 = {"Landroid/graphics/Bitmap;", "Landroid/graphics/drawable/Icon;", "a", "b", "Landroid/net/Uri;", "c", "", "d", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
@SuppressLint({"ClassVerificationFailure"})
public final class l {
    @RequiresApi(26)
    @NotNull
    public static final Icon a(@NotNull Bitmap bitmap) {
        f0.p(bitmap, "<this>");
        Icon a10 = Icon.createWithAdaptiveBitmap(bitmap);
        f0.o(a10, "createWithAdaptiveBitmap(this)");
        return a10;
    }

    @RequiresApi(26)
    @NotNull
    public static final Icon b(@NotNull Bitmap bitmap) {
        f0.p(bitmap, "<this>");
        Icon createWithBitmap = Icon.createWithBitmap(bitmap);
        f0.o(createWithBitmap, "createWithBitmap(this)");
        return createWithBitmap;
    }

    @RequiresApi(26)
    @NotNull
    public static final Icon c(@NotNull Uri uri) {
        f0.p(uri, "<this>");
        Icon createWithContentUri = Icon.createWithContentUri(uri);
        f0.o(createWithContentUri, "createWithContentUri(this)");
        return createWithContentUri;
    }

    @RequiresApi(26)
    @NotNull
    public static final Icon d(@NotNull byte[] bArr) {
        f0.p(bArr, "<this>");
        Icon createWithData = Icon.createWithData(bArr, 0, bArr.length);
        f0.o(createWithData, "createWithData(this, 0, size)");
        return createWithData;
    }
}
