package com.tplink.apps.feature.qos.dpi.bean;

import androidx.annotation.DrawableRes;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0000\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0013J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\fHÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010>\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\b\u0010A\u001a\u00020\fH\u0007J\t\u0010B\u001a\u00020\fHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001a\u0010\n\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010&\"\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010&\"\u0004\b)\u0010(R\u001a\u0010\t\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010&\"\u0004\b*\u0010(R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010!\"\u0004\b.\u0010#R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010!\"\u0004\b0\u0010#¨\u0006D"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "Ljava/io/Serializable;", "id", "", "sceneMode", "sceneIconTag", "sceneName", "isSelected", "", "isSpeedUpMode", "isAllAppApply", "appCount", "", "categoryList", "", "appList", "appMetaDataList", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "customSceneTag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getAppCount", "()I", "setAppCount", "(I)V", "getAppList", "()Ljava/util/List;", "setAppList", "(Ljava/util/List;)V", "getAppMetaDataList", "setAppMetaDataList", "getCategoryList", "setCategoryList", "getCustomSceneTag", "()Ljava/lang/String;", "setCustomSceneTag", "(Ljava/lang/String;)V", "getId", "setId", "()Z", "setAllAppApply", "(Z)V", "setSelected", "setSpeedUpMode", "getSceneIconTag", "setSceneIconTag", "getSceneMode", "setSceneMode", "getSceneName", "setSceneName", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getSceneIconRes", "hashCode", "toString", "dpi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SceneModeAdapterInfo implements Serializable {
    private int appCount;
    @Nullable
    private List<String> appList;
    @Nullable
    private List<SceneAppMetadata> appMetaDataList;
    @Nullable
    private List<String> categoryList;
    @Nullable
    private String customSceneTag;
    @NotNull

    /* renamed from: id  reason: collision with root package name */
    private String f38407id;
    private boolean isAllAppApply;
    private boolean isSelected;
    private boolean isSpeedUpMode;
    @Nullable
    private String sceneIconTag;
    @Nullable
    private String sceneMode;
    @NotNull
    private String sceneName;

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21) {
        /*
            r16 = this;
            java.lang.String r0 = "id"
            r2 = r17
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "sceneName"
            r5 = r20
            kotlin.jvm.internal.f0.p(r5, r0)
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 4064(0xfe0, float:5.695E-42)
            r15 = 0
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21, boolean r22) {
        /*
            r16 = this;
            java.lang.String r0 = "id"
            r2 = r17
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "sceneName"
            r5 = r20
            kotlin.jvm.internal.f0.p(r5, r0)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 4032(0xfc0, float:5.65E-42)
            r15 = 0
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21, boolean r22, boolean r23) {
        /*
            r16 = this;
            java.lang.String r0 = "id"
            r2 = r17
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "sceneName"
            r5 = r20
            kotlin.jvm.internal.f0.p(r5, r0)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 3968(0xf80, float:5.56E-42)
            r15 = 0
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21, boolean r22, boolean r23, int r24) {
        /*
            r16 = this;
            java.lang.String r0 = "id"
            r2 = r17
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "sceneName"
            r5 = r20
            kotlin.jvm.internal.f0.p(r5, r0)
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 3840(0xf00, float:5.381E-42)
            r15 = 0
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21, boolean r22, boolean r23, int r24, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r25) {
        /*
            r16 = this;
            java.lang.String r0 = "id"
            r2 = r17
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "sceneName"
            r5 = r20
            kotlin.jvm.internal.f0.p(r5, r0)
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 3584(0xe00, float:5.022E-42)
            r15 = 0
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, int, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21, boolean r22, boolean r23, int r24, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r25, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r26) {
        /*
            r16 = this;
            java.lang.String r0 = "id"
            r2 = r17
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "sceneName"
            r5 = r20
            kotlin.jvm.internal.f0.p(r5, r0)
            r12 = 0
            r13 = 0
            r14 = 3072(0xc00, float:4.305E-42)
            r15 = 0
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, int, java.util.List, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull java.lang.String r20, boolean r21, boolean r22, boolean r23, int r24, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r25, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r26, @org.jetbrains.annotations.Nullable java.util.List<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata> r27) {
        /*
            r16 = this;
            java.lang.String r0 = "id"
            r2 = r17
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "sceneName"
            r5 = r20
            kotlin.jvm.internal.f0.p(r5, r0)
            r13 = 0
            r14 = 2048(0x800, float:2.87E-42)
            r15 = 0
            r1 = r16
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, int, java.util.List, java.util.List, java.util.List):void");
    }

    @JvmOverloads
    public SceneModeAdapterInfo(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, boolean z10, boolean z11, boolean z12, int i10, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<SceneAppMetadata> list3, @Nullable String str5) {
        f0.p(str, "id");
        f0.p(str4, "sceneName");
        this.f38407id = str;
        this.sceneMode = str2;
        this.sceneIconTag = str3;
        this.sceneName = str4;
        this.isSelected = z10;
        this.isSpeedUpMode = z11;
        this.isAllAppApply = z12;
        this.appCount = i10;
        this.categoryList = list;
        this.appList = list2;
        this.appMetaDataList = list3;
        this.customSceneTag = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SceneModeAdapterInfo(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20, boolean r21, boolean r22, int r23, java.util.List r24, java.util.List r25, java.util.List r26, java.lang.String r27, int r28, kotlin.jvm.internal.u r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 1
            if (r1 == 0) goto L_0x000a
            java.lang.String r1 = ""
            r3 = r1
            goto L_0x000c
        L_0x000a:
            r3 = r16
        L_0x000c:
            r1 = r0 & 32
            r2 = 1
            if (r1 == 0) goto L_0x0013
            r8 = r2
            goto L_0x0015
        L_0x0013:
            r8 = r21
        L_0x0015:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0024
            java.lang.String r1 = "custom"
            r4 = r17
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            r1 = r1 ^ r2
            r9 = r1
            goto L_0x0028
        L_0x0024:
            r4 = r17
            r9 = r22
        L_0x0028:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x002f
            r1 = 0
            r10 = r1
            goto L_0x0031
        L_0x002f:
            r10 = r23
        L_0x0031:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 0
            if (r1 == 0) goto L_0x0038
            r11 = r2
            goto L_0x003a
        L_0x0038:
            r11 = r24
        L_0x003a:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0040
            r12 = r2
            goto L_0x0042
        L_0x0040:
            r12 = r25
        L_0x0042:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0048
            r13 = r2
            goto L_0x004a
        L_0x0048:
            r13 = r26
        L_0x004a:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0050
            r14 = r2
            goto L_0x0052
        L_0x0050:
            r14 = r27
        L_0x0052:
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, int, java.util.List, java.util.List, java.util.List, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SceneModeAdapterInfo(@org.jetbrains.annotations.Nullable java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.NotNull java.lang.String r19, boolean r20) {
        /*
            r16 = this;
            java.lang.String r0 = "sceneName"
            r5 = r19
            kotlin.jvm.internal.f0.p(r5, r0)
            r2 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 4065(0xfe1, float:5.696E-42)
            r15 = 0
            r1 = r16
            r3 = r17
            r4 = r18
            r6 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo.<init>(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public static /* synthetic */ SceneModeAdapterInfo copy$default(SceneModeAdapterInfo sceneModeAdapterInfo, String str, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12, int i10, List list, List list2, List list3, String str5, int i11, Object obj) {
        SceneModeAdapterInfo sceneModeAdapterInfo2 = sceneModeAdapterInfo;
        int i12 = i11;
        return sceneModeAdapterInfo.copy((i12 & 1) != 0 ? sceneModeAdapterInfo2.f38407id : str, (i12 & 2) != 0 ? sceneModeAdapterInfo2.sceneMode : str2, (i12 & 4) != 0 ? sceneModeAdapterInfo2.sceneIconTag : str3, (i12 & 8) != 0 ? sceneModeAdapterInfo2.sceneName : str4, (i12 & 16) != 0 ? sceneModeAdapterInfo2.isSelected : z10, (i12 & 32) != 0 ? sceneModeAdapterInfo2.isSpeedUpMode : z11, (i12 & 64) != 0 ? sceneModeAdapterInfo2.isAllAppApply : z12, (i12 & 128) != 0 ? sceneModeAdapterInfo2.appCount : i10, (i12 & 256) != 0 ? sceneModeAdapterInfo2.categoryList : list, (i12 & 512) != 0 ? sceneModeAdapterInfo2.appList : list2, (i12 & 1024) != 0 ? sceneModeAdapterInfo2.appMetaDataList : list3, (i12 & 2048) != 0 ? sceneModeAdapterInfo2.customSceneTag : str5);
    }

    @NotNull
    public final String component1() {
        return this.f38407id;
    }

    @Nullable
    public final List<String> component10() {
        return this.appList;
    }

    @Nullable
    public final List<SceneAppMetadata> component11() {
        return this.appMetaDataList;
    }

    @Nullable
    public final String component12() {
        return this.customSceneTag;
    }

    @Nullable
    public final String component2() {
        return this.sceneMode;
    }

    @Nullable
    public final String component3() {
        return this.sceneIconTag;
    }

    @NotNull
    public final String component4() {
        return this.sceneName;
    }

    public final boolean component5() {
        return this.isSelected;
    }

    public final boolean component6() {
        return this.isSpeedUpMode;
    }

    public final boolean component7() {
        return this.isAllAppApply;
    }

    public final int component8() {
        return this.appCount;
    }

    @Nullable
    public final List<String> component9() {
        return this.categoryList;
    }

    @NotNull
    public final SceneModeAdapterInfo copy(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, boolean z10, boolean z11, boolean z12, int i10, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<SceneAppMetadata> list3, @Nullable String str5) {
        f0.p(str, "id");
        String str6 = str4;
        f0.p(str6, "sceneName");
        return new SceneModeAdapterInfo(str, str2, str3, str6, z10, z11, z12, i10, list, list2, list3, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneModeAdapterInfo)) {
            return false;
        }
        SceneModeAdapterInfo sceneModeAdapterInfo = (SceneModeAdapterInfo) obj;
        return f0.g(this.f38407id, sceneModeAdapterInfo.f38407id) && f0.g(this.sceneMode, sceneModeAdapterInfo.sceneMode) && f0.g(this.sceneIconTag, sceneModeAdapterInfo.sceneIconTag) && f0.g(this.sceneName, sceneModeAdapterInfo.sceneName) && this.isSelected == sceneModeAdapterInfo.isSelected && this.isSpeedUpMode == sceneModeAdapterInfo.isSpeedUpMode && this.isAllAppApply == sceneModeAdapterInfo.isAllAppApply && this.appCount == sceneModeAdapterInfo.appCount && f0.g(this.categoryList, sceneModeAdapterInfo.categoryList) && f0.g(this.appList, sceneModeAdapterInfo.appList) && f0.g(this.appMetaDataList, sceneModeAdapterInfo.appMetaDataList) && f0.g(this.customSceneTag, sceneModeAdapterInfo.customSceneTag);
    }

    public final int getAppCount() {
        return this.appCount;
    }

    @Nullable
    public final List<String> getAppList() {
        return this.appList;
    }

    @Nullable
    public final List<SceneAppMetadata> getAppMetaDataList() {
        return this.appMetaDataList;
    }

    @Nullable
    public final List<String> getCategoryList() {
        return this.categoryList;
    }

    @Nullable
    public final String getCustomSceneTag() {
        return this.customSceneTag;
    }

    @NotNull
    public final String getId() {
        return this.f38407id;
    }

    @DrawableRes
    public final int getSceneIconRes() {
        return a.f(f0.g(this.sceneMode, "custom") ? this.sceneIconTag : a.b(this.sceneMode));
    }

    @Nullable
    public final String getSceneIconTag() {
        return this.sceneIconTag;
    }

    @Nullable
    public final String getSceneMode() {
        return this.sceneMode;
    }

    @NotNull
    public final String getSceneName() {
        return this.sceneName;
    }

    public int hashCode() {
        int hashCode = this.f38407id.hashCode() * 31;
        String str = this.sceneMode;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sceneIconTag;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sceneName.hashCode()) * 31;
        boolean z10 = this.isSelected;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode3 + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.isSpeedUpMode;
        if (z12) {
            z12 = true;
        }
        int i12 = (i11 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.isAllAppApply;
        if (!z13) {
            z11 = z13;
        }
        int hashCode4 = (((i12 + (z11 ? 1 : 0)) * 31) + Integer.hashCode(this.appCount)) * 31;
        List<String> list = this.categoryList;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.appList;
        int hashCode6 = (hashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<SceneAppMetadata> list3 = this.appMetaDataList;
        int hashCode7 = (hashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.customSceneTag;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode7 + i10;
    }

    public final boolean isAllAppApply() {
        return this.isAllAppApply;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isSpeedUpMode() {
        return this.isSpeedUpMode;
    }

    public final void setAllAppApply(boolean z10) {
        this.isAllAppApply = z10;
    }

    public final void setAppCount(int i10) {
        this.appCount = i10;
    }

    public final void setAppList(@Nullable List<String> list) {
        this.appList = list;
    }

    public final void setAppMetaDataList(@Nullable List<SceneAppMetadata> list) {
        this.appMetaDataList = list;
    }

    public final void setCategoryList(@Nullable List<String> list) {
        this.categoryList = list;
    }

    public final void setCustomSceneTag(@Nullable String str) {
        this.customSceneTag = str;
    }

    public final void setId(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f38407id = str;
    }

    public final void setSceneIconTag(@Nullable String str) {
        this.sceneIconTag = str;
    }

    public final void setSceneMode(@Nullable String str) {
        this.sceneMode = str;
    }

    public final void setSceneName(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.sceneName = str;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setSpeedUpMode(boolean z10) {
        this.isSpeedUpMode = z10;
    }

    @NotNull
    public String toString() {
        return "SceneModeAdapterInfo(id=" + this.f38407id + ", sceneMode=" + this.sceneMode + ", sceneIconTag=" + this.sceneIconTag + ", sceneName=" + this.sceneName + ", isSelected=" + this.isSelected + ", isSpeedUpMode=" + this.isSpeedUpMode + ", isAllAppApply=" + this.isAllAppApply + ", appCount=" + this.appCount + ", categoryList=" + this.categoryList + ", appList=" + this.appList + ", appMetaDataList=" + this.appMetaDataList + ", customSceneTag=" + this.customSceneTag + ')';
    }
}
