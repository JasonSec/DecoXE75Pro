package androidx.webkit;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public final class p {

    /* renamed from: b  reason: collision with root package name */
    private static final String f15261b = "WebViewAssetLoader";

    /* renamed from: c  reason: collision with root package name */
    public static final String f15262c = "appassets.androidplatform.net";

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f15263a;

    public static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private androidx.webkit.internal.a f15264a;

        public a(@NonNull Context context) {
            this.f15264a = new androidx.webkit.internal.a(context);
        }

        @VisibleForTesting
        a(@NonNull androidx.webkit.internal.a aVar) {
            this.f15264a = aVar;
        }

        @WorkerThread
        @Nullable
        public WebResourceResponse a(@NonNull String str) {
            try {
                return new WebResourceResponse(androidx.webkit.internal.a.f(str), (String) null, this.f15264a.h(str));
            } catch (IOException e10) {
                Log.e(p.f15261b, "Error opening asset path: " + str, e10);
                return new WebResourceResponse((String) null, (String) null, (InputStream) null);
            }
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f15265a = false;

        /* renamed from: b  reason: collision with root package name */
        private String f15266b = p.f15262c;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private List<e> f15267c = new ArrayList();

        @NonNull
        public b a(@NonNull String str, @NonNull d dVar) {
            this.f15267c.add(new e(this.f15266b, str, this.f15265a, dVar));
            return this;
        }

        @NonNull
        public p b() {
            return new p(this.f15267c);
        }

        @NonNull
        public b c(@NonNull String str) {
            this.f15266b = str;
            return this;
        }

        @NonNull
        public b d(boolean z10) {
            this.f15265a = z10;
            return this;
        }
    }

    public static final class c implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f15268b = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final File f15269a;

        public c(@NonNull Context context, @NonNull File file) {
            try {
                this.f15269a = new File(androidx.webkit.internal.a.a(file));
                if (!b(context)) {
                    throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
                }
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e10);
            }
        }

        private boolean b(@NonNull Context context) throws IOException {
            String a10 = androidx.webkit.internal.a.a(this.f15269a);
            String a11 = androidx.webkit.internal.a.a(context.getCacheDir());
            String a12 = androidx.webkit.internal.a.a(androidx.webkit.internal.a.c(context));
            if ((!a10.startsWith(a11) && !a10.startsWith(a12)) || a10.equals(a11) || a10.equals(a12)) {
                return false;
            }
            for (String str : f15268b) {
                if (a10.startsWith(a12 + str)) {
                    return false;
                }
            }
            return true;
        }

        @WorkerThread
        @NonNull
        public WebResourceResponse a(@NonNull String str) {
            try {
                File b10 = androidx.webkit.internal.a.b(this.f15269a, str);
                if (b10 != null) {
                    return new WebResourceResponse(androidx.webkit.internal.a.f(str), (String) null, androidx.webkit.internal.a.i(b10));
                }
                Log.e(p.f15261b, String.format("The requested file: %s is outside the mounted directory: %s", new Object[]{str, this.f15269a}));
                return new WebResourceResponse((String) null, (String) null, (InputStream) null);
            } catch (IOException e10) {
                Log.e(p.f15261b, "Error opening the requested path: " + str, e10);
            }
        }
    }

    public interface d {
        @WorkerThread
        @Nullable
        WebResourceResponse a(@NonNull String str);
    }

    @VisibleForTesting
    static class e {

        /* renamed from: e  reason: collision with root package name */
        static final String f15270e = "http";

        /* renamed from: f  reason: collision with root package name */
        static final String f15271f = "https";

        /* renamed from: a  reason: collision with root package name */
        final boolean f15272a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final String f15273b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        final String f15274c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        final d f15275d;

        e(@NonNull String str, @NonNull String str2, boolean z10, @NonNull d dVar) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            } else if (str2.endsWith(com.tplink.tpm5.component.more.wan.b.K)) {
                this.f15273b = str;
                this.f15274c = str2;
                this.f15272a = z10;
                this.f15275d = dVar;
            } else {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
        }

        @WorkerThread
        @NonNull
        public String a(@NonNull String str) {
            return str.replaceFirst(this.f15274c, "");
        }

        @WorkerThread
        @Nullable
        public d b(@NonNull Uri uri) {
            if (uri.getScheme().equals("http") && !this.f15272a) {
                return null;
            }
            if ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(this.f15273b) && uri.getPath().startsWith(this.f15274c)) {
                return this.f15275d;
            }
            return null;
        }
    }

    public static final class f implements d {

        /* renamed from: a  reason: collision with root package name */
        private androidx.webkit.internal.a f15276a;

        public f(@NonNull Context context) {
            this.f15276a = new androidx.webkit.internal.a(context);
        }

        @VisibleForTesting
        f(@NonNull androidx.webkit.internal.a aVar) {
            this.f15276a = aVar;
        }

        @WorkerThread
        @Nullable
        public WebResourceResponse a(@NonNull String str) {
            String str2;
            StringBuilder sb2;
            try {
                return new WebResourceResponse(androidx.webkit.internal.a.f(str), (String) null, this.f15276a.j(str));
            } catch (Resources.NotFoundException e10) {
                e = e10;
                sb2 = new StringBuilder();
                str2 = "Resource not found from the path: ";
                sb2.append(str2);
                sb2.append(str);
                Log.e(p.f15261b, sb2.toString(), e);
                return new WebResourceResponse((String) null, (String) null, (InputStream) null);
            } catch (IOException e11) {
                e = e11;
                sb2 = new StringBuilder();
                str2 = "Error opening resource from the path: ";
                sb2.append(str2);
                sb2.append(str);
                Log.e(p.f15261b, sb2.toString(), e);
                return new WebResourceResponse((String) null, (String) null, (InputStream) null);
            }
        }
    }

    p(@NonNull List<e> list) {
        this.f15263a = list;
    }

    @WorkerThread
    @Nullable
    public WebResourceResponse a(@NonNull Uri uri) {
        WebResourceResponse a10;
        for (e next : this.f15263a) {
            d b10 = next.b(uri);
            if (b10 != null && (a10 = b10.a(next.a(uri.getPath()))) != null) {
                return a10;
            }
        }
        return null;
    }
}
