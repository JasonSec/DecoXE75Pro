package m3;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.vision.barcode.common.Barcode;

@KeepForSdk
public interface a {
    @KeepForSdk
    @Nullable
    Barcode.b a();

    @KeepForSdk
    @Nullable
    String b();

    @KeepForSdk
    @Nullable
    Barcode.Phone c();

    @KeepForSdk
    @Nullable
    Barcode.d d();

    @KeepForSdk
    @Nullable
    Rect e();

    @KeepForSdk
    @Nullable
    String f();

    @KeepForSdk
    int g();

    @KeepForSdk
    @Nullable
    Barcode.Email getEmail();

    @KeepForSdk
    int getFormat();

    @KeepForSdk
    @Nullable
    Barcode.h getUrl();

    @KeepForSdk
    @Nullable
    Barcode.g h();

    @KeepForSdk
    @Nullable
    Barcode.c i();

    @KeepForSdk
    @Nullable
    byte[] j();

    @KeepForSdk
    @Nullable
    Point[] k();

    @KeepForSdk
    @Nullable
    Barcode.e l();

    @KeepForSdk
    @Nullable
    Barcode.WiFi m();
}
