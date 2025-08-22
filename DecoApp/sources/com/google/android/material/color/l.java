package com.google.android.material.color;

import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import v2.a;

public class l {
    @NonNull
    @ColorRes

    /* renamed from: a  reason: collision with root package name */
    private final int[] f23383a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final j f23384b;
    @AttrRes

    /* renamed from: c  reason: collision with root package name */
    private final int f23385c;

    public static class b {
        /* access modifiers changed from: private */
        @NonNull
        @ColorRes

        /* renamed from: a  reason: collision with root package name */
        public int[] f23386a = new int[0];
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public j f23387b;
        /* access modifiers changed from: private */
        @AttrRes

        /* renamed from: c  reason: collision with root package name */
        public int f23388c = a.c.colorPrimary;

        @NonNull
        public l d() {
            return new l(this);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b e(@AttrRes int i10) {
            this.f23388c = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b f(@Nullable j jVar) {
            this.f23387b = jVar;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b g(@NonNull @ColorRes int[] iArr) {
            this.f23386a = iArr;
            return this;
        }
    }

    private l(b bVar) {
        this.f23383a = bVar.f23386a;
        this.f23384b = bVar.f23387b;
        this.f23385c = bVar.f23388c;
    }

    @NonNull
    public static l a() {
        return new b().f(j.c()).d();
    }

    @AttrRes
    public int b() {
        return this.f23385c;
    }

    @Nullable
    public j c() {
        return this.f23384b;
    }

    @NonNull
    @ColorRes
    public int[] d() {
        return this.f23383a;
    }

    /* access modifiers changed from: package-private */
    @StyleRes
    public int e(@StyleRes int i10) {
        j jVar = this.f23384b;
        return (jVar == null || jVar.e() == 0) ? i10 : this.f23384b.e();
    }
}
