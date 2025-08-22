package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Deprecated
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class e extends FileProvider {

    /* renamed from: q  reason: collision with root package name */
    private static final String f2551q = "BrowserServiceFP";

    /* renamed from: r  reason: collision with root package name */
    private static final String f2552r = ".image_provider";

    /* renamed from: s  reason: collision with root package name */
    private static final String f2553s = "content";

    /* renamed from: t  reason: collision with root package name */
    private static final String f2554t = "image_provider";

    /* renamed from: u  reason: collision with root package name */
    private static final String f2555u = "image_provider_images/";

    /* renamed from: v  reason: collision with root package name */
    private static final String f2556v = ".png";

    /* renamed from: w  reason: collision with root package name */
    private static final String f2557w = "image_provider_uris";

    /* renamed from: x  reason: collision with root package name */
    private static final String f2558x = "last_cleanup_time";

    /* renamed from: y  reason: collision with root package name */
    static Object f2559y = new Object();

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ContentResolver f2560a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Uri f2561b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.b f2562c;

        a(ContentResolver contentResolver, Uri uri, androidx.concurrent.futures.b bVar) {
            this.f2560a = contentResolver;
            this.f2561b = uri;
            this.f2562c = bVar;
        }

        public void run() {
            try {
                ParcelFileDescriptor openFileDescriptor = this.f2560a.openFileDescriptor(this.f2561b, "r");
                if (openFileDescriptor == null) {
                    this.f2562c.setException(new FileNotFoundException());
                    return;
                }
                Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(openFileDescriptor.getFileDescriptor());
                openFileDescriptor.close();
                if (decodeFileDescriptor == null) {
                    this.f2562c.setException(new IOException("File could not be decoded."));
                } else {
                    this.f2562c.set(decodeFileDescriptor);
                }
            } catch (IOException e10) {
                this.f2562c.setException(e10);
            }
        }
    }

    private static class b extends AsyncTask<Void, Void, Void> {

        /* renamed from: b  reason: collision with root package name */
        private static final long f2563b;

        /* renamed from: c  reason: collision with root package name */
        private static final long f2564c;

        /* renamed from: d  reason: collision with root package name */
        private static final long f2565d;

        /* renamed from: a  reason: collision with root package name */
        private final Context f2566a;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            f2563b = timeUnit.toMillis(7);
            f2564c = timeUnit.toMillis(7);
            f2565d = timeUnit.toMillis(1);
        }

        b(Context context) {
            this.f2566a = context.getApplicationContext();
        }

        private static boolean b(File file) {
            return file.getName().endsWith("..png");
        }

        private static boolean c(SharedPreferences sharedPreferences) {
            return System.currentTimeMillis() > sharedPreferences.getLong(e.f2558x, System.currentTimeMillis()) + f2564c;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            SharedPreferences sharedPreferences = this.f2566a.getSharedPreferences(this.f2566a.getPackageName() + e.f2552r, 0);
            if (!c(sharedPreferences)) {
                return null;
            }
            synchronized (e.f2559y) {
                File file = new File(this.f2566a.getFilesDir(), e.f2554t);
                if (!file.exists()) {
                    return null;
                }
                File[] listFiles = file.listFiles();
                long currentTimeMillis = System.currentTimeMillis() - f2563b;
                boolean z10 = true;
                for (File file2 : listFiles) {
                    if (b(file2)) {
                        if (file2.lastModified() < currentTimeMillis && !file2.delete()) {
                            Log.e(e.f2551q, "Fail to delete image: " + file2.getAbsoluteFile());
                            z10 = false;
                        }
                    }
                }
                long currentTimeMillis2 = z10 ? System.currentTimeMillis() : (System.currentTimeMillis() - f2564c) + f2565d;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong(e.f2558x, currentTimeMillis2);
                edit.apply();
                return null;
            }
        }
    }

    private static class c extends AsyncTask<String, Void, Void> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f2567a;

        /* renamed from: b  reason: collision with root package name */
        private final String f2568b;

        /* renamed from: c  reason: collision with root package name */
        private final Bitmap f2569c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f2570d;

        /* renamed from: e  reason: collision with root package name */
        private final androidx.concurrent.futures.b<Uri> f2571e;

        c(Context context, String str, Bitmap bitmap, Uri uri, androidx.concurrent.futures.b<Uri> bVar) {
            this.f2567a = context.getApplicationContext();
            this.f2568b = str;
            this.f2569c = bitmap;
            this.f2570d = uri;
            this.f2571e = bVar;
        }

        private void c(File file) {
            FileOutputStream fileOutputStream;
            androidx.core.util.b bVar = new androidx.core.util.b(file);
            try {
                fileOutputStream = bVar.h();
                try {
                    this.f2569c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bVar.c(fileOutputStream);
                    this.f2571e.set(this.f2570d);
                } catch (IOException e10) {
                    e = e10;
                }
            } catch (IOException e11) {
                e = e11;
                fileOutputStream = null;
                bVar.b(fileOutputStream);
                this.f2571e.setException(e);
            }
        }

        private void d() {
            File file = new File(this.f2567a.getFilesDir(), e.f2554t);
            synchronized (e.f2559y) {
                if (file.exists() || file.mkdir()) {
                    File file2 = new File(file, this.f2568b + e.f2556v);
                    if (file2.exists()) {
                        this.f2571e.set(this.f2570d);
                    } else {
                        c(file2);
                    }
                    file2.setLastModified(System.currentTimeMillis());
                    return;
                }
                this.f2571e.setException(new IOException("Could not create file directory."));
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(String... strArr) {
            d();
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(Void voidR) {
            new b(this.f2567a).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    private static Uri j(Context context, String str) {
        return new Uri.Builder().scheme(f2553s).authority(context.getPackageName() + f2552r).path(f2555u + str + f2556v).build();
    }

    public static void k(@NonNull Intent intent, @Nullable List<Uri> list, @NonNull Context context) {
        if (list != null && list.size() != 0) {
            ContentResolver contentResolver = context.getContentResolver();
            intent.addFlags(1);
            ClipData newUri = ClipData.newUri(contentResolver, f2557w, list.get(0));
            for (int i10 = 1; i10 < list.size(); i10++) {
                newUri.addItem(new ClipData.Item(list.get(i10)));
            }
            intent.setClipData(newUri);
        }
    }

    @NonNull
    public static e3.a<Bitmap> l(@NonNull ContentResolver contentResolver, @NonNull Uri uri) {
        androidx.concurrent.futures.b a10 = androidx.concurrent.futures.b.a();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new a(contentResolver, uri, a10));
        return a10;
    }

    @UiThread
    @NonNull
    public static androidx.concurrent.futures.b<Uri> m(@NonNull Context context, @NonNull Bitmap bitmap, @NonNull String str, int i10) {
        String str2 = str + "_" + Integer.toString(i10);
        Uri j10 = j(context, str2);
        androidx.concurrent.futures.b<Uri> a10 = androidx.concurrent.futures.b.a();
        new c(context, str2, bitmap, j10, a10).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return a10;
    }
}
