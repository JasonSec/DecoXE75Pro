package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.c;
import com.airbnb.lottie.animation.content.l;
import com.airbnb.lottie.model.layer.a;
import com.airbnb.lottie.utils.f;

public class MergePaths implements b {

    /* renamed from: a  reason: collision with root package name */
    private final String f16919a;

    /* renamed from: b  reason: collision with root package name */
    private final MergePathsMode f16920b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f16921c;

    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i10) {
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z10) {
        this.f16919a = str;
        this.f16920b = mergePathsMode;
        this.f16921c = z10;
    }

    @Nullable
    public c a(LottieDrawable lottieDrawable, a aVar) {
        if (lottieDrawable.r()) {
            return new l(this);
        }
        f.e("Animation contains merge paths but they are disabled.");
        return null;
    }

    public MergePathsMode b() {
        return this.f16920b;
    }

    public String c() {
        return this.f16919a;
    }

    public boolean d() {
        return this.f16921c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f16920b + '}';
    }
}
