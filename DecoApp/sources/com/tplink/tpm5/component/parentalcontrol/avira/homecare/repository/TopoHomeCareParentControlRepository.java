package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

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
import com.tplink.apps.data.parentalcontrols.athome.model.h;
import com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.utils.e;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.nbu.bean.homecare.DpiAppUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareInsightLocalDataParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareOwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareWhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareAppBlockResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareInsightHistoryResult;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Ê\u00012\u00020\u0001:\u0001\u0010B?\b\u0007\u0012\n\b\u0001\u0010¨\u0001\u001a\u00030¦\u0001\u0012\b\u0010«\u0001\u001a\u00030©\u0001\u0012\b\u0010Ã\u0001\u001a\u00030Â\u0001\u0012\b\u0010Å\u0001\u001a\u00030Ä\u0001\u0012\b\u0010Ç\u0001\u001a\u00030Æ\u0001¢\u0006\u0006\bÈ\u0001\u0010É\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0002J\u0016\u0010\n\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0002J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u001e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u001a\u0010\u001f\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\rH\u0016J$\u0010!\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\"\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J!\u0010%\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016J\u0016\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00040'H\u0016J\u0016\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00040'H\u0016J\b\u0010,\u001a\u00020\u001bH\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\b\u0010.\u001a\u00020\u0002H\u0016J\b\u0010/\u001a\u00020\u0002H\u0016J\n\u00100\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u00101\u001a\u00020\u0002H\u0016J\u0014\u00102\u001a\u0004\u0018\u00010\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H\u0016J\u0016\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00040'H\u0016J\f\u00105\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0016J\u001a\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020#060'H\u0016J\u0014\u00108\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u00109\u001a\u00020\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010:\u001a\u00020\u001bH\u0016J\u0014\u0010;\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010<\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010=\u001a\u00020\u001bH\u0016J\b\u0010>\u001a\u00020\u001bH\u0016J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010?\u001a\u00020\u0015H\u0016J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00172\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020A0\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010D\u001a\u00020CH\u0016J\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0\u00172\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010G\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020A0\u00172\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020A0\u00172\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0014\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020#0JH\u0016J\u000e\u0010L\u001a\b\u0012\u0004\u0012\u00020#0\u0017H\u0016J\u0014\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\u0017H\u0016J\b\u0010N\u001a\u00020\u001bH\u0016J\b\u0010O\u001a\u00020\u001bH\u0016J\u0010\u0010P\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0015H\u0016J\b\u0010Q\u001a\u00020\rH\u0016J\b\u0010R\u001a\u00020\rH\u0016J\u0010\u0010U\u001a\u00020\r2\u0006\u0010T\u001a\u00020SH\u0016J\b\u0010V\u001a\u00020\rH\u0016J\u0010\u0010X\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u0002H\u0016J\b\u0010Y\u001a\u00020\rH\u0016J\b\u0010Z\u001a\u00020\rH\u0016J\b\u0010[\u001a\u00020\rH\u0016J\b\u0010\\\u001a\u00020\rH\u0016J\b\u0010]\u001a\u00020\rH\u0016J\b\u0010^\u001a\u00020\rH\u0016J\b\u0010_\u001a\u00020\rH\u0016J\b\u0010`\u001a\u00020\rH\u0016J\b\u0010a\u001a\u00020\rH\u0016J\b\u0010b\u001a\u00020\rH\u0016J\u0010\u0010c\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u0002H\u0016J\b\u0010d\u001a\u00020\rH\u0016J\b\u0010e\u001a\u00020\rH\u0016J\b\u0010f\u001a\u00020\rH\u0016J\b\u0010g\u001a\u00020\rH\u0016J\b\u0010h\u001a\u00020\rH\u0016J\b\u0010i\u001a\u00020\rH\u0016J\u0010\u0010j\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u0015H\u0016J\u0010\u0010k\u001a\u00020\r2\u0006\u0010T\u001a\u00020SH\u0016J\b\u0010l\u001a\u00020\rH\u0016J\b\u0010m\u001a\u00020\rH\u0016J\u0010\u0010n\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u0002H\u0016J\b\u0010o\u001a\u00020\rH\u0016J\b\u0010p\u001a\u00020\rH\u0016J\b\u0010q\u001a\u00020\rH\u0016J\b\u0010r\u001a\u00020\rH\u0016J\b\u0010s\u001a\u00020\rH\u0016J\b\u0010t\u001a\u00020\rH\u0016J\u001e\u0010v\u001a\b\u0012\u0004\u0012\u00020A0\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010u\u001a\u00020CH\u0016JC\u0010|\u001a\b\u0012\u0004\u0012\u00020{0\u00172\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010w\u001a\u0004\u0018\u00010\u001b2\b\u0010x\u001a\u0004\u0018\u00010\u001b2\u0006\u0010y\u001a\u00020C2\b\u0010z\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\b|\u0010}J&\u0010~\u001a\b\u0012\u0004\u0012\u00020A0\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010y\u001a\u00020C2\u0006\u0010z\u001a\u00020CH\u0016J)\u0010\u0001\u001a\b\u0012\u0004\u0012\u000200\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010y\u001a\u00020C2\b\u0010z\u001a\u0004\u0018\u00010CH\u0016J\u0019\u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0011\u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0011\u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J \u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0004H\u0016J\u001f\u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0011\u0010\u0001\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0011\u0010\u0001\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0001\u001a\u00020\u00062\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0016J,\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010u\u001a\u00020C2\u0011\u0010\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u00010\u0001H\u0016JS\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010w\u001a\u0004\u0018\u00010\u001b2\b\u0010x\u001a\u0004\u0018\u00010\u001b2\u0006\u0010y\u001a\u00020C2\b\u0010z\u001a\u0004\u0018\u00010C2\u0011\u0010\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u00010\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J4\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010y\u001a\u00020C2\u0006\u0010z\u001a\u00020C2\u0011\u0010\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u00010\u0001H\u0016J6\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010y\u001a\u00020C2\b\u0010z\u001a\u0004\u0018\u00010C2\u0011\u0010\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u00010\u0001H\u0016J\u0011\u0010\u0001\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0016J\t\u0010\u0001\u001a\u00020\u0006H\u0016J\u001a\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0007\u0010\u0001\u001a\u00020\u0002H\u0016J\t\u0010\u0001\u001a\u00020\rH\u0016J\u000f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017H\u0016J\u0012\u0010\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u001bH\u0016J\u000f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0016J\t\u0010\u0001\u001a\u00020\u0006H\u0016J\t\u0010\u0001\u001a\u00020\rH\u0016J\t\u0010 \u0001\u001a\u00020\rH\u0016J\t\u0010¡\u0001\u001a\u00020\rH\u0016J\u0018\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030¢\u00010\u00172\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0011\u0010¤\u0001\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¢\u00010'H\u0016R\u0017\u0010¨\u0001\u001a\u00030¦\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bk\u0010§\u0001R\u0017\u0010«\u0001\u001a\u00030©\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b<\u0010ª\u0001R \u0010°\u0001\u001a\u00030¬\u00018BX\u0002¢\u0006\u000f\n\u0005\b/\u0010­\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R*\u0010µ\u0001\u001a\r ²\u0001*\u0005\u0018\u00010±\u00010±\u00018BX\u0002¢\u0006\u000f\n\u0005\b4\u0010­\u0001\u001a\u0006\b³\u0001\u0010´\u0001R \u0010¹\u0001\u001a\u00030¶\u00018BX\u0002¢\u0006\u000f\n\u0005\b\"\u0010­\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R \u0010½\u0001\u001a\u00030º\u00018BX\u0002¢\u0006\u000f\n\u0005\bI\u0010­\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R,\u0010Á\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040¾\u00018BX\u0002¢\u0006\u000f\n\u0005\ba\u0010­\u0001\u001a\u0006\b¿\u0001\u0010À\u0001¨\u0006Ë\u0001"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/TopoHomeCareParentControlRepository;", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/AtHomeInsightsIntegratedCloudRepository;", "", "ownerId", "", "clientList", "Lkotlin/d1;", "q4", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareOwnerBean;", "list", "a4", "Lcom/tplink/apps/data/parentalcontrols/athome/model/c;", "profileAvatarData", "", "needRefreshData", "r4", "a", "Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "dpiAppLimitBean", "Lio/reactivex/a;", "K0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "owner", "Lio/reactivex/z;", "O0", "websites", "d0", "", "time", "Y", "isBlock", "l0", "blockType", "Q", "l", "", "timestamp", "u0", "(Ljava/lang/String;Ljava/lang/Long;)V", "Landroidx/lifecycle/LiveData;", "A", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileAppMetadata;", "X", "e", "t0", "w", "O2", "j", "c", "P2", "y1", "J", "k", "v", "Lkotlin/Pair;", "M", "Q0", "s0", "n1", "j1", "i", "Z", "O", "ownerBean", "v0", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "h1", "Ljava/util/Date;", "selectDate", "t", "o1", "g1", "b1", "m", "", "Y2", "Z2", "a3", "i1", "g0", "w0", "k0", "q0", "", "throwable", "L0", "X0", "mode", "r1", "z0", "p", "f1", "P", "J0", "d", "z1", "N0", "n", "F1", "F", "L", "A1", "b", "M0", "y0", "g", "D", "h", "E0", "y", "N", "B0", "j0", "o0", "e1", "x0", "z", "date", "f3", "appId", "categoryId", "startDate", "endDate", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;", "g3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;)Lio/reactivex/z;", "h3", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "i3", "S0", "P0", "D1", "appLimitIdList", "U", "m0", "m3", "n3", "profileInfoList", "o3", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsInfo;", "data", "p3", "Lcom/tplink/nbu/bean/homecare/DpiAppUsagesInfo;", "q3", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/util/Date;Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)V", "r3", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "s3", "t3", "F0", "info", "i0", "c1", "f0", "flag", "U0", "k1", "b0", "q", "A0", "x1", "Lcom/tplink/apps/data/parentalcontrols/athome/model/h;", "s", "a1", "R0", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lio/reactivex/disposables/a;", "Lkotlin/p;", "e4", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/n0;", "kotlin.jvm.PlatformType", "f4", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/n0;", "homeCareRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "d4", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuHomeCareCloudRepository;", "g4", "()Lcom/tplink/libtpnetwork/cloud/nbu/repository/NbuHomeCareCloudRepository;", "homeShieldCloudRepository", "Landroidx/lifecycle/d0;", "h4", "()Landroidx/lifecycle/d0;", "ownerListData", "Lae/g;", "homeCareApi", "Llb/u;", "webServiceV2Api", "Lae/o;", "uploadApi", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;Lae/g;Llb/u;Lae/o;)V", "o", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoHomeCareParentControlRepository extends AtHomeInsightsIntegratedCloudRepository {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f75522o = new a((u) null);
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final AtomicInteger f75523p = new AtomicInteger(0);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final Context f75524h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f75525i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f75526j = r.a(TopoHomeCareParentControlRepository$compositeDisposable$2.f75532a);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f75527k = r.a(new TopoHomeCareParentControlRepository$homeCareRepository$2(this));
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final p f75528l = r.a(new TopoHomeCareParentControlRepository$clientRepository$2(this));
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final p f75529m = r.a(new TopoHomeCareParentControlRepository$homeShieldCloudRepository$2(this));
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final p f75530n = r.a(new TopoHomeCareParentControlRepository$ownerListData$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/TopoHomeCareParentControlRepository$a;", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "initFlag", "Ljava/util/concurrent/atomic/AtomicInteger;", "getInitFlag$annotations", "()V", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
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
        public final h apply(HomeCareInsightHistoryResult homeCareInsightHistoryResult) {
            return c1.t(homeCareInsightHistoryResult);
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoHomeCareParentControlRepository f75531a;

        public c(TopoHomeCareParentControlRepository topoHomeCareParentControlRepository) {
            this.f75531a = topoHomeCareParentControlRepository;
        }

        public final List<? extends ProfileAppMetadata> apply(k<HomeCareAppBlockResult> kVar) {
            HomeCareAppBlockResult homeCareAppBlockResult;
            List<HomeCareAppBlockBean> appBlockList;
            k kVar2 = kVar;
            if (kVar2 == null || (homeCareAppBlockResult = (HomeCareAppBlockResult) kVar2.c()) == null || (appBlockList = homeCareAppBlockResult.getAppBlockList()) == null) {
                return new ArrayList();
            }
            f0.o(appBlockList, "appBlockList");
            Iterable<HomeCareAppBlockBean> iterable = appBlockList;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (HomeCareAppBlockBean homeCareAppBlockBean : iterable) {
                f0.o(homeCareAppBlockBean, "bean");
                ProfileAppMetadata m10 = c1.m(homeCareAppBlockBean);
                m10.setCategoryName(this.f75531a.f75524h.getString(e.d(m10.getCategoryId())));
                m10.setAppIcon(this.f75531a.f4().m0().get(t.X0(m10.getAppId())));
                Map map = this.f75531a.f4().p0().get(t.X0(m10.getAppId()));
                if (map == null) {
                    map = u0.z();
                }
                m10.setLocalizeAppNameMap(map);
                arrayList.add(m10);
            }
            return arrayList;
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<I, O> implements m.a {
        public final List<? extends com.tplink.apps.data.parentalcontrols.athome.model.a> apply(List<? extends HomeCareOwnerBean> list) {
            List list2 = list;
            f0.o(list2, "it");
            Iterable<HomeCareOwnerBean> iterable = list2;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (HomeCareOwnerBean l10 : iterable) {
                com.tplink.apps.data.parentalcontrols.athome.model.a l11 = c1.l(l10);
                f0.m(l11);
                arrayList.add(l11);
            }
            return arrayList;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoHomeCareParentControlRepository(@ApplicationContext @NotNull Context context, @NotNull com.tplink.libtpnetwork.mesh.context.c cVar, @NotNull g gVar, @NotNull lb.u uVar, @NotNull o oVar) {
        super(gVar, uVar, oVar);
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        f0.p(gVar, "homeCareApi");
        f0.p(uVar, "webServiceV2Api");
        f0.p(oVar, "uploadApi");
        this.f75524h = context;
        this.f75525i = cVar;
        if (f75523p.getAndIncrement() == 0) {
            ArrayList arrayList = new ArrayList(4);
            if (f1()) {
                arrayList.add(f4().p2(context, true).d1());
            }
            z.mergeDelayError(arrayList, 1).subscribe();
        }
    }

    /* access modifiers changed from: private */
    public static final String X3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Y3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z3() {
        com.tplink.tpm5.component.analysis.p.t().p(a.c.f59455u4);
    }

    /* access modifiers changed from: private */
    public final void a4(List<? extends HomeCareOwnerBean> list) {
        e4().b(z.fromIterable(list).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new s0(new TopoHomeCareParentControlRepository$filterNetworkDevice$1(this))));
    }

    /* access modifiers changed from: private */
    public static final void b4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final h c4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (h) lVar.invoke(obj);
    }

    private final k0 d4() {
        Object value = this.f75528l.getValue();
        f0.o(value, "<get-clientRepository>(...)");
        return (k0) value;
    }

    private final io.reactivex.disposables.a e4() {
        return (io.reactivex.disposables.a) this.f75526j.getValue();
    }

    /* access modifiers changed from: private */
    public final n0 f4() {
        return (n0) this.f75527k.getValue();
    }

    private final NbuHomeCareCloudRepository g4() {
        return (NbuHomeCareCloudRepository) this.f75529m.getValue();
    }

    private final d0<List<HomeCareOwnerBean>> h4() {
        return (d0) this.f75530n.getValue();
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights i4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights j4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights k4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List l4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights m4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiAppUsages n4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiAppUsages) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileInsights o4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileInsights) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ProfileDpiClientUsages p4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProfileDpiClientUsages) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void q4(String str, List<String> list) {
        if (list != null) {
            List<ClientBean> d02 = d4().d0();
            f0.o(d02, "clientRepository.allClients");
            for (ClientBean mac : d02) {
                if (list.contains(mac.getMac())) {
                    ClientBean clientBean = new ClientBean();
                    clientBean.setOwnerId(str);
                    d4().j2(clientBean);
                }
            }
            d4().l0().subscribe();
        }
    }

    private final void r4(com.tplink.apps.data.parentalcontrols.athome.model.c cVar, boolean z10) {
        String str;
        String h10 = cVar.h();
        if (!(h10 == null || h10.length() == 0)) {
            String h11 = cVar.h();
            f0.m(h11);
            Bitmap e10 = f7.a.e(h11);
            File externalFilesDir = this.f75524h.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            File file = new File(externalFilesDir, System.currentTimeMillis() + ".jpg");
            f7.a.b(file, e10);
            str = file.getAbsolutePath();
        } else {
            str = null;
        }
        f4().w2(cVar.i(), cVar.g(), cVar.h(), str, cVar.j());
        if (z10) {
            f4().R1();
        }
    }

    @NotNull
    public LiveData<Boolean> A() {
        return new androidx.lifecycle.f0(Boolean.TRUE);
    }

    public boolean A0() {
        return f1();
    }

    public boolean A1() {
        return true;
    }

    public boolean B0() {
        return !g();
    }

    public boolean D(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "ownerBean");
        return f4().Y(aVar.g0());
    }

    @NotNull
    public io.reactivex.a D1(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        io.reactivex.a P1 = f4().P1(c1.h(aVar));
        f0.o(P1, "homeCareRepository.modif…er.asHomeCareOwnerBean())");
        return P1;
    }

    public boolean E0() {
        return this.f75525i.y7();
    }

    public boolean F(@NotNull String str) {
        f0.p(str, "mode");
        return !g();
    }

    public void F0() {
        f4().c2();
    }

    public boolean F1() {
        return !g();
    }

    @NotNull
    public List<com.tplink.apps.data.parentalcontrols.athome.model.a> J() {
        List<HomeCareOwnerBean> E0 = f4().E0();
        f0.o(E0, "homeCareRepository.ownerList");
        Iterable<HomeCareOwnerBean> iterable = E0;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (HomeCareOwnerBean l10 : iterable) {
            com.tplink.apps.data.parentalcontrols.athome.model.a l11 = c1.l(l10);
            f0.m(l11);
            arrayList.add(l11);
        }
        return arrayList;
    }

    public boolean J0() {
        return false;
    }

    @NotNull
    public io.reactivex.a K0(@NotNull String str, @NotNull com.tplink.apps.data.parentalcontrols.athome.model.e eVar) {
        f0.p(str, "ownerId");
        f0.p(eVar, "dpiAppLimitBean");
        io.reactivex.a R = f4().R(str, c1.c(eVar));
        f0.o(R, "homeCareRepository.addAp…asHomeCareAppLimitBean())");
        return R;
    }

    public boolean L() {
        return !g();
    }

    public boolean L0(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        return (th2 instanceof TMPException) && ((TMPException) th2).getErrCode() == -5601;
    }

    @NotNull
    public LiveData<Pair<Boolean, Long>> M() {
        return new androidx.lifecycle.f0();
    }

    public boolean M0() {
        return this.f75525i.d4();
    }

    public boolean N(@NotNull String str) {
        f0.p(str, "mode");
        return !g() && f0.g("custom", str);
    }

    public boolean N0() {
        return true;
    }

    public int O() {
        return f4().I0();
    }

    @NotNull
    public z<String> O0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        z<R> doOnComplete = f4().S(c1.h(aVar)).map(new y0(new TopoHomeCareParentControlRepository$addOwnerProfile$1(this, aVar))).doAfterNext(new z0(new TopoHomeCareParentControlRepository$addOwnerProfile$2(this))).doOnComplete(new a1());
        f0.o(doOnComplete, "override fun addOwnerPro…        )\n        }\n    }");
        return doOnComplete;
    }

    @NotNull
    public String O2() {
        return id.a.f67020q;
    }

    public boolean P() {
        return f4().Z0();
    }

    @NotNull
    public io.reactivex.a P0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        io.reactivex.a O1 = f4().O1(c1.h(aVar));
        f0.o(O1, "homeCareRepository.modif…er.asHomeCareOwnerBean())");
        return O1;
    }

    @NotNull
    public String P2() {
        return this.f75525i.B();
    }

    @NotNull
    public io.reactivex.a Q(@Nullable String str, boolean z10, @Nullable String str2) {
        io.reactivex.a q02 = io.reactivex.a.q0();
        f0.o(q02, "never()");
        return q02;
    }

    @Nullable
    public String Q0(@Nullable String str) {
        return f4().b0(str);
    }

    @NotNull
    public LiveData<h> R0() {
        LiveData<HomeCareInsightHistoryResult> s02 = f4().s0();
        f0.o(s02, "homeCareRepository.insightHistoryLiveData");
        LiveData<h> b10 = r0.b(s02, new b());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public io.reactivex.a S0(@NotNull String str, @NotNull com.tplink.apps.data.parentalcontrols.athome.model.e eVar) {
        f0.p(str, "ownerId");
        f0.p(eVar, "dpiAppLimitBean");
        io.reactivex.a N1 = f4().N1(str, c1.c(eVar));
        f0.o(N1, "homeCareRepository.modif…eAppLimitBean()\n        )");
        return N1;
    }

    @NotNull
    public io.reactivex.a U(@NotNull String str, @NotNull List<Integer> list) {
        f0.p(str, "ownerId");
        f0.p(list, "appLimitIdList");
        io.reactivex.a T1 = f4().T1(str, list);
        f0.o(T1, "homeCareRepository.remov…(ownerId, appLimitIdList)");
        return T1;
    }

    public void U0(int i10) {
        f4().g2(i10);
    }

    @NotNull
    public LiveData<List<ProfileAppMetadata>> X() {
        return new androidx.lifecycle.f0(new ArrayList());
    }

    public boolean X0() {
        return false;
    }

    @NotNull
    public io.reactivex.a Y(@NotNull String str, int i10) {
        f0.p(str, "ownerId");
        io.reactivex.a i22 = f4().i2(new HomeCareOwnerBonusParams(str, i10));
        f0.o(i22, "homeCareRepository.setOw…nusParams(ownerId, time))");
        return i22;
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
        return f4().l0();
    }

    @NotNull
    public z<Long> Z2() {
        z<Long> f02 = f4().f0();
        f0.o(f02, "homeCareRepository.avatarLastSyncTime");
        return f02;
    }

    public void a() {
        e4().e();
        f75523p.getAndSet(0);
    }

    @NotNull
    public io.reactivex.a a1(@NotNull String str) {
        f0.p(str, "ownerId");
        io.reactivex.a S1 = f4().S1(str);
        f0.o(S1, "homeCareRepository.remov…ctivitiesHistory(ownerId)");
        return S1;
    }

    @NotNull
    public z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> a3() {
        z<R> map = f4().G0().map(new q0(TopoHomeCareParentControlRepository$getTopoLocalProfileList$1.f75537a));
        f0.o(map, "homeCareRepository.owner…em.asOwnerProfile()!! } }");
        return map;
    }

    public boolean b() {
        return this.f75525i.A6();
    }

    public void b0() {
        f4().e2();
    }

    @NotNull
    public z<ProfileInsights> b1(@NotNull String str) {
        f0.p(str, "ownerId");
        z<R> map = f4().v0(new HomeCareInsightLocalDataParams(str, pd.a.l("yyyyMMdd", new Date())), false).map(new x0(TopoHomeCareParentControlRepository$getTodayFreeDailyInsightData$1.f75534a));
        f0.o(map, "homeCareRepository.getLo…ofileInsights()\n        }");
        return map;
    }

    @Nullable
    public String c() {
        return null;
    }

    public boolean c1() {
        return this.f75525i.e4() || this.f75525i.d4();
    }

    public boolean d() {
        return true;
    }

    @NotNull
    public io.reactivex.a d0(@NotNull String str, @NotNull List<String> list) {
        f0.p(str, "ownerId");
        f0.p(list, "websites");
        io.reactivex.a U = f4().U(new HomeCareWhiteListParams(str, list));
        f0.o(U, "homeCareRepository.addWh…arams(ownerId, websites))");
        return U;
    }

    @NotNull
    public LiveData<List<ProfileAppMetadata>> e() {
        LiveData<k<HomeCareAppBlockResult>> k02 = f4().k0();
        f0.o(k02, "homeCareRepository.defaultDpiAppBlockLiveData");
        LiveData<List<ProfileAppMetadata>> b10 = r0.b(k02, new c(this));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean e1() {
        return true;
    }

    @NotNull
    public z<Integer> f0() {
        z<Integer> X = f4().X();
        f0.o(X, "homeCareRepository.checkHomeCareUpgradeGuide()");
        return X;
    }

    public boolean f1() {
        return this.f75525i.m1();
    }

    @NotNull
    public z<ProfileInsights> f3(@NotNull String str, @NotNull Date date) {
        f0.p(str, "ownerId");
        f0.p(date, "date");
        z<R> map = g4().Z3(this.f75525i.x(), str, date).map(new p0(TopoHomeCareParentControlRepository$loadTopoLocalDailyInsightCache$1.f75538a));
        f0.o(map, "homeShieldCloudRepositor…ofileInsights()\n        }");
        return map;
    }

    public boolean g() {
        return M0();
    }

    public int g0() {
        return f4().O0();
    }

    public void g1(@NotNull String str) {
        f0.p(str, "ownerId");
        f4().h2(str);
    }

    @NotNull
    public z<ProfileDpiAppUsages> g3(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @Nullable Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        z<R> map = g4().i4(this.f75525i.x(), str, num, num2, date, date2).map(new w0(TopoHomeCareParentControlRepository$loadTopoLocalPeriodInsightAppUsagesCache$1.f75539a));
        f0.o(map, "homeShieldCloudRepositor…: ProfileDpiAppUsages() }");
        return map;
    }

    public boolean h(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        return TMPException.Companion.b(th2);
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
        z<R> map = (f1() ? g4().f4(this.f75525i.x(), str, date, date2) : g4().l4(this.f75525i.x(), str, date, date2)).map(new o0(TopoHomeCareParentControlRepository$loadTopoLocalPeriodInsightCache$1.f75540a));
        f0.o(map, "if (isDpiBlockSupport())…ofileInsights()\n        }");
        return map;
    }

    @Nullable
    public String i(@NotNull String str) {
        f0.p(str, "ownerId");
        return f4().L0(str);
    }

    public void i0(@NotNull String str, @NotNull String str2) {
        f0.p(str, "ownerId");
        f0.p(str2, "info");
        f4().k2(str, str2);
    }

    public int i1() {
        return f4().h0();
    }

    @NotNull
    public z<ProfileDpiClientUsages> i3(@NotNull String str, @NotNull Date date, @Nullable Date date2) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        z<R> map = g4().c4(this.f75525i.x(), str, date, date2).map(new t0(TopoHomeCareParentControlRepository$loadTopoLocalPeriodInsightClientUsagesCache$1.f75541a));
        f0.o(map, "homeShieldCloudRepositor…rofileDpiClientUsages() }");
        return map;
    }

    @NotNull
    public String j() {
        return "homecare_advanced";
    }

    public boolean j0() {
        return true;
    }

    @Nullable
    public String j1(@Nullable String str) {
        return f4().j0(str);
    }

    @NotNull
    public LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> k() {
        LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> b10 = r0.b(h4(), new d());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean k0() {
        return true;
    }

    @NotNull
    public z<Boolean> k1() {
        z<Boolean> W = f4().W();
        f0.o(W, "homeCareRepository.checkFeatureMovementGuide()");
        return W;
    }

    public void l(@Nullable String str) {
    }

    @NotNull
    public io.reactivex.a l0(@Nullable String str, boolean z10) {
        io.reactivex.a O1 = f4().O1(new HomeCareOwnerBean(str, z10));
        f0.o(O1, "homeCareRepository.modif…erBean(ownerId, isBlock))");
        return O1;
    }

    @NotNull
    public z<ProfileInsights> m(@NotNull String str) {
        f0.p(str, "ownerId");
        z<R> map = f4().v0(new HomeCareInsightLocalDataParams(str, pd.a.l("yyyyMMdd", new Date())), true).map(new v0(TopoHomeCareParentControlRepository$getTodayTimeUsageData$1.f75536a));
        f0.o(map, "homeCareRepository.getLo… it.asProfileInsights() }");
        return map;
    }

    @NotNull
    public io.reactivex.a m0(@NotNull String str, @NotNull List<String> list) {
        f0.p(str, "ownerId");
        f0.p(list, "websites");
        io.reactivex.a X1 = f4().X1(new HomeCareWhiteListParams(str, list));
        f0.o(X1, "homeCareRepository.remov…arams(ownerId, websites))");
        return X1;
    }

    @NotNull
    public io.reactivex.a m3(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "owner");
        io.reactivex.a W1 = f4().W1(c1.h(aVar));
        f0.o(W1, "homeCareRepository.remov…er.asHomeCareOwnerBean())");
        return W1;
    }

    public boolean n() {
        return false;
    }

    public int n1() {
        return f4().i0();
    }

    public void n3(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.c cVar) {
        f0.p(cVar, "profileAvatarData");
        r4(cVar, true);
    }

    public boolean o0() {
        return true;
    }

    @NotNull
    public z<Boolean> o1(@NotNull String str) {
        f0.p(str, "ownerId");
        z<Boolean> a12 = f4().a1(str);
        f0.o(a12, "homeCareRepository.isIns…rtSubscribeGuide(ownerId)");
        return a12;
    }

    public void o3(@NotNull List<com.tplink.apps.data.parentalcontrols.athome.model.c> list) {
        f0.p(list, "profileInfoList");
        if (!list.isEmpty()) {
            for (com.tplink.apps.data.parentalcontrols.athome.model.c r42 : list) {
                r4(r42, false);
            }
            f4().R1();
        }
    }

    public boolean p() {
        return true;
    }

    public void p3(@NotNull String str, @NotNull Date date, @NotNull ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "date");
        f0.p(profileInsightsResult, "data");
        g4().o4(this.f75525i.x(), str, date, profileInsightsResult);
    }

    public boolean q() {
        return true;
    }

    public boolean q0() {
        return this.f75525i.e1();
    }

    public void q3(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull Date date, @Nullable Date date2, @NotNull ProfileInsightsResult<DpiAppUsagesInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(profileInsightsResult, "data");
        g4().r4(this.f75525i.x(), str, num, num2, date, date2, profileInsightsResult);
    }

    public boolean r1(@NotNull String str) {
        f0.p(str, "mode");
        return !g() && f0.g("custom", str);
    }

    public void r3(@NotNull String str, @NotNull Date date, @NotNull Date date2, @NotNull ProfileInsightsResult<ProfileInsightsInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(date2, "endDate");
        f0.p(profileInsightsResult, "data");
        g4().q4(this.f75525i.x(), str, date, date2, profileInsightsResult);
    }

    @NotNull
    public z<h> s(@NotNull String str) {
        f0.p(str, "ownerId");
        z<R> map = f4().a0(str).map(new u0(TopoHomeCareParentControlRepository$getActivitiesHistory$1.f75533a));
        f0.o(map, "homeCareRepository.getAc…{ it.asProfileHistory() }");
        return map;
    }

    public int s0(@Nullable String str) {
        return f4().q0(str);
    }

    public void s3(@NotNull String str, @NotNull Date date, @Nullable Date date2, @NotNull ProfileInsightsResult<DpiClientUsagesInfo> profileInsightsResult) {
        f0.p(str, "ownerId");
        f0.p(date, "startDate");
        f0.p(profileInsightsResult, "data");
        g4().p4(this.f75525i.x(), str, date, date2, profileInsightsResult);
    }

    @NotNull
    public z<ProfileInsights> t(@NotNull String str, @NotNull Date date) {
        f0.p(str, "ownerId");
        f0.p(date, "selectDate");
        z<R> map = f4().v0(new HomeCareInsightLocalDataParams(str, pd.a.l("yyyyMMdd", date)), false).map(new r0(TopoHomeCareParentControlRepository$getTodayFreeThisWeekDayInsightData$1.f75535a));
        f0.o(map, "homeCareRepository.getLo…ofileInsights()\n        }");
        return map;
    }

    public int t0() {
        return f4().n0();
    }

    public void t3(long j10) {
        f4().b2(j10);
    }

    public void u0(@NotNull String str, @Nullable Long l10) {
        f0.p(str, "ownerId");
    }

    @NotNull
    public z<?> v() {
        z<?> just = z.just("");
        f0.o(just, "just(\"\")");
        return just;
    }

    @NotNull
    public List<String> v0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "ownerBean");
        List<String> M0 = f4().M0(aVar.g0());
        f0.o(M0, "homeCareRepository.getSa…meList(ownerBean.ownerId)");
        return M0;
    }

    @NotNull
    public List<String> w() {
        List<String> N0 = f4().N0();
        f0.o(N0, "homeCareRepository.sameClientNameProfileIds");
        return N0;
    }

    public void w0(@NotNull com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        f0.p(aVar, "ownerBean");
        f4().V0(aVar.g0());
    }

    public boolean x0() {
        return false;
    }

    public boolean x1() {
        return true;
    }

    public boolean y() {
        return false;
    }

    public boolean y0() {
        return !M0() && this.f75525i.b4();
    }

    @Nullable
    public com.tplink.apps.data.parentalcontrols.athome.model.a y1(@Nullable String str) {
        return c1.l(f4().C0(str));
    }

    public boolean z() {
        return this.f75525i.A9();
    }

    public boolean z0() {
        return !g();
    }

    public boolean z1() {
        return true;
    }
}
