package org.libpag;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.libpag.c;

class HardwareDecoder {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicInteger f103531g = new AtomicInteger();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public VideoSurface f103532a = null;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public MediaCodec f103533b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f103534c = true;

    /* renamed from: d  reason: collision with root package name */
    private MediaCodec.BufferInfo f103535d = new MediaCodec.BufferInfo();

    /* renamed from: e  reason: collision with root package name */
    private int f103536e = -1;

    /* renamed from: f  reason: collision with root package name */
    private boolean f103537f = false;

    class a implements c.b {

        /* renamed from: a  reason: collision with root package name */
        private MediaCodec f103538a;

        /* renamed from: b  reason: collision with root package name */
        private long f103539b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MediaFormat f103540c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ VideoSurface f103541d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ MediaCodec[] f103542e;

        a(MediaFormat mediaFormat, VideoSurface videoSurface, MediaCodec[] mediaCodecArr) {
            this.f103540c = mediaFormat;
            this.f103541d = videoSurface;
            this.f103542e = mediaCodecArr;
        }

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0012 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(boolean r5) {
            /*
                r4 = this;
                if (r5 == 0) goto L_0x003d
                android.media.MediaCodec r0 = r4.f103538a
                if (r0 == 0) goto L_0x003d
                long r0 = android.os.SystemClock.uptimeMillis()
                long r2 = r4.f103539b
                long r0 = r0 - r2
                android.media.MediaCodec r2 = r4.f103538a     // Catch:{ Exception -> 0x0012 }
                r2.stop()     // Catch:{ Exception -> 0x0012 }
            L_0x0012:
                android.media.MediaCodec r2 = r4.f103538a     // Catch:{ Exception -> 0x0017 }
                r2.release()     // Catch:{ Exception -> 0x0017 }
            L_0x0017:
                r2 = 0
                r4.f103538a = r2
                org.libpag.VideoSurface r2 = r4.f103541d
                r2.a()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "init decoder timeout. cost: "
                r2.append(r3)
                r2.append(r0)
                java.lang.String r0 = "ms"
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                r1.printStackTrace()
            L_0x003d:
                if (r5 != 0) goto L_0x0046
                android.media.MediaCodec[] r5 = r4.f103542e
                android.media.MediaCodec r0 = r4.f103538a
                r1 = 0
                r5[r1] = r0
            L_0x0046:
                java.util.concurrent.atomic.AtomicInteger r5 = org.libpag.HardwareDecoder.f103531g
                r5.getAndDecrement()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.HardwareDecoder.a.a(boolean):void");
        }

        public void run() {
            this.f103539b = SystemClock.uptimeMillis();
            try {
                MediaCodec createDecoderByType = MediaCodec.createDecoderByType(this.f103540c.getString("mime"));
                this.f103538a = createDecoderByType;
                createDecoderByType.configure(this.f103540c, this.f103541d.getInputSurface(), (MediaCrypto) null, 0);
                this.f103538a.start();
            } catch (Exception unused) {
                Log.e("HardwareDecoder", "create and config hardware decoder have exception");
                MediaCodec mediaCodec = this.f103538a;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    this.f103538a = null;
                    this.f103541d.a();
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            try {
                HardwareDecoder.this.f103533b.stop();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            try {
                HardwareDecoder.this.f103533b.release();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            MediaCodec unused = HardwareDecoder.this.f103533b = null;
            HardwareDecoder.this.f103532a.a();
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f103544a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ HandlerThread f103545b;

        class a implements Runnable {
            a() {
            }

            public void run() {
                c.this.f103545b.quitSafely();
            }
        }

        c(Runnable runnable, HandlerThread handlerThread) {
            this.f103544a = runnable;
            this.f103545b = handlerThread;
        }

        public void run() {
            this.f103544a.run();
            HardwareDecoder.f103531g.getAndDecrement();
            new Handler(Looper.getMainLooper()).post(new a());
        }
    }

    HardwareDecoder() {
    }

    private static HardwareDecoder Create(MediaFormat mediaFormat) {
        VideoSurface a10;
        AtomicInteger atomicInteger = f103531g;
        if (atomicInteger.get() >= 10 || (a10 = VideoSurface.a(mediaFormat.getInteger("width"), mediaFormat.getInteger("height"))) == null) {
            return null;
        }
        atomicInteger.getAndIncrement();
        HandlerThread handlerThread = new HandlerThread("libpag_GPUDecoder_init_decoder");
        try {
            handlerThread.start();
            MediaCodec[] mediaCodecArr = {null};
            boolean a11 = new c(handlerThread.getLooper()).a(new a(mediaFormat, a10, mediaCodecArr), 2000);
            handlerThread.quitSafely();
            if (!a11) {
                return null;
            }
            HardwareDecoder hardwareDecoder = new HardwareDecoder();
            hardwareDecoder.f103532a = a10;
            hardwareDecoder.f103533b = mediaCodecArr[0];
            return hardwareDecoder;
        } catch (Error | Exception e10) {
            e10.printStackTrace();
            f103531g.getAndDecrement();
            return null;
        }
    }

    private int dequeueInputBuffer() {
        try {
            return this.f103533b.dequeueInputBuffer(1000);
        } catch (Error | Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    private int dequeueOutputBuffer() {
        try {
            return this.f103533b.dequeueOutputBuffer(this.f103535d, 1000);
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    private ByteBuffer getInputBuffer(int i10) {
        try {
            return this.f103533b.getInputBuffer(i10);
        } catch (Error | Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private VideoSurface getVideoSurface() {
        return this.f103532a;
    }

    private int onDecodeFrame() {
        releaseOutputBuffer();
        try {
            int dequeueOutputBuffer = dequeueOutputBuffer();
            if ((this.f103535d.flags & 4) == 0) {
                if (dequeueOutputBuffer >= 0) {
                    this.f103536e = dequeueOutputBuffer;
                }
                return this.f103536e != -1 ? 0 : -1;
            } else if (dequeueOutputBuffer < 0) {
                return -3;
            } else {
                this.f103536e = dequeueOutputBuffer;
                return -3;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return -2;
        }
    }

    private int onEndOfStream() {
        int dequeueInputBuffer = dequeueInputBuffer();
        if (dequeueInputBuffer >= 0) {
            return queueInputBuffer(dequeueInputBuffer, 0, 0, 0, 4);
        }
        return -1;
    }

    private void onFlush() {
        if (!this.f103534c) {
            try {
                this.f103533b.flush();
                this.f103535d = new MediaCodec.BufferInfo();
                this.f103536e = -1;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private void onRelease() {
        if (!this.f103537f) {
            this.f103537f = true;
            releaseOutputBuffer();
            releaseDecoder();
        }
    }

    private boolean onRenderFrame() {
        int i10 = this.f103536e;
        if (i10 == -1) {
            return false;
        }
        int releaseOutputBuffer = releaseOutputBuffer(i10, true);
        this.f103536e = -1;
        return releaseOutputBuffer == 0;
    }

    private int onSendBytes(ByteBuffer byteBuffer, long j10) {
        int dequeueInputBuffer = dequeueInputBuffer();
        if (dequeueInputBuffer < 0) {
            return -1;
        }
        ByteBuffer inputBuffer = getInputBuffer(dequeueInputBuffer);
        if (inputBuffer == null) {
            return -2;
        }
        inputBuffer.clear();
        byteBuffer.position(0);
        inputBuffer.put(byteBuffer);
        return queueInputBuffer(dequeueInputBuffer, 0, byteBuffer.limit(), j10, 0);
    }

    private long presentationTime() {
        return this.f103535d.presentationTimeUs;
    }

    private int queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f103533b.queueInputBuffer(i10, i11, i12, j10, i13);
            this.f103534c = false;
            return 0;
        } catch (Error | Exception e10) {
            e10.printStackTrace();
            return -2;
        }
    }

    private void releaseAsync(Runnable runnable) {
        if (runnable != null) {
            f103531g.getAndIncrement();
            HandlerThread handlerThread = new HandlerThread("libpag_GPUDecoder_release_decoder");
            try {
                handlerThread.start();
                new Handler(handlerThread.getLooper()).post(new c(runnable, handlerThread));
            } catch (Error | Exception e10) {
                e10.printStackTrace();
                runnable.run();
            }
        }
    }

    private void releaseDecoder() {
        if (this.f103533b != null) {
            releaseAsync(new b());
        }
    }

    private int releaseOutputBuffer(int i10, boolean z10) {
        try {
            this.f103533b.releaseOutputBuffer(i10, z10);
            return 0;
        } catch (Error | Exception e10) {
            e10.printStackTrace();
            return -2;
        }
    }

    private void releaseOutputBuffer() {
        int i10 = this.f103536e;
        if (i10 != -1) {
            releaseOutputBuffer(i10, false);
            this.f103536e = -1;
        }
    }
}
