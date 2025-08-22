package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import ae.g;
import ae.o;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.data.parentalcontrols.athome.model.h;
import com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.nbu.bean.homecare.DpiAppUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.AppBlockListBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.InsightLocalDataParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.OwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.WhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AppBlockResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AviraFeatureLimitResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.InsightLocalDataResult;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ã\u00012\u00020\u0001:\u00013B?\b\u0007\u0012\n\b\u0001\u0010¶\u0001\u001a\u00030´\u0001\u0012\b\u0010¹\u0001\u001a\u00030·\u0001\u0012\b\u0010Ü\u0001\u001a\u00030Û\u0001\u0012\b\u0010Þ\u0001\u001a\u00030Ý\u0001\u0012\b\u0010à\u0001\u001a\u00030ß\u0001¢\u0006\u0006\bá\u0001\u0010â\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0016\u0010\r\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0002J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J(\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J.\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J0\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0013H\u0002JK\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00122\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 JM\u0010\"\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J2\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00122\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0002J2\u0010&\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020$H\u0002J\u0010\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\u001bH\u0002J\u0010\u0010+\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001bH\u0002J\u0010\u0010,\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001bH\u0002J\u0018\u0010.\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u0002H\u0002J\u0018\u00102\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020(H\u0002J\b\u00103\u001a\u00020\u0006H\u0016J\u0016\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000205\u0018\u00010\u000404H\u0016J\u0016\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000207\u0018\u00010\u000404H\u0016J\u0016\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000207\u0018\u00010\u000404H\u0016J\b\u0010:\u001a\u00020\u0006H\u0016J\b\u0010;\u001a\u00020(H\u0016J\u0010\u0010=\u001a\u00020(2\u0006\u0010<\u001a\u000205H\u0016J\u0010\u0010>\u001a\u00020\u00062\u0006\u0010<\u001a\u000205H\u0016J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010<\u001a\u000205H\u0016J\u0010\u0010B\u001a\u00020(2\u0006\u0010A\u001a\u00020@H\u0016J\u0010\u0010C\u001a\u00020(2\u0006\u0010A\u001a\u00020@H\u0016J\b\u0010D\u001a\u00020(H\u0016J\b\u0010E\u001a\u00020(H\u0016J\u0010\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(04H\u0016J\b\u0010G\u001a\u00020(H\u0016J\b\u0010H\u001a\u00020(H\u0016J\b\u0010I\u001a\u00020(H\u0016J\b\u0010J\u001a\u00020(H\u0016J\b\u0010K\u001a\u00020(H\u0016J\b\u0010L\u001a\u00020(H\u0016J\b\u0010M\u001a\u00020(H\u0016J\b\u0010N\u001a\u00020(H\u0016J\b\u0010O\u001a\u00020(H\u0016J\b\u0010P\u001a\u00020(H\u0016J\b\u0010Q\u001a\u00020(H\u0016J\b\u0010R\u001a\u00020(H\u0016J\b\u0010S\u001a\u00020(H\u0016J\b\u0010T\u001a\u00020(H\u0016J\b\u0010U\u001a\u00020(H\u0016J\b\u0010V\u001a\u00020(H\u0016J\b\u0010W\u001a\u00020(H\u0016J\b\u0010X\u001a\u00020(H\u0016J\b\u0010Y\u001a\u00020(H\u0016J\b\u0010Z\u001a\u00020(H\u0016J\u0010\u0010[\u001a\u00020(2\u0006\u0010-\u001a\u00020\u0002H\u0016J\u0010\u0010\\\u001a\u00020(2\u0006\u0010-\u001a\u00020\u0002H\u0016J\u0010\u0010]\u001a\u00020(2\u0006\u0010-\u001a\u00020\u0002H\u0016J\b\u0010^\u001a\u00020\u001bH\u0016J\b\u0010_\u001a\u00020\u001bH\u0016J\b\u0010`\u001a\u00020\u001bH\u0016J\b\u0010a\u001a\u00020\u001bH\u0016J\b\u0010b\u001a\u00020\u001bH\u0016J\u0018\u0010d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u0002H\u0016J\u0012\u0010e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010f\u001a\u00020\u001bH\u0016J\u0016\u0010h\u001a\b\u0012\u0004\u0012\u00020g0\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010j\u001a\u00020i2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010k\u001a\b\u0012\u0004\u0012\u00020g04H\u0016J\u0010\u0010l\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016J\u0014\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020n0mH\u0016J\u0016\u0010q\u001a\u00020\u00062\f\u0010p\u001a\b\u0012\u0004\u0012\u00020/0\u0004H\u0016J\u000e\u0010r\u001a\b\u0012\u0004\u0012\u00020n0\u0012H\u0016J\u0010\u0010t\u001a\u00020\u00062\u0006\u0010s\u001a\u00020nH\u0016J\u0014\u0010u\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0014\u0010v\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010w\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010x\u001a\u00020\u0002H\u0016J\n\u0010y\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0014\u0010{\u001a\u0004\u0018\u0001052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010|\u001a\b\u0012\u0004\u0012\u0002050\u0004H\u0016J\u0016\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\n\u001a\u000205H\u0016J\u0010\u0010~\u001a\u00020i2\u0006\u0010\n\u001a\u000205H\u0016J\u0010\u0010\u001a\u00020i2\u0006\u0010\n\u001a\u000205H\u0016J\u0011\u0010\u0001\u001a\u00020i2\u0006\u0010\n\u001a\u000205H\u0016J\u0015\u0010\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u00040\u0012H\u0016J\u001c\u0010\u0001\u001a\u00020i2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0007\u0010\u0001\u001a\u00020(H\u0016J'\u0010\u0001\u001a\u00020i2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0007\u0010\u0001\u001a\u00020(2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\u0001\u001a\u00020i2\u0006\u0010\u0003\u001a\u00020\u00022\u0007\u0010\u0001\u001a\u00020\u001bH\u0016J\r\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016J \u0010\u0001\u001a\u00020i2\u0006\u0010\u0003\u001a\u00020\u00022\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J \u0010\u0001\u001a\u00020i2\u0006\u0010\u0003\u001a\u00020\u00022\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u001b\u0010\u0001\u001a\u00020i2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u001b\u0010\u0001\u001a\u00020i2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u00030\u0001H\u0016J \u0010\u0001\u001a\u00020i2\u0006\u0010\u0003\u001a\u00020\u00022\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004H\u0016J\t\u0010\u0001\u001a\u00020\u0002H\u0016J\t\u0010\u0001\u001a\u00020\u0002H\u0016J \u0010\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J+\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0010\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0001H\u0016J(\u0010\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J3\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0010\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0001H\u0016JG\u0010\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0006\b\u0001\u0010\u0001JR\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0010\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J*\u0010¡\u0001\u001a\t\u0012\u0005\u0012\u00030 \u00010\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016J5\u0010¢\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0010\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010$0\u0001H\u0016J\u001c\u0010¤\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020n0£\u000104H\u0016J\u0013\u0010¥\u0001\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J$\u0010¦\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010s\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J\t\u0010¨\u0001\u001a\u00020(H\u0016J\t\u0010©\u0001\u001a\u00020(H\u0016J\t\u0010ª\u0001\u001a\u00020(H\u0016J\u0018\u0010«\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010¬\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010­\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J!\u0010¯\u0001\u001a\t\u0012\u0005\u0012\u00030\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0007\u0010®\u0001\u001a\u00020\u0010H\u0016J\u0017\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020(0\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0011\u0010±\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010²\u0001\u001a\u00020(H\u0016J\t\u0010³\u0001\u001a\u00020\u0002H\u0016R\u0017\u0010¶\u0001\u001a\u00030´\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bB\u0010µ\u0001R\u0017\u0010¹\u0001\u001a\u00030·\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\be\u0010¸\u0001R \u0010¾\u0001\u001a\u00030º\u00018BX\u0002¢\u0006\u000f\n\u0005\bx\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R*\u0010Ã\u0001\u001a\r À\u0001*\u0005\u0018\u00010¿\u00010¿\u00018BX\u0002¢\u0006\u000f\n\u0005\b6\u0010»\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R!\u0010Ç\u0001\u001a\u00030Ä\u00018BX\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010»\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R!\u0010Ë\u0001\u001a\u00030È\u00018BX\u0002¢\u0006\u0010\n\u0006\b¬\u0001\u0010»\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R!\u0010Ï\u0001\u001a\u00030Ì\u00018BX\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010»\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R-\u0010Ô\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040Ð\u00018BX\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010»\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R3\u0010Ø\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020n0£\u00010Õ\u00018BX\u0002¢\u0006\u000f\n\u0005\bQ\u0010»\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001R\u0018\u0010Ú\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bÙ\u0001\u0010f¨\u0006ä\u0001"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/TopoAtHomeRepository;", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/AtHomeInsightsIntegratedCloudRepository;", "", "ownerId", "", "clientList", "Lkotlin/d1;", "c5", "R4", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;", "owner", "h5", "list", "s4", "groupId", "profileId", "Ljava/util/Date;", "date", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsInfo;", "x4", "insightsResult", "b5", "startDate", "endDate", "K4", "f5", "", "appId", "categoryId", "Lcom/tplink/nbu/bean/homecare/DpiAppUsagesInfo;", "H4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)Lio/reactivex/z;", "result", "e5", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Lcom/tplink/nbu/bean/homecare/DpiAppUsagesInfo;)V", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "E4", "d5", "flag", "", "T4", "featureLimit", "W4", "U4", "mode", "V4", "Lcom/tplink/apps/data/parentalcontrols/athome/model/c;", "profileAvatarData", "needRefreshData", "g5", "a", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "k", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileAppMetadata;", "X", "e", "F0", "P", "ownerBean", "D", "w0", "v0", "", "throwable", "h", "L0", "b", "g", "A", "y0", "M0", "J0", "q0", "f1", "E0", "z", "e1", "o0", "k0", "p", "j0", "A1", "x0", "z0", "B0", "L", "X0", "y", "F1", "r1", "N", "F", "O", "n1", "i1", "g0", "t0", "info", "i0", "i", "Z", "Lcom/tplink/apps/data/parentalcontrols/athome/model/h;", "s", "Lio/reactivex/a;", "a1", "R0", "n3", "", "", "Y2", "profileInfoList", "o3", "Z2", "timestamp", "t3", "Q0", "j1", "s0", "j", "c", "w", "y1", "J", "O0", "P0", "D1", "m3", "a3", "isBlock", "l0", "blockType", "Q", "time", "Y", "v", "websites", "d0", "m0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "dpiAppLimitBean", "K0", "S0", "appLimitIdList", "U", "O2", "P2", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "f3", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "data", "p3", "h3", "r3", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;", "g3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)Lio/reactivex/z;", "q3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "i3", "s3", "Lkotlin/Pair;", "M", "l", "u0", "(Ljava/lang/String;Ljava/lang/Long;)V", "z1", "n", "N0", "b1", "m", "h1", "selectDate", "t", "o1", "g1", "d", "G", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lio/reactivex/disposables/a;", "Lkotlin/p;", "w4", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "kotlin.jvm.PlatformType", "A4", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "familyCareRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "v4", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "u4", "()Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "billingRepository", "Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuHomeCareCloudRepository;", "B4", "()Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuHomeCareCloudRepository;", "nbuHomeShieldRepository", "Landroidx/lifecycle/d0;", "o", "C4", "()Landroidx/lifecycle/d0;", "ownerListData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "D4", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "parentalControlsGuideEventData", "q", "isHandleExpiredEvent", "Lae/g;", "homeCareApi", "Llb/u;", "webServiceV2Api", "Lae/o;", "uploadApi", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;Lae/g;Llb/u;Lae/o;)V", "r", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoAtHomeRepository extends AtHomeInsightsIntegratedCloudRepository {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f75327r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private static final AtomicInteger f75328s = new AtomicInteger(0);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final Context f75329h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f75330i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f75331j = r.a(TopoAtHomeRepository$compositeDisposable$2.f75341a);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f75332k = r.a(new TopoAtHomeRepository$familyCareRepository$2(this));
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final p f75333l = r.a(new TopoAtHomeRepository$clientRepository$2(this));
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final p f75334m = r.a(new TopoAtHomeRepository$billingRepository$2(this));
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final p f75335n = r.a(new TopoAtHomeRepository$nbuHomeShieldRepository$2(this));
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f75336o = r.a(new TopoAtHomeRepository$ownerListData$2(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f75337p = r.a(TopoAtHomeRepository$parentalControlsGuideEventData$2.f75350a);

    /* renamed from: q  reason: collision with root package name */
    private boolean f75338q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/TopoAtHomeRepository$a;", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "initFlag", "Ljava/util/concurrent/atomic/AtomicInteger;", "getInitFlag$annotations", "()V", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {
        public final List<? extends ProfileAppMetadata> apply(k<AppBlockResult> kVar) {
            AppBlockResult appBlockResult;
            List<AppBlockListBean> appBlockList;
            k kVar2 = kVar;
            if (kVar2 == null || (appBlockResult = (AppBlockResult) kVar2.c()) == null || (appBlockList = appBlockResult.getAppBlockList()) == null) {
                return new ArrayList();
            }
            f0.o(appBlockList, "appBlockList");
            Iterable<AppBlockListBean> iterable = appBlockList;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (AppBlockListBean appBlockListBean : iterable) {
                f0.o(appBlockListBean, "bean");
                arrayList.add(v1.l(appBlockListBean));
            }
            return arrayList;
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoAtHomeRepository f75339a;

        public c(TopoAtHomeRepository topoAtHomeRepository) {
            this.f75339a = topoAtHomeRepository;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
            r5 = r5.getAppBlockList();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<? extends com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata> apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult> r5) {
            /*
                r4 = this;
                com.tplink.apps.extensions.resource.k r5 = (com.tplink.apps.extensions.resource.k) r5
                java.util.ArrayList r0 = new java.util.ArrayList
                java.lang.Object r5 = r5.c()
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult r5 = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult) r5
                if (r5 == 0) goto L_0x0015
                java.util.List r5 = r5.getAppBlockList()
                if (r5 == 0) goto L_0x0015
                java.util.Collection r5 = (java.util.Collection) r5
                goto L_0x001a
            L_0x0015:
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
            L_0x001a:
                r0.<init>(r5)
                java.util.ArrayList r5 = new java.util.ArrayList
                r1 = 10
                int r1 = kotlin.collections.v.Z(r0, r1)
                r5.<init>(r1)
                java.util.Iterator r0 = r0.iterator()
            L_0x002c:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x0096
                java.lang.Object r1 = r0.next()
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean r1 = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean) r1
                java.lang.String r2 = "bean"
                kotlin.jvm.internal.f0.o(r1, r2)
                com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata r1 = com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.v1.m(r1)
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository r2 = r4.f75339a
                android.content.Context r2 = r2.f75329h
                java.lang.String r3 = r1.getCategoryId()
                int r3 = com.tplink.apps.feature.parentalcontrols.athome.utils.e.d(r3)
                java.lang.String r2 = r2.getString(r3)
                r1.setCategoryName(r2)
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository r2 = r4.f75339a
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 r2 = r2.A4()
                java.util.Map r2 = r2.C0()
                java.lang.String r3 = r1.getAppId()
                java.lang.Integer r3 = kotlin.text.t.X0(r3)
                java.lang.Object r2 = r2.get(r3)
                java.lang.String r2 = (java.lang.String) r2
                r1.setAppIcon(r2)
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository r2 = r4.f75339a
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 r2 = r2.A4()
                java.util.Map r2 = r2.G0()
                java.lang.String r3 = r1.getAppId()
                java.lang.Integer r3 = kotlin.text.t.X0(r3)
                java.lang.Object r2 = r2.get(r3)
                java.util.Map r2 = (java.util.Map) r2
                if (r2 != 0) goto L_0x008f
                java.util.Map r2 = kotlin.collections.u0.z()
            L_0x008f:
                r1.setLocalizeAppNameMap(r2)
                r5.add(r1)
                goto L_0x002c
            L_0x0096:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.TopoAtHomeRepository.c.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<I, O> implements m.a {
        public final List<? extends com.tplink.apps.data.parentalcontrols.athome.model.a> apply(List<? extends OwnerBean> list) {
            List list2 = list;
            f0.o(list2, "it");
            Iterable<OwnerBean> iterable = list2;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (OwnerBean j10 : iterable) {
                com.tplink.apps.data.parentalcontrols.athome.model.a j11 = v1.j(j10);
                f0.m(j11);
                arrayList.add(j11);
            }
            return arrayList;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoAtHomeRepository(@ApplicationContext @NotNull Context context, @NotNull com.tplink.libtpnetwork.mesh.context.c cVar, @NotNull g gVar, @NotNull lb.u uVar, @NotNull o oVar) {
        super(gVar, uVar, oVar);
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        f0.p(gVar, "homeCareApi");
        f0.p(uVar, "webServiceV2Api");
        f0.p(oVar, "uploadApi");
        this.f75329h = context;
        this.f75330i = cVar;
        if (f75328s.getAndIncrement() == 0) {
            ArrayList arrayList = new ArrayList(4);
            if (q0()) {
                arrayList.add(A4().Y2(context, true).d1());
            }
            if (f1()) {
                arrayList.add(A4().b3(context, true).d1());
            }
            z.mergeDelayError(arrayList, 1).subscribe();
        }
    }

    /* access modifiers changed from: private */
    public final u0 A4() {
        return (u0) this.f75332k.getValue();
    }

    /* access modifiers changed from: private */
    public final NbuHomeCareCloudRepository B4() {
        return (NbuHomeCareCloudRepository) this.f75335n.getValue();
    }

    private final d0<List<OwnerBean>> C4() {
        return (d0) this.f75336o.getValue();
    }

    private final SingleLiveEvent2<Pair<Boolean, Long>> D4() {
        return (SingleLiveEvent2) this.f75337p.getValue();
    }

    private final z<DpiClientUsagesInfo> E4(String str, String str2, Date date, Date date2) {
        z<DpiClientUsagesInfo> flatMap = z.fromCallable(new l1(date, date2, str, str2)).flatMap(new m1(new TopoAtHomeRepository$getPeriodDpiClientUsageCache$2(this)));
        f0.o(flatMap, "private fun getPeriodDpi…ass.java)\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final String F4(Date date, Date date2, String str, String str2) {
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        return str + '_' + str2 + '_' + l10;
    }

    /* access modifiers changed from: private */
    public static final e0 G4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<DpiAppUsagesInfo> H4(String str, String str2, Integer num, Integer num2, Date date, Date date2) {
        z<DpiAppUsagesInfo> flatMap = z.fromCallable(new o1(date, date2, str, str2, num, num2)).flatMap(new p1(new TopoAtHomeRepository$getPeriodDpiUsageCache$2(this)));
        f0.o(flatMap, "private fun getPeriodDpi…ass.java)\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final String I4(Date date, Date date2, String str, String str2, Integer num, Integer num2) {
        StringBuilder sb2;
        f0.p(date, "$startDate");
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        String str3 = str + '_' + str2 + '_' + l10;
        if (num != null) {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('_');
            sb2.append(num);
        } else if (num2 == null) {
            return str3;
        } else {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('_');
            sb2.append(num2);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public static final e0 J4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<ProfileInsightsInfo> K4(String str, String str2, Date date, Date date2) {
        z<ProfileInsightsInfo> flatMap = z.fromCallable(new x0(str, str2, date, date2)).flatMap(new y0(new TopoAtHomeRepository$getPeriodInsightCache$2(this)));
        f0.o(flatMap, "private fun getPeriodIns…ass.java)\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final String L4(String str, String str2, Date date, Date date2) {
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        f0.p(date, "$startDate");
        f0.p(date2, "$endDate");
        return str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date) + '_' + pd.a.l("yyyyMMdd", date2);
    }

    /* access modifiers changed from: private */
    public static final e0 M4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights N4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights O4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights P4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List Q4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void R4() {
        if (!this.f75338q && !b() && y0() && !d()) {
            this.f75338q = true;
            z.fromIterable(new ArrayList(A4().X0())).flatMapCompletable(new k1(new TopoAtHomeRepository$handleExpiredEvent$1(this))).J0();
        }
    }

    /* access modifiers changed from: private */
    public static final io.reactivex.g S4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (io.reactivex.g) lVar.invoke(obj);
    }

    private final boolean T4(int i10) {
        return AviraFeatureLimitResult.isFeatureSupport(i10) && AviraFeatureLimitResult.isFeatureDailyFree(i10) && AviraFeatureLimitResult.isFeatureWorkdayFree(i10) && AviraFeatureLimitResult.isFeatureCustomFree(i10);
    }

    private final boolean U4(int i10) {
        return !g() && AviraFeatureLimitResult.isFeatureFreeVisible(i10) && !AviraFeatureLimitResult.isFeatureDailyFree(i10) && !AviraFeatureLimitResult.isFeatureWorkdayFree(i10) && !AviraFeatureLimitResult.isFeatureCustomFree(i10);
    }

    private final boolean V4(int i10, String str) {
        return !g() && AviraFeatureLimitResult.isFeatureFreeVisible(i10) && ((f0.g("daily", str) && !AviraFeatureLimitResult.isFeatureDailyFree(i10)) || ((f0.g("workday", str) && !AviraFeatureLimitResult.isFeatureWorkdayFree(i10)) || f0.g("custom", str))) && !AviraFeatureLimitResult.isFeatureCustomFree(i10);
    }

    private final boolean W4(int i10) {
        return !g() && AviraFeatureLimitResult.isFeatureFreeVisible(i10) && (!AviraFeatureLimitResult.isFeatureDailyFree(i10) || !AviraFeatureLimitResult.isFeatureWorkdayFree(i10) || !AviraFeatureLimitResult.isFeatureCustomFree(i10));
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights X4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiAppUsages Y4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiAppUsages) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights Z4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiClientUsages a5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiClientUsages) lVar.invoke(obj);
    }

    private final void b5(String str, String str2, Date date, ProfileInsightsInfo profileInsightsInfo) {
        B4().B3(str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date), profileInsightsInfo);
    }

    /* access modifiers changed from: private */
    public final void c5(String str, List<String> list) {
        if (list != null) {
            List<ClientBean> d02 = v4().d0();
            f0.o(d02, "clientRepository.allClients");
            for (ClientBean mac : d02) {
                if (list.contains(mac.getMac())) {
                    ClientBean clientBean = new ClientBean();
                    clientBean.setOwnerId(str);
                    v4().j2(clientBean);
                }
            }
            v4().l0().subscribe();
        }
    }

    private final void d5(String str, String str2, Date date, Date date2, DpiClientUsagesInfo dpiClientUsagesInfo) {
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        B4().B3(str + '_' + str2 + '_' + l10, dpiClientUsagesInfo);
    }

    private final void e5(String str, String str2, Integer num, Integer num2, Date date, Date date2, DpiAppUsagesInfo dpiAppUsagesInfo) {
        StringBuilder sb2;
        String l10 = pd.a.l("yyyyMMdd", date);
        if (date2 != null) {
            l10 = l10 + '_' + pd.a.l("yyyyMMdd", date2);
        }
        String str3 = str + '_' + str2 + '_' + l10;
        if (num != null) {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append('_');
            sb2.append(num);
        } else {
            if (num2 != null) {
                sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append('_');
                sb2.append(num2);
            }
            B4().B3(str3, dpiAppUsagesInfo);
        }
        str3 = sb2.toString();
        B4().B3(str3, dpiAppUsagesInfo);
    }

    private final void f5(String str, String str2, Date date, Date date2, ProfileInsightsInfo profileInsightsInfo) {
        B4().B3(str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date) + '_' + pd.a.l("yyyyMMdd", date2), profileInsightsInfo);
    }

    private final void g5(com.tplink.apps.data.parentalcontrols.athome.model.c cVar, boolean z10) {
        String str;
        String h10 = cVar.h();
        if (!(h10 == null || h10.length() == 0)) {
            String h11 = cVar.h();
            f0.m(h11);
            Bitmap e10 = f7.a.e(h11);
            File externalFilesDir = this.f75329h.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            File file = new File(externalFilesDir, System.currentTimeMillis() + ".jpg");
            f7.a.b(file, e10);
            str = file.getAbsolutePath();
        } else {
            str = null;
        }
        A4().i3(cVar.i(), cVar.g(), cVar.h(), str, cVar.j());
        if (z10) {
            A4().A2();
        }
    }

    /* access modifiers changed from: private */
    public final OwnerBean h5(OwnerBean ownerBean) {
        if (ownerBean.getBedTimeBean().getEnable() != null) {
            Boolean enable = ownerBean.getBedTimeBean().getEnable();
            f0.o(enable, "owner.bedTimeBean.enable");
            if (enable.booleanValue() && !f0.g("daily", ownerBean.getBedTimeBean().getMode())) {
                ownerBean.getBedTimeBean().setEnable(Boolean.FALSE);
            }
        }
        if (ownerBean.getTimeLimitsBean().getEnable() != null) {
            Boolean enable2 = ownerBean.getTimeLimitsBean().getEnable();
            f0.o(enable2, "owner.timeLimitsBean.enable");
            if (enable2.booleanValue()) {
                ownerBean.getTimeLimitsBean().setEnable(Boolean.FALSE);
            }
        }
        if (ownerBean.getOffTimeBean().getEnable() != null) {
            Boolean enable3 = ownerBean.getOffTimeBean().getEnable();
            f0.o(enable3, "owner.offTimeBean.enable");
            if (enable3.booleanValue()) {
                ownerBean.getOffTimeBean().setEnable(Boolean.FALSE);
            }
        }
        if (ownerBean.getSafeSearchBean() != null && ownerBean.getSafeSearchBean().isEnable()) {
            ownerBean.getSafeSearchBean().setEnable(false);
        }
        if (ownerBean.getYoutubeRestrictedBean() != null && ownerBean.getYoutubeRestrictedBean().isEnable()) {
            ownerBean.getYoutubeRestrictedBean().setEnable(false);
        }
        if (!(ownerBean.getDpiAppLimit() == null || ownerBean.getDpiAppLimit().getEnable() == null)) {
            Boolean enable4 = ownerBean.getDpiAppLimit().getEnable();
            f0.o(enable4, "owner.dpiAppLimit.enable");
            if (enable4.booleanValue()) {
                ownerBean.getDpiAppLimit().setEnable(false);
            }
        }
        if (ownerBean.getDpiAppAllow() != null) {
            ownerBean.getDpiAppAllow().setCategoryList(new ArrayList());
            ownerBean.getDpiAppAllow().setAppList(new ArrayList());
        }
        if (ownerBean.getDpiFilterCategory() != null) {
            ownerBean.getDpiFilterCategory().setCategoryList(new ArrayList());
            ownerBean.getDpiFilterCategory().setAppList(new ArrayList());
        }
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public static final String m4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o4() {
        com.tplink.tpm5.component.analysis.p.t().p(a.c.f59455u4);
    }

    /* access modifiers changed from: private */
    public static final e0 p4(TopoAtHomeRepository topoAtHomeRepository, String str, Boolean bool) {
        f0.p(topoAtHomeRepository, "this$0");
        f0.p(bool, "isHideForever");
        return bool.booleanValue() ? z.just(new Pair(Boolean.FALSE, -1L)) : topoAtHomeRepository.A4().t0(str).map(new q1(TopoAtHomeRepository$checkParentalControlsGuide$1$1.f75340a));
    }

    /* access modifiers changed from: private */
    public static final Pair q4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Pair) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void s4(List<? extends OwnerBean> list) {
        w4().b(z.fromIterable(list).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f1(new TopoAtHomeRepository$filterNetworkDevice$1(this))));
    }

    /* access modifiers changed from: private */
    public static final void t4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final NbuBillingIntegratedRepository u4() {
        return (NbuBillingIntegratedRepository) this.f75334m.getValue();
    }

    private final k0 v4() {
        Object value = this.f75333l.getValue();
        f0.o(value, "<get-clientRepository>(...)");
        return (k0) value;
    }

    private final io.reactivex.disposables.a w4() {
        return (io.reactivex.disposables.a) this.f75331j.getValue();
    }

    private final z<ProfileInsightsInfo> x4(String str, String str2, Date date) {
        z<ProfileInsightsInfo> flatMap = z.fromCallable(new i1(str, str2, date)).flatMap(new j1(new TopoAtHomeRepository$getDailyInsightCache$2(this)));
        f0.o(flatMap, "private fun getDailyInsi…ass.java)\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final String y4(String str, String str2, Date date) {
        f0.p(str, "$groupId");
        f0.p(str2, "$profileId");
        f0.p(date, "$date");
        return str + '_' + str2 + '_' + pd.a.l("yyyyMMdd", date);
    }

    /* access modifiers changed from: private */
    public static final e0 z4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    @NotNull
    public LiveData<Boolean> A() {
        return new androidx.lifecycle.f0(Boolean.TRUE);
    }

    public boolean A1() {
        int U0 = A4().U0();
        return AviraFeatureLimitResult.isFeatureSupport(U0) && (AviraFeatureLimitResult.isFeatureFreeVisible(U0) || g());
    }

    public boolean B0() {
        return W4(A4().j1());
    }

    public boolean D(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "ownerBean");
        return A4().f0(aVar.g0());
    }

    @NotNull
    public io.reactivex.a D1(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        io.reactivex.a z22 = A4().z2(v1.i(aVar));
        f0.o(z22, "familyCareRepository.mod…trol(owner.asOwnerBean())");
        return z22;
    }

    public boolean E0() {
        return this.f75330i.y7();
    }

    public boolean F(@NotNull String str) {
        f0.p(str, "mode");
        return V4(A4().U0(), str);
    }

    public void F0() {
        A4().N2();
    }

    public boolean F1() {
        return U4(A4().U0());
    }

    @NotNull
    public String G() {
        return "https://www.tp-link.com/en/support/faq/2951/?app=deco";
    }

    @NotNull
    public List<com.tplink.apps.data.parentalcontrols.athome.model.a> J() {
        List<OwnerBean> X0 = A4().X0();
        f0.o(X0, "familyCareRepository.ownerList");
        Iterable<OwnerBean> iterable = X0;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (OwnerBean j10 : iterable) {
            com.tplink.apps.data.parentalcontrols.athome.model.a j11 = v1.j(j10);
            f0.m(j11);
            arrayList.add(j11);
        }
        return arrayList;
    }

    public boolean J0() {
        return this.f75330i.m7() || this.f75330i.W3();
    }

    @NotNull
    public io.reactivex.a K0(@NotNull String str, @NotNull e eVar) {
        f0.p(str, "ownerId");
        f0.p(eVar, "dpiAppLimitBean");
        io.reactivex.a Z = A4().Z(str, v1.e(eVar));
        f0.o(Z, "familyCareRepository.add…Bean.asDpiAppLimitBean())");
        return Z;
    }

    public boolean L() {
        return W4(A4().U0());
    }

    public boolean L0(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        return (th2 instanceof TMPException) && ((TMPException) th2).getErrCode() == -5601;
    }

    @NotNull
    public LiveData<Pair<Boolean, Long>> M() {
        return D4();
    }

    public boolean M0() {
        return this.f75330i.p1();
    }

    public boolean N(@NotNull String str) {
        f0.p(str, "mode");
        return V4(A4().j1(), str);
    }

    public boolean N0() {
        return false;
    }

    public int O() {
        return A4().b1();
    }

    @NotNull
    public z<String> O0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        z<R> doOnComplete = A4().a0(v1.i(aVar)).map(new r1(new TopoAtHomeRepository$addOwnerProfile$1(this, aVar))).doAfterNext(new s1(new TopoAtHomeRepository$addOwnerProfile$2(this))).doOnComplete(new w0());
        f0.o(doOnComplete, "override fun addOwnerPro…        )\n        }\n    }");
        return doOnComplete;
    }

    @NotNull
    public String O2() {
        return id.a.f67020q;
    }

    public boolean P() {
        return A4().A1();
    }

    @NotNull
    public io.reactivex.a P0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        io.reactivex.a y22 = A4().y2(v1.i(aVar));
        f0.o(y22, "familyCareRepository.mod…wner(owner.asOwnerBean())");
        return y22;
    }

    @NotNull
    public String P2() {
        return this.f75330i.B();
    }

    @NotNull
    public io.reactivex.a Q(@Nullable String str, boolean z10, @Nullable String str2) {
        io.reactivex.a q02 = io.reactivex.a.q0();
        f0.o(q02, "never()");
        return q02;
    }

    @Nullable
    public String Q0(@Nullable String str) {
        return A4().i0(str);
    }

    @NotNull
    public LiveData<h> R0() {
        return new androidx.lifecycle.f0();
    }

    @NotNull
    public io.reactivex.a S0(@NotNull String str, @NotNull e eVar) {
        f0.p(str, "ownerId");
        f0.p(eVar, "dpiAppLimitBean");
        io.reactivex.a x22 = A4().x2(str, v1.e(eVar));
        f0.o(x22, "familyCareRepository.mod…Bean.asDpiAppLimitBean())");
        return x22;
    }

    @NotNull
    public io.reactivex.a U(@NotNull String str, @NotNull List<Integer> list) {
        f0.p(str, "ownerId");
        f0.p(list, "appLimitIdList");
        io.reactivex.a B2 = A4().B2(str, list);
        f0.o(B2, "familyCareRepository.rem…(ownerId, appLimitIdList)");
        return B2;
    }

    @NotNull
    public LiveData<List<ProfileAppMetadata>> X() {
        LiveData<k<AppBlockResult>> z02 = A4().z0();
        f0.o(z02, "familyCareRepository.defaultAppBlockLiveData");
        LiveData<List<ProfileAppMetadata>> b10 = r0.b(z02, new b());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean X0() {
        return U4(A4().v0());
    }

    @NotNull
    public io.reactivex.a Y(@NotNull String str, int i10) {
        f0.p(str, "ownerId");
        io.reactivex.a R2 = A4().R2(new OwnerBonusParams(str, i10));
        f0.o(R2, "familyCareRepository.set…nusParams(ownerId, time))");
        return R2;
    }

    @NotNull
    public Map<String, Long> Y2() {
        Iterable<com.tplink.apps.data.parentalcontrols.athome.model.a> J = J();
        ArrayList<String> arrayList = new ArrayList<>(v.Z(J, 10));
        for (com.tplink.apps.data.parentalcontrols.athome.model.a g02 : J) {
            String g03 = g02.g0();
            if (g03 == null) {
                g03 = "";
            }
            arrayList.add(g03);
        }
        HashMap hashMap = new HashMap();
        for (String str : arrayList) {
            ProfileBasicInfoBean profileBasicInfoBean = (ProfileBasicInfoBean) rd.b.a().n(i(str), ProfileBasicInfoBean.class);
            hashMap.put(str, Long.valueOf(profileBasicInfoBean != null ? profileBasicInfoBean.getAvatarTimestamp() : 0));
        }
        return hashMap;
    }

    public int Z() {
        return TimeZone.getDefault().getRawOffset() / 60000;
    }

    @NotNull
    public z<Long> Z2() {
        z<Long> o02 = A4().o0();
        f0.o(o02, "familyCareRepository.avatarLastSyncTime");
        return o02;
    }

    public void a() {
        w4().e();
        f75328s.getAndSet(0);
    }

    @NotNull
    public io.reactivex.a a1(@NotNull String str) {
        f0.p(str, "ownerId");
        io.reactivex.a w10 = io.reactivex.a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    @NotNull
    public z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> a3() {
        z<R> map = A4().Z0().map(new z0(TopoAtHomeRepository$getTopoLocalProfileList$1.f75345a));
        f0.o(map, "familyCareRepository.own…em.asOwnerProfile()!! } }");
        return map;
    }

    public boolean b() {
        return this.f75330i.A6();
    }

    @NotNull
    public z<ProfileInsights> b1(@NotNull String str) {
        f0.p(str, "ownerId");
        z<R> map = A4().N0(new InsightLocalDataParams(str, InsightLocalDataParams.Date.TODAY, InsightLocalDataParams.ServiceState.FREE), false).map(new v0(TopoAtHomeRepository$getTodayFreeDailyInsightData$1.f75342a));
        f0.o(map, "familyCareRepository.get…ofileInsights()\n        }");
        return map;
    }

    @Nullable
    public String c() {
        if (this.f75330i.m7()) {
            return "rise";
        }
        if (this.f75330i.W3()) {
            return A4().s0();
        }
        return null;
    }

    public boolean d() {
        return this.f75330i.r4();
    }

    @NotNull
    public io.reactivex.a d0(@NotNull String str, @NotNull List<String> list) {
        f0.p(str, "ownerId");
        f0.p(list, "websites");
        io.reactivex.a c02 = A4().c0(new WhiteListParams(str, list));
        f0.o(c02, "familyCareRepository.add…arams(ownerId, websites))");
        return c02;
    }

    @NotNull
    public LiveData<List<ProfileAppMetadata>> e() {
        LiveData<k<DpiAppBlockResult>> A0 = A4().A0();
        f0.o(A0, "familyCareRepository.defaultDpiAppBlockLiveData");
        LiveData<List<ProfileAppMetadata>> b10 = r0.b(A0, new c(this));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean e1() {
        int f12 = A4().f1();
        return AviraFeatureLimitResult.isFeatureSupport(f12) && (AviraFeatureLimitResult.isFeatureFreeVisible(f12) || g());
    }

    public boolean f1() {
        return this.f75330i.m1();
    }

    @NotNull
    public z<ProfileInsights> f3(@NotNull String str, @NotNull Date date) {
        f0.p(str, "ownerId");
        f0.p(date, "date");
        z<R> map = x4(this.f75330i.x(), str, date).map(new h1(TopoAtHomeRepository$loadTopoLocalDailyInsightCache$1.f75346a));
        f0.o(map, "getDailyInsightCache(net… it.asProfileInsights() }");
        return map;
    }

    public boolean g() {
        return this.f75330i.M6();
    }

    public int g0() {
        return A4().k1();
    }

    public void g1(@NotNull String str) {
        f0.p(str, "ownerId");
        A4().Q2(str);
    }

    @NotNull
    public z<ProfileDpiAppUsages> g3(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @Nullable Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        z<R> map = H4(this.f75330i.x(), str, num, num2, date, date2).map(new n1(TopoAtHomeRepository$loadTopoLocalPeriodInsightAppUsagesCache$1.f75347a));
        f0.o(map, "getPeriodDpiUsageCache(\n…asProfileDpiAppUsages() }");
        return map;
    }

    public boolean h(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        return ta.a.f(th2);
    }

    @NotNull
    public z<ProfileInsights> h1(@NotNull String str) {
        f0.p(str, "ownerId");
        z<ProfileInsights> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    public z<ProfileInsights> h3(@NotNull String str, @NotNull Date date, @NotNull Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        z<R> map = K4(this.f75330i.x(), str, date, date2).map(new g1(TopoAtHomeRepository$loadTopoLocalPeriodInsightCache$1.f75348a));
        f0.o(map, "getPeriodInsightCache(ne… it.asProfileInsights() }");
        return map;
    }

    @Nullable
    public String i(@NotNull String str) {
        f0.p(str, "ownerId");
        return A4().e1(str);
    }

    public void i0(@NotNull String str, @NotNull String str2) {
        f0.p(str, "ownerId");
        f0.p(str2, "info");
        A4().T2(str, str2);
    }

    public int i1() {
        return A4().w0();
    }

    @NotNull
    public z<ProfileDpiClientUsages> i3(@NotNull String str, @NotNull Date date, @Nullable Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        z<R> map = E4(this.f75330i.x(), str, date, date2).map(new e1(TopoAtHomeRepository$loadTopoLocalPeriodInsightClientUsagesCache$1.f75349a));
        f0.o(map, "getPeriodDpiClientUsageC…rofileDpiClientUsages() }");
        return map;
    }

    @NotNull
    public String j() {
        if (this.f75330i.m7()) {
            return "rise";
        }
        if (!this.f75330i.W3()) {
            return "homeshield";
        }
        String s02 = A4().s0();
        return s02 == null ? "" : s02;
    }

    public boolean j0() {
        int j12 = A4().j1();
        return AviraFeatureLimitResult.isFeatureSupport(j12) && (AviraFeatureLimitResult.isFeatureFreeVisible(j12) || g());
    }

    @Nullable
    public String j1(@Nullable String str) {
        return A4().y0(str);
    }

    @NotNull
    public LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> k() {
        LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> b10 = r0.b(C4(), new d());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean k0() {
        return A4().y1();
    }

    public void l(@Nullable String str) {
        if (g() || !f1()) {
            D4().n(new Pair(Boolean.FALSE, -1L));
        } else {
            A4().z1(str).flatMap(new c1(this, str)).subscribe(new d1(new TopoAtHomeRepository$checkParentalControlsGuide$2(D4())));
        }
    }

    @NotNull
    public io.reactivex.a l0(@Nullable String str, boolean z10) {
        io.reactivex.a y22 = A4().y2(new OwnerBean(str, z10));
        f0.o(y22, "familyCareRepository.mod…erBean(ownerId, isBlock))");
        return y22;
    }

    @NotNull
    public z<ProfileInsights> m(@NotNull String str) {
        z<InsightLocalDataResult> zVar;
        ol.o oVar;
        f0.p(str, "ownerId");
        if (g()) {
            zVar = A4().d1(str);
            oVar = new a1(TopoAtHomeRepository$getTodayTimeUsageData$1.f75343a);
        } else {
            zVar = A4().N0(new InsightLocalDataParams(str, InsightLocalDataParams.Date.TODAY, InsightLocalDataParams.ServiceState.FREE), true);
            oVar = new b1(TopoAtHomeRepository$getTodayTimeUsageData$2.f75344a);
        }
        z<R> map = zVar.map(oVar);
        f0.o(map, "{\n            familyCare…ileInsights() }\n        }");
        return map;
    }

    @NotNull
    public io.reactivex.a m0(@NotNull String str, @NotNull List<String> list) {
        f0.p(str, "ownerId");
        f0.p(list, "websites");
        io.reactivex.a F2 = A4().F2(new WhiteListParams(str, list));
        f0.o(F2, "familyCareRepository.rem…arams(ownerId, websites))");
        return F2;
    }

    @NotNull
    public io.reactivex.a m3(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        io.reactivex.a E2 = A4().E2(v1.i(aVar));
        f0.o(E2, "familyCareRepository.rem…List(owner.asOwnerBean())");
        return E2;
    }

    public boolean n() {
        return false;
    }

    public int n1() {
        return A4().x0();
    }

    public void n3(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.c cVar) {
        f0.p(cVar, "profileAvatarData");
        g5(cVar, true);
    }

    public boolean o0() {
        return g() || AviraFeatureLimitResult.isFeatureFree(A4().f1());
    }

    @NotNull
    public z<Boolean> o1(@NotNull String str) {
        f0.p(str, "ownerId");
        z<Boolean> C1 = A4().C1(str);
        f0.o(C1, "familyCareRepository.isI…rtSubscribeGuide(ownerId)");
        return C1;
    }

    public void o3(@NotNull List<com.tplink.apps.data.parentalcontrols.athome.model.c> list) {
        f0.p(list, "profileInfoList");
        if (!list.isEmpty()) {
            for (com.tplink.apps.data.parentalcontrols.athome.model.c g52 : list) {
                g5(g52, false);
            }
            A4().A2();
        }
    }

    public boolean p() {
        int v02 = A4().v0();
        return AviraFeatureLimitResult.isFeatureSupport(v02) && (AviraFeatureLimitResult.isFeatureFreeVisible(v02) || g());
    }

    public void p3(@NotNull String str, @NotNull Date date, @NotNull ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "date");
        f0.p(profileInsightsResult, "data");
        String x10 = this.f75330i.x();
        ProfileInsightsInfo result = profileInsightsResult.getResult();
        if (result == null) {
            result = new ProfileInsightsInfo();
        }
        b5(x10, str, date, result);
    }

    public boolean q0() {
        return this.f75330i.e1();
    }

    public void q3(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @Nullable Date date2, @NotNull ProfileInsightsResult<DpiAppUsagesInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(profileInsightsResult, "data");
        String x10 = this.f75330i.x();
        DpiAppUsagesInfo result = profileInsightsResult.getResult();
        if (result == null) {
            result = new DpiAppUsagesInfo();
        }
        e5(x10, str, num, num2, date, date2, result);
    }

    public boolean r1(@NotNull String str) {
        f0.p(str, "mode");
        return V4(A4().v0(), str);
    }

    public void r3(@NotNull String str, @NotNull Date date, @NotNull Date date2, @NotNull ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        f0.p(profileInsightsResult, "data");
        String x10 = this.f75330i.x();
        ProfileInsightsInfo result = profileInsightsResult.getResult();
        if (result == null) {
            result = new ProfileInsightsInfo();
        }
        f5(x10, str, date, date2, result);
    }

    @NotNull
    public z<h> s(@NotNull String str) {
        f0.p(str, "ownerId");
        z<h> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    public int s0(@Nullable String str) {
        return A4().q0(str);
    }

    public void s3(@NotNull String str, @NotNull Date date, @Nullable Date date2, @NotNull ProfileInsightsResult<DpiClientUsagesInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(profileInsightsResult, "data");
        String x10 = this.f75330i.x();
        DpiClientUsagesInfo result = profileInsightsResult.getResult();
        if (result == null) {
            result = new DpiClientUsagesInfo();
        }
        d5(x10, str, date, date2, result);
    }

    @NotNull
    public z<ProfileInsights> t(@NotNull String str, @NotNull Date date) {
        f0.p(str, "ownerId");
        f0.p(date, "selectDate");
        z<ProfileInsights> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    public int t0() {
        return A4().D0();
    }

    public void t3(long j10) {
        A4().J2(j10);
    }

    public void u0(@NotNull String str, @Nullable Long l10) {
        f0.p(str, "ownerId");
        if (l10 == null || l10.longValue() <= -1) {
            A4().M2(str);
        } else {
            A4().L2(str);
        }
    }

    @NotNull
    public z<?> v() {
        z<AviraFeatureLimitResult> r02 = A4().r0();
        f0.o(r02, "familyCareRepository.aviraFeatureLimitResult");
        return r02;
    }

    @NotNull
    public List<String> v0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "ownerBean");
        List<String> g12 = A4().g1(aVar.g0());
        f0.o(g12, "familyCareRepository.get…meList(ownerBean.ownerId)");
        return g12;
    }

    @NotNull
    public List<String> w() {
        List<String> h12 = A4().h1();
        f0.o(h12, "familyCareRepository.sameClientNameProfileIds");
        return h12;
    }

    public void w0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "ownerBean");
        A4().s1(aVar.g0());
    }

    public boolean x0() {
        return (!T4(A4().v0()) || !T4(A4().j1()) || !T4(A4().U0())) && !g() && AviraFeatureLimitResult.isFeatureSupport(A4().i1());
    }

    public boolean y() {
        return U4(A4().j1());
    }

    public boolean y0() {
        return this.f75330i.L6();
    }

    @Nullable
    public com.tplink.apps.data.parentalcontrols.athome.model.a y1(@Nullable String str) {
        return v1.j(A4().V0(str));
    }

    public boolean z() {
        return this.f75330i.A9();
    }

    public boolean z0() {
        return W4(A4().v0());
    }

    public boolean z1() {
        int K0 = A4().K0();
        return AviraFeatureLimitResult.isFeatureSupport(K0) && (AviraFeatureLimitResult.isFeatureFreeVisible(K0) || g());
    }
}
