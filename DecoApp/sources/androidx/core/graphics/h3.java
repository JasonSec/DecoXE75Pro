package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.io.InputStream;

@RequiresApi(29)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class h3 extends i3 {
    private Font o(@NonNull FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? v.h.f6274j : 400, (i10 & 2) != 0 ? 1 : 0);
        Font a10 = fontFamily.getFont(0);
        int p10 = p(fontStyle, a10.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font a11 = fontFamily.getFont(i11);
            int p11 = p(fontStyle, a11.getStyle());
            if (p11 < p10) {
                a10 = a11;
                p10 = p11;
            }
        }
        return a10;
    }

    private static int p(@NonNull FontStyle fontStyle, @NonNull FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (v2.a(fontStyle) == v2.a(fontStyle2) ? 0 : 2);
    }

    @Nullable
    public Typeface b(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        try {
            FontFamily.Builder builder = null;
            for (FontResourcesParserCompat.d dVar : cVar.a()) {
                try {
                    Font a10 = new Font.Builder(resources, dVar.b()).setWeight(dVar.e()).setSlant(dVar.f() ? 1 : 0).setTtcIndex(dVar.c()).setFontVariationSettings(dVar.d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(a10);
                    } else {
                        FontFamily.Builder unused = builder.addFont(a10);
                    }
                } catch (IOException unused2) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily a11 = builder.build();
            return new Typeface.CustomFallbackBuilder(a11).setStyle(o(a11, i10).getStyle()).build();
        } catch (Exception unused3) {
            return null;
        }
    }

    @Nullable
    public Typeface d(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.c[] cVarArr, int i10) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (FontsContractCompat.c cVar : cVarArr) {
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(cVar.d(), "r", cancellationSignal);
                    if (openFileDescriptor != null) {
                        Font a10 = new Font.Builder(openFileDescriptor).setWeight(cVar.e()).setSlant(cVar.f() ? 1 : 0).setTtcIndex(cVar.c()).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(a10);
                        } else {
                            FontFamily.Builder unused = builder.addFont(a10);
                        }
                    } else if (openFileDescriptor == null) {
                    }
                    openFileDescriptor.close();
                } catch (IOException unused2) {
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily a11 = builder.build();
            return new Typeface.CustomFallbackBuilder(a11).setStyle(o(a11, i10).getStyle()).build();
            throw th;
        } catch (Exception unused3) {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public Typeface e(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Nullable
    public Typeface f(Context context, Resources resources, int i10, String str, int i11) {
        try {
            Font a10 = new Font.Builder(resources, i10).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(a10).build()).setStyle(a10.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Typeface g(@NonNull Context context, @NonNull Typeface typeface, int i10, boolean z10) {
        return Typeface.create(typeface, i10, z10);
    }

    /* access modifiers changed from: protected */
    public FontsContractCompat.c l(FontsContractCompat.c[] cVarArr, int i10) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
