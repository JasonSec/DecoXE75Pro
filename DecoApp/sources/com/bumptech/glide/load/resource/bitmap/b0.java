package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.util.m;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

interface b0 {

    public static final class a implements b0 {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f19332a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ImageHeaderParser> f19333b;

        /* renamed from: c  reason: collision with root package name */
        private final com.bumptech.glide.load.engine.bitmap_recycle.b f19334c;

        a(byte[] bArr, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
            this.f19332a = bArr;
            this.f19333b = list;
            this.f19334c = bVar;
        }

        @Nullable
        public Bitmap a(BitmapFactory.Options options) {
            byte[] bArr = this.f19332a;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }

        public void b() {
        }

        public int c() throws IOException {
            return com.bumptech.glide.load.b.c(this.f19333b, ByteBuffer.wrap(this.f19332a), this.f19334c);
        }

        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.b.g(this.f19333b, ByteBuffer.wrap(this.f19332a));
        }
    }

    public static final class b implements b0 {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f19335a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ImageHeaderParser> f19336b;

        /* renamed from: c  reason: collision with root package name */
        private final com.bumptech.glide.load.engine.bitmap_recycle.b f19337c;

        b(ByteBuffer byteBuffer, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
            this.f19335a = byteBuffer;
            this.f19336b = list;
            this.f19337c = bVar;
        }

        private InputStream e() {
            return com.bumptech.glide.util.a.g(com.bumptech.glide.util.a.d(this.f19335a));
        }

        @Nullable
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), (Rect) null, options);
        }

        public void b() {
        }

        public int c() throws IOException {
            return com.bumptech.glide.load.b.c(this.f19336b, com.bumptech.glide.util.a.d(this.f19335a), this.f19337c);
        }

        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.b.g(this.f19336b, com.bumptech.glide.util.a.d(this.f19335a));
        }
    }

    public static final class c implements b0 {

        /* renamed from: a  reason: collision with root package name */
        private final File f19338a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ImageHeaderParser> f19339b;

        /* renamed from: c  reason: collision with root package name */
        private final com.bumptech.glide.load.engine.bitmap_recycle.b f19340c;

        c(File file, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
            this.f19338a = file;
            this.f19339b = list;
            this.f19340c = bVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x001d A[SYNTHETIC, Splitter:B:13:0x001d] */
        @androidx.annotation.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public android.graphics.Bitmap a(android.graphics.BitmapFactory.Options r5) throws java.io.FileNotFoundException {
            /*
                r4 = this;
                r0 = 0
                com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream r1 = new com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream     // Catch:{ all -> 0x001a }
                java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x001a }
                java.io.File r3 = r4.f19338a     // Catch:{ all -> 0x001a }
                r2.<init>(r3)     // Catch:{ all -> 0x001a }
                com.bumptech.glide.load.engine.bitmap_recycle.b r3 = r4.f19340c     // Catch:{ all -> 0x001a }
                r1.<init>(r2, r3)     // Catch:{ all -> 0x001a }
                android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r1, r0, r5)     // Catch:{ all -> 0x0017 }
                r1.close()     // Catch:{ IOException -> 0x0016 }
            L_0x0016:
                return r5
            L_0x0017:
                r5 = move-exception
                r0 = r1
                goto L_0x001b
            L_0x001a:
                r5 = move-exception
            L_0x001b:
                if (r0 == 0) goto L_0x0020
                r0.close()     // Catch:{ IOException -> 0x0020 }
            L_0x0020:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.b0.c.a(android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
        }

        public void b() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0023 A[SYNTHETIC, Splitter:B:13:0x0023] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int c() throws java.io.IOException {
            /*
                r5 = this;
                r0 = 0
                com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream r1 = new com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream     // Catch:{ all -> 0x001d }
                java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x001d }
                java.io.File r3 = r5.f19338a     // Catch:{ all -> 0x001d }
                r2.<init>(r3)     // Catch:{ all -> 0x001d }
                com.bumptech.glide.load.engine.bitmap_recycle.b r3 = r5.f19340c     // Catch:{ all -> 0x001d }
                r1.<init>(r2, r3)     // Catch:{ all -> 0x001d }
                java.util.List<com.bumptech.glide.load.ImageHeaderParser> r0 = r5.f19339b     // Catch:{ all -> 0x001b }
                com.bumptech.glide.load.engine.bitmap_recycle.b r2 = r5.f19340c     // Catch:{ all -> 0x001b }
                int r0 = com.bumptech.glide.load.b.b(r0, r1, r2)     // Catch:{ all -> 0x001b }
                r1.close()     // Catch:{ IOException -> 0x001a }
            L_0x001a:
                return r0
            L_0x001b:
                r0 = move-exception
                goto L_0x0021
            L_0x001d:
                r1 = move-exception
                r4 = r1
                r1 = r0
                r0 = r4
            L_0x0021:
                if (r1 == 0) goto L_0x0026
                r1.close()     // Catch:{ IOException -> 0x0026 }
            L_0x0026:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.b0.c.c():int");
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0023 A[SYNTHETIC, Splitter:B:13:0x0023] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.bumptech.glide.load.ImageHeaderParser.ImageType d() throws java.io.IOException {
            /*
                r5 = this;
                r0 = 0
                com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream r1 = new com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream     // Catch:{ all -> 0x001d }
                java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x001d }
                java.io.File r3 = r5.f19338a     // Catch:{ all -> 0x001d }
                r2.<init>(r3)     // Catch:{ all -> 0x001d }
                com.bumptech.glide.load.engine.bitmap_recycle.b r3 = r5.f19340c     // Catch:{ all -> 0x001d }
                r1.<init>(r2, r3)     // Catch:{ all -> 0x001d }
                java.util.List<com.bumptech.glide.load.ImageHeaderParser> r0 = r5.f19339b     // Catch:{ all -> 0x001b }
                com.bumptech.glide.load.engine.bitmap_recycle.b r2 = r5.f19340c     // Catch:{ all -> 0x001b }
                com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = com.bumptech.glide.load.b.f(r0, r1, r2)     // Catch:{ all -> 0x001b }
                r1.close()     // Catch:{ IOException -> 0x001a }
            L_0x001a:
                return r0
            L_0x001b:
                r0 = move-exception
                goto L_0x0021
            L_0x001d:
                r1 = move-exception
                r4 = r1
                r1 = r0
                r0 = r4
            L_0x0021:
                if (r1 == 0) goto L_0x0026
                r1.close()     // Catch:{ IOException -> 0x0026 }
            L_0x0026:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.b0.c.d():com.bumptech.glide.load.ImageHeaderParser$ImageType");
        }
    }

    public static final class d implements b0 {

        /* renamed from: a  reason: collision with root package name */
        private final k f19341a;

        /* renamed from: b  reason: collision with root package name */
        private final com.bumptech.glide.load.engine.bitmap_recycle.b f19342b;

        /* renamed from: c  reason: collision with root package name */
        private final List<ImageHeaderParser> f19343c;

        d(InputStream inputStream, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
            this.f19342b = (com.bumptech.glide.load.engine.bitmap_recycle.b) m.d(bVar);
            this.f19343c = (List) m.d(list);
            this.f19341a = new k(inputStream, bVar);
        }

        @Nullable
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f19341a.a(), (Rect) null, options);
        }

        public void b() {
            this.f19341a.c();
        }

        public int c() throws IOException {
            return com.bumptech.glide.load.b.b(this.f19343c, this.f19341a.a(), this.f19342b);
        }

        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.b.f(this.f19343c, this.f19341a.a(), this.f19342b);
        }
    }

    @RequiresApi(21)
    public static final class e implements b0 {

        /* renamed from: a  reason: collision with root package name */
        private final com.bumptech.glide.load.engine.bitmap_recycle.b f19344a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ImageHeaderParser> f19345b;

        /* renamed from: c  reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f19346c;

        e(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
            this.f19344a = (com.bumptech.glide.load.engine.bitmap_recycle.b) m.d(bVar);
            this.f19345b = (List) m.d(list);
            this.f19346c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Nullable
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f19346c.a().getFileDescriptor(), (Rect) null, options);
        }

        public void b() {
        }

        public int c() throws IOException {
            return com.bumptech.glide.load.b.a(this.f19345b, this.f19346c, this.f19344a);
        }

        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.b.e(this.f19345b, this.f19346c, this.f19344a);
        }
    }

    @Nullable
    Bitmap a(BitmapFactory.Options options) throws IOException;

    void b();

    int c() throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;
}
