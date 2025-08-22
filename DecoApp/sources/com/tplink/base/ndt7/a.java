package com.tplink.base.ndt7;

import com.tplink.base.ndt7.NDTTest;
import gb.d;
import gb.h;
import gb.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0014\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/base/ndt7/a;", "", "Lgb/h;", "measurement", "Lkotlin/d1;", "onMeasurementDownloadProgress", "onMeasurementUploadProgress", "Lgb/d;", "clientResponse", "onDownloadProgress", "onUploadProgress", "", "Lgb/i;", "serverList", "onServerListGet", "", "error", "onServerGetFinish", "Lcom/tplink/base/ndt7/NDTTest$TestType;", "testType", "onFinished", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: com.tplink.base.ndt7.a$a  reason: collision with other inner class name */
    public static final class C0389a {
        public static void a(@NotNull a aVar, @NotNull d dVar) {
            f0.p(dVar, "clientResponse");
        }

        public static void b(@NotNull a aVar, @Nullable d dVar, @Nullable Throwable th2, @Nullable NDTTest.TestType testType) {
        }

        public static void c(@NotNull a aVar, @NotNull h hVar) {
            f0.p(hVar, "measurement");
        }

        public static void d(@NotNull a aVar, @NotNull h hVar) {
            f0.p(hVar, "measurement");
        }

        public static void e(@NotNull a aVar, @Nullable Throwable th2) {
        }

        public static void f(@NotNull a aVar, @Nullable List<i> list) {
        }

        public static void g(@NotNull a aVar, @NotNull d dVar) {
            f0.p(dVar, "clientResponse");
        }
    }

    void onDownloadProgress(@NotNull d dVar);

    void onFinished(@Nullable d dVar, @Nullable Throwable th2, @Nullable NDTTest.TestType testType);

    void onMeasurementDownloadProgress(@NotNull h hVar);

    void onMeasurementUploadProgress(@NotNull h hVar);

    void onServerGetFinish(@Nullable Throwable th2);

    void onServerListGet(@Nullable List<i> list);

    void onUploadProgress(@NotNull d dVar);
}
