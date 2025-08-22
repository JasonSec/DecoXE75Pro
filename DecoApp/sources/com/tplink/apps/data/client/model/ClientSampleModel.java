package com.tplink.apps.data.client.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\b\b\u0018\u00002\u00020\u0001Bµ\u0001\b\u0007\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010!\u001a\u00020\u0004\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010#\u001a\u00020\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bY\u0010ZJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J¼\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010!\u001a\u00020\u00042\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010#\u001a\u00020\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b*\u0010+J\t\u0010,\u001a\u00020\bHÖ\u0001J\t\u0010-\u001a\u00020\u0006HÖ\u0001J\u0019\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00104\u001a\u0004\b7\u00106R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u00104\u001a\u0004\b8\u00106R\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u0019\u0010 \u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010>\u001a\u0004\b?\u0010@R\"\u0010!\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u00109\u001a\u0004\bB\u0010;\"\u0004\bC\u0010DR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\b9\u0010\u0012\"\u0004\bG\u0010HR\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0019\u0010$\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bN\u00104\u001a\u0004\bO\u00106R\u0019\u0010%\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010P\u001a\u0004\bQ\u0010\u0016R\u0019\u0010&\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bR\u0010F\u001a\u0004\bS\u0010\u0012R\u0019\u0010'\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\bT\u0010\u0012R\u0019\u0010(\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\bU\u0010\u0012R$\u0010)\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u00104\u001a\u0004\bV\u00106\"\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Landroid/os/Parcelable;", "", "other", "", "equals", "", "hashCode", "", "b", "n", "o", "p", "s", "Lcom/tplink/apps/data/client/model/LinkedDeviceSampleModel;", "t", "u", "v", "()Ljava/lang/Integer;", "w", "c", "d", "()Ljava/lang/Boolean;", "f", "i", "k", "m", "mac", "name", "type", "online", "nameDefault", "linkedDeviceSampleModel", "priority", "priorityDuration", "remainTime", "ip", "host", "iconMarkRes", "linkIconRes", "linkTextRes", "priorityLevel", "E", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/tplink/apps/data/client/model/LinkedDeviceSampleModel;ZLjava/lang/Integer;ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/apps/data/client/model/ClientSampleModel;", "toString", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Ljava/lang/String;", "T", "()Ljava/lang/String;", "V", "c0", "Z", "X", "()Z", "e", "W", "Lcom/tplink/apps/data/client/model/LinkedDeviceSampleModel;", "S", "()Lcom/tplink/apps/data/client/model/LinkedDeviceSampleModel;", "g", "Y", "d0", "(Z)V", "h", "Ljava/lang/Integer;", "e0", "(Ljava/lang/Integer;)V", "I", "b0", "()I", "g0", "(I)V", "j", "K", "Ljava/lang/Boolean;", "H", "l", "J", "L", "Q", "a0", "f0", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/tplink/apps/data/client/model/LinkedDeviceSampleModel;ZLjava/lang/Integer;ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "client_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ClientSampleModel implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ClientSampleModel> CREATOR = new a();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f28178a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f28179b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f28180c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f28181d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f28182e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final LinkedDeviceSampleModel f28183f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f28184g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Integer f28185h;

    /* renamed from: i  reason: collision with root package name */
    private int f28186i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private final String f28187j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final Boolean f28188k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private final Integer f28189l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final Integer f28190m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private final Integer f28191n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private String f28192o;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<ClientSampleModel> {
        @NotNull
        /* renamed from: a */
        public final ClientSampleModel createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            Parcel parcel2 = parcel;
            f0.p(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            boolean z10 = true;
            boolean z11 = parcel.readInt() != 0;
            boolean z12 = parcel.readInt() != 0;
            LinkedDeviceSampleModel createFromParcel = parcel.readInt() == 0 ? null : LinkedDeviceSampleModel.CREATOR.createFromParcel(parcel2);
            boolean z13 = parcel.readInt() != 0;
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int readInt = parcel.readInt();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() == 0) {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            return new ClientSampleModel(readString, readString2, readString3, z11, z12, createFromParcel, z13, valueOf, readInt, readString4, bool, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
        }

        @NotNull
        /* renamed from: b */
        public final ClientSampleModel[] newArray(int i10) {
            return new ClientSampleModel[i10];
        }
    }

    @JvmOverloads
    public ClientSampleModel() {
        this((String) null, (String) null, (String) null, false, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32767, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str) {
        this(str, (String) null, (String) null, false, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32766, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, false, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32764, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, false, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32760, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10) {
        this(str, str2, str3, z10, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32752, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11) {
        this(str, str2, str3, z10, z11, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32736, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32704, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32640, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32512, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, i10, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 32256, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10, @Nullable String str4) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, i10, str4, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, 31744, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10, @Nullable String str4, @Nullable Boolean bool) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, i10, str4, bool, (Integer) null, (Integer) null, (Integer) null, (String) null, 30720, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10, @Nullable String str4, @Nullable Boolean bool, @Nullable Integer num2) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, i10, str4, bool, num2, (Integer) null, (Integer) null, (String) null, 28672, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10, @Nullable String str4, @Nullable Boolean bool, @Nullable Integer num2, @Nullable Integer num3) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, i10, str4, bool, num2, num3, (Integer) null, (String) null, 24576, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10, @Nullable String str4, @Nullable Boolean bool, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, i10, str4, bool, num2, num3, num4, (String) null, 16384, (u) null);
    }

    @JvmOverloads
    public ClientSampleModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10, @Nullable String str4, @Nullable Boolean bool, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str5) {
        this.f28178a = str;
        this.f28179b = str2;
        this.f28180c = str3;
        this.f28181d = z10;
        this.f28182e = z11;
        this.f28183f = linkedDeviceSampleModel;
        this.f28184g = z12;
        this.f28185h = num;
        this.f28186i = i10;
        this.f28187j = str4;
        this.f28188k = bool;
        this.f28189l = num2;
        this.f28190m = num3;
        this.f28191n = num4;
        this.f28192o = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ClientSampleModel(java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20, boolean r21, com.tplink.apps.data.client.model.LinkedDeviceSampleModel r22, boolean r23, java.lang.Integer r24, int r25, java.lang.String r26, java.lang.Boolean r27, java.lang.Integer r28, java.lang.Integer r29, java.lang.Integer r30, java.lang.String r31, int r32, kotlin.jvm.internal.u r33) {
        /*
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r17
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r18
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r19
        L_0x001b:
            r5 = r0 & 8
            r6 = 0
            if (r5 == 0) goto L_0x0022
            r5 = r6
            goto L_0x0024
        L_0x0022:
            r5 = r20
        L_0x0024:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x002a
            r7 = r6
            goto L_0x002c
        L_0x002a:
            r7 = r21
        L_0x002c:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0032
            r8 = r2
            goto L_0x0034
        L_0x0032:
            r8 = r22
        L_0x0034:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r6 = r23
        L_0x003b:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0041
            r9 = r2
            goto L_0x0043
        L_0x0041:
            r9 = r24
        L_0x0043:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0049
            r10 = -1
            goto L_0x004b
        L_0x0049:
            r10 = r25
        L_0x004b:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0051
            r11 = r2
            goto L_0x0053
        L_0x0051:
            r11 = r26
        L_0x0053:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005a
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            goto L_0x005c
        L_0x005a:
            r12 = r27
        L_0x005c:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0062
            r13 = r2
            goto L_0x0064
        L_0x0062:
            r13 = r28
        L_0x0064:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x006a
            r14 = r2
            goto L_0x006c
        L_0x006a:
            r14 = r29
        L_0x006c:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0072
            r15 = r2
            goto L_0x0074
        L_0x0072:
            r15 = r30
        L_0x0074:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x0079
            goto L_0x007b
        L_0x0079:
            r2 = r31
        L_0x007b:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r7
            r23 = r8
            r24 = r6
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            r32 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.client.model.ClientSampleModel.<init>(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, com.tplink.apps.data.client.model.LinkedDeviceSampleModel, boolean, java.lang.Integer, int, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ClientSampleModel G(ClientSampleModel clientSampleModel, String str, String str2, String str3, boolean z10, boolean z11, LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, Integer num, int i10, String str4, Boolean bool, Integer num2, Integer num3, Integer num4, String str5, int i11, Object obj) {
        ClientSampleModel clientSampleModel2 = clientSampleModel;
        int i12 = i11;
        return clientSampleModel.E((i12 & 1) != 0 ? clientSampleModel2.f28178a : str, (i12 & 2) != 0 ? clientSampleModel2.f28179b : str2, (i12 & 4) != 0 ? clientSampleModel2.f28180c : str3, (i12 & 8) != 0 ? clientSampleModel2.f28181d : z10, (i12 & 16) != 0 ? clientSampleModel2.f28182e : z11, (i12 & 32) != 0 ? clientSampleModel2.f28183f : linkedDeviceSampleModel, (i12 & 64) != 0 ? clientSampleModel2.f28184g : z12, (i12 & 128) != 0 ? clientSampleModel2.f28185h : num, (i12 & 256) != 0 ? clientSampleModel2.f28186i : i10, (i12 & 512) != 0 ? clientSampleModel2.f28187j : str4, (i12 & 1024) != 0 ? clientSampleModel2.f28188k : bool, (i12 & 2048) != 0 ? clientSampleModel2.f28189l : num2, (i12 & 4096) != 0 ? clientSampleModel2.f28190m : num3, (i12 & 8192) != 0 ? clientSampleModel2.f28191n : num4, (i12 & 16384) != 0 ? clientSampleModel2.f28192o : str5);
    }

    @NotNull
    public final ClientSampleModel E(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, boolean z11, @Nullable LinkedDeviceSampleModel linkedDeviceSampleModel, boolean z12, @Nullable Integer num, int i10, @Nullable String str4, @Nullable Boolean bool, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str5) {
        return new ClientSampleModel(str, str2, str3, z10, z11, linkedDeviceSampleModel, z12, num, i10, str4, bool, num2, num3, num4, str5);
    }

    @Nullable
    public final Boolean H() {
        return this.f28188k;
    }

    @Nullable
    public final Integer J() {
        return this.f28189l;
    }

    @Nullable
    public final String K() {
        return this.f28187j;
    }

    @Nullable
    public final Integer L() {
        return this.f28190m;
    }

    @Nullable
    public final Integer Q() {
        return this.f28191n;
    }

    @Nullable
    public final LinkedDeviceSampleModel S() {
        return this.f28183f;
    }

    @Nullable
    public final String T() {
        return this.f28178a;
    }

    @Nullable
    public final String V() {
        return this.f28179b;
    }

    public final boolean W() {
        return this.f28182e;
    }

    public final boolean X() {
        return this.f28181d;
    }

    public final boolean Y() {
        return this.f28184g;
    }

    @Nullable
    public final Integer Z() {
        return this.f28185h;
    }

    @Nullable
    public final String a0() {
        return this.f28192o;
    }

    @Nullable
    public final String b() {
        return this.f28178a;
    }

    public final int b0() {
        return this.f28186i;
    }

    @Nullable
    public final String c() {
        return this.f28187j;
    }

    @Nullable
    public final String c0() {
        return this.f28180c;
    }

    @Nullable
    public final Boolean d() {
        return this.f28188k;
    }

    public final void d0(boolean z10) {
        this.f28184g = z10;
    }

    public int describeContents() {
        return 0;
    }

    public final void e0(@Nullable Integer num) {
        this.f28185h = num;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.g(ClientSampleModel.class, obj.getClass())) {
            return false;
        }
        ClientSampleModel clientSampleModel = (ClientSampleModel) obj;
        return f0.g(this.f28178a, clientSampleModel.f28178a) && f0.g(this.f28185h, clientSampleModel.f28185h);
    }

    @Nullable
    public final Integer f() {
        return this.f28189l;
    }

    public final void f0(@Nullable String str) {
        this.f28192o = str;
    }

    public final void g0(int i10) {
        this.f28186i = i10;
    }

    public int hashCode() {
        String str = this.f28178a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Nullable
    public final Integer i() {
        return this.f28190m;
    }

    @Nullable
    public final Integer k() {
        return this.f28191n;
    }

    @Nullable
    public final String m() {
        return this.f28192o;
    }

    @Nullable
    public final String n() {
        return this.f28179b;
    }

    @Nullable
    public final String o() {
        return this.f28180c;
    }

    public final boolean p() {
        return this.f28181d;
    }

    public final boolean s() {
        return this.f28182e;
    }

    @Nullable
    public final LinkedDeviceSampleModel t() {
        return this.f28183f;
    }

    @NotNull
    public String toString() {
        return "ClientSampleModel(mac=" + this.f28178a + ", name=" + this.f28179b + ", type=" + this.f28180c + ", online=" + this.f28181d + ", nameDefault=" + this.f28182e + ", linkedDeviceSampleModel=" + this.f28183f + ", priority=" + this.f28184g + ", priorityDuration=" + this.f28185h + ", remainTime=" + this.f28186i + ", ip=" + this.f28187j + ", host=" + this.f28188k + ", iconMarkRes=" + this.f28189l + ", linkIconRes=" + this.f28190m + ", linkTextRes=" + this.f28191n + ", priorityLevel=" + this.f28192o + ')';
    }

    public final boolean u() {
        return this.f28184g;
    }

    @Nullable
    public final Integer v() {
        return this.f28185h;
    }

    public final int w() {
        return this.f28186i;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeString(this.f28178a);
        parcel.writeString(this.f28179b);
        parcel.writeString(this.f28180c);
        parcel.writeInt(this.f28181d ? 1 : 0);
        parcel.writeInt(this.f28182e ? 1 : 0);
        LinkedDeviceSampleModel linkedDeviceSampleModel = this.f28183f;
        if (linkedDeviceSampleModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            linkedDeviceSampleModel.writeToParcel(parcel, i10);
        }
        parcel.writeInt(this.f28184g ? 1 : 0);
        Integer num = this.f28185h;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeInt(this.f28186i);
        parcel.writeString(this.f28187j);
        Boolean bool = this.f28188k;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.f28189l;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.f28190m;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.f28191n;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        }
        parcel.writeString(this.f28192o);
    }
}
