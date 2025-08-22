package androidx.webkit.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.more.wan.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f15204b = "AssetHelper";

    /* renamed from: c  reason: collision with root package name */
    public static final String f15205c = "text/plain";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private Context f15206a;

    public a(@NonNull Context context) {
        this.f15206a = context;
    }

    @NonNull
    public static String a(@NonNull File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        if (canonicalPath.endsWith(b.K)) {
            return canonicalPath;
        }
        return canonicalPath + b.K;
    }

    @Nullable
    public static File b(@NonNull File file, @NonNull String str) throws IOException {
        String a10 = a(file);
        String canonicalPath = new File(file, str).getCanonicalPath();
        if (canonicalPath.startsWith(a10)) {
            return new File(canonicalPath);
        }
        return null;
    }

    @NonNull
    public static File c(@NonNull Context context) {
        return context.getDataDir();
    }

    private int d(@NonNull String str, @NonNull String str2) {
        return this.f15206a.getResources().getIdentifier(str2, str, this.f15206a.getPackageName());
    }

    private int e(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f15206a.getResources().getValue(i10, typedValue, true);
        return typedValue.type;
    }

    @NonNull
    public static String f(@NonNull String str) {
        String guessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        return guessContentTypeFromName == null ? "text/plain" : guessContentTypeFromName;
    }

    @NonNull
    private static InputStream g(@NonNull String str, @NonNull InputStream inputStream) throws IOException {
        return str.endsWith(".svgz") ? new GZIPInputStream(inputStream) : inputStream;
    }

    @NonNull
    public static InputStream i(@NonNull File file) throws FileNotFoundException, IOException {
        return g(file.getPath(), new FileInputStream(file));
    }

    @NonNull
    private static String k(@NonNull String str) {
        return (str.length() <= 1 || str.charAt(0) != '/') ? str : str.substring(1);
    }

    @NonNull
    public InputStream h(@NonNull String str) throws IOException {
        String k10 = k(str);
        return g(k10, this.f15206a.getAssets().open(k10, 2));
    }

    @NonNull
    public InputStream j(@NonNull String str) throws Resources.NotFoundException, IOException {
        String k10 = k(str);
        String[] split = k10.split(b.K, -1);
        if (split.length == 2) {
            String str2 = split[0];
            String str3 = split[1];
            int lastIndexOf = str3.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str3 = str3.substring(0, lastIndexOf);
            }
            int d10 = d(str2, str3);
            int e10 = e(d10);
            if (e10 == 3) {
                return g(k10, this.f15206a.getResources().openRawResource(d10));
            }
            throw new IOException(String.format("Expected %s resource to be of TYPE_STRING but was %d", new Object[]{k10, Integer.valueOf(e10)}));
        }
        throw new IllegalArgumentException("Incorrect resource path: " + k10);
    }
}
