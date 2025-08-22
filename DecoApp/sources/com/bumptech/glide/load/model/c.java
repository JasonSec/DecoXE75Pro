package com.bumptech.glide.load.model;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.a;
import com.bumptech.glide.load.f;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

public class c implements a<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19116a = "ByteBufferEncoder";

    /* renamed from: c */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull f fVar) {
        try {
            com.bumptech.glide.util.a.f(byteBuffer, file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable(f19116a, 3)) {
                Log.d(f19116a, "Failed to write data", e10);
            }
            return false;
        }
    }
}
