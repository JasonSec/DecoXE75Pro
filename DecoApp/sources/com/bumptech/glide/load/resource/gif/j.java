package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public class j implements g<InputStream, c> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f19506d = "StreamGifDecoder";

    /* renamed from: a  reason: collision with root package name */
    private final List<ImageHeaderParser> f19507a;

    /* renamed from: b  reason: collision with root package name */
    private final g<ByteBuffer, c> f19508b;

    /* renamed from: c  reason: collision with root package name */
    private final b f19509c;

    public j(List<ImageHeaderParser> list, g<ByteBuffer, c> gVar, b bVar) {
        this.f19507a = list;
        this.f19508b = gVar;
        this.f19509c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e10) {
            if (!Log.isLoggable(f19506d, 5)) {
                return null;
            }
            Log.w(f19506d, "Error reading data from stream", e10);
            return null;
        }
    }

    /* renamed from: c */
    public s<c> b(@NonNull InputStream inputStream, int i10, int i11, @NonNull f fVar) throws IOException {
        byte[] e10 = e(inputStream);
        if (e10 == null) {
            return null;
        }
        return this.f19508b.b(ByteBuffer.wrap(e10), i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull InputStream inputStream, @NonNull f fVar) throws IOException {
        return !((Boolean) fVar.c(i.f19505b)).booleanValue() && com.bumptech.glide.load.b.f(this.f19507a, inputStream, this.f19509c) == ImageHeaderParser.ImageType.GIF;
    }
}
