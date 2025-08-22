package androidx.print;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;

public final class a {

    /* renamed from: g  reason: collision with root package name */
    private static final String f13001g = "PrintHelper";

    /* renamed from: h  reason: collision with root package name */
    private static final int f13002h = 3500;

    /* renamed from: i  reason: collision with root package name */
    static final boolean f13003i = true;

    /* renamed from: j  reason: collision with root package name */
    static final boolean f13004j = true;

    /* renamed from: k  reason: collision with root package name */
    public static final int f13005k = 1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f13006l = 2;
    @SuppressLint({"InlinedApi"})

    /* renamed from: m  reason: collision with root package name */
    public static final int f13007m = 1;
    @SuppressLint({"InlinedApi"})

    /* renamed from: n  reason: collision with root package name */
    public static final int f13008n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f13009o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f13010p = 2;

    /* renamed from: a  reason: collision with root package name */
    final Context f13011a;

    /* renamed from: b  reason: collision with root package name */
    BitmapFactory.Options f13012b = null;

    /* renamed from: c  reason: collision with root package name */
    final Object f13013c = new Object();

    /* renamed from: d  reason: collision with root package name */
    int f13014d = 2;

    /* renamed from: e  reason: collision with root package name */
    int f13015e = 2;

    /* renamed from: f  reason: collision with root package name */
    int f13016f = 1;

    /* renamed from: androidx.print.a$a  reason: collision with other inner class name */
    class C0122a extends AsyncTask<Void, Void, Throwable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CancellationSignal f13017a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrintAttributes f13018b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Bitmap f13019c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PrintAttributes f13020d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f13021e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptor f13022f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ PrintDocumentAdapter.WriteResultCallback f13023g;

