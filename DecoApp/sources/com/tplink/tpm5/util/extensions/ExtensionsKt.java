package com.tplink.tpm5.util.extensions;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import android.text.Editable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.IdRes;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.d0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.c0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.design.list.TPListItemView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.design.toast.TPToast;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.e;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.CategoryOrRuleListResult;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;

@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0000\u001a\u0012\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007\u001a\u001c\u0010\u0011\u001a\u00020\u0001*\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u001a\u0014\u0010\u0013\u001a\u00020\u0001*\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\u000f\u001a\u0014\u0010\u0015\u001a\u00020\u0001*\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000f\u001a\n\u0010\u0017\u001a\u00020\u0003*\u00020\u0016\u001a\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u001a\u0006\u0010\u0019\u001a\u00020\u0003\u001a\u0014\u0010\u001c\u001a\u00020\u0003*\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0016\u001a\f\u0010\u001d\u001a\u00020\u000f*\u0004\u0018\u00010\u0016\u001a\u000e\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010\u0016\u001a\f\u0010 \u001a\u00020\u0003*\u0004\u0018\u00010\u0016\u001a\f\u0010!\u001a\u00020\u000f*\u0004\u0018\u00010\u0016\u001a\f\u0010\"\u001a\u00020\u000f*\u0004\u0018\u00010\u001a\u001a\u0014\u0010#\u001a\u00020\u000f*\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0016\u001a\f\u0010$\u001a\u00020\u000f*\u0004\u0018\u00010\u0016\u001a\u0014\u0010%\u001a\u00020\u000f*\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0016\u001a\f\u0010'\u001a\u00020\u000f*\u0004\u0018\u00010&\u001a\f\u0010(\u001a\u00020\u000f*\u0004\u0018\u00010&\u001a\u0014\u0010)\u001a\u00020\u000f*\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0016\u001a\u001c\u0010+\u001a\u00020\u000f*\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u001e\u001a\u0014\u0010,\u001a\u00020\u000f*\u0004\u0018\u00010\u00162\u0006\u0010*\u001a\u00020\u001e\u001a\f\u0010-\u001a\u00020\u000f*\u0004\u0018\u00010\u001a\u001a\u000e\u0010.\u001a\u0004\u0018\u00010\u0003*\u00020\u0016H\u0007\u001a\u001c\u00101\u001a\u00020\u000f*\u00020\u00162\u0006\u0010/\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u0003\u001a%\u00105\u001a\u00020\u0001*\u0002022\b\u00103\u001a\u0004\u0018\u00010\r2\b\u00104\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b5\u00106\u001a\u0014\u00109\u001a\u00020\u0001*\u0002072\b\b\u0001\u00108\u001a\u00020\r\u001a\n\u0010;\u001a\u00020\u0001*\u00020:\u001a\n\u0010=\u001a\u00020\u0001*\u00020<\u001a\n\u0010>\u001a\u00020\u0001*\u00020\u0007\u001a\f\u0010@\u001a\u0004\u0018\u00010\u0003*\u00020?\u001a\f\u0010A\u001a\u0004\u0018\u00010\u0003*\u00020?\u001a$\u0010F\u001a\u00020\u0001*\u00020B2\u0006\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\r2\b\b\u0002\u0010E\u001a\u00020\r\u001a$\u0010G\u001a\u00020\u0001*\u00020B2\u0006\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\r2\b\b\u0002\u0010E\u001a\u00020\r\u001a\n\u0010I\u001a\u00020\u000f*\u00020H\u001a\u0010\u0010K\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u0003H\u0002\u001a\u0006\u0010L\u001a\u00020\u0001\u001a\u0006\u0010M\u001a\u00020\u0001\u001a\u000e\u0010N\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0016\u001a\f\u0010O\u001a\u00020\u000f*\u0004\u0018\u00010\u0016\u001a\u000e\u0010R\u001a\u00020\u00012\u0006\u0010Q\u001a\u00020P\u001a\u000e\u0010S\u001a\u00020\u00012\u0006\u0010Q\u001a\u00020P\u001a\u0010\u0010V\u001a\u0004\u0018\u00010P2\u0006\u0010U\u001a\u00020T\u001a\u0010\u0010W\u001a\u0004\u0018\u00010P2\u0006\u0010U\u001a\u00020T\u001a\u0012\u0010Y\u001a\u00020\u0001*\u00020B2\u0006\u0010X\u001a\u00020\u000f\u001a\u0016\u0010\\\u001a\u00020[2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010Z\u001a\u00020\u0003\u001a\n\u0010]\u001a\u00020\r*\u00020\u0016\u001a\n\u0010^\u001a\u00020\u000f*\u00020\u0016\u001a\u001a\u0010c\u001a\u00020\u0001*\u00020\u00162\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020a\u001a\n\u0010d\u001a\u00020\u0003*\u00020\u0016\u001a\u0014\u0010h\u001a\u00020\u0001*\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020f\u001a\u0014\u0010k\u001a\u00020\u0001*\u0004\u0018\u00010e2\u0006\u0010j\u001a\u00020i\u001a\u0014\u0010m\u001a\u00020\u0001*\u0004\u0018\u00010l2\u0006\u0010g\u001a\u00020f\u001a%\u0010p\u001a\u00020\u0001*\u00020f2\b\u0010n\u001a\u0004\u0018\u00010\r2\b\u0010o\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bp\u0010q\u001a%\u0010r\u001a\u00020\u0001*\u00020i2\b\u0010n\u001a\u0004\u0018\u00010\r2\b\u0010o\u001a\u0004\u0018\u00010\r¢\u0006\u0004\br\u0010s\u001a\u001c\u0010u\u001a\u00020\u0001*\u0004\u0018\u00010l2\u0006\u0010t\u001a\u00020\r2\u0006\u0010j\u001a\u000202\u001a\u0014\u0010x\u001a\u00020\u0003*\u0004\u0018\u00010v2\u0006\u0010w\u001a\u00020\u0003\u001a\u0015\u0010z\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010y¢\u0006\u0004\bz\u0010{\u001a\u0015\u0010|\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u0003¢\u0006\u0004\b|\u0010}\u001a\u0015\u0010~\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\r¢\u0006\u0004\b~\u0010\u001a\u0015\u0010\u0001\u001a\u00020\u0001*\u00030\u00012\u0007\u0010\u0001\u001a\u00020\r\u001a\f\u0010\u0001\u001a\u00020\u0003*\u00030\u0001\u001a\f\u0010\u0001\u001a\u00020\u000f*\u00030\u0001\"\u0015\u0010\u0001\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b~\u0010#\"\u0015\u0010\u0001\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\bz\u0010#\"\u0016\u0010\u0001\u001a\u00020\u00038\u0002XT¢\u0006\u0007\n\u0005\b|\u0010\u0001¨\u0006\u0001"}, d2 = {"Landroid/app/Activity;", "Lkotlin/d1;", "w", "", "packageName", "x", "f0", "Landroid/widget/EditText;", "editText", "y", "Landroidx/fragment/app/Fragment;", "z", "Landroidx/appcompat/widget/Toolbar;", "", "menuId", "", "loading", "b0", "Landroid/view/MenuItem;", "a0", "enable", "Z", "Landroid/content/Context;", "r", "p", "j", "Lmb/d;", "context", "u", "P", "Lcom/tplink/tpm5/component/account/login/bean/RegionCode;", "l", "m", "Q", "L", "I", "H", "F", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/AccountRegionBean;", "E", "G", "D", "regionCode", "K", "J", "M", "v", "mac", "ip", "C", "Lcom/tplink/design/list/TPListItemView;", "startTintResId", "endTintResId", "n0", "(Lcom/tplink/design/list/TPListItemView;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lcom/tplink/design/list/TPSingleLineItemView;", "id", "e0", "Lcom/tplink/design/text/TPTextField;", "g", "Lcom/tplink/design/text/TPInnerErrorTextField;", "f", "W", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "o", "n", "Landroidx/recyclerview/widget/RecyclerView$a0;", "currentPosition", "count", "firstPosition", "X", "U", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/bo/AutomationTaskBean;", "d", "name", "e", "o0", "S", "O", "B", "Landroid/view/View;", "rootView", "d0", "c0", "Landroid/view/ViewGroup;", "viewGroup", "i", "s", "isVisible", "g0", "fileName", "Lorg/libpag/PAGFile;", "R", "t", "N", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "filter", "T", "q", "Lcom/tplink/tpm5/component/network/client/repository/bo/LinkedDeviceBean;", "Lcom/tplink/design/list/e;", "holder", "m0", "Lcom/tplink/design/list/TPTwoLineItemView;", "itemView", "l0", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "i0", "linkIconRes", "linkTextRes", "k0", "(Lcom/tplink/design/list/e;Ljava/lang/Integer;Ljava/lang/Integer;)V", "j0", "(Lcom/tplink/design/list/TPTwoLineItemView;Ljava/lang/Integer;Ljava/lang/Integer;)V", "iconRes", "h0", "Lcom/tplink/tpm5/component/antivirus/tm/repository/bo/result/CategoryOrRuleListResult;", "categoryOrRuleId", "k", "Landroid/text/Editable;", "b", "(Landroid/text/Editable;)Ljava/lang/Integer;", "c", "(Ljava/lang/String;)Ljava/lang/Integer;", "a", "(Ljava/lang/Integer;)Ljava/lang/String;", "Landroidx/appcompat/app/c;", "whichButton", "p0", "Lcom/tplink/libtpnetwork/mesh/context/c;", "h", "A", "MOBILE_TYPE_MAX_LENGTH", "TERM_NAME_MAX_LENGTH", "Ljava/lang/String;", "TIME_STAMP", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class ExtensionsKt {

    /* renamed from: a  reason: collision with root package name */
    private static final int f79436a = 32;

    /* renamed from: b  reason: collision with root package name */
    private static final int f79437b = 128;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f79438c = "^(\\d{13})$";

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/util/extensions/ExtensionsKt$a", "Landroid/view/ActionMode$Callback;", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "Lkotlin/d1;", "onDestroyActionMode", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ActionMode.Callback {
        a() {
        }

        public boolean onActionItemClicked(@Nullable ActionMode actionMode, @Nullable MenuItem menuItem) {
            return false;
        }

        public boolean onCreateActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            return true;
        }

        public void onDestroyActionMode(@Nullable ActionMode actionMode) {
        }

        public boolean onPrepareActionMode(@Nullable ActionMode actionMode, @Nullable Menu menu) {
            if (!(menu == null || menu.findItem(16908320) == null)) {
                menu.removeItem(16908320);
            }
            if (!(menu == null || menu.findItem(16908321) == null)) {
                menu.removeItem(16908321);
            }
            if (!(menu == null || menu.findItem(16908323) == null)) {
                menu.removeItem(16908323);
            }
            if (!(menu == null || menu.findItem(16908330) == null)) {
                menu.removeItem(16908330);
            }
            if (menu == null || menu.findItem(16908341) == null) {
                return true;
            }
            menu.removeItem(16908341);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0017¨\u0006\u0004"}, d2 = {"com/tplink/tpm5/util/extensions/ExtensionsKt$b", "Ljava/lang/Runnable;", "Lkotlin/d1;", "run", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f79439a;

        b(View view) {
            this.f79439a = view;
        }

        @SuppressLint({"RestrictedApi"})
        public void run() {
            TextView i10 = c0.i((Toolbar) this.f79439a);
            if (i10 != null) {
                i10.setFocusable(true);
                i10.setFocusableInTouchMode(true);
                g.g(i10).m(true);
            }
            ImageButton e10 = c0.e((Toolbar) this.f79439a);
            if (e10 != null) {
                e10.requestFocus();
                e10.sendAccessibilityEvent(8);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/tpm5/util/extensions/ExtensionsKt$c", "Ljava/lang/Runnable;", "Lkotlin/d1;", "run", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f79440a;

        c(View view) {
            this.f79440a = view;
        }

        public void run() {
            this.f79440a.setFocusable(true);
            this.f79440a.setFocusableInTouchMode(true);
            View view = this.f79440a;
            f0.o(view, "textViewToolBar");
            g.g(view).m(true);
        }
    }

    public static final boolean A(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "<this>");
        String countryCode = cVar.g().d().getCountryCode();
        f0.o(countryCode, "getAccountContext().account.countryCode");
        return (f0.g(RegionCode.GB.getRegionCode(), countryCode) || f0.g(RegionCode.US.getRegionCode(), countryCode) || f0.g(RegionCode.HK.getRegionCode(), countryCode)) && cVar.h1() && cVar.T2();
    }

    public static final boolean B(@Nullable Context context) {
        float f10;
        float f11;
        if (((WindowManager) (context != null ? context.getSystemService("window") : null)) != null) {
            int g10 = com.tplink.libtputility.platform.a.g(context);
            int f12 = com.tplink.libtputility.platform.a.f(context);
            if (g10 < f12) {
                f11 = (float) g10;
                f10 = (float) f12;
            } else {
                float f13 = (float) g10;
                f11 = (float) f12;
                f10 = f13;
            }
            if (f10 / f11 >= 1.97f) {
                return true;
            }
        }
        return false;
    }

    public static final boolean C(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        f0.p(context, "<this>");
        f0.p(str, "mac");
        com.tplink.apps.network.manager.context.a U2 = ((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(AppCloudNetworkService.o(), MeshNetworkManager.class)).U2();
        boolean z10 = U2 != null && (U2.N() || U2.O());
        if (!e.w(str)) {
            return z10 && f0.g(str2, v(context));
        }
        return true;
    }

    public static final boolean D(@Nullable d dVar, @NotNull Context context) {
        f0.p(context, "context");
        return K(dVar, context, RegionCode.BR);
    }

    public static final boolean E(@Nullable AccountRegionBean accountRegionBean) {
        String str;
        String str2;
        boolean z10 = false;
        if (accountRegionBean == null) {
            return false;
        }
        String account = accountRegionBean.getAccount();
        if (account == null || account.length() == 0) {
            z10 = true;
        }
        if (z10) {
            str2 = RegionCode.DE.getRegionCode();
            str = accountRegionBean.getPhone();
        } else {
            str2 = RegionCode.DE.getRegionCode();
            str = accountRegionBean.getAccount();
        }
        return f0.g(str2, str);
    }

    public static final boolean F(@Nullable d dVar, @NotNull Context context) {
        f0.p(context, "context");
        return K(dVar, context, RegionCode.DE);
    }

    public static final boolean G(@Nullable AccountRegionBean accountRegionBean) {
        if (accountRegionBean == null || accountRegionBean.getDevice() == null) {
            return false;
        }
        return f0.g(RegionCode.JP.getRegionCode(), accountRegionBean.getDevice());
    }

    public static final boolean H(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        RegionCode l10 = l(context);
        return f0.g(RegionCode.SG.getRegionCode(), l10 == null ? Locale.getDefault().getCountry() : l10.getRegionCode());
    }

    public static final boolean I(@Nullable d dVar, @NotNull Context context) {
        f0.p(context, "context");
        return (dVar == null || dVar.d() == null || dVar.d().getCountryCode() == null) ? H(context) : f0.g(RegionCode.SG.getRegionCode(), dVar.d().getCountryCode());
    }

    public static final boolean J(@Nullable Context context, @NotNull RegionCode regionCode) {
        f0.p(regionCode, "regionCode");
        if (context == null) {
            return false;
        }
        RegionCode l10 = l(context);
        return f0.g(regionCode.getRegionCode(), l10 == null ? Locale.getDefault().getCountry() : l10.getRegionCode());
    }

    public static final boolean K(@Nullable d dVar, @NotNull Context context, @NotNull RegionCode regionCode) {
        f0.p(context, "context");
        f0.p(regionCode, "regionCode");
        return (dVar == null || dVar.d() == null || dVar.d().getCountryCode() == null) ? J(context, regionCode) : f0.g(regionCode.getRegionCode(), dVar.d().getCountryCode());
    }

    public static final boolean L(@Nullable d dVar) {
        if (dVar == null || dVar.d() == null || dVar.d().getCountryCode() == null) {
            return false;
        }
        return f0.g(RegionCode.US.getRegionCode(), dVar.d().getCountryCode());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0018, code lost:
        r2 = r2.d();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean M(@org.jetbrains.annotations.Nullable mb.d r2) {
        /*
            com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO r0 = com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO.A()
            com.tplink.tpm5.component.account.login.bean.RegionCode r1 = com.tplink.tpm5.component.account.login.bean.RegionCode.US
            java.lang.String r1 = r1.getRegionCode()
            java.util.List r1 = kotlin.collections.u.l(r1)
            com.tplink.nbu.bean.routerserver.afc.AfcCountryBean r0 = r0.h(r1)
            java.util.List r0 = r0.getSupportCountries()
            if (r2 == 0) goto L_0x0023
            com.tplink.cloud.context.TCAccountBean r2 = r2.d()
            if (r2 == 0) goto L_0x0023
            java.lang.String r2 = r2.getCountryCode()
            goto L_0x0024
        L_0x0023:
            r2 = 0
        L_0x0024:
            boolean r2 = r0.contains(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.ExtensionsKt.M(mb.d):boolean");
    }

    public static final boolean N(@NotNull Context context) {
        f0.p(context, "<this>");
        return t(context) == 32;
    }

    public static final boolean O(@NotNull Context context) {
        f0.p(context, "context");
        boolean z10 = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        String property = System.getProperty("ro.build.characteristics", "default");
        Object systemService = context.getSystemService("window");
        f0.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return z10 || (property != null && u.K1(property, "tablet", true)) || Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 7.0d;
    }

    public static final boolean P(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("power") : null;
        f0.n(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode();
    }

    public static final boolean Q(@Nullable Context context) {
        RegionCode l10;
        if (context == null || (l10 = l(context)) == null) {
            return true;
        }
        return l10.isEu();
    }

    @NotNull
    public static final PAGFile R(@NotNull Context context, @NotNull String str) {
        String str2;
        PAGFile pAGFile;
        f0.p(context, "context");
        f0.p(str, "fileName");
        AssetManager assets = context.getResources().getAssets();
        int i10 = context.getResources().getConfiguration().uiMode;
        int r32 = StringsKt__StringsKt.r3(str, com.tplink.tpm5.component.more.wan.b.K, 0, false, 6, (Object) null);
        if ((i10 & 48) != 32 || r32 == -1) {
            pAGFile = PAGFile.Load(assets, str);
            str2 = "{\n        PAGFile.Load(a…rtManger, fileName)\n    }";
        } else {
            pAGFile = PAGFile.Load(assets, StringsKt__StringsKt.I4(str, r32, r32 + 1, "-night/").toString());
            if (pAGFile == null) {
                pAGFile = PAGFile.Load(assets, str);
            }
            str2 = "{\n        val nightFileN…rtManger, fileName)\n    }";
        }
        f0.o(pAGFile, str2);
        return pAGFile;
    }

    public static final void S() {
    }

    public static final void T(@NotNull Context context, @NotNull BroadcastReceiver broadcastReceiver, @NotNull IntentFilter intentFilter) {
        f0.p(context, "<this>");
        f0.p(broadcastReceiver, "receiver");
        f0.p(intentFilter, "filter");
        if (Build.VERSION.SDK_INT >= 33) {
            Intent unused = context.registerReceiver(broadcastReceiver, intentFilter, 2);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public static final void U(@NotNull RecyclerView.a0 a0Var, int i10, int i11, int i12) {
        int i13;
        View view;
        f0.p(a0Var, "<this>");
        if (i10 == i12 && i10 == i11 - 1) {
            view = a0Var.f13134a;
            i13 = R.drawable.mp_shape_card_background_both_corner;
        } else if (i10 == i12) {
            view = a0Var.f13134a;
            i13 = R.drawable.mp_shape_card_background_top_corner;
        } else {
            int i14 = i11 - 1;
            view = a0Var.f13134a;
            i13 = i10 == i14 ? R.drawable.mp_shape_card_background_bottom_corner : R.drawable.mp_shape_card_background_no_corner;
        }
        view.setBackgroundResource(i13);
    }

    public static /* synthetic */ void V(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        U(a0Var, i10, i11, i12);
    }

    public static final void W(@NotNull EditText editText) {
        f0.p(editText, "<this>");
        editText.setCustomSelectionActionModeCallback(new a());
    }

    public static final void X(@NotNull RecyclerView.a0 a0Var, int i10, int i11, int i12) {
        f0.p(a0Var, "<this>");
        U(a0Var, i10, i11, i12);
        a0Var.f13134a.getBackground().setTint(ContextCompat.getColor(a0Var.f13134a.getContext(), R.color.tpds_color_bottom_sheet_card_background));
    }

    public static /* synthetic */ void Y(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        X(a0Var, i10, i11, i12);
    }

    public static final void Z(@Nullable MenuItem menuItem, boolean z10) {
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    @Nullable
    public static final String a(@Nullable Integer num) {
        if (num != null) {
            return num.toString();
        }
        return null;
    }

    public static final void a0(@Nullable MenuItem menuItem, boolean z10) {
        if (menuItem != null) {
            if (z10) {
                menuItem.setActionView(R.layout.tpds_menu_action_view_toolbar_loading);
            } else {
                menuItem.setActionView((View) null);
            }
        }
    }

    @Nullable
    public static final Integer b(@Nullable Editable editable) {
        return c(editable != null ? editable.toString() : null);
    }

    public static final void b0(@NotNull Toolbar toolbar, @IdRes int i10, boolean z10) {
        f0.p(toolbar, "<this>");
        a0(toolbar.getMenu().findItem(i10), z10);
    }

    @Nullable
    public static final Integer c(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static final void c0(@NotNull View view) {
        f0.p(view, "rootView");
        View s10 = s((ViewGroup) view);
        Toolbar toolbar = s10 instanceof Toolbar ? (Toolbar) s10 : null;
        if (toolbar != null) {
            toolbar.post(new b(s10));
        }
    }

    public static final boolean d(@NotNull AutomationTaskBean automationTaskBean) {
        f0.p(automationTaskBean, "<this>");
        String task_name = automationTaskBean.getTask_name();
        f0.o(task_name, "this.task_name");
        if (!e(task_name)) {
            return false;
        }
        List<AutomationTriggerBean> trigger_list = automationTaskBean.getTrigger_list();
        f0.o(trigger_list, "this.trigger_list");
        return !(trigger_list.isEmpty() ^ true) && fk.b.a(automationTaskBean.getTask_mode()) == 3 && automationTaskBean.getAction_list().size() == 1 && automationTaskBean.getAction_list().get(0).getIot_client_list().size() == 1;
    }

    public static final void d0(@NotNull View view) {
        f0.p(view, "rootView");
        View findViewById = view.findViewById(R.id.appbar);
        if (findViewById == null && (view instanceof ViewGroup)) {
            findViewById = i((ViewGroup) view);
        }
        if (findViewById instanceof AppBarLayout) {
            c0(findViewById);
            return;
        }
        View findViewById2 = view.findViewById(R.id.toolbar_title);
        if (findViewById2 instanceof TextView) {
            findViewById2.post(new c(findViewById2));
        } else {
            c0(view);
        }
    }

    private static final boolean e(String str) {
        return Pattern.compile(f79438c).matcher(str).matches();
    }

    public static final void e0(@NotNull TPSingleLineItemView tPSingleLineItemView, @DimenRes int i10) {
        f0.p(tPSingleLineItemView, "<this>");
        ViewGroup.LayoutParams layoutParams = tPSingleLineItemView.getItemViewHelper().o().getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.b) layoutParams).setMarginStart(tPSingleLineItemView.getResources().getDimensionPixelOffset(i10));
    }

    public static final void f(@NotNull TPInnerErrorTextField tPInnerErrorTextField) {
        f0.p(tPInnerErrorTextField, "<this>");
        EditText editText = tPInnerErrorTextField.getEditText();
        if (editText != null) {
            com.tplink.apps.extensions.inputmethod.a.f(editText);
        }
    }

    public static final void f0(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        activity.getWindow().getDecorView().setFitsSystemWindows(true);
        activity.getWindow().getDecorView().setSystemUiVisibility(1284);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(attributes);
        }
    }

    public static final void g(@NotNull TPTextField tPTextField) {
        f0.p(tPTextField, "<this>");
        EditText editText = tPTextField.getEditText();
        if (editText != null) {
            com.tplink.apps.extensions.inputmethod.a.f(editText);
        }
    }

    public static final void g0(@NotNull RecyclerView.a0 a0Var, boolean z10) {
        int i10;
        f0.p(a0Var, "<this>");
        ViewGroup.LayoutParams layoutParams = a0Var.f13134a.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.m mVar = (RecyclerView.m) layoutParams;
        if (z10) {
            mVar.height = -2;
            i10 = -1;
        } else {
            i10 = 0;
            mVar.height = 0;
        }
        mVar.width = i10;
        a0Var.f13134a.setLayoutParams(mVar);
    }

    @NotNull
    public static final String h(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "<this>");
        String countryCode = cVar.f44350a.d().getCountryCode();
        f0.o(countryCode, "this.accountContext.account.countryCode");
        return f0.g(RegionCode.GB.getRegionCode(), countryCode) ? id.a.f67012i : f0.g(RegionCode.HK.getRegionCode(), countryCode) ? id.a.f67013j : f0.g(RegionCode.US.getRegionCode(), countryCode) ? id.a.f67014k : "";
    }

    public static final void h0(@Nullable ClientSampleModel clientSampleModel, int i10, @NotNull TPListItemView tPListItemView) {
        f0.p(tPListItemView, "itemView");
        tPListItemView.setStartIcon(i10);
        if ((clientSampleModel != null ? clientSampleModel.J() : null) != null) {
            Context context = tPListItemView.getContext();
            Integer J = clientSampleModel.J();
            f0.m(J);
            tPListItemView.setStartIcon((Drawable) new tb.a(tPListItemView.getStartIcon().getDrawable(), e.a.b(context, J.intValue()), com.tplink.libtputility.platform.a.b(tPListItemView.getContext(), 24.0f)));
        }
    }

    @Nullable
    public static final View i(@NotNull ViewGroup viewGroup) {
        f0.p(viewGroup, "viewGroup");
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (viewGroup.getChildAt(i10) instanceof AppBarLayout) {
                return viewGroup.getChildAt(i10);
            }
            if (viewGroup.getChildAt(i10) instanceof ViewGroup) {
                View childAt = viewGroup.getChildAt(i10);
                f0.n(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                View i11 = i((ViewGroup) childAt);
                if (i11 != null) {
                    return i11;
                }
            }
        }
        return null;
    }

    public static final void i0(@Nullable ClientSampleModel clientSampleModel, @NotNull com.tplink.design.list.e eVar) {
        f0.p(eVar, "holder");
        eVar.T().getTag().setVisibility(8);
        eVar.T().getEndIcon().setVisibility(8);
        eVar.T().setTagText((String) null);
        if (clientSampleModel != null) {
            k0(eVar, clientSampleModel.L(), clientSampleModel.Q());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String j() {
        /*
            r0 = 32
            android.bluetooth.BluetoothAdapter r1 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()     // Catch:{ Exception -> 0x003e }
            java.lang.String r1 = r1.getName()     // Catch:{ Exception -> 0x003e }
            if (r1 != 0) goto L_0x0023
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r1.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r2 = android.os.Build.MANUFACTURER     // Catch:{ Exception -> 0x003e }
            r1.append(r2)     // Catch:{ Exception -> 0x003e }
            r1.append(r0)     // Catch:{ Exception -> 0x003e }
            java.lang.String r2 = android.os.Build.MODEL     // Catch:{ Exception -> 0x003e }
            r1.append(r2)     // Catch:{ Exception -> 0x003e }
        L_0x001e:
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x003e }
            goto L_0x005d
        L_0x0023:
            java.lang.String r2 = ""
            boolean r2 = kotlin.jvm.internal.f0.g(r1, r2)     // Catch:{ Exception -> 0x003e }
            if (r2 == 0) goto L_0x005d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r1.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r2 = android.os.Build.MANUFACTURER     // Catch:{ Exception -> 0x003e }
            r1.append(r2)     // Catch:{ Exception -> 0x003e }
            r1.append(r0)     // Catch:{ Exception -> 0x003e }
            java.lang.String r2 = android.os.Build.MODEL     // Catch:{ Exception -> 0x003e }
            r1.append(r2)     // Catch:{ Exception -> 0x003e }
            goto L_0x001e
        L_0x003e:
            r1 = move-exception
            r1.printStackTrace()
            java.lang.String r1 = "-----------------failed to get BT Device Name-----------------"
            td.a.c(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = android.os.Build.MANUFACTURER
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = android.os.Build.MODEL
            r1.append(r0)
            java.lang.String r1 = r1.toString()
        L_0x005d:
            int r0 = r1.length()
            r2 = 128(0x80, float:1.794E-43)
            if (r0 > r2) goto L_0x0066
            goto L_0x0070
        L_0x0066:
            r0 = 0
            java.lang.String r1 = r1.substring(r0, r2)
            java.lang.String r0 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.f0.o(r1, r0)
        L_0x0070:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.ExtensionsKt.j():java.lang.String");
    }

    public static final void j0(@NotNull TPTwoLineItemView tPTwoLineItemView, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(tPTwoLineItemView, "<this>");
        if (num != null && num2 != null) {
            tPTwoLineItemView.getTag().setVisibility(0);
            tPTwoLineItemView.setTagText(num2.intValue());
            tPTwoLineItemView.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(num.intValue(), 0, 0, 0);
        } else if (num != null) {
            tPTwoLineItemView.getEndIcon().setVisibility(0);
            tPTwoLineItemView.getEndIcon().setImageResource(num.intValue());
        }
    }

    @NotNull
    public static final String k(@Nullable CategoryOrRuleListResult categoryOrRuleListResult, @NotNull String str) {
        f0.p(str, "categoryOrRuleId");
        String categoryOrRule = categoryOrRuleListResult != null ? categoryOrRuleListResult.getCategoryOrRule(str) : null;
        return categoryOrRule == null ? "" : categoryOrRule;
    }

    public static final void k0(@NotNull com.tplink.design.list.e eVar, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(eVar, "<this>");
        j0(eVar.T(), num, num2);
    }

    @Nullable
    public static final RegionCode l(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        RegionCode fromSymbol = RegionCode.fromSymbol(AppDataStoreDAO.A().W());
        return fromSymbol == null ? RegionCode.getRegion(context) : fromSymbol;
    }

    public static final void l0(@Nullable LinkedDeviceBean linkedDeviceBean, @NotNull TPTwoLineItemView tPTwoLineItemView) {
        f0.p(tPTwoLineItemView, "itemView");
        tPTwoLineItemView.getTag().setVisibility(8);
        tPTwoLineItemView.getEndIcon().setVisibility(8);
        tPTwoLineItemView.setTagText((String) null);
        if (linkedDeviceBean != null) {
            Pair<Integer, Integer> l10 = b.l(linkedDeviceBean);
            j0(tPTwoLineItemView, (Integer) l10.first, (Integer) l10.second);
        }
    }

    @NotNull
    public static final String m(@Nullable Context context) {
        RegionCode l10 = l(context);
        String regionCode = l10 != null ? l10.getRegionCode() : null;
        if (regionCode != null) {
            return regionCode;
        }
        String country = Locale.getDefault().getCountry();
        f0.o(country, "getDefault().country");
        return country;
    }

    public static final void m0(@Nullable LinkedDeviceBean linkedDeviceBean, @NotNull com.tplink.design.list.e eVar) {
        f0.p(eVar, "holder");
        l0(linkedDeviceBean, eVar.T());
    }

    @Nullable
    public static final String n(@NotNull IotClientBean iotClientBean) {
        f0.p(iotClientBean, "<this>");
        if (iotClientBean instanceof a5.a) {
            return ((a5.a) iotClientBean).getIp();
        }
        if (iotClientBean instanceof y4.a) {
            return ((y4.a) iotClientBean).getIp();
        }
        return null;
    }

    public static final void n0(@NotNull TPListItemView tPListItemView, @Nullable Integer num, @Nullable Integer num2) {
        f0.p(tPListItemView, "<this>");
        if (num != null) {
            tPListItemView.setStartIconTint(num.intValue());
            tPListItemView.setStartIconTintMode(PorterDuff.Mode.SRC_ATOP);
        }
        if (num2 != null) {
            tPListItemView.setEndIconTint(num2.intValue());
            tPListItemView.setEndIconTintMode(PorterDuff.Mode.SRC_ATOP);
        }
    }

    @Nullable
    public static final String o(@NotNull IotClientBean iotClientBean) {
        f0.p(iotClientBean, "<this>");
        if (iotClientBean instanceof a5.a) {
            return ((a5.a) iotClientBean).getMac();
        }
        if (iotClientBean instanceof com.tplink.apps.data.iot.client.model.base.hue.a) {
            return ((com.tplink.apps.data.iot.client.model.base.hue.a) iotClientBean).getMac();
        }
        if (iotClientBean instanceof y4.a) {
            return ((y4.a) iotClientBean).getMac();
        }
        return null;
    }

    public static final void o0() {
        Class<ValueAnimator> cls = ValueAnimator.class;
        try {
            Method method = cls.getMethod("setDurationScale", new Class[]{Float.TYPE});
            method.setAccessible(true);
            method.invoke((Object) null, new Object[]{Float.valueOf(1.0f)});
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            e10.printStackTrace();
        }
    }

    @Nullable
    public static final String p() {
        String str = Build.MODEL;
        if (str == null) {
            return "";
        }
        if (str.length() <= 32) {
            return str;
        }
        f0.o(str, "MODEL");
        String substring = str.substring(0, 32);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final void p0(@NotNull androidx.appcompat.app.c cVar, int i10) {
        f0.p(cVar, "<this>");
        Button button = (Button) cVar.findViewById(i10 != -3 ? i10 != -2 ? i10 != -1 ? 0 : 16908313 : 16908314 : 16908315);
        if (button != null) {
            button.setGravity(d0.f9815c);
            button.setMaxLines(3);
        }
    }

    @NotNull
    public static final String q(@NotNull Context context) {
        f0.p(context, "<this>");
        return b7.a.h(context);
    }

    @NotNull
    public static final String r(@NotNull Context context) {
        f0.p(context, "<this>");
        String U = AppDataStoreDAO.A().U();
        if (!TextUtils.isEmpty(U)) {
            f0.m(U);
            return U;
        }
        String i10 = PlatformUtils.i(context);
        if (TextUtils.isEmpty(i10)) {
            i10 = UUID.randomUUID().toString();
        }
        AppDataStoreDAO.A().I0(i10);
        f0.o(i10, "uuid");
        return i10;
    }

    @Nullable
    public static final View s(@NotNull ViewGroup viewGroup) {
        f0.p(viewGroup, "viewGroup");
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (viewGroup.getChildAt(i10) instanceof Toolbar) {
                return viewGroup.getChildAt(i10);
            }
            if (viewGroup.getChildAt(i10) instanceof ViewGroup) {
                View childAt = viewGroup.getChildAt(i10);
                f0.n(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                View s10 = s((ViewGroup) childAt);
                if (s10 != null) {
                    return s10;
                }
            }
        }
        return null;
    }

    public static final int t(@NotNull Context context) {
        f0.p(context, "<this>");
        return context.getResources().getConfiguration().uiMode & 48;
    }

    @NotNull
    public static final String u(@Nullable d dVar, @NotNull Context context) {
        f0.p(context, "context");
        if (dVar == null || dVar.d() == null || dVar.d().getCountryCode() == null) {
            return m(context);
        }
        String countryCode = dVar.d().getCountryCode();
        f0.o(countryCode, "this.account.countryCode");
        return countryCode;
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @Nullable
    public static final String v(@NotNull Context context) {
        f0.p(context, "<this>");
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        f0.n(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiInfo connectionInfo = ((WifiManager) systemService).getConnectionInfo();
        if (connectionInfo == null) {
            return null;
        }
        int ipAddress = connectionInfo.getIpAddress();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ipAddress & 255);
        sb2.append('.');
        sb2.append((ipAddress >> 8) & 255);
        sb2.append('.');
        sb2.append((ipAddress >> 16) & 255);
        sb2.append('.');
        sb2.append((ipAddress >> 24) & 255);
        return sb2.toString();
    }

    public static final void w(@Nullable Activity activity) {
        if (activity != null) {
            try {
                com.tplink.libtputility.platform.a.k(activity);
            } catch (Exception unused) {
                TPToast.f46872l.f(activity, ExtensionsKt$gotoGooglePlayDetail$1.f79441a);
            }
        }
    }

    public static final void x(@Nullable Activity activity, @NotNull String str) {
        f0.p(str, "packageName");
        if (activity != null) {
            try {
                com.tplink.libtputility.platform.a.l(activity, str);
            } catch (Exception unused) {
                TPToast.f46872l.f(activity, ExtensionsKt$gotoGooglePlayDetail$2.f79442a);
            }
        }
    }

    public static final void y(@NotNull Activity activity, @NotNull EditText editText) {
        f0.p(activity, "<this>");
        f0.p(editText, "editText");
        Object systemService = activity.getSystemService("input_method");
        f0.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r1 = r1.requireActivity();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void z(@org.jetbrains.annotations.Nullable androidx.fragment.app.Fragment r1, @org.jetbrains.annotations.NotNull android.widget.EditText r2) {
        /*
            java.lang.String r0 = "editText"
            kotlin.jvm.internal.f0.p(r2, r0)
            if (r1 == 0) goto L_0x0014
            androidx.fragment.app.FragmentActivity r1 = r1.requireActivity()
            if (r1 == 0) goto L_0x0014
            java.lang.String r0 = "input_method"
            java.lang.Object r1 = r1.getSystemService(r0)
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            java.lang.String r0 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.f0.n(r1, r0)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            android.os.IBinder r2 = r2.getWindowToken()
            r0 = 0
            r1.hideSoftInputFromWindow(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.util.extensions.ExtensionsKt.z(androidx.fragment.app.Fragment, android.widget.EditText):void");
    }
}
