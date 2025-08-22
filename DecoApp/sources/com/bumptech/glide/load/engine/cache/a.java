package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import java.io.File;

public interface a {

    /* renamed from: com.bumptech.glide.load.engine.cache.a$a  reason: collision with other inner class name */
    public interface C0210a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f18829a = 262144000;

        /* renamed from: b  reason: collision with root package name */
        public static final String f18830b = "image_manager_disk_cache";

        @Nullable
        a c();
    }

    public interface b {
        boolean a(@NonNull File file);
    }

    void a(c cVar, b bVar);

    @Nullable
    File b(c cVar);

    void c(c cVar);

    void clear();
}
