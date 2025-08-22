package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
@SafeParcelable.Class(creator = "SafeParcelResponseCreator")
@VisibleForTesting
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new zaq();
    @SafeParcelable.VersionField(getter = "getVersionCode", id = 1)
    private final int zaa;
    @SafeParcelable.Field(getter = "getParcel", id = 2)
    private final Parcel zab;
    private final int zac;
    @SafeParcelable.Field(getter = "getFieldMappingDictionary", id = 3)
    private final zan zad;
    @Nullable
    private final String zae;
    private int zaf;
    private int zag;

    @SafeParcelable.Constructor
    SafeParcelResponse(@SafeParcelable.Param(id = 1) int i10, @SafeParcelable.Param(id = 2) Parcel parcel, @SafeParcelable.Param(id = 3) zan zan) {
        this.zaa = i10;
        this.zab = (Parcel) Preconditions.checkNotNull(parcel);
        this.zac = 2;
        this.zad = zan;
        this.zae = zan == null ? null : zan.zaa();
        this.zaf = 2;
    }

    private SafeParcelResponse(SafeParcelable safeParcelable, zan zan, String str) {
        this.zaa = 1;
        Parcel obtain = Parcel.obtain();
        this.zab = obtain;
        safeParcelable.writeToParcel(obtain, 0);
        this.zac = 1;
        this.zad = (zan) Preconditions.checkNotNull(zan);
        this.zae = (String) Preconditions.checkNotNull(str);
        this.zaf = 2;
    }

    public SafeParcelResponse(zan zan, String str) {
        this.zaa = 1;
        this.zab = Parcel.obtain();
        this.zac = 0;
        this.zad = (zan) Preconditions.checkNotNull(zan);
        this.zae = (String) Preconditions.checkNotNull(str);
        this.zaf = 0;
    }

    @NonNull
    @KeepForSdk
    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(@NonNull T t10) {
        zan zan = new zan(t10.getClass());
        zaF(zan, t10);
        zan.zac();
        zan.zad();
        return new SafeParcelResponse((SafeParcelable) t10, zan, (String) Preconditions.checkNotNull(t10.getClass().getCanonicalName()));
    }

    private static void zaF(zan zan, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        if (!zan.zaf(cls)) {
            Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
            zan.zae(cls, fieldMappings);
            for (String str : fieldMappings.keySet()) {
                FastJsonResponse.Field field = fieldMappings.get(str);
                Class cls2 = field.zag;
                if (cls2 != null) {
                    try {
                        zaF(zan, (FastJsonResponse) cls2.newInstance());
                    } catch (InstantiationException e10) {
                        throw new IllegalStateException("Could not instantiate an object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(field.zag)).getCanonicalName())), e10);
                    } catch (IllegalAccessException e11) {
                        throw new IllegalStateException("Could not access object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(field.zag)).getCanonicalName())), e11);
                    }
                }
            }
        }
    }

    private final void zaG(FastJsonResponse.Field field) {
        if (field.zaf != -1) {
            Parcel parcel = this.zab;
            if (parcel != null) {
                int i10 = this.zaf;
                if (i10 == 0) {
                    this.zag = SafeParcelWriter.beginObjectHeader(parcel);
                    this.zaf = 1;
                } else if (i10 != 1) {
                    throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
                }
            } else {
                throw new IllegalStateException("Internal Parcel object is null.");
            }
        } else {
            throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0107, code lost:
        r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x010b, code lost:
        zaJ(r11, r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0216, code lost:
        r11.append(r2);
        r11.append("\"");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x024b, code lost:
        r11.append(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zaH(java.lang.StringBuilder r11, java.util.Map r12, android.os.Parcel r13) {
        /*
            r10 = this;
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L_0x000d:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0027
            java.lang.Object r1 = r12.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.google.android.gms.common.server.response.FastJsonResponse$Field r2 = (com.google.android.gms.common.server.response.FastJsonResponse.Field) r2
            int r2 = r2.getSafeParcelableFieldId()
            r0.put(r2, r1)
            goto L_0x000d
        L_0x0027:
            r12 = 123(0x7b, float:1.72E-43)
            r11.append(r12)
            int r12 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.validateObjectHeader(r13)
            r1 = 0
            r2 = r1
        L_0x0032:
            int r3 = r13.dataPosition()
            if (r3 >= r12) goto L_0x0259
            int r3 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readHeader(r13)
            int r4 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.getFieldId(r3)
            java.lang.Object r4 = r0.get(r4)
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            if (r4 == 0) goto L_0x0032
            java.lang.String r5 = ","
            if (r2 == 0) goto L_0x004f
            r11.append(r5)
        L_0x004f:
            java.lang.Object r2 = r4.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r4.getValue()
            com.google.android.gms.common.server.response.FastJsonResponse$Field r4 = (com.google.android.gms.common.server.response.FastJsonResponse.Field) r4
            java.lang.String r6 = "\""
            r11.append(r6)
            r11.append(r2)
            java.lang.String r2 = "\":"
            r11.append(r2)
            boolean r2 = r4.zaj()
            r7 = 1
            if (r2 == 0) goto L_0x0111
            int r2 = r4.zac
            switch(r2) {
                case 0: goto L_0x00ff;
                case 1: goto L_0x00fa;
                case 2: goto L_0x00f1;
                case 3: goto L_0x00e8;
                case 4: goto L_0x00df;
                case 5: goto L_0x00da;
                case 6: goto L_0x00d1;
                case 7: goto L_0x00cc;
                case 8: goto L_0x00c3;
                case 9: goto L_0x00c3;
                case 10: goto L_0x0093;
                case 11: goto L_0x008b;
                default: goto L_0x0074;
            }
        L_0x0074:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "Unknown field out type = "
            r12.append(r13)
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x008b:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Method does not accept concrete type."
            r11.<init>(r12)
            throw r11
        L_0x0093:
            android.os.Bundle r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBundle(r13, r3)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Set r5 = r2.keySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x00a4:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00be
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r8 = r2.getString(r6)
            java.lang.Object r8 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            java.lang.String r8 = (java.lang.String) r8
            r3.put(r6, r8)
            goto L_0x00a4
        L_0x00be:
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r3)
            goto L_0x010b
        L_0x00c3:
            byte[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createByteArray(r13, r3)
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
            goto L_0x010b
        L_0x00cc:
            java.lang.String r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r13, r3)
            goto L_0x0107
        L_0x00d1:
            boolean r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readBoolean(r13, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x0107
        L_0x00da:
            java.math.BigDecimal r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigDecimal(r13, r3)
            goto L_0x0107
        L_0x00df:
            double r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readDouble(r13, r3)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            goto L_0x0107
        L_0x00e8:
            float r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r13, r3)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            goto L_0x0107
        L_0x00f1:
            long r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readLong(r13, r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L_0x0107
        L_0x00fa:
            java.math.BigInteger r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigInteger(r13, r3)
            goto L_0x0107
        L_0x00ff:
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readInt(r13, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x0107:
            java.lang.Object r2 = com.google.android.gms.common.server.response.FastJsonResponse.zaD(r4, r2)
        L_0x010b:
            zaJ(r11, r4, r2)
        L_0x010e:
            r2 = r7
            goto L_0x0032
        L_0x0111:
            boolean r2 = r4.zad
            if (r2 == 0) goto L_0x0193
            java.lang.String r2 = "["
            r11.append(r2)
            int r2 = r4.zac
            switch(r2) {
                case 0: goto L_0x0185;
                case 1: goto L_0x017d;
                case 2: goto L_0x0175;
                case 3: goto L_0x016d;
                case 4: goto L_0x0165;
                case 5: goto L_0x015d;
                case 6: goto L_0x0155;
                case 7: goto L_0x014d;
                case 8: goto L_0x0145;
                case 9: goto L_0x0145;
                case 10: goto L_0x0145;
                case 11: goto L_0x0127;
                default: goto L_0x011f;
            }
        L_0x011f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Unknown field type out."
            r11.<init>(r12)
            throw r11
        L_0x0127:
            android.os.Parcel[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createParcelArray(r13, r3)
            int r3 = r2.length
            r6 = r1
        L_0x012d:
            if (r6 >= r3) goto L_0x018c
            if (r6 <= 0) goto L_0x0134
            r11.append(r5)
        L_0x0134:
            r8 = r2[r6]
            r8.setDataPosition(r1)
            java.util.Map r8 = r4.zah()
            r9 = r2[r6]
            r10.zaH(r11, r8, r9)
            int r6 = r6 + 1
            goto L_0x012d
        L_0x0145:
            java.lang.UnsupportedOperationException r11 = new java.lang.UnsupportedOperationException
            java.lang.String r12 = "List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported"
            r11.<init>(r12)
            throw r11
        L_0x014d:
            java.lang.String[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createStringArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeStringArray(r11, r2)
            goto L_0x018c
        L_0x0155:
            boolean[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBooleanArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (boolean[]) r2)
            goto L_0x018c
        L_0x015d:
            java.math.BigDecimal[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigDecimalArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (T[]) r2)
            goto L_0x018c
        L_0x0165:
            double[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createDoubleArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (double[]) r2)
            goto L_0x018c
        L_0x016d:
            float[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createFloatArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (float[]) r2)
            goto L_0x018c
        L_0x0175:
            long[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createLongArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (long[]) r2)
            goto L_0x018c
        L_0x017d:
            java.math.BigInteger[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigIntegerArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (T[]) r2)
            goto L_0x018c
        L_0x0185:
            int[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createIntArray(r13, r3)
            com.google.android.gms.common.util.ArrayUtils.writeArray((java.lang.StringBuilder) r11, (int[]) r2)
        L_0x018c:
            java.lang.String r2 = "]"
        L_0x018e:
            r11.append(r2)
            goto L_0x010e
        L_0x0193:
            int r2 = r4.zac
            switch(r2) {
                case 0: goto L_0x0250;
                case 1: goto L_0x0247;
                case 2: goto L_0x023e;
                case 3: goto L_0x0235;
                case 4: goto L_0x022c;
                case 5: goto L_0x0227;
                case 6: goto L_0x021e;
                case 7: goto L_0x020b;
                case 8: goto L_0x01ff;
                case 9: goto L_0x01f3;
                case 10: goto L_0x01b0;
                case 11: goto L_0x01a0;
                default: goto L_0x0198;
            }
        L_0x0198:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Unknown field type out"
            r11.<init>(r12)
            throw r11
        L_0x01a0:
            android.os.Parcel r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createParcel(r13, r3)
            r2.setDataPosition(r1)
            java.util.Map r3 = r4.zah()
            r10.zaH(r11, r3, r2)
            goto L_0x010e
        L_0x01b0:
            android.os.Bundle r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBundle(r13, r3)
            java.util.Set r3 = r2.keySet()
            java.lang.String r4 = "{"
            r11.append(r4)
            java.util.Iterator r3 = r3.iterator()
            r4 = r7
        L_0x01c3:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x01ef
            java.lang.Object r8 = r3.next()
            java.lang.String r8 = (java.lang.String) r8
            if (r4 != 0) goto L_0x01d4
            r11.append(r5)
        L_0x01d4:
            r11.append(r6)
            r11.append(r8)
            java.lang.String r4 = "\":\""
            r11.append(r4)
            java.lang.String r4 = r2.getString(r8)
            java.lang.String r4 = com.google.android.gms.common.util.JsonUtils.escapeString(r4)
            r11.append(r4)
            r11.append(r6)
            r4 = r1
            goto L_0x01c3
        L_0x01ef:
            java.lang.String r2 = "}"
            goto L_0x018e
        L_0x01f3:
            byte[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createByteArray(r13, r3)
            r11.append(r6)
            java.lang.String r2 = com.google.android.gms.common.util.Base64Utils.encodeUrlSafe(r2)
            goto L_0x0216
        L_0x01ff:
            byte[] r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createByteArray(r13, r3)
            r11.append(r6)
            java.lang.String r2 = com.google.android.gms.common.util.Base64Utils.encode(r2)
            goto L_0x0216
        L_0x020b:
            java.lang.String r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createString(r13, r3)
            r11.append(r6)
            java.lang.String r2 = com.google.android.gms.common.util.JsonUtils.escapeString(r2)
        L_0x0216:
            r11.append(r2)
            r11.append(r6)
            goto L_0x010e
        L_0x021e:
            boolean r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readBoolean(r13, r3)
            r11.append(r2)
            goto L_0x010e
        L_0x0227:
            java.math.BigDecimal r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigDecimal(r13, r3)
            goto L_0x024b
        L_0x022c:
            double r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readDouble(r13, r3)
            r11.append(r2)
            goto L_0x010e
        L_0x0235:
            float r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readFloat(r13, r3)
            r11.append(r2)
            goto L_0x010e
        L_0x023e:
            long r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readLong(r13, r3)
            r11.append(r2)
            goto L_0x010e
        L_0x0247:
            java.math.BigInteger r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.createBigInteger(r13, r3)
        L_0x024b:
            r11.append(r2)
            goto L_0x010e
        L_0x0250:
            int r2 = com.google.android.gms.common.internal.safeparcel.SafeParcelReader.readInt(r13, r3)
            r11.append(r2)
            goto L_0x010e
        L_0x0259:
            int r0 = r13.dataPosition()
            if (r0 != r12) goto L_0x0265
            r12 = 125(0x7d, float:1.75E-43)
            r11.append(r12)
            return
        L_0x0265:
            com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException r11 = new com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Overread allowed size end="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r11.<init>(r12, r13)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.SafeParcelResponse.zaH(java.lang.StringBuilder, java.util.Map, android.os.Parcel):void");
    }

    private static final void zaI(StringBuilder sb2, int i10, @Nullable Object obj) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(obj);
                return;
            case 7:
                sb2.append("\"");
                sb2.append(JsonUtils.escapeString(Preconditions.checkNotNull(obj).toString()));
                sb2.append("\"");
                return;
            case 8:
                sb2.append("\"");
                sb2.append(Base64Utils.encode((byte[]) obj));
                sb2.append("\"");
                return;
            case 9:
                sb2.append("\"");
                sb2.append(Base64Utils.encodeUrlSafe((byte[]) obj));
                sb2.append("\"");
                return;
            case 10:
                MapUtils.writeStringMapToJson(sb2, (HashMap) Preconditions.checkNotNull(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException("Unknown type = " + i10);
        }
    }

    private static final void zaJ(StringBuilder sb2, FastJsonResponse.Field field, Object obj) {
        if (field.zab) {
            ArrayList arrayList = (ArrayList) obj;
            sb2.append("[");
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 != 0) {
                    sb2.append(AppInfo.f17638o);
                }
                zaI(sb2, field.zaa, arrayList.get(i10));
            }
            sb2.append("]");
            return;
        }
        zaI(sb2, field.zaa, obj);
    }

    public final <T extends FastJsonResponse> void addConcreteTypeArrayInternal(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList<T> arrayList) {
        zaG(field);
        ArrayList arrayList2 = new ArrayList();
        ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(((SafeParcelResponse) ((FastJsonResponse) arrayList.get(i10))).zaE());
        }
        SafeParcelWriter.writeParcelList(this.zab, field.getSafeParcelableFieldId(), arrayList2, true);
    }

    public final <T extends FastJsonResponse> void addConcreteTypeInternal(@NonNull FastJsonResponse.Field field, @NonNull String str, @NonNull T t10) {
        zaG(field);
        SafeParcelWriter.writeParcel(this.zab, field.getSafeParcelableFieldId(), ((SafeParcelResponse) t10).zaE(), true);
    }

    @Nullable
    public final Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        zan zan = this.zad;
        if (zan == null) {
            return null;
        }
        return zan.zab((String) Preconditions.checkNotNull(this.zae));
    }

    @NonNull
    public final Object getValueObject(@NonNull String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final boolean isPrimitiveFieldSet(@NonNull String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    /* access modifiers changed from: protected */
    public final void setBooleanInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, boolean z10) {
        zaG(field);
        SafeParcelWriter.writeBoolean(this.zab, field.getSafeParcelableFieldId(), z10);
    }

    /* access modifiers changed from: protected */
    public final void setDecodedBytesInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable byte[] bArr) {
        zaG(field);
        SafeParcelWriter.writeByteArray(this.zab, field.getSafeParcelableFieldId(), bArr, true);
    }

    /* access modifiers changed from: protected */
    public final void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, int i10) {
        zaG(field);
        SafeParcelWriter.writeInt(this.zab, field.getSafeParcelableFieldId(), i10);
    }

    /* access modifiers changed from: protected */
    public final void setLongInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, long j10) {
        zaG(field);
        SafeParcelWriter.writeLong(this.zab, field.getSafeParcelableFieldId(), j10);
    }

    /* access modifiers changed from: protected */
    public final void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable String str2) {
        zaG(field);
        SafeParcelWriter.writeString(this.zab, field.getSafeParcelableFieldId(), str2, true);
    }

    /* access modifiers changed from: protected */
    public final void setStringMapInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable Map<String, String> map) {
        zaG(field);
        Bundle bundle = new Bundle();
        for (String str2 : ((Map) Preconditions.checkNotNull(map)).keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        SafeParcelWriter.writeBundle(this.zab, field.getSafeParcelableFieldId(), bundle, true);
    }

    /* access modifiers changed from: protected */
    public final void setStringsInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable ArrayList<String> arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = arrayList.get(i10);
        }
        SafeParcelWriter.writeStringArray(this.zab, field.getSafeParcelableFieldId(), strArr, true);
    }

    @NonNull
    public final String toString() {
        Preconditions.checkNotNull(this.zad, "Cannot convert to JSON on client side.");
        Parcel zaE = zaE();
        zaE.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        zaH(sb2, (Map) Preconditions.checkNotNull(this.zad.zab((String) Preconditions.checkNotNull(this.zae))), zaE);
        return sb2.toString();
    }

    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zaa);
        SafeParcelWriter.writeParcel(parcel, 2, zaE(), false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zac != 0 ? this.zad : null, i10, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    @NonNull
    public final Parcel zaE() {
        int i10 = this.zaf;
        if (i10 != 0) {
            if (i10 == 1) {
                SafeParcelWriter.finishObjectHeader(this.zab, this.zag);
            }
            return this.zab;
        }
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(this.zab);
        this.zag = beginObjectHeader;
        SafeParcelWriter.finishObjectHeader(this.zab, beginObjectHeader);
        this.zaf = 2;
        return this.zab;
    }

    /* access modifiers changed from: protected */
    public final void zab(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable BigDecimal bigDecimal) {
        zaG(field);
        SafeParcelWriter.writeBigDecimal(this.zab, field.getSafeParcelableFieldId(), bigDecimal, true);
    }

    /* access modifiers changed from: protected */
    public final void zad(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigDecimalArr[i10] = (BigDecimal) arrayList.get(i10);
        }
        SafeParcelWriter.writeBigDecimalArray(this.zab, field.getSafeParcelableFieldId(), bigDecimalArr, true);
    }

    /* access modifiers changed from: protected */
    public final void zaf(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable BigInteger bigInteger) {
        zaG(field);
        SafeParcelWriter.writeBigInteger(this.zab, field.getSafeParcelableFieldId(), bigInteger, true);
    }

    /* access modifiers changed from: protected */
    public final void zah(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigIntegerArr[i10] = (BigInteger) arrayList.get(i10);
        }
        SafeParcelWriter.writeBigIntegerArray(this.zab, field.getSafeParcelableFieldId(), bigIntegerArr, true);
    }

    /* access modifiers changed from: protected */
    public final void zak(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        boolean[] zArr = new boolean[size];
        for (int i10 = 0; i10 < size; i10++) {
            zArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue();
        }
        SafeParcelWriter.writeBooleanArray(this.zab, field.getSafeParcelableFieldId(), zArr, true);
    }

    /* access modifiers changed from: protected */
    public final void zan(@NonNull FastJsonResponse.Field field, @NonNull String str, double d10) {
        zaG(field);
        SafeParcelWriter.writeDouble(this.zab, field.getSafeParcelableFieldId(), d10);
    }

    /* access modifiers changed from: protected */
    public final void zap(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        double[] dArr = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            dArr[i10] = ((Double) arrayList.get(i10)).doubleValue();
        }
        SafeParcelWriter.writeDoubleArray(this.zab, field.getSafeParcelableFieldId(), dArr, true);
    }

    /* access modifiers changed from: protected */
    public final void zar(@NonNull FastJsonResponse.Field field, @NonNull String str, float f10) {
        zaG(field);
        SafeParcelWriter.writeFloat(this.zab, field.getSafeParcelableFieldId(), f10);
    }

    /* access modifiers changed from: protected */
    public final void zat(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = ((Float) arrayList.get(i10)).floatValue();
        }
        SafeParcelWriter.writeFloatArray(this.zab, field.getSafeParcelableFieldId(), fArr, true);
    }

    /* access modifiers changed from: protected */
    public final void zaw(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        SafeParcelWriter.writeIntArray(this.zab, field.getSafeParcelableFieldId(), iArr, true);
    }

    /* access modifiers changed from: protected */
    public final void zaz(@NonNull FastJsonResponse.Field field, @NonNull String str, @Nullable ArrayList arrayList) {
        zaG(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            jArr[i10] = ((Long) arrayList.get(i10)).longValue();
        }
        SafeParcelWriter.writeLongArray(this.zab, field.getSafeParcelableFieldId(), jArr, true);
    }
}
