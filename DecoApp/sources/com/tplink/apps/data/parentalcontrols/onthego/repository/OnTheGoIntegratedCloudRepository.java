package com.tplink.apps.data.parentalcontrols.onthego.repository;

import ae.l;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.kidshield.ControlCommandParams;
import com.tplink.nbu.bean.kidshield.KidProfileInsightParams;
import com.tplink.nbu.bean.kidshield.Paginator;
import com.tplink.nbu.bean.kidshield.PairTokenCheckParams;
import com.tplink.nbu.bean.kidshield.PairTokenCheckResult;
import com.tplink.nbu.bean.kidshield.ParentApprovalParams;
import com.tplink.nbu.bean.kidshield.ProfileAppAccessBean;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitBean;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitRule;
import com.tplink.nbu.bean.kidshield.ProfileAppManagementBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfileInfoBean;
import com.tplink.nbu.bean.kidshield.ProfileInternetContentBean;
import com.tplink.nbu.bean.kidshield.ProfileListParams;
import com.tplink.nbu.bean.kidshield.ProfilePairParams;
import com.tplink.nbu.bean.kidshield.ProfilePairResult;
import com.tplink.nbu.bean.kidshield.ProfileParams;
import com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean;
import com.tplink.nbu.bean.kidshield.ProfileTimeRestrictionBean;
import com.tplink.nbu.bean.kidshield.ProfileUpdateParams;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import ol.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\f\b&\u0018\u0000 ;2\u00020\u0001:\u0001KB\u0011\u0012\u0006\u0010j\u001a\u00020h¢\u0006\u0006\b\u0001\u0010\u0001J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0002J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0007H\u0002J.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002JF\u0010 \u001a\u00020\u00042\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002Jb\u0010$\u001a\u00020\u00042\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r0\u001a2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!H\u0002JF\u0010(\u001a\u00020\u00042\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r0\u001a2\u0006\u0010%\u001a\u00020\u00022\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002J\u0010\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0016J\u0016\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0)H\u0016J\u0010\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0)H\u0016J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020)H\u0016J\u0016\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b000)H\u0016J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040)H\u0016J\u0014\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203000)H\u0016J\b\u00105\u001a\u00020\u0004H\u0016J\b\u00106\u001a\u00020\u0004H\u0016J\u0014\u00107\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u00109\u001a\u000208H\u0016J\u0018\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00072\u0006\u0010<\u001a\u00020\u0002H\u0016J\u0014\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0007H\u0016J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020-0\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010B\u001a\u00020A2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010C\u001a\u00020A2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J \u0010F\u001a\u00020A2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010E\u001a\u00020DH\u0016J\u0010\u0010G\u001a\u00020A2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0010\u0010H\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010K\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010J\u001a\u00020\bH\u0016J\u0018\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b002\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010M\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010N\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010O\u001a\u00020A2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J*\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r0\u00072\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010Q\u001a\u00020\u0011H\u0016J&\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010Q\u001a\u00020\u0011H\u0016J.\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J.\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0010\u0010W\u001a\u00020A2\u0006\u0010\u0017\u001a\u00020VH\u0016J\b\u0010X\u001a\u00020\u0002H$J\n\u0010Y\u001a\u0004\u0018\u00010\u0002H$J\n\u0010Z\u001a\u0004\u0018\u00010\u0002H$J(\u0010^\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0]0\\2\u0006\u0010[\u001a\u00020\u0002H$J(\u0010a\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u00022\b\u0010_\u001a\u0004\u0018\u00010*2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH$J\u0016\u0010b\u001a\b\u0012\u0004\u0012\u0002030\u00072\u0006\u0010\u0003\u001a\u00020\u0002H$J\u0018\u0010d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010c\u001a\u000203H$J\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020\b0\\2\u0006\u0010[\u001a\u00020\u0002H$J\u001a\u0010g\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u00022\b\u0010f\u001a\u0004\u0018\u00010\bH$R\u0014\u0010j\u001a\u00020h8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010iR\u0014\u0010m\u001a\u00020k8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010lR\u0014\u0010n\u001a\u00020k8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010lR\"\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0o8\u0004X\u0004¢\u0006\f\n\u0004\b+\u0010p\u001a\u0004\bq\u0010rR(\u0010u\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0o8\u0004X\u0004¢\u0006\f\n\u0004\b1\u0010p\u001a\u0004\bt\u0010rR\"\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0o8\u0004X\u0004¢\u0006\f\n\u0004\b5\u0010p\u001a\u0004\bv\u0010rR6\u0010}\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0xj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e`y8\u0004X\u0004¢\u0006\f\n\u0004\bH\u0010z\u001a\u0004\b{\u0010|R!\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020o8\u0004X\u0004¢\u0006\f\n\u0004\b~\u0010p\u001a\u0004\b\u0010rR-\u0010\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b000\u00018\u0004X\u0004¢\u0006\u000f\n\u0005\b7\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R&\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u00018\u0004X\u0004¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u000203000\u00018\u0004X\u0004¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001RH\u0010\u0001\u001a.\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b000xj\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b00`y8\u0004X\u0004¢\u0006\r\n\u0004\bR\u0010z\u001a\u0005\b\u0001\u0010|R#\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b?\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bL\u0010\u0001R\u001a\u0010_\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R4\u0010\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002080xj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000208`y8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zR3\u0010\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002030xj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000203`y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010z¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/onthego/repository/OnTheGoIntegratedCloudRepository;", "Lcom/tplink/apps/data/parentalcontrols/onthego/repository/v0;", "", "terminalId", "", "isRequestByUser", "I0", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/kidshield/TerminalLocationBean;", "y1", "locationBean", "Lkotlin/d1;", "Z1", "", "Lcom/tplink/apps/data/parentalcontrols/onthego/model/ProfileSummaryBean;", "m1", "profileId", "Ljava/util/Date;", "startDate", "endDate", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "X0", "Lcom/tplink/nbu/bean/kidshield/ProfileUpdateParams;", "params", "Y1", "N0", "", "appCategoryIdMap", "categoryList1", "appList1", "Lcom/tplink/nbu/bean/kidshield/ProfileAppLimitBean;", "limitBean", "E1", "", "categoryList2", "appList2", "F1", "blockCategory", "blockAppList", "allowAppList", "H1", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/nbu/bean/kidshield/ServiceVersionInfo;", "d", "K", "Lcom/tplink/nbu/bean/kidshield/ProfileDetailBean;", "E", "s", "Lcom/tplink/apps/extensions/resource/k;", "e", "H", "", "u", "f", "I", "i", "", "D", "Lcom/tplink/nbu/bean/kidshield/ProfilePairResult;", "r", "pairToken", "Lcom/tplink/nbu/bean/kidshield/PairTokenCheckResult;", "C", "m", "B", "Lio/reactivex/a;", "x", "A", "Lcom/tplink/nbu/bean/kidshield/ProfileAppManagementBean;", "appManagementBean", "w", "F", "g", "L", "terminalLocationBean", "a", "n", "z", "c", "t", "profileIdList", "date", "l", "q", "v", "y", "Lcom/tplink/nbu/bean/kidshield/ParentApprovalParams;", "b", "S0", "f1", "g1", "cacheKey", "Lio/reactivex/q;", "Landroidx/core/util/n;", "I1", "serviceVersionInfo", "profileList", "V1", "J1", "timestamp", "W1", "K1", "terminalLocation", "X1", "Lae/l;", "Lae/l;", "parentApi", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mListProfileLoading", "mGetProfileLoading", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/f0;", "s1", "()Landroidx/lifecycle/f0;", "serviceVersionLiveData", "k1", "profileListLiveData", "e1", "profileDetailInfoData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "l1", "()Ljava/util/HashMap;", "profileSummaryBeanMap", "h", "u1", "terminalControlReleaseLiveData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "C1", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "terminalLocationLiveData", "j", "r1", "requestFrequentLiveData", "k", "t1", "terminalAppsUpdateLivData", "D1", "terminalLocationMap", "", "Ljava/util/Map;", "periodInsightsResultMap", "Ljava/lang/String;", "activeTerminalId", "o", "Lcom/tplink/nbu/bean/kidshield/ServiceVersionInfo;", "p", "requestLocationTimeMap", "lastLocateTimeMap", "<init>", "(Lae/l;)V", "kidshield_release"}, k = 1, mv = {1, 7, 1})
public abstract class OnTheGoIntegratedCloudRepository implements v0 {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f28828r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private static final List<String> f28829s = CollectionsKt__CollectionsKt.s(ProfileParams.ProfileModel.INTERNET_CONTENT, ProfileParams.ProfileModel.APP_MANAGEMENT, ProfileParams.ProfileModel.TIME_RESTRICTION, ProfileParams.ProfileModel.SYSTEM_PERMISSION, ProfileParams.ProfileModel.TERMINAL_INFO, ProfileParams.ProfileModel.PROFILE_INFO);
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private static final String f28830t = "blocked_app";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private static final String f28831u = "app_time_limit";

    /* renamed from: v  reason: collision with root package name */
    private static final int f28832v = 600000;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final String f28833w = "location_request_frequent";
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public static final int f28834x = 3;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public static final long f28835y = 60000;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public static final long f28836z = 6;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final l f28837a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f28838b = new AtomicBoolean(false);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final AtomicBoolean f28839c = new AtomicBoolean(false);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f0<ServiceVersionInfo> f28840d = new f0<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<List<ProfileSummaryBean>> f28841e = new f0<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f0<ProfileDetailBean> f28842f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final HashMap<String, ProfileSummaryBean> f28843g = new HashMap<>();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final f0<String> f28844h = new f0<>();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<k<TerminalLocationBean>> f28845i = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f28846j = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<k<Long>> f28847k = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final HashMap<String, k<TerminalLocationBean>> f28848l = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final Map<String, ProfileInsights> f28849m = new HashMap();
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private String f28850n;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public ServiceVersionInfo f28851o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private HashMap<String, Integer> f28852p = new HashMap<>();
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private HashMap<String, Long> f28853q = new HashMap<>();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\"\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u00020\t8\u0006XD¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\u00020\u000f8\u0006XD¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0015\u001a\u00020\u000f8\u0006XD¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u0012\u0004\b\u0017\u0010\b\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\t8\u0002XD¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u0012\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00028\u0002XD¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u0012\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00028\u0002XD¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u0012\u0004\b\u001d\u0010\bR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0002X\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u0012\u0004\b!\u0010\b¨\u0006#"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/onthego/repository/OnTheGoIntegratedCloudRepository$a;", "", "", "LOCATION_REQUEST_FREQUENT", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getLOCATION_REQUEST_FREQUENT$annotations", "()V", "", "LOCATION_REQUEST_LIMIT", "I", "d", "()I", "getLOCATION_REQUEST_LIMIT$annotations", "", "LOCATION_REQUEST_TIME_LIMIT", "J", "h", "()J", "getLOCATION_REQUEST_TIME_LIMIT$annotations", "LOCATION_REQUEST_RETRY_DELAY_TIME", "f", "getLOCATION_REQUEST_RETRY_DELAY_TIME$annotations", "LOCATION_EXPIRED_TIME", "getLOCATION_EXPIRED_TIME$annotations", "MODIFY_TYPE_APP_TIME_LIMITS", "getMODIFY_TYPE_APP_TIME_LIMITS$annotations", "MODIFY_TYPE_BLOCKED_APP", "getMODIFY_TYPE_BLOCKED_APP$annotations", "", "PROFILE_INFO_FULL_FACETS", "Ljava/util/List;", "getPROFILE_INFO_FULL_FACETS$annotations", "<init>", "kidshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }

        @JvmStatic
        public static /* synthetic */ void c() {
        }

        @JvmStatic
        public static /* synthetic */ void e() {
        }

        @JvmStatic
        public static /* synthetic */ void g() {
        }

        @JvmStatic
        public static /* synthetic */ void i() {
        }

        @JvmStatic
        private static /* synthetic */ void j() {
        }

        @JvmStatic
        private static /* synthetic */ void k() {
        }

        @JvmStatic
        private static /* synthetic */ void l() {
        }

        @NotNull
        public final String b() {
            return OnTheGoIntegratedCloudRepository.f28833w;
        }

        public final int d() {
            return OnTheGoIntegratedCloudRepository.f28834x;
        }

        public final long f() {
            return OnTheGoIntegratedCloudRepository.f28836z;
        }

        public final long h() {
            return OnTheGoIntegratedCloudRepository.f28835y;
        }
    }

    public OnTheGoIntegratedCloudRepository(@NotNull l lVar) {
        kotlin.jvm.internal.f0.p(lVar, "parentApi");
        this.f28837a = lVar;
    }

    /* access modifiers changed from: private */
    public static final void A1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean E1(Map<String, ? extends List<String>> map, List<String> list, List<String> list2, ProfileAppLimitBean profileAppLimitBean) {
        Iterator<ProfileAppLimitRule> it2 = profileAppLimitBean.getAppLimitRule().iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            ProfileAppLimitRule next = it2.next();
            if (F1(map, list, list2, next.getCategoryList(), next.getAppList())) {
                z10 = true;
            }
            if (next.getAppList().isEmpty() && next.getCategoryList().isEmpty()) {
                it2.remove();
            }
        }
        return z10;
    }

    private final boolean F1(Map<String, ? extends List<String>> map, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        if (list3 == null) {
            list3 = new ArrayList<>();
        }
        if (list4 == null) {
            list4 = new ArrayList<>();
        }
        boolean z10 = false;
        for (String next : list) {
            if (list3.contains(next)) {
                list3.remove(next);
                z10 = true;
            }
            Iterator<String> it2 = list4.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                List list5 = (List) map.get(next);
                if (list5 != null && list5.contains(next2)) {
                    it2.remove();
                    z10 = true;
                }
            }
        }
        for (String str : new ArrayList(list3)) {
            if (H1(map, str, list4, list2)) {
                list3.remove(str);
                z10 = true;
            }
        }
        ArrayList arrayList = new ArrayList(list4);
        for (String next3 : list2) {
            if (arrayList.contains(next3)) {
                list4.remove(next3);
                z10 = true;
            }
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static final g G1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final PairTokenCheckResult H0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (PairTokenCheckResult) lVar.invoke(obj);
    }

    private final boolean H1(Map<String, ? extends List<String>> map, String str, List<String> list, List<String> list2) {
        List list3 = (List) map.get(str);
        if (list3 == null) {
            list3 = new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list3);
        boolean z10 = false;
        for (String next : list2) {
            if (list3.contains(next)) {
                arrayList.remove(next);
                z10 = true;
            }
        }
        if (z10) {
            list.addAll(arrayList);
        }
        return z10;
    }

    private final boolean I0(String str, boolean z10) {
        if (!z10) {
            return true;
        }
        Integer num = this.f28852p.get(str);
        if (num == null) {
            num = 0;
        }
        int intValue = num.intValue();
        Long l10 = this.f28853q.get(str);
        if (l10 == null) {
            l10 = Long.valueOf(System.currentTimeMillis());
        }
        long longValue = l10.longValue();
        if (intValue == 0) {
            this.f28853q.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        int i10 = intValue + 1;
        if (System.currentTimeMillis() - longValue <= f28835y) {
            this.f28852p.put(str, Integer.valueOf(i10));
            return i10 < f28834x;
        }
        this.f28853q.put(str, Long.valueOf(System.currentTimeMillis()));
        this.f28852p.put(str, 1);
        return true;
    }

    /* access modifiers changed from: private */
    public static final g J0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void K0(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        kotlin.jvm.internal.f0.p(onTheGoIntegratedCloudRepository, "this$0");
        if (onTheGoIntegratedCloudRepository.f28847k.f() != null) {
            k f10 = onTheGoIntegratedCloudRepository.f28847k.f();
            boolean z10 = false;
            if (f10 != null && f10.h()) {
                z10 = true;
            }
            if (!z10) {
                return;
            }
        }
        throw new Exception();
    }

    /* access modifiers changed from: private */
    public static final void L0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void N0(ProfileUpdateParams profileUpdateParams) {
        ProfileSummaryBean profileSummaryBean = this.f28843g.get(profileUpdateParams.getProfileId());
        if (profileSummaryBean != null) {
            ProfileAppAccessBean appBlockList = profileSummaryBean.getProfileDetailBean().getAppManagement().getAppBlockList();
            if (appBlockList.getCategoryList() == null) {
                appBlockList.setCategoryList(new ArrayList());
            }
            if (appBlockList.getAppId() == null) {
                appBlockList.setAppId(new ArrayList());
            }
            ProfileAppManagementBean appManagement = profileUpdateParams.getAppManagement();
            Map<String, List<String>> installedAppCategoryIdMap = profileSummaryBean.getInstalledAppCategoryIdMap();
            String str = appManagement.getAppBlockList() != null ? f28830t : appManagement.getAppLimit() != null ? f28831u : "";
            if (kotlin.jvm.internal.f0.g(str, f28830t)) {
                ProfileAppLimitBean appLimit = profileSummaryBean.getProfileDetailBean().getAppManagement().getAppLimit();
                ProfileAppAccessBean appBlockList2 = profileUpdateParams.getAppManagement().getAppBlockList();
                kotlin.jvm.internal.f0.o(installedAppCategoryIdMap, "appCategoryIdMap");
                List<String> categoryList = appBlockList2.getCategoryList();
                kotlin.jvm.internal.f0.o(categoryList, "accessBean.categoryList");
                List<String> appId = appBlockList2.getAppId();
                kotlin.jvm.internal.f0.o(appId, "accessBean.appId");
                kotlin.jvm.internal.f0.o(appLimit, "limitBean");
                if (E1(installedAppCategoryIdMap, categoryList, appId, appLimit)) {
                    appManagement.setAppLimit(appLimit);
                }
            } else if (kotlin.jvm.internal.f0.g(str, f28831u)) {
                boolean z10 = false;
                for (ProfileAppLimitRule next : profileUpdateParams.getAppManagement().getAppLimit().getAppLimitRule()) {
                    kotlin.jvm.internal.f0.o(installedAppCategoryIdMap, "appCategoryIdMap");
                    if (F1(installedAppCategoryIdMap, next.getCategoryList(), next.getAppList(), appBlockList.getCategoryList(), appBlockList.getAppId())) {
                        z10 = true;
                    }
                }
                if (z10) {
                    appManagement.setAppBlockList(appBlockList);
                }
            } else {
                return;
            }
            profileUpdateParams.setAppManagement(appManagement);
        }
    }

    /* access modifiers changed from: private */
    public static final void N1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, ProfileUpdateParams profileUpdateParams) {
        kotlin.jvm.internal.f0.p(onTheGoIntegratedCloudRepository, "this$0");
        kotlin.jvm.internal.f0.p(profileUpdateParams, "$params");
        onTheGoIntegratedCloudRepository.Y1(profileUpdateParams);
        String profileId = profileUpdateParams.getProfileId();
        kotlin.jvm.internal.f0.o(profileId, "params.profileId");
        String terminalId = profileUpdateParams.getTerminalId();
        kotlin.jvm.internal.f0.o(terminalId, "params.terminalId");
        onTheGoIntegratedCloudRepository.B(profileId, terminalId).subscribe();
    }

    /* access modifiers changed from: private */
    public static final ProfilePairResult O0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (ProfilePairResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g O1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String P0(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str, String str2) {
        kotlin.jvm.internal.f0.p(onTheGoIntegratedCloudRepository, "this$0");
        kotlin.jvm.internal.f0.p(str, "$profileId");
        return onTheGoIntegratedCloudRepository.g1() + '_' + str + '_' + str2;
    }

    /* access modifiers changed from: private */
    public static final g P1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Q0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List R0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g R1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public static final String T0() {
        return f28828r.b();
    }

    /* access modifiers changed from: private */
    public static final void T1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final int U0() {
        return f28828r.d();
    }

    /* access modifiers changed from: private */
    public static final void U1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        kotlin.jvm.internal.f0.p(onTheGoIntegratedCloudRepository, "this$0");
        onTheGoIntegratedCloudRepository.V1(onTheGoIntegratedCloudRepository.f1() + '_' + onTheGoIntegratedCloudRepository.g1(), onTheGoIntegratedCloudRepository.f28851o, new ArrayList(onTheGoIntegratedCloudRepository.f28843g.values()));
    }

    public static final long V0() {
        return f28828r.f();
    }

    public static final long W0() {
        return f28828r.h();
    }

    private final z<ProfileInsights> X0(String str, String str2, Date date, Date date2) {
        ProfileSummaryBean i10 = i(str);
        long profileTodayInUtcMilliseconds = i10 != null ? i10.getProfileTodayInUtcMilliseconds() : System.currentTimeMillis();
        String l10 = pd.a.l("yyyyMMdd", date);
        String l11 = pd.a.l("yyyyMMdd", date2);
        z<ProfileInsights> subscribeOn = z.fromCallable(new a0(this, str, l10, l11)).flatMap(new b0(new OnTheGoIntegratedCloudRepository$getPeriodInsightData$2(this, str, l10, l11, str2, profileTodayInUtcMilliseconds, date2))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun getPeriodIns…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final String Y0(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository, String str, String str2, String str3) {
        kotlin.jvm.internal.f0.p(onTheGoIntegratedCloudRepository, "this$0");
        kotlin.jvm.internal.f0.p(str, "$profileId");
        return onTheGoIntegratedCloudRepository.g1() + '_' + str + '_' + str2 + '_' + str3;
    }

    private final void Y1(ProfileUpdateParams profileUpdateParams) {
        ProfileSummaryBean profileSummaryBean = this.f28843g.get(profileUpdateParams.getProfileId());
        if (profileSummaryBean != null) {
            ProfileDetailBean profileDetailBean = profileSummaryBean.getProfileDetailBean();
            ProfileInfoBean profileInfo = profileUpdateParams.getProfileInfo();
            if (profileInfo != null) {
                if (profileInfo.getName() != null) {
                    profileDetailBean.getProfileInfo().setName(profileInfo.getName());
                }
                if (profileInfo.getAvatarId() != null) {
                    profileDetailBean.getProfileInfo().setAvatarId(profileInfo.getAvatarId());
                }
                if (profileInfo.getAgeGroup() != null) {
                    profileDetailBean.getProfileInfo().setAgeGroup(profileInfo.getAgeGroup());
                }
            }
            ProfileInternetContentBean internetContent = profileUpdateParams.getInternetContent();
            if (internetContent != null) {
                if (internetContent.getWebFiltering() != null) {
                    profileDetailBean.getInternetContent().setWebFiltering(internetContent.getWebFiltering());
                }
                if (internetContent.getBlackWebSiteList() != null) {
                    profileDetailBean.getInternetContent().setBlackWebSiteList(internetContent.getBlackWebSiteList());
                }
                if (internetContent.getWhiteWebSiteList() != null) {
                    profileDetailBean.getInternetContent().setWhiteWebSiteList(internetContent.getWhiteWebSiteList());
                }
            }
            ProfileAppManagementBean appManagement = profileUpdateParams.getAppManagement();
            if (appManagement != null) {
                if (appManagement.getAppBlockList() != null) {
                    profileDetailBean.getAppManagement().setAppBlockList(appManagement.getAppBlockList());
                }
                if (appManagement.getAlwaysAllowedList() != null) {
                    profileDetailBean.getAppManagement().setAlwaysAllowedList(appManagement.getAlwaysAllowedList());
                }
                if (appManagement.getAppLimit() != null) {
                    ProfileAppLimitBean appLimit = appManagement.getAppLimit();
                    ProfileAppLimitBean appLimit2 = profileDetailBean.getAppManagement().getAppLimit();
                    appLimit2.setEnable(appLimit.isEnable());
                    if (appLimit.getAppLimitRule() != null) {
                        appLimit2.setAppLimitRule(appLimit.getAppLimitRule());
                    }
                    profileDetailBean.getAppManagement().setAppLimit(appLimit2);
                }
            }
            ProfileTimeRestrictionBean timeRestriction = profileUpdateParams.getTimeRestriction();
            if (timeRestriction != null) {
                if (timeRestriction.getBedTime() != null) {
                    profileDetailBean.getTimeRestriction().setBedTime(timeRestriction.getBedTime());
                }
                if (timeRestriction.getTimeLimit() != null) {
                    profileDetailBean.getTimeRestriction().setTimeLimit(timeRestriction.getTimeLimit());
                }
                if (timeRestriction.getOffTime() != null) {
                    profileDetailBean.getTimeRestriction().setOffTime(timeRestriction.getOffTime());
                }
            }
            ProfileSystemPermissionBean systemPermission = profileUpdateParams.getSystemPermission();
            if (systemPermission != null) {
                profileDetailBean.setSystemPermission(systemPermission);
            }
            Byte workday = profileUpdateParams.getWorkday();
            if (workday != null) {
                profileDetailBean.setWorkday(Byte.valueOf(workday.byteValue()));
            }
            this.f28842f.n(profileDetailBean);
            this.f28841e.n(new ArrayList(this.f28843g.values()));
        }
    }

    /* access modifiers changed from: private */
    public static final e0 Z0(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final void Z1(String str, TerminalLocationBean terminalLocationBean) {
        this.f28848l.put(str, k.f29754e.g(terminalLocationBean));
        X1(f1() + '_' + g1() + '_' + str, terminalLocationBean);
    }

    /* access modifiers changed from: private */
    public static final ProfileDetailBean a1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (ProfileDetailBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        kotlin.jvm.internal.f0.p(onTheGoIntegratedCloudRepository, "this$0");
        onTheGoIntegratedCloudRepository.f28839c.compareAndSet(true, false);
    }

    /* access modifiers changed from: private */
    public static final List h1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j1(OnTheGoIntegratedCloudRepository onTheGoIntegratedCloudRepository) {
        kotlin.jvm.internal.f0.p(onTheGoIntegratedCloudRepository, "this$0");
        onTheGoIntegratedCloudRepository.f28838b.compareAndSet(true, false);
    }

    private final z<List<ProfileSummaryBean>> m1() {
        HashMap hashMap = new HashMap();
        ProfileListParams profileListParams = new ProfileListParams(f1(), g1(), new Paginator(0, 20));
        z<List<ProfileSummaryBean>> subscribeOn = z.fromCallable(new h0(profileListParams)).flatMap(new i0(new OnTheGoIntegratedCloudRepository$getRemoteProfileListData$2(this))).map(new j0(new OnTheGoIntegratedCloudRepository$getRemoteProfileListData$3(this, hashMap, profileListParams))).retry((r<? super Throwable>) new k0(OnTheGoIntegratedCloudRepository$getRemoteProfileListData$4.f28861a)).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun getRemotePro…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final ProfileListParams n1(ProfileListParams profileListParams) {
        kotlin.jvm.internal.f0.p(profileListParams, "$params");
        return profileListParams;
    }

    /* access modifiers changed from: private */
    public static final e0 o1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List p1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean q1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void v1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 w1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<TerminalLocationBean> y1(String str, boolean z10) {
        ProfileParams profileParams = new ProfileParams((String) null, str, (List<String>) null);
        profileParams.setSilentPush(Boolean.valueOf(!z10));
        z<R> subscribeOn = this.f28837a.d(S0(), profileParams).flatMap(new l0(new OnTheGoIntegratedCloudRepository$getTerminalLocationData$1(profileParams, this))).doOnNext(new m0(new OnTheGoIntegratedCloudRepository$getTerminalLocationData$2(this, str))).doOnError(new b(new OnTheGoIntegratedCloudRepository$getTerminalLocationData$3(this, str))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun getTerminalL…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final e0 z1(gm.l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    @NotNull
    public io.reactivex.a A(@NotNull ProfileUpdateParams profileUpdateParams) {
        kotlin.jvm.internal.f0.p(profileUpdateParams, "params");
        io.reactivex.a N0 = this.f28837a.c(S0(), profileUpdateParams).flatMapCompletable(new z(OnTheGoIntegratedCloudRepository$modifyProfileAdjustTimeManage$1.f28865a)).N0(b.d());
        kotlin.jvm.internal.f0.o(N0, "parentApi.updateProfileI…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public z<ProfileDetailBean> B(@NotNull String str, @NotNull String str2) {
        z<R> subscribeOn;
        String str3;
        kotlin.jvm.internal.f0.p(str, "profileId");
        kotlin.jvm.internal.f0.p(str2, "terminalId");
        if (!this.f28839c.compareAndSet(false, true)) {
            subscribeOn = z.empty();
            str3 = "empty()";
        } else {
            subscribeOn = this.f28837a.b(S0(), new ProfileParams(str, str2, f28829s)).map(new a(OnTheGoIntegratedCloudRepository$getProfileDetailData$1.f28860a)).doOnNext(new l(new OnTheGoIntegratedCloudRepository$getProfileDetailData$2(str, str2, this))).doOnError(new w(new OnTheGoIntegratedCloudRepository$getProfileDetailData$3(this))).doFinally(new g0(this)).subscribeOn(b.d());
            str3 = "override fun getProfileD…On(Schedulers.io())\n    }";
        }
        kotlin.jvm.internal.f0.o(subscribeOn, str3);
        return subscribeOn;
    }

    @NotNull
    public z<PairTokenCheckResult> C(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "pairToken");
        z<R> subscribeOn = this.f28837a.e(S0(), new PairTokenCheckParams(str)).map(new r(OnTheGoIntegratedCloudRepository$checkProfilePairToken$1.f28854a)).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "parentApi.checkProfilePa…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final SingleLiveEvent2<k<TerminalLocationBean>> C1() {
        return this.f28845i;
    }

    public int D() {
        return this.f28843g.size();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final HashMap<String, k<TerminalLocationBean>> D1() {
        return this.f28848l;
    }

    @NotNull
    public LiveData<ProfileDetailBean> E() {
        return this.f28842f;
    }

    @NotNull
    public io.reactivex.a F(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        io.reactivex.a N0 = this.f28837a.j(S0(), new ProfileParams(str, (String) null, (List<String>) null)).flatMapCompletable(new t(OnTheGoIntegratedCloudRepository$removeProfile$1.f28866a)).R(new u(new OnTheGoIntegratedCloudRepository$removeProfile$2(this, str))).O(new v(new OnTheGoIntegratedCloudRepository$removeProfile$3(this.f28843g.get(str), this, str))).M(new x(this)).N0(b.d());
        kotlin.jvm.internal.f0.o(N0, "override fun removeProfi…On(Schedulers.io())\n    }");
        return N0;
    }

    @NotNull
    public LiveData<Boolean> H() {
        return this.f28846j;
    }

    public boolean I() {
        ServiceVersionInfo serviceVersionInfo = this.f28851o;
        if (serviceVersionInfo != null) {
            return serviceVersionInfo.isEnableIosMDM();
        }
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q<n<ServiceVersionInfo, List<ProfileSummaryBean>>> I1(@NotNull String str);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<Long> J1(@NotNull String str);

    @NotNull
    public LiveData<List<ProfileSummaryBean>> K() {
        return this.f28841e;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q<TerminalLocationBean> K1(@NotNull String str);

    @NotNull
    public z<TerminalLocationBean> L(@NotNull String str, boolean z10) {
        z<TerminalLocationBean> zVar;
        kotlin.jvm.internal.f0.p(str, "terminalId");
        if (!I0(str, z10)) {
            zVar = z.timer(1, TimeUnit.SECONDS).doOnSubscribe(new o(new OnTheGoIntegratedCloudRepository$getTerminalLocation$1(this))).flatMap(new p(new OnTheGoIntegratedCloudRepository$getTerminalLocation$2(this)));
        } else {
            td.a.g(getClass().getSimpleName(), " testtttt getTerminalLocation");
            this.f28846j.n(Boolean.FALSE);
            zVar = y1(str, z10).doOnSubscribe(new q(new OnTheGoIntegratedCloudRepository$getTerminalLocation$3(this)));
        }
        kotlin.jvm.internal.f0.o(zVar, "override fun getTerminal…(null)) }\n        }\n    }");
        return zVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String S0();

    /* access modifiers changed from: protected */
    public abstract void V1(@NotNull String str, @Nullable ServiceVersionInfo serviceVersionInfo, @NotNull List<? extends ProfileSummaryBean> list);

    /* access modifiers changed from: protected */
    public abstract void W1(@NotNull String str, long j10);

    /* access modifiers changed from: protected */
    public abstract void X1(@NotNull String str, @Nullable TerminalLocationBean terminalLocationBean);

    public void a(@NotNull String str, @NotNull TerminalLocationBean terminalLocationBean) {
        kotlin.jvm.internal.f0.p(str, "terminalId");
        kotlin.jvm.internal.f0.p(terminalLocationBean, "terminalLocationBean");
        this.f28845i.n(k.f29754e.g(terminalLocationBean));
        Z1(str, terminalLocationBean);
    }

    @NotNull
    public io.reactivex.a b(@NotNull ParentApprovalParams parentApprovalParams) {
        kotlin.jvm.internal.f0.p(parentApprovalParams, "params");
        io.reactivex.a N0 = this.f28837a.i(S0(), parentApprovalParams).flatMapCompletable(new y(OnTheGoIntegratedCloudRepository$handleProfileRequest$1.f28863a)).N0(b.d());
        kotlin.jvm.internal.f0.o(N0, "parentApi.handleProfileR…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public io.reactivex.a c(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "terminalId");
        io.reactivex.a N0 = this.f28837a.h(S0(), new ControlCommandParams(str, (String) null, new ControlCommandParams.CommandBean(ControlCommandParams.CommandRequestType.INSTALLED_APPLICATION_LIST, null))).flatMapCompletable(new j(OnTheGoIntegratedCloudRepository$fetchTerminalAppList$1.f28855a)).F(8, TimeUnit.SECONDS).l(io.reactivex.a.V(new k(this))).O(new m(new OnTheGoIntegratedCloudRepository$fetchTerminalAppList$3(this))).R(new n(new OnTheGoIntegratedCloudRepository$fetchTerminalAppList$4(this))).N0(b.d());
        kotlin.jvm.internal.f0.o(N0, "override fun fetchTermin…On(Schedulers.io())\n    }");
        return N0;
    }

    @NotNull
    public LiveData<ServiceVersionInfo> d() {
        return this.f28840d;
    }

    @NotNull
    public LiveData<k<TerminalLocationBean>> e() {
        return this.f28845i;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<ProfileDetailBean> e1() {
        return this.f28842f;
    }

    public boolean f() {
        ServiceVersionInfo serviceVersionInfo = this.f28851o;
        if (serviceVersionInfo != null) {
            return serviceVersionInfo.isBetaVersion();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract String f1();

    public void g(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "terminalId");
        this.f28844h.n(str);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract String g1();

    @Nullable
    public ProfileSummaryBean i(@Nullable String str) {
        return this.f28843g.get(str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<List<ProfileSummaryBean>> k1() {
        return this.f28841e;
    }

    @NotNull
    public z<List<ProfileInsights>> l(@NotNull List<String> list, @NotNull Date date) {
        kotlin.jvm.internal.f0.p(list, "profileIdList");
        kotlin.jvm.internal.f0.p(date, "date");
        KidProfileInsightParams kidProfileInsightParams = new KidProfileInsightParams(f1(), pd.a.l("yyyyMMdd", date));
        kidProfileInsightParams.setProfileIdList(list);
        kidProfileInsightParams.setTimestamp(Long.valueOf(System.currentTimeMillis()));
        z<R> subscribeOn = this.f28837a.m(S0(), kidProfileInsightParams).map(new s(OnTheGoIntegratedCloudRepository$getDailyInsightsData$1.f28858a)).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "parentApi.getDailyInsigh…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final HashMap<String, ProfileSummaryBean> l1() {
        return this.f28843g;
    }

    @NotNull
    public z<List<ProfileSummaryBean>> m() {
        z<List<ProfileSummaryBean>> subscribeOn;
        String str;
        if (!this.f28838b.compareAndSet(false, true)) {
            subscribeOn = z.empty();
            str = "empty()";
        } else {
            this.f28843g.clear();
            subscribeOn = I1(f1() + '_' + g1()).x0(new c(new OnTheGoIntegratedCloudRepository$getProfileListData$1(this))).t0().o(m1()).doOnError(new d(new OnTheGoIntegratedCloudRepository$getProfileListData$2(this))).doFinally(new e(this)).subscribeOn(b.d());
            str = "override fun getProfileL…On(Schedulers.io())\n    }";
        }
        kotlin.jvm.internal.f0.o(subscribeOn, str);
        return subscribeOn;
    }

    @NotNull
    public k<TerminalLocationBean> n(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "terminalId");
        k<TerminalLocationBean> kVar = this.f28848l.get(str);
        return kVar == null ? k.f29754e.g(null) : kVar;
    }

    @NotNull
    public z<ProfileInsights> q(@NotNull String str, @NotNull String str2, @NotNull Date date) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        kotlin.jvm.internal.f0.p(str2, "terminalId");
        kotlin.jvm.internal.f0.p(date, "date");
        ProfileSummaryBean i10 = i(str);
        long profileTodayInUtcMilliseconds = i10 != null ? i10.getProfileTodayInUtcMilliseconds() : System.currentTimeMillis();
        String l10 = pd.a.l("yyyyMMdd", date);
        z<ProfileInsights> subscribeOn = z.fromCallable(new g(this, str, l10)).flatMap(new h(new OnTheGoIntegratedCloudRepository$getDailyInsightData$2(this, str, l10, str2, profileTodayInUtcMilliseconds, date))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getDailyIns…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public z<ProfilePairResult> r(@Nullable String str) {
        String str2;
        String str3 = null;
        if (str != null) {
            ProfileSummaryBean profileSummaryBean = this.f28843g.get(str);
            String terminalId = profileSummaryBean != null ? profileSummaryBean.getTerminalId() : null;
            if (profileSummaryBean != null) {
                str3 = profileSummaryBean.getTerminalPlatform();
            }
            str2 = str3;
            str3 = terminalId;
        } else {
            str2 = null;
        }
        z<R> subscribeOn = this.f28837a.f(S0(), new ProfilePairParams(f1(), g1(), str3, str2)).map(new f(OnTheGoIntegratedCloudRepository$generateProfilePairInfo$1.f28856a)).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "parentApi.generateProfil…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final SingleLiveEvent2<Boolean> r1() {
        return this.f28846j;
    }

    @NotNull
    public LiveData<String> s() {
        return this.f28844h;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<ServiceVersionInfo> s1() {
        return this.f28840d;
    }

    @NotNull
    public io.reactivex.a t(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        kotlin.jvm.internal.f0.p(str2, "terminalId");
        io.reactivex.a ignoreElements = B(str, str2).doOnNext(new i(new OnTheGoIntegratedCloudRepository$pullTerminalAppList$1(this, str2))).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "override fun pullTermina… }.ignoreElements()\n    }");
        return ignoreElements;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final SingleLiveEvent2<k<Long>> t1() {
        return this.f28847k;
    }

    @NotNull
    public LiveData<k<Long>> u() {
        return this.f28847k;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final f0<String> u1() {
        return this.f28844h;
    }

    @NotNull
    public z<ProfileInsights> v(@NotNull String str, @NotNull String str2, @NotNull Date date, @NotNull Date date2) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        kotlin.jvm.internal.f0.p(str2, "terminalId");
        kotlin.jvm.internal.f0.p(date, "startDate");
        kotlin.jvm.internal.f0.p(date2, "endDate");
        return X0(str, str2, date, date2);
    }

    @NotNull
    public io.reactivex.a w(@NotNull String str, @NotNull String str2, @NotNull ProfileAppManagementBean profileAppManagementBean) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        kotlin.jvm.internal.f0.p(str2, "terminalId");
        kotlin.jvm.internal.f0.p(profileAppManagementBean, "appManagementBean");
        ProfileUpdateParams profileUpdateParams = new ProfileUpdateParams();
        profileUpdateParams.setProfileId(str);
        profileUpdateParams.setTerminalId(str2);
        profileUpdateParams.setAppManagement(profileAppManagementBean);
        N0(profileUpdateParams);
        return x(profileUpdateParams);
    }

    @NotNull
    public io.reactivex.a x(@NotNull ProfileUpdateParams profileUpdateParams) {
        kotlin.jvm.internal.f0.p(profileUpdateParams, "params");
        io.reactivex.a N0 = this.f28837a.c(S0(), profileUpdateParams).flatMapCompletable(new e0(OnTheGoIntegratedCloudRepository$modifyProfile$1.f28864a)).M(new f0(this, profileUpdateParams)).N0(b.d());
        kotlin.jvm.internal.f0.o(N0, "parentApi.updateProfileI…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public z<ProfileInsights> y(@NotNull String str, @NotNull String str2, @NotNull Date date, @NotNull Date date2) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        kotlin.jvm.internal.f0.p(str2, "terminalId");
        kotlin.jvm.internal.f0.p(date, "startDate");
        kotlin.jvm.internal.f0.p(date2, "endDate");
        return X0(str, str2, date, date2);
    }

    public void z(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "terminalId");
        if (!kotlin.jvm.internal.f0.g(str, this.f28850n) || this.f28847k.f() == null) {
            J1(str).subscribeOn(b.d()).subscribe(new c0(new OnTheGoIntegratedCloudRepository$loadTerminalAppsUpdateTimestamp$1(this)), new d0(new OnTheGoIntegratedCloudRepository$loadTerminalAppsUpdateTimestamp$2(this)));
        }
        this.f28850n = str;
    }
}