        C0122a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, Bitmap bitmap, PrintAttributes printAttributes2, int i10, ParcelFileDescriptor parcelFileDescriptor, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.f13017a = cancellationSignal;
            this.f13018b = printAttributes;
            this.f13019c = bitmap;
            this.f13020d = printAttributes2;
            this.f13021e = i10;
            this.f13022f = parcelFileDescriptor;
            this.f13023g = writeResultCallback;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x009f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:36:0x00bf */
        /* JADX WARNING: Missing exception handler attribute for start block: B:46:0x00d2 */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00a3 A[Catch:{ all -> 0x00c7, all -> 0x00da }] */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00c3 A[Catch:{ all -> 0x00c7, all -> 0x00da }] */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00d6 A[Catch:{ all -> 0x00c7, all -> 0x00da }] */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Throwable doInBackground(java.lang.Void... r9) {
            /*
                r8 = this;
                android.os.CancellationSignal r9 = r8.f13017a     // Catch:{ all -> 0x00da }
                boolean r9 = r9.isCanceled()     // Catch:{ all -> 0x00da }
                r0 = 0
                if (r9 == 0) goto L_0x000a
                return r0
            L_0x000a:
                android.print.pdf.PrintedPdfDocument r9 = new android.print.pdf.PrintedPdfDocument     // Catch:{ all -> 0x00da }
                androidx.print.a r1 = androidx.print.a.this     // Catch:{ all -> 0x00da }
                android.content.Context r1 = r1.f13011a     // Catch:{ all -> 0x00da }
                android.print.PrintAttributes r2 = r8.f13018b     // Catch:{ all -> 0x00da }
                r9.<init>(r1, r2)     // Catch:{ all -> 0x00da }
                android.graphics.Bitmap r1 = r8.f13019c     // Catch:{ all -> 0x00da }
                android.print.PrintAttributes r2 = r8.f13018b     // Catch:{ all -> 0x00da }
                int r2 = r2.getColorMode()     // Catch:{ all -> 0x00da }
                android.graphics.Bitmap r1 = androidx.print.a.a(r1, r2)     // Catch:{ all -> 0x00da }
                android.os.CancellationSignal r2 = r8.f13017a     // Catch:{ all -> 0x00da }
                boolean r2 = r2.isCanceled()     // Catch:{ all -> 0x00da }
                if (r2 == 0) goto L_0x002a
                return r0
            L_0x002a:
                r2 = 1
                android.graphics.pdf.PdfDocument$Page r3 = r9.startPage(r2)     // Catch:{ all -> 0x00c7 }
                boolean r4 = androidx.print.a.f13004j     // Catch:{ all -> 0x00c7 }
                if (r4 == 0) goto L_0x0041
                android.graphics.RectF r2 = new android.graphics.RectF     // Catch:{ all -> 0x00c7 }
                android.graphics.pdf.PdfDocument$PageInfo r5 = r3.getInfo()     // Catch:{ all -> 0x00c7 }
                android.graphics.Rect r5 = r5.getContentRect()     // Catch:{ all -> 0x00c7 }
                r2.<init>(r5)     // Catch:{ all -> 0x00c7 }
                goto L_0x0064
            L_0x0041:
                android.print.pdf.PrintedPdfDocument r5 = new android.print.pdf.PrintedPdfDocument     // Catch:{ all -> 0x00c7 }
                androidx.print.a r6 = androidx.print.a.this     // Catch:{ all -> 0x00c7 }
                android.content.Context r6 = r6.f13011a     // Catch:{ all -> 0x00c7 }
                android.print.PrintAttributes r7 = r8.f13020d     // Catch:{ all -> 0x00c7 }
                r5.<init>(r6, r7)     // Catch:{ all -> 0x00c7 }
                android.graphics.pdf.PdfDocument$Page r2 = r5.startPage(r2)     // Catch:{ all -> 0x00c7 }
                android.graphics.RectF r6 = new android.graphics.RectF     // Catch:{ all -> 0x00c7 }
                android.graphics.pdf.PdfDocument$PageInfo r7 = r2.getInfo()     // Catch:{ all -> 0x00c7 }
                android.graphics.Rect r7 = r7.getContentRect()     // Catch:{ all -> 0x00c7 }
                r6.<init>(r7)     // Catch:{ all -> 0x00c7 }
                r5.finishPage(r2)     // Catch:{ all -> 0x00c7 }
                r5.close()     // Catch:{ all -> 0x00c7 }
                r2 = r6
            L_0x0064:
                int r5 = r1.getWidth()     // Catch:{ all -> 0x00c7 }
                int r6 = r1.getHeight()     // Catch:{ all -> 0x00c7 }
                int r7 = r8.f13021e     // Catch:{ all -> 0x00c7 }
                android.graphics.Matrix r5 = androidx.print.a.d(r5, r6, r2, r7)     // Catch:{ all -> 0x00c7 }
                if (r4 == 0) goto L_0x0075
                goto L_0x0083
            L_0x0075:
                float r4 = r2.left     // Catch:{ all -> 0x00c7 }
                float r6 = r2.top     // Catch:{ all -> 0x00c7 }
                r5.postTranslate(r4, r6)     // Catch:{ all -> 0x00c7 }
                android.graphics.Canvas r4 = r3.getCanvas()     // Catch:{ all -> 0x00c7 }
                r4.clipRect(r2)     // Catch:{ all -> 0x00c7 }
            L_0x0083:
                android.graphics.Canvas r2 = r3.getCanvas()     // Catch:{ all -> 0x00c7 }
                r2.drawBitmap(r1, r5, r0)     // Catch:{ all -> 0x00c7 }
                r9.finishPage(r3)     // Catch:{ all -> 0x00c7 }
                android.os.CancellationSignal r2 = r8.f13017a     // Catch:{ all -> 0x00c7 }
                boolean r2 = r2.isCanceled()     // Catch:{ all -> 0x00c7 }
                if (r2 == 0) goto L_0x00a7
                r9.close()     // Catch:{ all -> 0x00da }
                android.os.ParcelFileDescriptor r9 = r8.f13022f     // Catch:{ all -> 0x00da }
                if (r9 == 0) goto L_0x009f
                r9.close()     // Catch:{ IOException -> 0x009f }
            L_0x009f:
                android.graphics.Bitmap r9 = r8.f13019c     // Catch:{ all -> 0x00da }
                if (r1 == r9) goto L_0x00a6
                r1.recycle()     // Catch:{ all -> 0x00da }
            L_0x00a6:
                return r0
            L_0x00a7:
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x00c7 }
                android.os.ParcelFileDescriptor r3 = r8.f13022f     // Catch:{ all -> 0x00c7 }
                java.io.FileDescriptor r3 = r3.getFileDescriptor()     // Catch:{ all -> 0x00c7 }
                r2.<init>(r3)     // Catch:{ all -> 0x00c7 }
                r9.writeTo(r2)     // Catch:{ all -> 0x00c7 }
                r9.close()     // Catch:{ all -> 0x00da }
                android.os.ParcelFileDescriptor r9 = r8.f13022f     // Catch:{ all -> 0x00da }
                if (r9 == 0) goto L_0x00bf
                r9.close()     // Catch:{ IOException -> 0x00bf }
            L_0x00bf:
                android.graphics.Bitmap r9 = r8.f13019c     // Catch:{ all -> 0x00da }
                if (r1 == r9) goto L_0x00c6
                r1.recycle()     // Catch:{ all -> 0x00da }
            L_0x00c6:
                return r0
            L_0x00c7:
                r0 = move-exception
                r9.close()     // Catch:{ all -> 0x00da }
                android.os.ParcelFileDescriptor r9 = r8.f13022f     // Catch:{ all -> 0x00da }
                if (r9 == 0) goto L_0x00d2
                r9.close()     // Catch:{ IOException -> 0x00d2 }
            L_0x00d2:
                android.graphics.Bitmap r9 = r8.f13019c     // Catch:{ all -> 0x00da }
                if (r1 == r9) goto L_0x00d9
                r1.recycle()     // Catch:{ all -> 0x00da }
            L_0x00d9:
                throw r0     // Catch:{ all -> 0x00da }
            L_0x00da:
                r9 = move-exception
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.print.a.C0122a.doInBackground(java.lang.Void[]):java.lang.Throwable");
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(Throwable th2) {
            if (this.f13017a.isCanceled()) {
                this.f13023g.onWriteCancelled();
            } else if (th2 == null) {
                this.f13023g.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
            } else {
                Log.e(a.f13001g, "Error writing printed content", th2);
                this.f13023g.onWriteFailed((CharSequence) null);
            }
        }
    }

    public interface b {
        void onFinish();
    }

    @RequiresApi(19)
    private class c extends PrintDocumentAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final String f13025a;

        /* renamed from: b  reason: collision with root package name */
        private final int f13026b;

        /* renamed from: c  reason: collision with root package name */
        private final Bitmap f13027c;

        /* renamed from: d  reason: collision with root package name */
        private final b f13028d;

        /* renamed from: e  reason: collision with root package name */
        private PrintAttributes f13029e;

        c(String str, int i10, Bitmap bitmap, b bVar) {
            this.f13025a = str;
            this.f13026b = i10;
            this.f13027c = bitmap;
            this.f13028d = bVar;
        }

        public void onFinish() {
            b bVar = this.f13028d;
            if (bVar != null) {
                bVar.onFinish();
            }
        }

        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.f13029e = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f13025a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.r(this.f13029e, this.f13026b, this.f13027c, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    @RequiresApi(19)
    private class d extends PrintDocumentAdapter {

        /* renamed from: a  reason: collision with root package name */
        final String f13031a;

        /* renamed from: b  reason: collision with root package name */
        final Uri f13032b;

        /* renamed from: c  reason: collision with root package name */
        final b f13033c;

        /* renamed from: d  reason: collision with root package name */
        final int f13034d;

        /* renamed from: e  reason: collision with root package name */
        PrintAttributes f13035e;

        /* renamed from: f  reason: collision with root package name */
        AsyncTask<Uri, Boolean, Bitmap> f13036f;

        /* renamed from: g  reason: collision with root package name */
        Bitmap f13037g = null;

        /* renamed from: androidx.print.a$d$a  reason: collision with other inner class name */
        class C0123a extends AsyncTask<Uri, Boolean, Bitmap> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CancellationSignal f13039a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ PrintAttributes f13040b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ PrintAttributes f13041c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ PrintDocumentAdapter.LayoutResultCallback f13042d;

            /* renamed from: androidx.print.a$d$a$a  reason: collision with other inner class name */
            class C0124a implements CancellationSignal.OnCancelListener {
                C0124a() {
                }

                public void onCancel() {
                    d.this.a();
                    C0123a.this.cancel(false);
                }
            }

            C0123a(CancellationSignal cancellationSignal, PrintAttributes printAttributes, PrintAttributes printAttributes2, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback) {
                this.f13039a = cancellationSignal;
                this.f13040b = printAttributes;
                this.f13041c = printAttributes2;
                this.f13042d = layoutResultCallback;
            }

            /* access modifiers changed from: protected */
            /* renamed from: a */
            public Bitmap doInBackground(Uri... uriArr) {
                try {
                    d dVar = d.this;
                    return a.this.i(dVar.f13032b);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }

            /* access modifiers changed from: protected */
            /* renamed from: b */
            public void onCancelled(Bitmap bitmap) {
                this.f13042d.onLayoutCancelled();
                d.this.f13036f = null;
            }

            /* access modifiers changed from: protected */
            /* renamed from: c */
            public void onPostExecute(Bitmap bitmap) {
                PrintAttributes.MediaSize mediaSize;
                super.onPostExecute(bitmap);
                if (bitmap != null && (!a.f13003i || a.this.f13016f == 0)) {
                    synchronized (this) {
                        mediaSize = d.this.f13035e.getMediaSize();
                    }
                    if (!(mediaSize == null || mediaSize.isPortrait() == a.g(bitmap))) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(90.0f);
                        bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    }
                }
                d.this.f13037g = bitmap;
                if (bitmap != null) {
                    this.f13042d.onLayoutFinished(new PrintDocumentInfo.Builder(d.this.f13031a).setContentType(1).setPageCount(1).build(), true ^ this.f13040b.equals(this.f13041c));
                } else {
                    this.f13042d.onLayoutFailed((CharSequence) null);
                }
                d.this.f13036f = null;
            }

            /* access modifiers changed from: protected */
            public void onPreExecute() {
                this.f13039a.setOnCancelListener(new C0124a());
            }
        }

        d(String str, Uri uri, b bVar, int i10) {
            this.f13031a = str;
            this.f13032b = uri;
            this.f13033c = bVar;
            this.f13034d = i10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            synchronized (a.this.f13013c) {
                a aVar = a.this;
                if (aVar.f13012b != null) {
                    aVar.f13012b = null;
                }
            }
        }

        public void onFinish() {
            super.onFinish();
            a();
            AsyncTask<Uri, Boolean, Bitmap> asyncTask = this.f13036f;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            b bVar = this.f13033c;
            if (bVar != null) {
                bVar.onFinish();
            }
            Bitmap bitmap = this.f13037g;
            if (bitmap != null) {
                bitmap.recycle();
                this.f13037g = null;
            }
        }

        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.f13035e = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.f13037g != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f13031a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.f13036f = new C0123a(cancellationSignal, printAttributes2, printAttributes, layoutResultCallback).execute(new Uri[0]);
            }
        }

        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            a.this.r(this.f13035e, this.f13034d, this.f13037g, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    public a(@NonNull Context context) {
        this.f13011a = context;
    }

    static Bitmap a(Bitmap bitmap, int i10) {
        if (i10 != 1) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.setBitmap((Bitmap) null);
        return createBitmap;
    }

    @RequiresApi(19)
    private static PrintAttributes.Builder b(PrintAttributes printAttributes) {
        PrintAttributes.Builder minMargins = new PrintAttributes.Builder().setMediaSize(printAttributes.getMediaSize()).setResolution(printAttributes.getResolution()).setMinMargins(printAttributes.getMinMargins());
        if (printAttributes.getColorMode() != 0) {
            minMargins.setColorMode(printAttributes.getColorMode());
        }
        if (printAttributes.getDuplexMode() != 0) {
            minMargins.setDuplexMode(printAttributes.getDuplexMode());
        }
        return minMargins;
    }

    static Matrix d(int i10, int i11, RectF rectF, int i12) {
        Matrix matrix = new Matrix();
        float f10 = (float) i10;
        float width = rectF.width() / f10;
        float max = i12 == 2 ? Math.max(width, rectF.height() / ((float) i11)) : Math.min(width, rectF.height() / ((float) i11));
        matrix.postScale(max, max);
        matrix.postTranslate((rectF.width() - (f10 * max)) / 2.0f, (rectF.height() - (((float) i11) * max)) / 2.0f);
        return matrix;
    }

    static boolean g(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0028 A[SYNTHETIC, Splitter:B:19:0x0028] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Bitmap h(android.net.Uri r5, android.graphics.BitmapFactory.Options r6) throws java.io.FileNotFoundException {
        /*
            r4 = this;
            java.lang.String r0 = "close fail "
            java.lang.String r1 = "PrintHelper"
            if (r5 == 0) goto L_0x0031
            android.content.Context r2 = r4.f13011a
            if (r2 == 0) goto L_0x0031
            r3 = 0
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch:{ all -> 0x0025 }
            java.io.InputStream r5 = r2.openInputStream(r5)     // Catch:{ all -> 0x0025 }
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeStream(r5, r3, r6)     // Catch:{ all -> 0x0022 }
            if (r5 == 0) goto L_0x0021
            r5.close()     // Catch:{ IOException -> 0x001d }
            goto L_0x0021
        L_0x001d:
            r5 = move-exception
            android.util.Log.w(r1, r0, r5)
        L_0x0021:
            return r6
        L_0x0022:
            r6 = move-exception
            r3 = r5
            goto L_0x0026
        L_0x0025:
            r6 = move-exception
        L_0x0026:
            if (r3 == 0) goto L_0x0030
            r3.close()     // Catch:{ IOException -> 0x002c }
            goto L_0x0030
        L_0x002c:
            r5 = move-exception
            android.util.Log.w(r1, r0, r5)
        L_0x0030:
            throw r6
        L_0x0031:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "bad argument to loadBitmap"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.print.a.h(android.net.Uri, android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }

    public static boolean q() {
        return true;
    }

    public int c() {
        return this.f13015e;
    }

    public int e() {
        int i10 = this.f13016f;
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public int f() {
        return this.f13014d;
    }

    /* access modifiers changed from: package-private */
    public Bitmap i(Uri uri) throws FileNotFoundException {
        BitmapFactory.Options options;
        if (uri == null || this.f13011a == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        h(uri, options2);
        int i10 = options2.outWidth;
        int i11 = options2.outHeight;
        if (i10 > 0 && i11 > 0) {
            int max = Math.max(i10, i11);
            int i12 = 1;
            while (max > f13002h) {
                max >>>= 1;
                i12 <<= 1;
            }
            if (i12 > 0 && Math.min(i10, i11) / i12 > 0) {
                synchronized (this.f13013c) {
                    options = new BitmapFactory.Options();
                    this.f13012b = options;
                    options.inMutable = true;
                    options.inSampleSize = i12;
                }
                try {
                    Bitmap h10 = h(uri, options);
                    synchronized (this.f13013c) {
                        this.f13012b = null;
                    }
                    return h10;
                } catch (Throwable th2) {
                    synchronized (this.f13013c) {
                        this.f13012b = null;
                        throw th2;
                    }
                }
            }
        }
        return null;
    }

    public void j(@NonNull String str, @NonNull Bitmap bitmap) {
        k(str, bitmap, (b) null);
    }

    public void k(@NonNull String str, @NonNull Bitmap bitmap, @Nullable b bVar) {
        if (bitmap != null) {
            ((PrintManager) this.f13011a.getSystemService("print")).print(str, new c(str, this.f13014d, bitmap, bVar), new PrintAttributes.Builder().setMediaSize(g(bitmap) ? PrintAttributes.MediaSize.UNKNOWN_PORTRAIT : PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE).setColorMode(this.f13015e).build());
        }
    }

    public void l(@NonNull String str, @NonNull Uri uri) throws FileNotFoundException {
        m(str, uri, (b) null);
    }

    public void m(@NonNull String str, @NonNull Uri uri, @Nullable b bVar) throws FileNotFoundException {
        PrintAttributes.MediaSize mediaSize;
        d dVar = new d(str, uri, bVar, this.f13014d);
        PrintManager printManager = (PrintManager) this.f13011a.getSystemService("print");
        PrintAttributes.Builder builder = new PrintAttributes.Builder();
        builder.setColorMode(this.f13015e);
        int i10 = this.f13016f;
        if (i10 == 1 || i10 == 0) {
            mediaSize = PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
        } else {
            if (i10 == 2) {
                mediaSize = PrintAttributes.MediaSize.UNKNOWN_PORTRAIT;
            }
            printManager.print(str, dVar, builder.build());
        }
        builder.setMediaSize(mediaSize);
        printManager.print(str, dVar, builder.build());
    }

    public void n(int i10) {
        this.f13015e = i10;
    }

    public void o(int i10) {
        this.f13016f = i10;
    }

    public void p(int i10) {
        this.f13014d = i10;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(19)
    public void r(PrintAttributes printAttributes, int i10, Bitmap bitmap, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        new C0122a(cancellationSignal, f13004j ? printAttributes : b(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build(), bitmap, printAttributes, i10, parcelFileDescriptor, writeResultCallback).execute(new Void[0]);
    }
}
