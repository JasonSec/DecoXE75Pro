package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.h;
import com.bumptech.glide.util.a;
import java.io.File;
import java.io.IOException;

public class d implements h<c> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19475a = "GifEncoder";

    @NonNull
    public EncodeStrategy b(@NonNull f fVar) {
        return EncodeStrategy.SOURCE;
    }

    /* renamed from: c */
    public boolean a(@NonNull s<c> sVar, @NonNull File file, @NonNull f fVar) {
        try {
            a.f(sVar.get().f(), file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable(f19475a, 5)) {
                Log.w(f19475a, "Failed to encode GIF drawable data", e10);
            }
            return false;
        }
    }
}
