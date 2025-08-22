package com.tplink.apps.data.parentalcontrols.athome.repository;

import ae.g;
import ae.o;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.model.c;
import com.tplink.apps.data.parentalcontrols.athome.model.f;
import com.tplink.nbu.bean.homecare.DpiAppUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.ProfileAvatarCompleteParams;
import com.tplink.nbu.bean.homecare.ProfileAvatarEncryptionInfoBean;
import com.tplink.nbu.bean.homecare.ProfileAvatarInfoBean;
import com.tplink.nbu.bean.homecare.ProfileAvatarUploadParams;
import com.tplink.nbu.bean.homecare.ProfileAvatarUploadResult;
import com.tplink.nbu.bean.homecare.ProfileInsightParams;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import com.tplink.nbu.define.FileEncryptMode;
import gm.l;
import io.reactivex.e0;
import io.reactivex.j;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.KeyGenerator;
import kotlin.Metadata;
import kotlin.j0;
import kotlin.jvm.internal.f0;
import lb.u;
import ok.a;
import okhttp3.c0;
import okhttp3.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010u\u001a\u00020r\u0012\u0006\u0010y\u001a\u00020v\u0012\u0006\u0010}\u001a\u00020z¢\u0006\u0006\b\u0001\u0010\u0001J.\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002JI\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J9\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\"\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J&\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002JZ\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020&2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020(0&2\u0006\u0010*\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010\u0002H\u0002J\u001a\u0010.\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010-\u001a\u00020\u0002H\u0002J\u0012\u00100\u001a\u0004\u0018\u00010!2\u0006\u0010/\u001a\u00020!H\u0002J\u0012\u00101\u001a\u0004\u0018\u00010!2\u0006\u0010/\u001a\u00020!H\u0002J*\u00107\u001a\u0002062\u0006\u00102\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u00022\u0006\u00105\u001a\u00020\u0002H\u0002J\b\u00108\u001a\u00020!H\u0002J\u0018\u0010:\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u00109\u001a\u00020!H\u0002J\b\u0010<\u001a\u00020;H\u0002J\u0016\u0010@\u001a\u00020;2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=H\u0002J\u0010\u0010C\u001a\u00020;2\u0006\u0010B\u001a\u00020AH\u0002J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\bH\u0002J\u000e\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\bH\u0016J\u001e\u0010G\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0005H\u0016J&\u0010H\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J&\u0010I\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J9\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010\u0019JA\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\bK\u0010LJA\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\bM\u0010LJ\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0005H\u0016J&\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J&\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\"\u0010S\u001a\u0002062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010Q\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010V\u001a\u0002062\u0006\u0010U\u001a\u00020TH\u0016J\u0014\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0=0\bH\u0016J\b\u0010X\u001a\u00020\fH\u0016J\b\u0010Y\u001a\u00020\u0002H&J\b\u0010Z\u001a\u00020\u0002H&J\u0010\u0010[\u001a\u0002062\u0006\u0010U\u001a\u00020TH&J\u0014\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0=0\bH&J\u001e\u0010]\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0005H&J(\u0010`\u001a\u00020;2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00052\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010_0^H&J&\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&J0\u0010b\u001a\u00020;2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010_0^H&JC\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\bc\u0010LJM\u0010e\u001a\u00020;2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010d0^H&¢\u0006\u0004\be\u0010fJ(\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J2\u0010i\u001a\u00020;2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0^H&J\u0010\u0010l\u001a\u00020;2\u0006\u0010k\u001a\u00020jH&J\u0014\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d0&H&J\u0016\u0010n\u001a\u00020;2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020j0=H&J\u000e\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001d0\bH&J\u0010\u0010q\u001a\u00020;2\u0006\u0010p\u001a\u00020\u001dH&R\u0014\u0010u\u001a\u00020r8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8\u0002X\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010~R\u0019\u0010\u0001\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/repository/AtHomeInsightsIntegratedCloudRepository;", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/f0;", "", "ownerId", "periodType", "Ljava/util/Date;", "startDate", "endDate", "Lio/reactivex/z;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "T2", "K2", "", "appId", "categoryId", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;", "R2", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)Lio/reactivex/z;", "G2", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "S2", "I2", "date", "D2", "z2", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;)Lio/reactivex/z;", "B2", "Lcom/tplink/nbu/bean/homecare/ProfileInsightParams$DpiPeriodParams;", "t2", "", "N2", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarUploadResult$AvatarUploadHttpInfo;", "uploadInfo", "", "data", "encryptKey", "D3", "typeAndMethod", "", "headersMap", "Lokhttp3/c0;", "fieldsMap", "dataEncryption", "digestValue", "u2", "digestType", "M2", "imageBytes", "r2", "s2", "uid", "profileId", "avatarBase64", "avatarDigest", "Lio/reactivex/a;", "j3", "b3", "key", "y2", "Lkotlin/d1;", "U2", "", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarInfoBean;", "profileInfoList", "A3", "", "isRemovedProfile", "u3", "c3", "Lcom/tplink/apps/data/parentalcontrols/athome/model/f;", "Z0", "u", "o", "m1", "a0", "v1", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)Lio/reactivex/z;", "V0", "r", "E", "Y0", "avatarType", "avatarData", "T0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "owner", "T", "f", "W0", "O2", "P2", "m3", "a3", "f3", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsInfo;", "p3", "h3", "r3", "g3", "Lcom/tplink/nbu/bean/homecare/DpiAppUsagesInfo;", "q3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)V", "i3", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "s3", "Lcom/tplink/apps/data/parentalcontrols/athome/model/c;", "profileAvatarData", "n3", "Y2", "o3", "Z2", "timestamp", "t3", "Lae/g;", "c", "Lae/g;", "homeCareApi", "Llb/u;", "d", "Llb/u;", "webServiceV2Api", "Lae/o;", "e", "Lae/o;", "uploadApi", "I", "profileAvatarMaxSize", "g", "J", "profileListLastSyncTime", "<init>", "(Lae/g;Llb/u;Lae/o;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public abstract class AtHomeInsightsIntegratedCloudRepository implements f0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final g f28780c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final u f28781d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final o f28782e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f28783f = 204800;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public long f28784g = -1;

    public AtHomeInsightsIntegratedCloudRepository(@NotNull g gVar, @NotNull u uVar, @NotNull o oVar) {
        f0.p(gVar, "homeCareApi");
        f0.p(uVar, "webServiceV2Api");
        f0.p(oVar, "uploadApi");
        this.f28780c = gVar;
        this.f28781d = uVar;
        this.f28782e = oVar;
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiAppUsages A2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiAppUsages) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void A3(List<? extends ProfileAvatarInfoBean> list) {
        Collection collection = list;
        if (!(collection == null || collection.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            Map W = u0.W(j0.a("query-params-required", a.f87261f), j0.a("Content-Type", "image/png"));
            ArrayList<ProfileAvatarInfoBean> arrayList2 = new ArrayList<>();
            for (Object next : list) {
                if (f0.g(((ProfileAvatarInfoBean) next).getAvatarId(), "custom")) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(v.Z(arrayList2, 10));
            for (ProfileAvatarInfoBean profileAvatarInfoBean : arrayList2) {
                arrayList3.add(this.f28781d.b(profileAvatarInfoBean.getCustomAvatarInfo().getAvatarUrl(), W).e2(new r(new AtHomeInsightsIntegratedCloudRepository$updateProfileAvatars$2$1(profileAvatarInfoBean, arrayList))));
            }
            j.N3(arrayList3).W1(new s(arrayList, list, this)).m6(b.d()).f6();
        }
    }

    private final z<ProfileDpiClientUsages> B2(String str, Date date) {
        z<R> map = this.f28780c.m(O2(), new ProfileInsightParams(P2(), str, t2("daily", date, (Date) null))).map(new w(new AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightClientUsagesData$1(this, date, str)));
        f0.o(map, "private fun getCloudDail…ges()\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final void B3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiClientUsages C2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiClientUsages) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C3(ArrayList arrayList, List list, AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository) {
        f0.p(arrayList, "$avatarDataList");
        f0.p(list, "$profileInfoList");
        f0.p(atHomeInsightsIntegratedCloudRepository, "this$0");
        ArrayList<ProfileAvatarInfoBean> arrayList2 = new ArrayList<>();
        for (Object next : list) {
            if (!f0.g(((ProfileAvatarInfoBean) next).getAvatarId(), "custom")) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(v.Z(arrayList2, 10));
        for (ProfileAvatarInfoBean a10 : arrayList2) {
            arrayList3.add(e0.a(a10));
        }
        arrayList.addAll(arrayList3);
        atHomeInsightsIntegratedCloudRepository.o3(arrayList);
    }

    private final z<ProfileInsights> D2(String str, Date date) {
        z<ProfileInsightsResult<ProfileInsightsInfo>> zVar;
        boolean w10 = pd.a.w(new Date(N2()), date);
        if (f1()) {
            zVar = this.f28780c.q(O2(), new ProfileInsightParams(P2(), str, t2("daily", date, (Date) null)));
        } else {
            zVar = this.f28780c.f(O2(), new ProfileInsightParams(P2(), str, pd.a.l("yyyyMMdd", date)));
        }
        z<R> onErrorResumeNext = zVar.map(new d(new AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightData$1(w10, this, str, date))).onErrorResumeNext(new e(new AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightData$2(w10, this, str, date)));
        f0.o(onErrorResumeNext, "private fun getCloudDail…        }\n        }\n    }");
        return onErrorResumeNext;
    }

    /* access modifiers changed from: private */
    public final z<String> D3(ProfileAvatarUploadResult.AvatarUploadHttpInfo avatarUploadHttpInfo, byte[] bArr, byte[] bArr2) {
        byte[] y22 = y2(bArr, bArr2);
        String digestType = avatarUploadHttpInfo.getDigestType();
        f0.o(digestType, "uploadInfo.digestType");
        String M2 = M2(y22, digestType);
        HashMap hashMap = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<ProfileAvatarUploadResult.AvatarHttpParamBean> headers = avatarUploadHttpInfo.getHeaders();
        if (headers != null) {
            for (ProfileAvatarUploadResult.AvatarHttpParamBean avatarHttpParamBean : headers) {
                String key = avatarHttpParamBean.getKey();
                f0.o(key, "it.key");
                hashMap.put(key, avatarHttpParamBean.getValue());
            }
        }
        List<ProfileAvatarUploadResult.AvatarHttpParamBean> formDataFields = avatarUploadHttpInfo.getFormDataFields();
        if (formDataFields != null) {
            for (ProfileAvatarUploadResult.AvatarHttpParamBean avatarHttpParamBean2 : formDataFields) {
                String key2 = avatarHttpParamBean2.getKey();
                f0.o(key2, "it.key");
                c0 d10 = c0.d(x.d("multipart/form-data"), avatarHttpParamBean2.getValue());
                f0.o(d10, "create(MediaType.parse(P…IME.FORM_DATA), it.value)");
                linkedHashMap.put(key2, d10);
            }
        }
        if (f0.g(avatarUploadHttpInfo.getUploadType(), "RAW") && !f0.g(avatarUploadHttpInfo.getDigestType(), "NO_DIGEST")) {
            String digestName = avatarUploadHttpInfo.getDigestName();
            f0.o(digestName, "uploadInfo.digestName");
            hashMap.put(digestName, M2);
        } else if (f0.g(avatarUploadHttpInfo.getUploadType(), "MULTIPART_FORM_DATA") && !f0.g(avatarUploadHttpInfo.getDigestType(), "NO_DIGEST")) {
            String digestName2 = avatarUploadHttpInfo.getDigestName();
            f0.o(digestName2, "uploadInfo.digestName");
            c0 d11 = c0.d(x.d("multipart/form-data"), M2 == null ? "" : M2);
            f0.o(d11, "create(\n                …Value ?: \"\"\n            )");
            linkedHashMap.put(digestName2, d11);
        }
        String formDataFieldFileName = avatarUploadHttpInfo.getFormDataFieldFileName();
        if (formDataFieldFileName != null) {
            c0 f10 = c0.f(x.d("multipart/form-data"), y22);
            f0.o(f10, "create(\n                …aEncryption\n            )");
            linkedHashMap.put(formDataFieldFileName, f10);
        }
        return u2(avatarUploadHttpInfo.getUploadType() + avatarUploadHttpInfo.getMethod(), avatarUploadHttpInfo, hashMap, linkedHashMap, y22, M2);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights E2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final io.reactivex.g E3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (io.reactivex.g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 F2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<ProfileDpiAppUsages> G2(String str, Integer num, Integer num2, String str2, Date date, Date date2) {
        ProfileInsightParams profileInsightParams = new ProfileInsightParams(P2(), str, t2(str2, date, date2));
        if (num != null) {
            profileInsightParams.setAppId(num);
        } else if (num2 != null) {
            profileInsightParams.setCategoryId(num2);
        }
        z<R> map = this.f28780c.h(O2(), profileInsightParams).map(new v(new AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightAppUsagesData$1(this, date2, str, num, num2, date)));
        f0.o(map, "private fun getCloudPeri…ges()\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiAppUsages H2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiAppUsages) lVar.invoke(obj);
    }

    private final z<ProfileDpiClientUsages> I2(String str, String str2, Date date, Date date2) {
        z<R> map = this.f28780c.m(O2(), new ProfileInsightParams(P2(), str, t2(str2, date, date2))).map(new n(new AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightClientUsagesData$1(this, date2, str, date)));
        f0.o(map, "private fun getCloudPeri…ges()\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiClientUsages J2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiClientUsages) lVar.invoke(obj);
    }

    private final z<ProfileInsights> K2(String str, String str2, Date date, Date date2) {
        z<ProfileInsightsResult<ProfileInsightsInfo>> zVar;
        if (f1()) {
            zVar = this.f28780c.q(O2(), new ProfileInsightParams(P2(), str, t2(str2, date, date2)));
        } else {
            zVar = this.f28780c.b(O2(), new ProfileInsightParams(P2(), str, pd.a.l("yyyyMMdd", date), pd.a.l("yyyyMMdd", date2)));
        }
        z<R> map = zVar.map(new c(new AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightData$1(this, date2, str, date)));
        f0.o(map, "private fun getCloudPeri…nsights()\n        }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights L2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    private final String M2(byte[] bArr, String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1850268089) {
            if (hashCode != 76158) {
                if (hashCode == 1425422850 && str.equals("NO_DIGEST")) {
                    return xd.a.f(r2(bArr));
                }
            } else if (str.equals("MD5")) {
                return xd.a.f(r2(bArr));
            }
        } else if (str.equals("SHA256")) {
            return xd.a.f(s2(bArr));
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final long N2() {
        Calendar instance = Calendar.getInstance();
        instance.set(instance.get(1), instance.get(2), instance.get(5), 0, 0, 0);
        int i10 = instance.get(15);
        long timeInMillis = instance.getTimeInMillis() + ((long) i10);
        return i10 < 0 ? timeInMillis + 86400000 : timeInMillis;
    }

    /* access modifiers changed from: private */
    public static final void Q2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<ProfileDpiAppUsages> R2(String str, Integer num, Integer num2, String str2, Date date, Date date2) {
        z<ProfileDpiAppUsages> subscribeOn = g3(str, num, num2, date, date2).switchIfEmpty(G2(str, num, num2, str2, date, date2)).subscribeOn(b.d());
        f0.o(subscribeOn, "loadTopoLocalPeriodInsig…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    private final z<ProfileDpiClientUsages> S2(String str, String str2, Date date, Date date2) {
        z<ProfileDpiClientUsages> subscribeOn = i3(str, date, date2).switchIfEmpty(I2(str, str2, date, date2)).subscribeOn(b.d());
        f0.o(subscribeOn, "loadTopoLocalPeriodInsig…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    private final z<ProfileInsights> T2(String str, String str2, Date date, Date date2) {
        z<ProfileInsights> subscribeOn = h3(str, date, date2).switchIfEmpty(K2(str, str2, date, date2)).subscribeOn(b.d());
        f0.o(subscribeOn, "loadTopoLocalPeriodInsig…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public final void U2() {
        z.fromCallable(new m(J())).filter(new t(AtHomeInsightsIntegratedCloudRepository$getProfileAvatarUpdateList$2.f28787a)).flatMap(new u(new AtHomeInsightsIntegratedCloudRepository$getProfileAvatarUpdateList$3(this))).subscribeOn(b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static final Boolean V2(List list) {
        f0.p(list, "$profileList");
        return Boolean.valueOf(!list.isEmpty());
    }

    /* access modifiers changed from: private */
    public static final boolean W2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 X2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final byte[] b3() {
        KeyGenerator instance = KeyGenerator.getInstance("AES");
        instance.init(128);
        byte[] encoded = instance.generateKey().getEncoded();
        f0.o(encoded, "generator.generateKey().encoded");
        return encoded;
    }

    /* access modifiers changed from: private */
    public final z<Boolean> c3() {
        z<Boolean> map = z.just(Long.valueOf(this.f28784g)).flatMap(new x(new AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$1(this))).map(new y(AtHomeInsightsIntegratedCloudRepository$isProfileListNeedSync$2.f28788a));
        f0.o(map, "private fun isProfileLis…meMillis())) >= 7 }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final e0 d3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean e3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a j3(String str, String str2, String str3, String str4) {
        io.reactivex.a ignoreElements = this.f28780c.G(O2(), new ProfileAvatarCompleteParams(str, P2(), str2, str4)).doOnNext(new o(new AtHomeInsightsIntegratedCloudRepository$notifyUploadAvatarComplete$1(this, str2, str3))).ignoreElements();
        f0.o(ignoreElements, "private fun notifyUpload… }.ignoreElements()\n    }");
        return ignoreElements;
    }

    /* access modifiers changed from: private */
    public static final void k3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l3(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository) {
        f0.p(atHomeInsightsIntegratedCloudRepository, "this$0");
        atHomeInsightsIntegratedCloudRepository.u3(true);
    }

    private final byte[] r2(byte[] bArr) {
        try {
            return MessageDigest.getInstance("md5").digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            td.a.f(e10.toString());
            return null;
        }
    }

    private final byte[] s2(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            td.a.f(e10.toString());
            return null;
        }
    }

    private final ProfileInsightParams.DpiPeriodParams t2(String str, Date date, Date date2) {
        ProfileInsightParams.DpiPeriodParams dpiPeriodParams = new ProfileInsightParams.DpiPeriodParams();
        dpiPeriodParams.setPeriodType(str);
        dpiPeriodParams.setStartDate(pd.a.l("yyyyMMdd", date));
        if (date2 != null) {
            dpiPeriodParams.setEndDate(pd.a.l("yyyyMMdd", date2));
        }
        return dpiPeriodParams;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final io.reactivex.z<java.lang.String> u2(java.lang.String r3, com.tplink.nbu.bean.homecare.ProfileAvatarUploadResult.AvatarUploadHttpInfo r4, java.util.Map<java.lang.String, java.lang.String> r5, java.util.Map<java.lang.String, ? extends okhttp3.c0> r6, byte[] r7, java.lang.String r8) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            java.lang.String r1 = "application/octet-stream"
            switch(r0) {
                case -1884676633: goto L_0x004e;
                case -939587747: goto L_0x003a;
                case 937545202: goto L_0x0026;
                case 1704560808: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x006a
        L_0x000a:
            java.lang.String r6 = "RAWPOST"
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x0013
            goto L_0x006a
        L_0x0013:
            ae.o r3 = r2.f28782e
            java.lang.String r6 = r4.getUrl()
            okhttp3.x r0 = okhttp3.x.d(r1)
            okhttp3.c0 r7 = okhttp3.c0.f(r0, r7)
            io.reactivex.z r3 = r3.b(r6, r5, r7)
            goto L_0x0075
        L_0x0026:
            java.lang.String r7 = "MULTIPART_FORM_DATAPOST"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x002f
            goto L_0x006a
        L_0x002f:
            ae.o r3 = r2.f28782e
            java.lang.String r7 = r4.getUrl()
            io.reactivex.z r3 = r3.c(r7, r5, r6)
            goto L_0x0075
        L_0x003a:
            java.lang.String r7 = "MULTIPART_FORM_DATAPUT"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x0043
            goto L_0x006a
        L_0x0043:
            ae.o r3 = r2.f28782e
            java.lang.String r7 = r4.getUrl()
            io.reactivex.z r3 = r3.a(r7, r5, r6)
            goto L_0x0075
        L_0x004e:
            java.lang.String r6 = "RAWPUT"
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x0057
            goto L_0x006a
        L_0x0057:
            ae.o r3 = r2.f28782e
            java.lang.String r6 = r4.getUrl()
            okhttp3.x r0 = okhttp3.x.d(r1)
            okhttp3.c0 r7 = okhttp3.c0.f(r0, r7)
            io.reactivex.z r3 = r3.d(r6, r5, r7)
            goto L_0x0075
        L_0x006a:
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r5 = "error type or method in cloud response"
            r3.<init>(r5)
            io.reactivex.z r3 = io.reactivex.z.error((java.lang.Throwable) r3)
        L_0x0075:
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository$generateRequest$1 r5 = com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository$generateRequest$1.f28785a
            com.tplink.apps.data.parentalcontrols.athome.repository.p r6 = new com.tplink.apps.data.parentalcontrols.athome.repository.p
            r6.<init>(r5)
            r0 = 1
            io.reactivex.z r3 = r3.retry(r0, r6)
            com.tplink.apps.data.parentalcontrols.athome.repository.q r5 = new com.tplink.apps.data.parentalcontrols.athome.repository.q
            r5.<init>(r4, r8)
            io.reactivex.z r3 = r3.map(r5)
            java.lang.String r4 = "when (typeAndMethod) {\n …${digestValue}\"\n        }"
            kotlin.jvm.internal.f0.o(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository.u2(java.lang.String, com.tplink.nbu.bean.homecare.ProfileAvatarUploadResult$AvatarUploadHttpInfo, java.util.Map, java.util.Map, byte[], java.lang.String):io.reactivex.z");
    }

    /* access modifiers changed from: private */
    public final void u3(boolean z10) {
        z.fromCallable(new h(z10)).flatMap(new i(new AtHomeInsightsIntegratedCloudRepository$syncProfileList$2(this))).filter(new j(AtHomeInsightsIntegratedCloudRepository$syncProfileList$3.f28789a)).flatMap(new k(new AtHomeInsightsIntegratedCloudRepository$syncProfileList$4(this))).doOnComplete(new l(this)).subscribeOn(b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static final boolean v2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final Boolean v3(boolean z10) {
        return Boolean.valueOf(z10);
    }

    /* access modifiers changed from: private */
    public static final String w2(ProfileAvatarUploadResult.AvatarUploadHttpInfo avatarUploadHttpInfo, String str, Object obj) {
        f0.p(avatarUploadHttpInfo, "$uploadInfo");
        f0.p(obj, "it");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f0.g(avatarUploadHttpInfo.getDigestType(), "NO_DIGEST") ? "MD5" : avatarUploadHttpInfo.getDigestType());
        sb2.append(':');
        sb2.append(str);
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public static final e0 w3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final f x2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (f) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean x3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final byte[] y2(byte[] bArr, byte[] bArr2) {
        byte[] f10 = new com.tplink.libtputility.security.a(bArr2, new byte[16], "AES/CTR/NoPadding").f(bArr);
        f0.o(f10, "encrypter.encrypt(data)");
        return f10;
    }

    /* access modifiers changed from: private */
    public static final e0 y3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<ProfileDpiAppUsages> z2(String str, Integer num, Integer num2, Date date) {
        ProfileInsightParams profileInsightParams = new ProfileInsightParams(P2(), str, t2("daily", date, (Date) null));
        if (num != null) {
            profileInsightParams.setAppId(num);
        } else if (num2 != null) {
            profileInsightParams.setCategoryId(num2);
        }
        z<R> map = this.f28780c.h(O2(), profileInsightParams).map(new a0(new AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightAppUsagesData$1(this, date, str, num, num2)));
        f0.o(map, "private fun getCloudDail…ges()\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final void z3(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository) {
        f0.p(atHomeInsightsIntegratedCloudRepository, "this$0");
        long currentTimeMillis = System.currentTimeMillis();
        atHomeInsightsIntegratedCloudRepository.f28784g = currentTimeMillis;
        atHomeInsightsIntegratedCloudRepository.t3(currentTimeMillis);
    }

    @NotNull
    public z<ProfileDpiClientUsages> E(@NotNull String str, @NotNull Date date, @NotNull Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        return S2(str, "weekly", date, date2);
    }

    @NotNull
    public abstract String O2();

    @NotNull
    public abstract String P2();

    @NotNull
    public io.reactivex.a T(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        io.reactivex.a M = m3(aVar).M(new z(this));
        f0.o(M, "removeTopoLocalOwnerProf…ofileList(true)\n        }");
        return M;
    }

    @NotNull
    public io.reactivex.a T0(@NotNull String str, @NotNull String str2, @Nullable byte[] bArr) {
        f0.p(str, "ownerId");
        f0.p(str2, "avatarType");
        ProfileAvatarUploadParams profileAvatarUploadParams = new ProfileAvatarUploadParams();
        byte[] b32 = b3();
        profileAvatarUploadParams.setDeviceId(P2());
        profileAvatarUploadParams.setProfileId(str);
        profileAvatarUploadParams.setAvatarId(str2);
        if (bArr != null) {
            profileAvatarUploadParams.setCustomAvatarInfo(new ProfileAvatarEncryptionInfoBean("raw:" + xd.a.f(b32), FileEncryptMode.AES_128_CTR, "p=1;tls=1.2;enc=1", "png"));
        }
        io.reactivex.a flatMapCompletable = this.f28780c.w(O2(), profileAvatarUploadParams).flatMapCompletable(new b(new AtHomeInsightsIntegratedCloudRepository$uploadProfileAvatar$2(this, str, str2, bArr, b32)));
        f0.o(flatMapCompletable, "override fun uploadProfi…    }\n            }\n    }");
        return flatMapCompletable;
    }

    @NotNull
    public z<ProfileDpiAppUsages> V0(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @NotNull Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        return R2(str, num, num2, "monthly", date, date2);
    }

    public int W0() {
        return this.f28783f;
    }

    @NotNull
    public z<ProfileDpiClientUsages> Y0(@NotNull String str, @NotNull Date date, @NotNull Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        return S2(str, "monthly", date, date2);
    }

    @NotNull
    public abstract Map<String, Long> Y2();

    @NotNull
    public z<f> Z0() {
        z<R> subscribeOn = this.f28780c.l(O2(), new ProfileInsightParams(P2(), pd.a.l("yyyyMMdd", new Date()))).map(new g(AtHomeInsightsIntegratedCloudRepository$getAllProfileElapsedTimeListOnCurrentDay$1.f28786a)).subscribeOn(b.d());
        f0.o(subscribeOn, "homeCareApi.getElapsedTi…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public abstract z<Long> Z2();

    @NotNull
    public z<ProfileDpiAppUsages> a0(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date) {
        f0.p(str, "ownerId");
        f0.p(date, "date");
        z<ProfileDpiAppUsages> subscribeOn = g3(str, num, num2, date, (Date) null).switchIfEmpty(z2(str, num, num2, date)).subscribeOn(b.d());
        f0.o(subscribeOn, "loadTopoLocalPeriodInsig…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public abstract z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> a3();

    @NotNull
    public z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> f() {
        z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> doOnNext = a3().doOnNext(new f(new AtHomeInsightsIntegratedCloudRepository$getOwnerProfileList$1(this)));
        f0.o(doOnNext, "override fun getOwnerPro…ateList()\n        }\n    }");
        return doOnNext;
    }

    @NotNull
    public abstract z<ProfileInsights> f3(@NotNull String str, @NotNull Date date);

    @NotNull
    public abstract z<ProfileDpiAppUsages> g3(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @Nullable Date date2);

    @NotNull
    public abstract z<ProfileInsights> h3(@NotNull String str, @NotNull Date date, @NotNull Date date2);

    @NotNull
    public abstract z<ProfileDpiClientUsages> i3(@NotNull String str, @NotNull Date date, @Nullable Date date2);

    @NotNull
    public z<ProfileInsights> m1(@NotNull String str, @NotNull Date date, @NotNull Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        return T2(str, "monthly", date, date2);
    }

    @NotNull
    public abstract io.reactivex.a m3(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar);

    public abstract void n3(@NotNull c cVar);

    @NotNull
    public z<ProfileInsights> o(@NotNull String str, @NotNull Date date, @NotNull Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        return T2(str, "weekly", date, date2);
    }

    public abstract void o3(@NotNull List<c> list);

    public abstract void p3(@NotNull String str, @NotNull Date date, @NotNull ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult);

    public abstract void q3(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @Nullable Date date2, @NotNull ProfileInsightsResult<DpiAppUsagesInfo> profileInsightsResult);

    @NotNull
    public z<ProfileDpiClientUsages> r(@NotNull String str, @NotNull Date date) {
        f0.p(str, "ownerId");
        f0.p(date, "date");
        z<ProfileDpiClientUsages> subscribeOn = i3(str, date, (Date) null).switchIfEmpty(B2(str, date)).subscribeOn(b.d());
        f0.o(subscribeOn, "loadTopoLocalPeriodInsig…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    public abstract void r3(@NotNull String str, @NotNull Date date, @NotNull Date date2, @NotNull ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult);

    public abstract void s3(@NotNull String str, @NotNull Date date, @Nullable Date date2, @NotNull ProfileInsightsResult<DpiClientUsagesInfo> profileInsightsResult);

    public abstract void t3(long j10);

    @NotNull
    public z<ProfileInsights> u(@NotNull String str, @NotNull Date date) {
        f0.p(str, "ownerId");
        f0.p(date, "date");
        z<ProfileInsights> subscribeOn = f3(str, date).switchIfEmpty(D2(str, date)).subscribeOn(b.d());
        f0.o(subscribeOn, "loadTopoLocalDailyInsigh…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public z<ProfileDpiAppUsages> v1(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @NotNull Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        return R2(str, num, num2, "weekly", date, date2);
    }
}
