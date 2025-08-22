package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import android.content.Context;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.FeatureInfo;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo;
import com.tplink.apps.data.ecomode.advanced.model.b;
import com.tplink.apps.data.ecomode.advanced.model.c;
import com.tplink.apps.data.ecomode.advanced.model.d;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.analysis.EcoModeAdvancedAnalysisBean;
import com.tplink.apps.feature.ecomode.analysis.EcoModeAnalysis;
import com.tplink.apps.feature.ecomode.analysis.EcoModeEntryAnalysisBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.g;
import io.reactivex.z;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.d1;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.reflect.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u0018\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b^\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003B\u001f\b\u0007\u0012\b\u0010\u0003\u001a\u00030\u0003\u0012\b\u0010í\u0001\u001a\u00030ê\u0001¢\u0006\u0006\b\u0003\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\"\u0010\u0018\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002JC\u0010\u001d\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ$\u0010 \u001a\u00020\u0013*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001f\u0018\u00010\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0003H\u0002J \u0010(\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'2\u0006\u0010$\u001a\u00020#H\u0002J\u0018\u0010+\u001a\u00020*2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002J\u001e\u0010-\u001a\u00020*2\u0014\u0010,\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0015H\u0002J\u0018\u0010.\u001a\u00020*2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002J\u001e\u0010/\u001a\u00020*2\u0014\u0010,\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0015H\u0002J\u001a\u00103\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0003H\u0002J \u00106\u001a\u00020*2\u0006\u00102\u001a\u00020\u00032\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rH\u0002J2\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*092\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010$\u001a\u00020\bH\u0002J\u0010\u0010<\u001a\u00020*2\u0006\u0010;\u001a\u00020\u0003H\u0002J \u0010?\u001a\u00020*2\u0006\u0010=\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010>\u001a\u00020\bH\u0002J \u0010@\u001a\u00020*2\u0006\u0010=\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010$\u001a\u00020\bH\u0002J \u0010C\u001a\u00020*2\u0006\u0010A\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010B\u001a\u00020*H\u0002J \u0010D\u001a\u00020*2\u0006\u0010A\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010B\u001a\u00020*H\u0002J \u0010E\u001a\u00020*2\u0006\u0010A\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010B\u001a\u00020*H\u0002J.\u0010I\u001a\u00020*\"\u0004\b\u0000\u0010F2\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00152\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015H\u0002J(\u0010K\u001a\u0012\u0012\u0004\u0012\u00020*0%j\b\u0012\u0004\u0012\u00020*`'2\u0006\u0010J\u001a\u00020\r2\u0006\u0010$\u001a\u00020\bH\u0002J!\u0010L\u001a\u00020*2\u0006\u0010J\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bL\u0010MJ \u0010N\u001a\u00020*2\u0006\u0010=\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010>\u001a\u00020\bH\u0002J2\u0010O\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*092\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010$\u001a\u00020\bH\u0002J2\u0010S\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*092\u0006\u0010P\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\r2\u0006\u0010R\u001a\u00020*H\u0002J2\u0010T\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*092\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010$\u001a\u00020\bH\u0002J0\u0010W\u001a\u00020\r2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020*0%j\b\u0012\u0004\u0012\u00020*`'2\u0006\u0010U\u001a\u00020\r2\u0006\u0010V\u001a\u00020*H\u0002J(\u0010X\u001a\u00020\r2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020*0%j\b\u0012\u0004\u0012\u00020*`'2\u0006\u0010U\u001a\u00020\rH\u0002J2\u0010Z\u001a\u00020\u00112\u0006\u00104\u001a\u00020\r2\u0018\u0010Y\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*092\u0006\u00101\u001a\u000200H\u0002J\u0018\u0010\\\u001a\u00020*2\u0006\u00104\u001a\u00020\r2\u0006\u0010[\u001a\u00020\rH\u0002J\n\u0010]\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010`\u001a\u0004\u0018\u00010\u00112\u0006\u0010_\u001a\u00020^H\u0002J\u0018\u0010b\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\u0006\u0010a\u001a\u00020\rH\u0002J(\u0010c\u001a\u0012\u0012\u0004\u0012\u00020*0%j\b\u0012\u0004\u0012\u00020*`'2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002J&\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110d2\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0003H\u0002JR\u0010f\u001a4\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*09\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*09\u0018\u00010d2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010$\u001a\u00020\bH\u0002Jj\u0010m\u001a4\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*09\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*09\u0018\u00010d2\u0006\u0010g\u001a\u00020\r2\u0006\u0010h\u001a\u00020\r2\u0006\u0010i\u001a\u00020*2\u0006\u0010j\u001a\u00020\r2\u0006\u0010k\u001a\u00020\r2\u0006\u0010l\u001a\u00020*H\u0002J\u001c\u0010q\u001a\u00020*2\b\u0010o\u001a\u0004\u0018\u00010n2\b\u0010p\u001a\u0004\u0018\u00010nH\u0002J\u0016\u0010s\u001a\u00020\u00062\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u001e\u0010u\u001a\u00020\u00062\u0006\u0010t\u001a\u00020\r2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J!\u0010w\u001a\u00020\u00112\b\u0010v\u001a\u0004\u0018\u00010\r2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bw\u0010xJ\u0010\u0010y\u001a\u00020\u00112\u0006\u00101\u001a\u000200H\u0002J\u0010\u0010z\u001a\u00020\u00112\u0006\u00101\u001a\u000200H\u0002J\b\u0010{\u001a\u00020\u0006H\u0002J\u0018\u0010}\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020|\u0018\u00010\u0015H\u0002J\u0016\u0010\u001a\u00020\u00062\f\u0010~\u001a\b\u0012\u0004\u0012\u00020|0\u001fH\u0002J\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0007\u0010\u0001\u001a\u00020*J\u0007\u0010\u0001\u001a\u00020*J\u0007\u0010\u0001\u001a\u00020\u0006J\u0012\u0010\u0001\u001a\u00020\u00062\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u0001\u001a\u00020\u00062\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u0001\u001a\u0004\u0018\u00010|2\u0007\u0010\u0001\u001a\u00020\u0011J\u0007\u0010\u0001\u001a\u00020\u0006J\u0007\u0010\u0001\u001a\u00020*J\u0007\u0010\u0001\u001a\u00020\u0006J\u0007\u0010\u0001\u001a\u00020\u0006J\u0012\u0010\u0001\u001a\u00020\u00062\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0019\u0010\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020nJ\u0019\u0010\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020nJ\u0007\u0010\u0001\u001a\u00020\u0006J\u0007\u0010\u0001\u001a\u00020\u0006J\u0007\u0010\u0001\u001a\u00020\u0006J\u0007\u0010\u0001\u001a\u00020\u0006J\u0012\u0010\u0001\u001a\u00020\u00062\t\u0010\u0001\u001a\u0004\u0018\u00010\bJ\u0007\u0010\u0001\u001a\u00020*J\u0007\u0010\u0001\u001a\u00020*J\u0011\u0010\u0001\u001a\u00020*2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0011\u0010\u0001\u001a\u00020*2\b\u00102\u001a\u0004\u0018\u00010\u0003J\u0011\u0010\u0001\u001a\u00020*2\b\u0010;\u001a\u0004\u0018\u00010\u0003J\u001a\u0010\u0001\u001a\u00020*2\u0007\u0010\u0001\u001a\u00020*2\b\u0010;\u001a\u0004\u0018\u00010\u0003J\u0007\u0010 \u0001\u001a\u00020*J\u0012\u0010¡\u0001\u001a\u00020*2\t\u0010\u0001\u001a\u0004\u0018\u00010nJ\u0011\u0010¢\u0001\u001a\u00020*2\b\u0010\t\u001a\u0004\u0018\u00010\u0011J\u0014\u0010¤\u0001\u001a\u00020\u00062\u000b\b\u0002\u0010£\u0001\u001a\u0004\u0018\u00010\u0011J\u001a\u0010¥\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u001a\u0010¦\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u001a\u0010§\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u001a\u0010¨\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u001a\u0010©\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u000f\u0010ª\u0001\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0003J\u0012\u0010«\u0001\u001a\u00020\r2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0007\u0010¬\u0001\u001a\u00020\rJ\u0012\u0010­\u0001\u001a\u00020\r2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0012\u0010®\u0001\u001a\u00020\r2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0012\u0010¯\u0001\u001a\u00020\r2\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u0012\u0010±\u0001\u001a\u00020\r2\t\u0010°\u0001\u001a\u0004\u0018\u00010\u0011J\u0007\u0010²\u0001\u001a\u00020\rJ\u0007\u0010³\u0001\u001a\u00020\rJ\u0010\u0010´\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020nJ\u0010\u0010¶\u0001\u001a\u00020*2\u0007\u0010r\u001a\u00030µ\u0001J\u001e\u0010¸\u0001\u001a\u00020\u00062\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0007\u0010·\u0001\u001a\u00020\u0019J\u0011\u0010¹\u0001\u001a\u00030µ\u00012\u0007\u0010r\u001a\u00030µ\u0001J\u0007\u0010º\u0001\u001a\u00020\u0006J\u0010\u0010¼\u0001\u001a\u00020*2\u0007\u0010»\u0001\u001a\u00020\rJ\u0007\u0010½\u0001\u001a\u00020*J\u001a\u0010¿\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\t\u0010¾\u0001\u001a\u0004\u0018\u00010\u0011J\u0010\u0010À\u0001\u001a\u00020\u00062\u0007\u0010£\u0001\u001a\u00020\u0011J\u0010\u0010Á\u0001\u001a\u00020\u00062\u0007\u0010£\u0001\u001a\u00020\u0011J\u0010\u0010Ã\u0001\u001a\u00020\r2\u0007\u0010Â\u0001\u001a\u00020^J-\u0010Å\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\b\u0010;\u001a\u0004\u0018\u00010\u00032\t\u0010Ä\u0001\u001a\u0004\u0018\u00010\r¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001a\u0010Ç\u0001\u001a\u00020\u00112\b\u0010v\u001a\u0004\u0018\u00010\r¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0010\u0010Ê\u0001\u001a\u00020\u00062\u0007\u0010É\u0001\u001a\u00020\rJ\u0018\u0010Ë\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\u0007\u0010É\u0001\u001a\u00020\rJ\"\u0010Ì\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\u0007\u0010É\u0001\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010\u0003J\u001a\u0010Í\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\t\u0010\u0001\u001a\u0004\u0018\u00010\u0011J\u000f\u0010Î\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u000200J\u000f\u0010Ï\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u000200J\u000f\u0010Ð\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u000200J\u000f\u0010Ñ\u0001\u001a\u00020\u00112\u0006\u00101\u001a\u000200J\u0007\u0010Ò\u0001\u001a\u00020*J\u0010\u0010Ô\u0001\u001a\u00020\u00062\u0007\u0010Ó\u0001\u001a\u00020*J\u001a\u0010Õ\u0001\u001a\u00020\u00062\t\u0010\u0001\u001a\u0004\u0018\u00010\u00112\u0006\u00101\u001a\u000200J\u0007\u0010Ö\u0001\u001a\u00020\u0006J\u0007\u0010×\u0001\u001a\u00020\u0006J\u0007\u0010Ø\u0001\u001a\u00020\u0006J\u0010\u0010Ù\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0012\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00112\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010Û\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010Ü\u0001\u001a\u00020*2\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010Ý\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010Þ\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010ß\u0001\u001a\u00020*2\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010à\u0001\u001a\u00020*2\u0007\u0010\u0001\u001a\u00020\u0011J\u0007\u0010á\u0001\u001a\u00020\u0006J\u0010\u0010â\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010ã\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010ä\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0010\u0010å\u0001\u001a\u00020\u00062\u0007\u0010\u0001\u001a\u00020\u0011J\u0007\u0010æ\u0001\u001a\u00020\u0006J\u0007\u0010ç\u0001\u001a\u00020*J\u0007\u0010è\u0001\u001a\u00020*J\t\u0010é\u0001\u001a\u00020\u0006H\u0014R\u0018\u0010í\u0001\u001a\u00030ê\u00018\u0002X\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R'\u0010ó\u0001\u001a\t\u0012\u0004\u0012\u00020*0î\u00018FX\u0002¢\u0006\u0010\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001R\"\u0010ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u00030ô\u00018\u0006¢\u0006\u000f\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0005\bG\u0010÷\u0001R'\u0010û\u0001\u001a\t\u0012\u0004\u0012\u00020*0î\u00018FX\u0002¢\u0006\u0010\n\u0006\bù\u0001\u0010ð\u0001\u001a\u0006\bú\u0001\u0010ò\u0001R#\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020*0ü\u00018\u0006¢\u0006\u0010\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0002R/\u0010\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010\u001f0ô\u00018FX\u0002¢\u0006\u0010\n\u0006\b\u0002\u0010ð\u0001\u001a\u0006\b\u0002\u0010÷\u0001R$\u0010\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010*0\u00028\u0006¢\u0006\u000f\n\u0006\b\u0002\u0010\u0002\u001a\u0005\bH\u0010\u0002R%\u0010\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010*0\u00028\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R%\u0010\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010*0\u00028\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R#\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020*0î\u00018\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010ò\u0001R#\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020*0î\u00018\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010ò\u0001R#\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020*0\u00028\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R;\u0010\u0002\u001a!\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020|0\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020|0\u001f0d0ô\u00018\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010ö\u0001\u001a\u0006\b\u0002\u0010÷\u0001RL\u0010£\u0002\u001a2\u0012\u0004\u0012\u00020\u0011\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0î\u00010\u0002j\u0018\u0012\u0004\u0012\u00020\u0011\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0î\u0001`\u00028\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002R$\u0010§\u0002\u001a\n\u0012\u0005\u0012\u00030¤\u00020ô\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010ö\u0001\u001a\u0006\b¦\u0002\u0010÷\u0001R&\u0010«\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¨\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b©\u0002\u0010\u0002\u001a\u0006\bª\u0002\u0010\u0002R#\u0010®\u0002\u001a\t\u0012\u0004\u0012\u00020\r0î\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0002\u0010\u0002\u001a\u0006\b­\u0002\u0010ò\u0001R!\u0010³\u0002\u001a\u00030¯\u00028FX\u0002¢\u0006\u0010\n\u0006\b°\u0002\u0010ð\u0001\u001a\u0006\b±\u0002\u0010²\u0002R)\u0010º\u0002\u001a\u00020*8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b´\u0002\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010·\u0002\"\u0006\b¸\u0002\u0010¹\u0002R)\u0010¾\u0002\u001a\u00020*8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b»\u0002\u0010µ\u0002\u001a\u0006\b¼\u0002\u0010·\u0002\"\u0006\b½\u0002\u0010¹\u0002R+\u0010Å\u0002\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b¿\u0002\u0010À\u0002\u001a\u0006\bÁ\u0002\u0010Â\u0002\"\u0006\bÃ\u0002\u0010Ä\u0002R)\u0010Ì\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÆ\u0002\u0010Ç\u0002\u001a\u0006\bÈ\u0002\u0010É\u0002\"\u0006\bÊ\u0002\u0010Ë\u0002R(\u0010>\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÍ\u0002\u0010Î\u0002\u001a\u0006\bÏ\u0002\u0010Ð\u0002\"\u0006\bÑ\u0002\u0010Ò\u0002R+\u0010Ù\u0002\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÓ\u0002\u0010Ô\u0002\u001a\u0006\bÕ\u0002\u0010Ö\u0002\"\u0006\b×\u0002\u0010Ø\u0002R)\u0010Ý\u0002\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÚ\u0002\u0010Î\u0002\u001a\u0006\bÛ\u0002\u0010Ð\u0002\"\u0006\bÜ\u0002\u0010Ò\u0002R)\u0010»\u0001\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÞ\u0002\u0010ß\u0002\u001a\u0006\bà\u0002\u0010á\u0002\"\u0006\bâ\u0002\u0010ã\u0002R+\u0010ê\u0002\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bä\u0002\u0010å\u0002\u001a\u0006\bæ\u0002\u0010ç\u0002\"\u0006\bè\u0002\u0010é\u0002R)\u0010î\u0002\u001a\u00020n8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bë\u0002\u0010å\u0002\u001a\u0006\bì\u0002\u0010ç\u0002\"\u0006\bí\u0002\u0010é\u0002R)\u0010ò\u0002\u001a\u00020n8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bï\u0002\u0010å\u0002\u001a\u0006\bð\u0002\u0010ç\u0002\"\u0006\bñ\u0002\u0010é\u0002R)\u0010ö\u0002\u001a\u00020n8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bó\u0002\u0010å\u0002\u001a\u0006\bô\u0002\u0010ç\u0002\"\u0006\bõ\u0002\u0010é\u0002R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b÷\u0002\u0010ø\u0002R\u0019\u0010ú\u0002\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bù\u0002\u0010µ\u0002R)\u0010ý\u0002\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bß\u0002\u0010ß\u0002\u001a\u0006\bû\u0002\u0010á\u0002\"\u0006\bü\u0002\u0010ã\u0002R5\u0010ÿ\u0002\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020|0\u0002j\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020|`\u00028\u0002X\u0004¢\u0006\b\n\u0006\bþ\u0002\u0010 \u0002R+\u0010\u0003\u001a\u0004\u0018\u00010|8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010\u0003\u001a\u0006\b\u0003\u0010\u0003\"\u0006\b\u0003\u0010\u0003R+\u0010\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010Ô\u0002\u001a\u0006\b\u0003\u0010Ö\u0002\"\u0006\b\u0003\u0010Ø\u0002R+\u0010\u0003\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010Ô\u0002\u001a\u0006\b\u0003\u0010Ö\u0002\"\u0006\b\u0003\u0010Ø\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lio/reactivex/z;", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "p3", "info", "Lkotlin/d1;", "U4", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "powerMode", "i3", "h3", "v2", "", "delay", "g4", "e3", "", "beyondSchedule", "Lio/reactivex/a;", "w3", "", "", "daily", "A3", "", "configure", "workday", "weekend", "f4", "(Ljava/lang/Byte;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lio/reactivex/a;", "", "y3", "params", "H3", "Lcom/tplink/apps/data/ecomode/advanced/model/c;", "bean", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/ecomode/advanced/model/d;", "Lkotlin/collections/ArrayList;", "V1", "list", "", "R2", "customList", "E2", "U2", "D2", "Landroid/content/Context;", "context", "ecoModeBean", "I1", "deviceDay", "deviceCurrentTime", "d3", "curDay", "minute", "Lkotlin/Triple;", "C1", "ecoMode", "y2", "day", "powerModeBean", "t2", "z2", "initialBean", "isAllZero", "H2", "a3", "C2", "T", "l1", "l2", "S2", "dayIndex", "V0", "B2", "(ILjava/lang/Byte;)Z", "u2", "D1", "nextPeriodStartTime", "nextDay", "isFindNextWeek", "a1", "J1", "currentIndex", "lastEndIndex", "H1", "B1", "nextStartOrEndTriple", "s1", "nextEffectiveDay", "Z2", "L1", "Ljava/util/Calendar;", "calendar", "N0", "bit", "r2", "F0", "Lkotlin/Pair;", "G1", "F1", "nextEndMinute", "nextStartMinute", "isStartTimeNextWeek", "nextEndDay", "nextStartDay", "isEndTimeNextWeek", "E1", "Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "featureInfo1", "featureInfo2", "w0", "selectTimes", "c4", "index", "E0", "offset", "A4", "(Ljava/lang/Integer;Landroid/content/Context;)Ljava/lang/String;", "Z1", "Y1", "I4", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "i2", "supportList", "O0", "O1", "N2", "L2", "j3", "deviceId", "m3", "q3", "j1", "w2", "W2", "G0", "J0", "entry", "E4", "type", "O3", "featureInfo", "P3", "X3", "k4", "r3", "Q4", "J4", "powerModeAdvanced", "t4", "c3", "Q2", "T2", "A2", "Y2", "isActive", "X2", "P2", "u0", "v0", "powerModeType", "V4", "u1", "A1", "x1", "o1", "M1", "Z4", "g2", "R0", "h2", "Q0", "Q1", "mode", "n1", "R1", "a2", "X4", "", "V2", "syncWeek", "s2", "Y4", "o3", "dataSource", "G2", "F2", "beyondScheduleMode", "W0", "N3", "v3", "deviceCalender", "b1", "timeZone", "K1", "(Landroid/content/Context;Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;Ljava/lang/Integer;)Ljava/lang/String;", "z4", "(Ljava/lang/Integer;)Ljava/lang/String;", "btnState", "D0", "g1", "f1", "X0", "X1", "p2", "o2", "b2", "w1", "isExpand", "E3", "P0", "n4", "q4", "k2", "e1", "d2", "c2", "v1", "x2", "t3", "I2", "J2", "u3", "i4", "B4", "A0", "x0", "N4", "b3", "O2", "onCleared", "Lr4/a;", "c", "Lr4/a;", "repository", "Landroidx/lifecycle/f0;", "d", "Lkotlin/p;", "y1", "()Landroidx/lifecycle/f0;", "loadFailedLiveData", "Landroidx/lifecycle/d0;", "e", "Landroidx/lifecycle/d0;", "()Landroidx/lifecycle/d0;", "ecoModeAdvancedLiveData", "f", "p1", "endGuideEvent", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "g", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "f2", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "startNowSuccessEvent", "h", "W1", "savingPowerPeriodLiveData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "i", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "switchEcoModeAdvancedEvent", "j", "m2", "switchFeatureEcoModeAdvancedEvent", "k", "q2", "turnOffEcoModeAdvancedEvent", "l", "Landroidx/lifecycle/f0;", "N1", "periodSelectedLiveData", "m", "T0", "backToIntroducePage", "n", "U1", "refreshFeatureLiveData", "o", "j2", "supportedAutoDeviceList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "p", "Ljava/util/HashMap;", "d1", "()Ljava/util/HashMap;", "devicePeriodMap", "Ljava/lang/Void;", "q", "c1", "devicePeriodData", "Lcom/tplink/apps/feature/ecomode/advanced/bean/a;", "r", "T1", "progressInfoData", "s", "t1", "guidePageLiveData", "Lio/reactivex/disposables/a;", "t", "U0", "()Lio/reactivex/disposables/a;", "compositeDisposable", "u", "Z", "K2", "()Z", "C3", "(Z)V", "isEcoAdvancedActive", "v", "M2", "I3", "isEcoModeAdvancedEnabled", "w", "Ljava/lang/Integer;", "n2", "()Ljava/lang/Integer;", "e4", "(Ljava/lang/Integer;)V", "timezone", "x", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "k1", "()Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "G3", "(Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;)V", "ecoModeAdvanceBean", "y", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "P1", "()Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "W3", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;)V", "z", "Ljava/lang/String;", "S1", "()Ljava/lang/String;", "b4", "(Ljava/lang/String;)V", "powerModeTypeCache", "A", "m1", "J3", "ecoModeSetSchedule", "B", "I", "Z0", "()I", "B3", "(I)V", "C", "Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "r1", "()Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;", "L3", "(Lcom/tplink/apps/data/ecomode/advanced/model/FeatureInfo;)V", "featureBean", "D", "S0", "x3", "autoSubOptionBean", "E", "e2", "d4", "standbySubOptionBean", "F", "Y0", "z3", "customSubOptionBean", "G", "Ljava/util/Calendar;", "H", "hasUploadEcoInfo", "h1", "D3", "ecoAutoStatus", "J", "ecoDeviceMap", "K", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "i1", "()Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "F3", "(Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;)V", "ecoDeviceConfigure", "L", "q1", "K3", "M", "z1", "M3", "mDeviceId", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lr4/a;)V", "P", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class EcoModeViewModel extends BaseSavedStateViewModel {
    private static final int E3 = 6;
    public static final int E4 = 0;
    public static final int G5 = 3;
    public static final int G6 = 5;
    public static final int M3 = -1;
    public static final int M4 = 1;
    public static final int M5 = 4;
    private static final int O2 = 3;
    @NotNull
    public static final a P = new a((u) null);
    public static final int P7 = 6;
    private static final int Q = 30;
    @NotNull
    private static final String S = "%s %s";
    public static final int S4 = 2;
    @NotNull
    public static final String S7 = "";
    private static final int V1 = 5;
    private static final int V2 = 4;
    private static final int W = 1000;
    private static final int X = 60;
    private static final int Y = 59;
    private static final int Z = 62;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f30823b1 = 48;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f30824b2 = 8;

    /* renamed from: i1  reason: collision with root package name */
    private static final int f30825i1 = 47;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f30826i2 = 127;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f30827v1 = 46;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f30828v2 = 255;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f30829w2 = 0;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f30830w3 = 5;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f30831x1 = 6;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f30832x2 = 1;

    /* renamed from: y1  reason: collision with root package name */
    private static final int f30833y1 = 7;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f30834y2 = 2;
    @NotNull
    private PowerModeBean A;
    private int B;
    @Nullable
    private FeatureInfo C;
    @NotNull
    private FeatureInfo D;
    @NotNull
    private FeatureInfo E;
    @NotNull
    private FeatureInfo F;
    @Nullable
    private Calendar G;
    private boolean H;
    private int I;
    @NotNull
    private final HashMap<String, EcoModeDeviceItem> J;
    @Nullable
    private EcoModeDeviceItem K;
    @Nullable
    private String L;
    @Nullable
    private String M;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final r4.a f30835c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f30836d = r.a(EcoModeViewModel$loadFailedLiveData$2.f30861a);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d0<EcoModeAdvancedSettingsInfo> f30837e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f30838f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f30839g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f30840h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f30841i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f30842j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f30843k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f30844l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final f0<Boolean> f30845m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f30846n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final d0<Pair<List<EcoModeDeviceItem>, List<EcoModeDeviceItem>>> f30847o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final HashMap<String, f0<c>> f30848p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final d0<Void> f30849q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final SingleLiveEvent2<com.tplink.apps.feature.ecomode.advanced.bean.a> f30850r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final f0<Integer> f30851s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final p f30852t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f30853u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f30854v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private Integer f30855w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private EcoModeAdvancedSettingsInfo f30856x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private PowerModeBean f30857y;
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private String f30858z;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010!\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\nR\u0014\u0010\"\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b#\u0010\u0004R\u0014\u0010$\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b$\u0010\u0004¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel$a;", "", "", "ALWAYS_ON_READY_PAGE", "I", "BACK_TO_SETTING_PAGE", "COMMON_READY_PAGE", "DEFAULT_WORKDAY_CONFIG", "", "DEVICE_NULL", "Ljava/lang/String;", "EFFECTIVE_TIME_PAGE", "FEATURE_PAGE", "FRI", "GRANULARITY", "IN_VALID", "MAX_SECOND", "MILLISECONDS_TRANS", "MON", "NUM_EIGHT", "NUM_FIVE", "NUM_FORTY_EIGHT", "NUM_FORTY_SEVEN", "NUM_FORTY_SIX", "NUM_SEVEN", "NUM_SIX", "SAT", "SCHEDULE_LIST_MAX_SIZE", "SCHEDULE_PAGE", "SECOND_SIZE", "SELECT_PAGE", "SUN", "THU", "TIME_FORMAT", "TUE", "WED", "WORKDAY_CONFIG_MAX_SIZE", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public EcoModeViewModel(@NotNull m0 m0Var, @NotNull r4.a aVar) {
        super(m0Var);
        r4.a aVar2 = aVar;
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar2, "repository");
        this.f30835c = aVar2;
        d0<EcoModeAdvancedSettingsInfo> d0Var = new d0<>();
        this.f30837e = d0Var;
        this.f30838f = r.a(EcoModeViewModel$endGuideEvent$2.f30860a);
        this.f30839g = new SingleLiveEvent<>();
        this.f30840h = r.a(EcoModeViewModel$savingPowerPeriodLiveData$2.f30862a);
        this.f30841i = new SingleLiveEvent2<>((Object) null, 1, (u) null);
        this.f30842j = new SingleLiveEvent2<>((Object) null, 1, (u) null);
        this.f30843k = new SingleLiveEvent2<>((Object) null, 1, (u) null);
        this.f30844l = new f0<>();
        this.f30845m = new f0<>();
        this.f30846n = new SingleLiveEvent2<>((Object) null, 1, (u) null);
        d0<Pair<List<EcoModeDeviceItem>, List<EcoModeDeviceItem>>> d0Var2 = new d0<>();
        this.f30847o = d0Var2;
        HashMap<String, f0<c>> hashMap = new HashMap<>();
        this.f30848p = hashMap;
        d0<Void> d0Var3 = new d0<>();
        this.f30849q = d0Var3;
        this.f30850r = new SingleLiveEvent2<>((Object) null, 1, (u) null);
        this.f30851s = new f0<>();
        this.f30852t = r.a(EcoModeViewModel$compositeDisposable$2.f30859a);
        this.f30856x = new EcoModeAdvancedSettingsInfo();
        this.f30857y = new PowerModeBean("auto");
        this.A = new PowerModeBean();
        this.D = new FeatureInfo("eco", (String) null, (String) null, "eco", "on", "on", "on");
        this.E = new FeatureInfo("eco", "off", "eco", "eco", "off", "on", "on");
        this.F = new FeatureInfo("eco", "on", "eco", "eco", "off", "on", "on");
        this.J = new HashMap<>();
        if (L2()) {
            this.f30857y.setType("auto_power");
        }
        d0Var.r(aVar.p(), new z0(new l<EcoModeAdvancedSettingsInfo, d1>(this) {
            final /* synthetic */ EcoModeViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
                EcoModeViewModel ecoModeViewModel = this.this$0;
                kotlin.jvm.internal.f0.o(ecoModeAdvancedSettingsInfo, "it");
                ecoModeViewModel.G3(ecoModeAdvancedSettingsInfo);
                this.this$0.h3();
                this.this$0.i3(ecoModeAdvancedSettingsInfo.getPowerMode());
                this.this$0.v2();
                List<EcoModeDeviceItem> ecoModeList = ecoModeAdvancedSettingsInfo.getEcoModeList();
                if (ecoModeList != null) {
                    this.this$0.O0(ecoModeList);
                }
                this.this$0.l1().q(ecoModeAdvancedSettingsInfo);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((EcoModeAdvancedSettingsInfo) obj);
                return d1.f92397a;
            }
        }));
        W1().r(aVar.q(), new a1(new l<c, d1>(this) {
            final /* synthetic */ EcoModeViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(c cVar) {
                d0<List<d>> W1 = this.this$0.W1();
                EcoModeViewModel ecoModeViewModel = this.this$0;
                kotlin.jvm.internal.f0.o(cVar, "it");
                W1.q(ecoModeViewModel.V1(cVar));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((c) obj);
                return d1.f92397a;
            }
        }));
        d0Var2.r(aVar.o(), new b1(new l<b, d1>(this) {
            final /* synthetic */ EcoModeViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(b bVar) {
                this.this$0.i2(bVar.d());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((b) obj);
                return d1.f92397a;
            }
        }));
        d0Var3.r(aVar.i(), new b(new l<Pair<? extends String, ? extends c>, d1>(this) {
            final /* synthetic */ EcoModeViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(Pair<String, c> pair) {
                f0 f0Var;
                if (pair.getFirst() != null) {
                    if (this.this$0.z1() == null) {
                        f0Var = this.this$0.d1().get(pair.getFirst());
                        if (f0Var == null) {
                            return;
                        }
                    } else {
                        f0Var = this.this$0.d1().get("");
                        if (f0Var == null) {
                            return;
                        }
                    }
                    f0Var.n(pair.getSecond());
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Pair) obj);
                return d1.f92397a;
            }
        }));
        hashMap.put("", new f0());
    }

    private final io.reactivex.a A3(List<Short> list, String str) {
        PowerModeBean powerModeBean = new PowerModeBean();
        powerModeBean.setScheduleMode("daily");
        powerModeBean.setDailyTime(list);
        if (N2()) {
            powerModeBean.setType(this.f30857y.getType());
            Boolean bool = Boolean.TRUE;
            EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo(powerModeBean, bool);
            if (L2()) {
                ecoModeAdvancedSettingsInfo.setAllSet(bool);
                ecoModeAdvancedSettingsInfo.setEcoModeList(this.f30856x.getEcoModeList());
            }
            return H3(ecoModeAdvancedSettingsInfo);
        }
        powerModeBean.setBeyondScheduleMode(str);
        return this.f30835c.h(powerModeBean);
    }

    private final String A4(Integer num, Context context) {
        String str;
        String str2;
        if (num == null) {
            return "";
        }
        if (num.intValue() < 0) {
            if (N2()) {
                str2 = context.getString(c.h.mp_ad_utc, new Object[]{String.valueOf(num.intValue() / 60)});
            } else {
                str2 = String.valueOf(num.intValue() / 60);
            }
            str = "{\n            if (isEcoM…)\n            }\n        }";
        } else {
            s0 s0Var = s0.f92571a;
            String format = String.format("%s%s", Arrays.copyOf(new Object[]{Marker.ANY_NON_NULL_MARKER, Integer.valueOf(num.intValue() / 60)}, 2));
            kotlin.jvm.internal.f0.o(format, "format(format, *args)");
            str2 = context.getString(c.h.mp_ad_utc, new Object[]{format});
            str = "{\n            val utcOff…utc, utcOffset)\n        }";
        }
        kotlin.jvm.internal.f0.o(str2, str);
        return str2;
    }

    /* access modifiers changed from: private */
    public static final void B0(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    private final int B1(ArrayList<Boolean> arrayList, int i10) {
        if (arrayList.size() >= 48 && i10 < 47) {
            while (i10 < 47) {
                if (i10 == 0 && !arrayList.get(0).booleanValue()) {
                    return 0;
                }
                Boolean bool = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(bool, "list[ind]");
                if (bool.booleanValue()) {
                    int i11 = i10 + 1;
                    if (!arrayList.get(i11).booleanValue()) {
                        return i11 * 30;
                    }
                }
                i10++;
            }
        }
        return -1;
    }

    private final boolean B2(int i10, Byte b10) {
        return b10 != null && ((1 << (6 - i10)) & b10.byteValue()) == 0;
    }

    /* access modifiers changed from: private */
    public static final void C0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final Triple<Integer, Integer, Boolean> C1(int i10, int i11, PowerModeBean powerModeBean) {
        int i12;
        Triple<Integer, Integer, Boolean> triple;
        int i13 = 0;
        boolean z10 = false;
        while (true) {
            if (i13 >= 8) {
                i12 = -1;
                break;
            }
            boolean z11 = i13 == 7;
            i12 = B1(V0(i10, powerModeBean), i13 == 0 ? i11 / 30 : 0);
            if (i12 >= 0) {
                z10 = z11;
                break;
            }
            i10 = (i10 + 1) % 7;
            i13++;
            z10 = z11;
        }
        Integer valueOf = Integer.valueOf(i10);
        if (i12 < 0) {
            Boolean valueOf2 = Boolean.valueOf(z10);
        } else {
            triple = new Triple<>(valueOf, Integer.valueOf(i12), Boolean.valueOf(z10));
        }
        return triple;
    }

    private final boolean C2(PowerModeBean powerModeBean, PowerModeBean powerModeBean2, boolean z10) {
        if (!kotlin.jvm.internal.f0.g("custom", powerModeBean.getScheduleMode()) && !z10) {
            return true;
        }
        if (z10) {
            return false;
        }
        return S2(powerModeBean2.getCustomTime(), powerModeBean.getCustomTime());
    }

    /* access modifiers changed from: private */
    public static final void C4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    private final Triple<Integer, Integer, Boolean> D1(int i10, int i11, PowerModeBean powerModeBean) {
        int i12 = -1;
        int i13 = -1;
        int i14 = 0;
        boolean z10 = false;
        int i15 = 0;
        boolean z11 = true;
        while (true) {
            if (i14 >= 8) {
                break;
            }
            boolean z12 = i14 == 7;
            ArrayList<Boolean> V0 = V0(i10, powerModeBean);
            if (i12 == -1) {
                i12 = B1(V0, i14 == 0 ? i11 / 30 : 0);
                i15 = i14;
            }
            if (i12 >= 0 && i13 == -1) {
                i13 = H1(V0, i14 == i15 ? i12 / 30 : 0, z11);
            }
            if (i13 >= 0) {
                z10 = z12;
                break;
            }
            i10 = (i10 + 1) % 7;
            Boolean bool = V0.get(V0.size() - 1);
            kotlin.jvm.internal.f0.o(bool, "dayList[dayList.size - 1]");
            z11 = bool.booleanValue();
            i14++;
            z10 = z12;
        }
        return a1(i13, i10, z10);
    }

    private final boolean D2(List<? extends List<Short>> list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        for (List U2 : list) {
            if (!U2(U2)) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void D4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void E0(int i10, List<Short> list) {
        this.A.setCustomTime(i10, list);
        this.f30844l.n(Boolean.TRUE);
    }

    private final Pair<Triple<Integer, Integer, Boolean>, Triple<Integer, Integer, Boolean>> E1(int i10, int i11, boolean z10, int i12, int i13, boolean z11) {
        if (i10 >= 0) {
            return new Pair<>(new Triple(Integer.valueOf(i13), Integer.valueOf(i11), Boolean.valueOf(z10)), new Triple(Integer.valueOf(i12), Integer.valueOf(i10), Boolean.valueOf(z11)));
        }
        return null;
    }

    private final boolean E2(List<? extends List<Short>> list) {
        if (list == null) {
            return true;
        }
        for (List R2 : list) {
            if (!R2(R2)) {
                return false;
            }
        }
        return true;
    }

    private final ArrayList<Boolean> F0(List<Short> list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return new ArrayList<>(48);
        }
        ArrayList<Boolean> arrayList = new ArrayList<>(48);
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 < 8; i11++) {
                arrayList.add(Boolean.valueOf(((list.get(i10).shortValue() >> i11) & 1) == 1));
            }
        }
        return arrayList;
    }

    private final Pair<Triple<Integer, Integer, Boolean>, Triple<Integer, Integer, Boolean>> F1(int i10, int i11, PowerModeBean powerModeBean) {
        int i12 = i10;
        int i13 = i12;
        int i14 = -1;
        int i15 = -1;
        int i16 = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i17 = 0;
        boolean z12 = true;
        while (true) {
            if (i16 >= 8) {
                i12 = i10;
                break;
            }
            ArrayList<Boolean> V0 = V0(i12, powerModeBean);
            if (i14 == -1) {
                i14 = H1(V0, i16 == 0 ? i11 / 30 : 0, z12);
                z10 = i16 == 7;
                i17 = i16;
                i13 = i12;
            }
            if (i14 >= 0 && i15 == -1) {
                i15 = B1(V0, i16 == i17 ? i14 / 30 : 0);
                z11 = i16 == 7;
            }
            if (i15 >= 0) {
                break;
            }
            i12 = (i12 + 1) % 7;
            Boolean bool = V0.get(V0.size() - 1);
            kotlin.jvm.internal.f0.o(bool, "dayList[dayList.size - 1]");
            z12 = bool.booleanValue();
            i16++;
        }
        return E1(i15, i14, z10, i12, i13, z11);
    }

    /* access modifiers changed from: private */
    public static final void F4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final Pair<String, String> G1(Context context, EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        PowerModeBean powerModeBean = null;
        Calendar deviceCalendar = ecoModeAdvancedSettingsInfo != null ? ecoModeAdvancedSettingsInfo.getDeviceCalendar() : null;
        this.G = deviceCalendar;
        if (deviceCalendar != null) {
            if (ecoModeAdvancedSettingsInfo != null) {
                powerModeBean = ecoModeAdvancedSettingsInfo.getPowerMode();
            }
            if (powerModeBean != null) {
                Calendar calendar = this.G;
                kotlin.jvm.internal.f0.m(calendar);
                int i10 = calendar.get(7) - 1;
                Calendar calendar2 = this.G;
                kotlin.jvm.internal.f0.m(calendar2);
                Calendar calendar3 = this.G;
                kotlin.jvm.internal.f0.m(calendar3);
                PowerModeBean powerMode = ecoModeAdvancedSettingsInfo.getPowerMode();
                kotlin.jvm.internal.f0.m(powerMode);
                Pair<Triple<Integer, Integer, Boolean>, Triple<Integer, Integer, Boolean>> F1 = F1(i10, (calendar2.get(11) * 60) + calendar3.get(12), powerMode);
                return F1 == null ? new Pair<>("", "") : new Pair<>(s1(i10, F1.component1(), context), s1(i10, F1.component2(), context));
            }
        }
        return new Pair<>("", "");
    }

    /* access modifiers changed from: private */
    public static final void G4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30843k.n(Boolean.TRUE);
        ecoModeViewModel.j3();
    }

    /* access modifiers changed from: private */
    public static final void H0(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.p1().n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    private final int H1(ArrayList<Boolean> arrayList, int i10, boolean z10) {
        if (arrayList.size() >= 48 && i10 < 47) {
            while (i10 < 47) {
                if (i10 == 0) {
                    Boolean bool = arrayList.get(0);
                    kotlin.jvm.internal.f0.o(bool, "list[0]");
                    if (bool.booleanValue() && !z10) {
                        return 0;
                    }
                }
                if (!arrayList.get(i10).booleanValue()) {
                    int i11 = i10 + 1;
                    Boolean bool2 = arrayList.get(i11);
                    kotlin.jvm.internal.f0.o(bool2, "list[ind + 1]");
                    if (bool2.booleanValue()) {
                        return i11 * 30;
                    }
                }
                i10++;
            }
        }
        return -1;
    }

    private final boolean H2(PowerModeBean powerModeBean, PowerModeBean powerModeBean2, boolean z10) {
        if (!kotlin.jvm.internal.f0.g("daily", powerModeBean.getScheduleMode()) && !z10) {
            return true;
        }
        if (z10) {
            return false;
        }
        return S2(powerModeBean2.getDailyTime(), powerModeBean.getDailyTime());
    }

    private final io.reactivex.a H3(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        return this.f30835c.j(ecoModeAdvancedSettingsInfo);
    }

    /* access modifiers changed from: private */
    public static final void H4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String I1(Context context, EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        Triple<Integer, Integer, Boolean> triple;
        if ((ecoModeAdvancedSettingsInfo != null ? ecoModeAdvancedSettingsInfo.getPowerMode() : null) == null) {
            return "";
        }
        Calendar deviceCalendar = ecoModeAdvancedSettingsInfo.getDeviceCalendar();
        this.G = deviceCalendar;
        if (deviceCalendar == null) {
            return "";
        }
        kotlin.jvm.internal.f0.m(deviceCalendar);
        int i10 = deviceCalendar.get(7) - 1;
        Calendar calendar = this.G;
        kotlin.jvm.internal.f0.m(calendar);
        Calendar calendar2 = this.G;
        kotlin.jvm.internal.f0.m(calendar2);
        int i11 = (calendar.get(11) * 60) + calendar2.get(12);
        if (X2(kotlin.jvm.internal.f0.g(ecoModeAdvancedSettingsInfo.isActive(), Boolean.TRUE), ecoModeAdvancedSettingsInfo)) {
            PowerModeBean powerMode = ecoModeAdvancedSettingsInfo.getPowerMode();
            kotlin.jvm.internal.f0.m(powerMode);
            triple = C1(i10, i11, powerMode);
        } else {
            boolean d32 = d3(ecoModeAdvancedSettingsInfo, i10, i11);
            PowerModeBean powerMode2 = ecoModeAdvancedSettingsInfo.getPowerMode();
            kotlin.jvm.internal.f0.m(powerMode2);
            triple = d32 ? D1(i10, i11, powerMode2) : J1(i10, i11, powerMode2);
        }
        return s1(i10, triple, context);
    }

    private final void I4() {
        if (L2()) {
            e(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, "ActionTurnOff", new EcoModeEntryAnalysisBean(Boolean.TRUE, "dashboard").toString());
        } else if (N2()) {
            e("CategoryEcoMode", "ActionTurnOff", "dashboard");
        }
    }

    private final Triple<Integer, Integer, Boolean> J1(int i10, int i11, PowerModeBean powerModeBean) {
        int i12;
        Triple<Integer, Integer, Boolean> triple;
        boolean z10 = true;
        int i13 = 0;
        boolean z11 = false;
        while (true) {
            if (i13 >= 8) {
                i12 = -1;
                break;
            }
            boolean z12 = i13 == 7;
            ArrayList<Boolean> V0 = V0(i10, powerModeBean);
            i12 = H1(V0, i13 == 0 ? i11 / 30 : 0, z10);
            if (i12 >= 0) {
                z11 = z12;
                break;
            }
            i10 = (i10 + 1) % 7;
            Boolean bool = V0.get(V0.size() - 1);
            kotlin.jvm.internal.f0.o(bool, "dayList[dayList.size - 1]");
            z10 = bool.booleanValue();
            i13++;
            z11 = z12;
        }
        Integer valueOf = Integer.valueOf(i10);
        if (i12 < 0) {
            Boolean valueOf2 = Boolean.valueOf(z11);
        } else {
            triple = new Triple<>(valueOf, Integer.valueOf(i12), Boolean.valueOf(z11));
        }
        return triple;
    }

    /* access modifiers changed from: private */
    public static final void K0(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.e3();
    }

    /* access modifiers changed from: private */
    public static final void K4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L0(EcoModeViewModel ecoModeViewModel, EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        String ecoModeAdvancedAnalysisBean;
        String str;
        String str2;
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        kotlin.jvm.internal.f0.p(ecoModeAdvancedSettingsInfo, "$defaultEco");
        if (ecoModeViewModel.L2()) {
            ecoModeAdvancedAnalysisBean = new EcoModeAdvancedAnalysisBean(ecoModeAdvancedSettingsInfo.getPowerMode(), ecoModeAdvancedSettingsInfo.getEnable()).toString();
            str = EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO;
            str2 = EcoModeAnalysis.ACTION_SET_UNIFY;
        } else if (ecoModeViewModel.N2()) {
            ecoModeAdvancedAnalysisBean = new EcoModeAdvancedAnalysisBean(ecoModeAdvancedSettingsInfo.getPowerMode(), ecoModeAdvancedSettingsInfo.getEnable()).toString();
            str = "CategoryEcoMode";
            str2 = "ActionComplete";
        } else {
            return;
        }
        ecoModeViewModel.e(str, str2, ecoModeAdvancedAnalysisBean);
    }

    private final String L1() {
        Calendar instance = Calendar.getInstance();
        Calendar calendar = this.G;
        if (calendar != null) {
            kotlin.jvm.internal.f0.m(calendar);
            instance = Calendar.getInstance(calendar.getTimeZone());
            Calendar calendar2 = this.G;
            kotlin.jvm.internal.f0.m(calendar2);
            instance.setTime(calendar2.getTime());
            instance.add(5, 8);
        }
        kotlin.jvm.internal.f0.o(instance, "nextCalendar");
        return N0(instance);
    }

    /* access modifiers changed from: private */
    public static final void L4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    /* access modifiers changed from: private */
    public static final void M0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String N0(Calendar calendar) {
        return new SimpleDateFormat("MMM dd", Locale.US).format(calendar.getTime());
    }

    /* access modifiers changed from: private */
    public final void O0(List<EcoModeDeviceItem> list) {
        for (EcoModeDeviceItem next : list) {
            if (next.getDeviceId() != null && this.f30848p.get(next.getDeviceId()) == null) {
                HashMap<String, f0<com.tplink.apps.data.ecomode.advanced.model.c>> hashMap = this.f30848p;
                String deviceId = next.getDeviceId();
                kotlin.jvm.internal.f0.m(deviceId);
                hashMap.put(deviceId, new f0());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void O4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    /* access modifiers changed from: private */
    public static final void P4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean R2(List<Short> list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        for (Short shortValue : list) {
            if (shortValue.shortValue() > 0) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void R3(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    /* access modifiers changed from: private */
    public static final void R4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final <T> boolean S2(List<? extends T> list, List<? extends T> list2) {
        return (list == list2 || list == null || list2 == null || kotlin.jvm.internal.f0.g(list, list2)) ? false : true;
    }

    /* access modifiers changed from: private */
    public static final void S3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    /* access modifiers changed from: private */
    public static final void T3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean U2(List<Short> list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        for (Short shortValue : list) {
            if (shortValue.shortValue() < 255) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void U3(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void U4(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r11) {
        /*
            r10 = this;
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r10.f30856x
            java.lang.Long r0 = r0.getTimeStamp()
            if (r0 == 0) goto L_0x0044
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r10.f30856x
            java.lang.Long r0 = r0.getTimeStamp()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001b
            long r3 = r0.longValue()
            int r0 = (int) r3
            if (r0 != 0) goto L_0x001b
            r0 = r1
            goto L_0x001c
        L_0x001b:
            r0 = r2
        L_0x001c:
            if (r0 != 0) goto L_0x0044
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r10.f30856x
            java.lang.Long r0 = r0.getTimeStamp()
            kotlin.jvm.internal.f0.m(r0)
            long r3 = r0.longValue()
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            r0 = 1000(0x3e8, float:1.401E-42)
            long r7 = (long) r0
            long r5 = r5 / r7
            int r0 = (int) r5
            r5 = 60
            if (r1 > r0) goto L_0x003c
            if (r0 >= r5) goto L_0x003c
            goto L_0x003d
        L_0x003c:
            r1 = r2
        L_0x003d:
            if (r1 == 0) goto L_0x0046
            int r5 = r5 - r0
            r10.g4(r5)
            goto L_0x0046
        L_0x0044:
            r3 = 0
        L_0x0046:
            r10.f30856x = r11
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r11.setTimeStamp(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r11.getPowerMode()
            if (r0 == 0) goto L_0x0156
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = new com.tplink.apps.data.ecomode.advanced.model.FeatureInfo
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            r9 = 0
            if (r1 == 0) goto L_0x0066
            java.lang.String r1 = r1.getWifiPerformance()
            r2 = r1
            goto L_0x0067
        L_0x0066:
            r2 = r9
        L_0x0067:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            if (r1 == 0) goto L_0x0075
            java.lang.String r1 = r1.getWifi56gPerformance()
            r3 = r1
            goto L_0x0076
        L_0x0075:
            r3 = r9
        L_0x0076:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            if (r1 == 0) goto L_0x0084
            java.lang.String r1 = r1.getWanPort()
            r4 = r1
            goto L_0x0085
        L_0x0084:
            r4 = r9
        L_0x0085:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            if (r1 == 0) goto L_0x0093
            java.lang.String r1 = r1.getLanPort()
            r5 = r1
            goto L_0x0094
        L_0x0093:
            r5 = r9
        L_0x0094:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            if (r1 == 0) goto L_0x00a2
            java.lang.String r1 = r1.getLed()
            r6 = r1
            goto L_0x00a3
        L_0x00a2:
            r6 = r9
        L_0x00a3:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            if (r1 == 0) goto L_0x00b1
            java.lang.String r1 = r1.getVoip()
            r7 = r1
            goto L_0x00b2
        L_0x00b1:
            r7 = r9
        L_0x00b2:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r10.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            if (r1 == 0) goto L_0x00c0
            java.lang.String r1 = r1.getUsb()
            r8 = r1
            goto L_0x00c1
        L_0x00c0:
            r8 = r9
        L_0x00c1:
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r11.getPowerMode()
            r10.i3(r1)
            r10.X4(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r11.getPowerMode()
            if (r0 == 0) goto L_0x00e0
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x00e0
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getAuto()
            goto L_0x00e1
        L_0x00e0:
            r0 = r9
        L_0x00e1:
            if (r0 == 0) goto L_0x00fa
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r11.getPowerMode()
            if (r0 == 0) goto L_0x00f4
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x00f4
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getAuto()
            goto L_0x00f5
        L_0x00f4:
            r0 = r9
        L_0x00f5:
            kotlin.jvm.internal.f0.m(r0)
            r10.D = r0
        L_0x00fa:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r11.getPowerMode()
            if (r0 == 0) goto L_0x010b
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x010b
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getStandby()
            goto L_0x010c
        L_0x010b:
            r0 = r9
        L_0x010c:
            if (r0 == 0) goto L_0x0125
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r11.getPowerMode()
            if (r0 == 0) goto L_0x011f
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x011f
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getStandby()
            goto L_0x0120
        L_0x011f:
            r0 = r9
        L_0x0120:
            kotlin.jvm.internal.f0.m(r0)
            r10.E = r0
        L_0x0125:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r11.getPowerMode()
            if (r0 == 0) goto L_0x0136
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0136
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r0 = r0.getCustom()
            goto L_0x0137
        L_0x0136:
            r0 = r9
        L_0x0137:
            if (r0 == 0) goto L_0x014e
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r11.getPowerMode()
            if (r0 == 0) goto L_0x0149
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r0 = r0.getSubOptions()
            if (r0 == 0) goto L_0x0149
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r9 = r0.getCustom()
        L_0x0149:
            kotlin.jvm.internal.f0.m(r9)
            r10.F = r9
        L_0x014e:
            r10.w2()
            androidx.lifecycle.d0<com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo> r0 = r10.f30837e
            r0.n(r11)
        L_0x0156:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.U4(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo):void");
    }

    private final ArrayList<Boolean> V0(int i10, PowerModeBean powerModeBean) {
        List<Short> list;
        if (kotlin.jvm.internal.f0.g("daily", powerModeBean.getScheduleMode())) {
            list = powerModeBean.getDailyTime();
        } else if (kotlin.jvm.internal.f0.g("workday", powerModeBean.getScheduleMode())) {
            list = B2(i10, powerModeBean.getWorkdayConfig()) ? powerModeBean.getWeekendTime() : powerModeBean.getWorkdayTime();
        } else {
            List<List<Short>> customTime = powerModeBean.getCustomTime();
            list = customTime != null ? customTime.get(i10) : null;
        }
        return F0(list);
    }

    /* access modifiers changed from: private */
    public final ArrayList<d> V1(com.tplink.apps.data.ecomode.advanced.model.c cVar) {
        d dVar;
        ArrayList<Integer> g10 = cVar.g();
        int i10 = 0;
        if (g10 == null || g10.isEmpty()) {
            return new ArrayList<>();
        }
        ArrayList<d> arrayList = new ArrayList<>();
        ArrayList<Integer> g11 = cVar.g();
        kotlin.jvm.internal.f0.m(g11);
        int size = g11.size() - 1;
        int i11 = 0;
        while (i10 < size) {
            ArrayList<Integer> g12 = cVar.g();
            kotlin.jvm.internal.f0.m(g12);
            int i12 = i10 + 1;
            Integer num = g12.get(i12);
            ArrayList<Integer> g13 = cVar.g();
            kotlin.jvm.internal.f0.m(g13);
            if (!kotlin.jvm.internal.f0.g(num, g13.get(i10))) {
                ArrayList<Integer> g14 = cVar.g();
                kotlin.jvm.internal.f0.m(g14);
                Integer num2 = g14.get(i10);
                kotlin.jvm.internal.f0.o(num2, "bean.savingPowerPeriod!![i]");
                arrayList.add(new d(i11 * 30, i12 * 30, num2.intValue()));
                i11 = i12;
            }
            i10 = i12;
        }
        ArrayList<Integer> g15 = cVar.g();
        kotlin.jvm.internal.f0.m(g15);
        if (i11 == g15.size() - 1) {
            ArrayList<Integer> g16 = cVar.g();
            kotlin.jvm.internal.f0.m(g16);
            Integer num3 = g16.get(i11);
            kotlin.jvm.internal.f0.o(num3, "bean.savingPowerPeriod!![changeIndex]");
            dVar = new d(i11 * 30, (i11 + 1) * 30, num3.intValue());
        } else {
            ArrayList<Integer> g17 = cVar.g();
            kotlin.jvm.internal.f0.m(g17);
            Integer num4 = g17.get(i11);
            kotlin.jvm.internal.f0.o(num4, "bean.savingPowerPeriod!![changeIndex]");
            dVar = new d(i11 * 30, 1440, num4.intValue());
        }
        arrayList.add(dVar);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void V3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ void W4(EcoModeViewModel ecoModeViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        ecoModeViewModel.V4(str);
    }

    private final String Y1(Context context) {
        String string = context.getString(this.f30856x.isEcoLevel1() ? c.h.mp_ad_eco_mode_v2_skip_current_message : c.h.mp_ad_eco_mode_v2_skip_l2l3_message);
        kotlin.jvm.internal.f0.o(string, "context.getString(\n     …e\n            }\n        )");
        return string;
    }

    /* access modifiers changed from: private */
    public static final void Y3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String Z1(Context context) {
        String string = context.getString(this.f30856x.isEcoAutoMode() ? c.h.mp_ad_eco_mode_skip_current_message : c.h.mp_ad_eco_mode_skip_l2l3_message);
        kotlin.jvm.internal.f0.o(string, "context.getString(\n     …e\n            }\n        )");
        return string;
    }

    private final boolean Z2(int i10, int i11) {
        return i10 == 6 && i11 == 0;
    }

    /* access modifiers changed from: private */
    public static final void Z3(EcoModeViewModel ecoModeViewModel, FeatureInfo featureInfo) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        kotlin.jvm.internal.f0.p(featureInfo, "$featureInfo");
        ecoModeViewModel.C = featureInfo;
        ecoModeViewModel.f30842j.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    private final Triple<Integer, Integer, Boolean> a1(int i10, int i11, boolean z10) {
        return i10 < 0 ? new Triple<>(Integer.valueOf(i11), 0, Boolean.valueOf(z10)) : new Triple<>(Integer.valueOf(i11), Integer.valueOf(i10), Boolean.valueOf(z10));
    }

    private final boolean a3(PowerModeBean powerModeBean, PowerModeBean powerModeBean2, boolean z10) {
        if (!kotlin.jvm.internal.f0.g("workday", powerModeBean.getScheduleMode()) && !z10) {
            return true;
        }
        if (z10) {
            return false;
        }
        Byte workdayConfig = powerModeBean2.getWorkdayConfig();
        Integer num = null;
        Integer valueOf = workdayConfig != null ? Integer.valueOf(workdayConfig.byteValue()) : null;
        Byte workdayConfig2 = powerModeBean.getWorkdayConfig();
        if (workdayConfig2 != null) {
            num = Integer.valueOf(workdayConfig2.byteValue());
        }
        if (kotlin.jvm.internal.f0.g(valueOf, num) && !S2(powerModeBean2.getWorkdayTime(), powerModeBean.getWorkdayTime())) {
            return S2(powerModeBean2.getWeekendTime(), powerModeBean.getWeekendTime());
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void a4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0028, code lost:
        r1.f30844l.n(java.lang.Boolean.TRUE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        E0(r0, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void c4(java.util.List<java.lang.Short> r2) {
        /*
            r1 = this;
            int r0 = r1.B
            switch(r0) {
                case 32: goto L_0x0023;
                case 33: goto L_0x001d;
                case 34: goto L_0x0017;
                case 35: goto L_0x0012;
                case 36: goto L_0x0010;
                case 37: goto L_0x000e;
                case 38: goto L_0x000c;
                case 39: goto L_0x000a;
                case 40: goto L_0x0008;
                case 41: goto L_0x0006;
                default: goto L_0x0005;
            }
        L_0x0005:
            goto L_0x002f
        L_0x0006:
            r0 = 0
            goto L_0x0013
        L_0x0008:
            r0 = 6
            goto L_0x0013
        L_0x000a:
            r0 = 5
            goto L_0x0013
        L_0x000c:
            r0 = 4
            goto L_0x0013
        L_0x000e:
            r0 = 3
            goto L_0x0013
        L_0x0010:
            r0 = 2
            goto L_0x0013
        L_0x0012:
            r0 = 1
        L_0x0013:
            r1.E0(r0, r2)
            goto L_0x002f
        L_0x0017:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r1.A
            r0.setWeekendTime(r2)
            goto L_0x0028
        L_0x001d:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r1.A
            r0.setWorkdayTime(r2)
            goto L_0x0028
        L_0x0023:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r1.A
            r0.setDailyTime(r2)
        L_0x0028:
            androidx.lifecycle.f0<java.lang.Boolean> r2 = r1.f30844l
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.n(r0)
        L_0x002f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.c4(java.util.List):void");
    }

    private final boolean d3(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo, int i10, int i11) {
        if (!L2() && !y2(ecoModeAdvancedSettingsInfo)) {
            PowerModeBean powerMode = ecoModeAdvancedSettingsInfo.getPowerMode();
            kotlin.jvm.internal.f0.m(powerMode);
            if (!t2(i10, i11, powerMode)) {
                PowerModeBean powerMode2 = ecoModeAdvancedSettingsInfo.getPowerMode();
                kotlin.jvm.internal.f0.m(powerMode2);
                if (u2(i10, i11, powerMode2)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void e3() {
        p3().subscribe(new n(new EcoModeViewModel$refreshEcoAdvancedData$1(this)), new o(new EcoModeViewModel$refreshEcoAdvancedData$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void f3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final io.reactivex.a f4(Byte b10, List<Short> list, List<Short> list2, String str) {
        PowerModeBean powerModeBean = new PowerModeBean();
        powerModeBean.setScheduleMode("workday");
        if (b10 == null) {
            b10 = (byte) 62;
        }
        powerModeBean.setWorkdayConfig(b10);
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        powerModeBean.setWorkdayTime(list);
        powerModeBean.setWeekendTime(list2);
        if (N2()) {
            powerModeBean.setType(this.f30857y.getType());
            Boolean bool = Boolean.TRUE;
            EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo(powerModeBean, bool);
            if (L2()) {
                ecoModeAdvancedSettingsInfo.setAllSet(bool);
                ecoModeAdvancedSettingsInfo.setEcoModeList(this.f30856x.getEcoModeList());
            }
            return H3(ecoModeAdvancedSettingsInfo);
        }
        powerModeBean.setBeyondScheduleMode(str);
        return this.f30835c.h(powerModeBean);
    }

    /* access modifiers changed from: private */
    public static final void g3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void g4(int i10) {
        U0().b(z.timer((long) i10, TimeUnit.SECONDS).doOnNext(new y0(new EcoModeViewModel$showSkipAfterDelayTime$1(this))).subscribe());
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0068, code lost:
        if (r2.intValue() != 8) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
        if (kotlin.jvm.internal.f0.g("always", r2) != false) goto L_0x00a6;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h3() {
        /*
            r6 = this;
            boolean r0 = r6.L2()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            boolean r0 = r0.isEcoModeEnable()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r6.M = r2
            r6.I = r1
            goto L_0x00a8
        L_0x0017:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            java.lang.Boolean r0 = r0.isAllSet()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            r3 = 1
            r4 = 2
            r5 = 3
            if (r0 == 0) goto L_0x006b
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            boolean r0 = r0.isEcoModeListSingle()
            if (r0 == 0) goto L_0x006b
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            java.util.List r0 = r0.getEcoModeList()
            if (r0 == 0) goto L_0x003f
            java.lang.Object r0 = r0.get(r1)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = (com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem) r0
            goto L_0x0040
        L_0x003f:
            r0 = r2
        L_0x0040:
            if (r0 == 0) goto L_0x0047
            java.lang.String r1 = r0.getDeviceId()
            goto L_0x0048
        L_0x0047:
            r1 = r2
        L_0x0048:
            r6.M = r1
            if (r0 == 0) goto L_0x0054
            int r0 = r0.getDeviceConfigureType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L_0x0054:
            if (r2 != 0) goto L_0x0057
            goto L_0x005f
        L_0x0057:
            int r0 = r2.intValue()
            r1 = 5
            if (r0 != r1) goto L_0x005f
            goto L_0x008e
        L_0x005f:
            if (r2 != 0) goto L_0x0062
            goto L_0x00a5
        L_0x0062:
            int r0 = r2.intValue()
            r1 = 8
            if (r0 != r1) goto L_0x00a5
            goto L_0x00a6
        L_0x006b:
            r6.M = r2
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            java.lang.Boolean r0 = r0.isAllSet()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x0086
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            boolean r0 = r0.isEcoModeListSingle()
            if (r0 == 0) goto L_0x0084
            goto L_0x0086
        L_0x0084:
            r3 = 4
            goto L_0x00a6
        L_0x0086:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            boolean r0 = r0.isEcoSmartMode()
            if (r0 == 0) goto L_0x0090
        L_0x008e:
            r3 = r5
            goto L_0x00a6
        L_0x0090:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = r6.f30856x
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            if (r0 == 0) goto L_0x009c
            java.lang.String r2 = r0.getScheduleMode()
        L_0x009c:
            java.lang.String r0 = "always"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x00a5
            goto L_0x00a6
        L_0x00a5:
            r3 = r4
        L_0x00a6:
            r6.I = r3
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.h3():void");
    }

    /* access modifiers changed from: private */
    public static final void h4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void i2(List<EcoModeDeviceItem> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<EcoModeDeviceItem> ecoModeList = this.f30856x.getEcoModeList();
            if (ecoModeList != null) {
                for (EcoModeDeviceItem add : ecoModeList) {
                    arrayList.add(add);
                }
            }
            for (EcoModeDeviceItem next : list) {
                if (kotlin.jvm.internal.f0.g(next.getSupportAutoMode(), Boolean.FALSE)) {
                    arrayList2.add(next);
                }
            }
            this.f30847o.n(new Pair(arrayList, arrayList2));
            O0(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public final void i3(PowerModeBean powerModeBean) {
        PowerModeBean powerMode;
        if (this.M != null) {
            List<EcoModeDeviceItem> ecoModeList = this.f30856x.getEcoModeList();
            if (ecoModeList != null && ecoModeList.size() > 0 && (powerMode = ecoModeList.get(0).getPowerMode()) != null) {
                this.f30857y = powerMode;
            }
        } else if (powerModeBean != null) {
            String type = this.f30857y.getType();
            this.f30857y = powerModeBean;
            if (xd.b.i(powerModeBean.getType())) {
                this.f30857y.setType(type);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j4(EcoModeViewModel ecoModeViewModel, String str) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        kotlin.jvm.internal.f0.p(str, "$deviceId");
        ecoModeViewModel.e1(str);
    }

    /* access modifiers changed from: private */
    public static final void k0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void k3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.o3();
    }

    /* access modifiers changed from: private */
    public static final void m4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.o3();
        ecoModeViewModel.f30839g.n(Boolean.TRUE);
    }

    private final z<EcoModeAdvancedSettingsInfo> p3() {
        return this.f30835c.r();
    }

    /* access modifiers changed from: private */
    public static final void p4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004b, code lost:
        kotlin.jvm.internal.f0.o(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String r2(android.content.Context r3, int r4) {
        /*
            r2 = this;
            r0 = 0
            if (r4 < 0) goto L_0x0007
            r1 = 7
            if (r4 >= r1) goto L_0x0007
            r0 = 1
        L_0x0007:
            if (r0 == 0) goto L_0x004f
            switch(r4) {
                case 0: goto L_0x0043;
                case 1: goto L_0x003a;
                case 2: goto L_0x0031;
                case 3: goto L_0x0028;
                case 4: goto L_0x001f;
                case 5: goto L_0x0016;
                case 6: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x004f
        L_0x000d:
            int r4 = com.tplink.apps.design.c.k.parent_control_time_control_sunday
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "context.getString(com.tp…trol_time_control_sunday)"
            goto L_0x004b
        L_0x0016:
            int r4 = com.tplink.apps.design.c.k.parent_control_time_control_saturday
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "context.getString(com.tp…ol_time_control_saturday)"
            goto L_0x004b
        L_0x001f:
            int r4 = com.tplink.apps.design.c.k.parent_control_time_control_friday
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "context.getString(com.tp…trol_time_control_friday)"
            goto L_0x004b
        L_0x0028:
            int r4 = com.tplink.apps.design.c.k.parent_control_time_control_thursday
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "context.getString(com.tp…ol_time_control_thursday)"
            goto L_0x004b
        L_0x0031:
            int r4 = com.tplink.apps.design.c.k.parent_control_time_control_wednesday
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "context.getString(com.tp…l_time_control_wednesday)"
            goto L_0x004b
        L_0x003a:
            int r4 = com.tplink.apps.design.c.k.parent_control_time_control_tuesday
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "context.getString(com.tp…rol_time_control_tuesday)"
            goto L_0x004b
        L_0x0043:
            int r4 = com.tplink.apps.design.c.k.parent_control_time_control_monday
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = "context.getString(com.tp…trol_time_control_monday)"
        L_0x004b:
            kotlin.jvm.internal.f0.o(r3, r4)
            goto L_0x0051
        L_0x004f:
            java.lang.String r3 = ""
        L_0x0051:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.r2(android.content.Context, int):java.lang.String");
    }

    /* access modifiers changed from: private */
    public static final void r4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30839g.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    private final String s1(int i10, Triple<Integer, Integer, Boolean> triple, Context context) {
        String format;
        if (triple.getThird().booleanValue()) {
            if (i10 == triple.getFirst().intValue()) {
                s0 s0Var = s0.f92571a;
                format = String.format("%s %s", Arrays.copyOf(new Object[]{b7.b.v(context, triple.getSecond().intValue()), context.getString(c.h.mp_ad_eco_mode_next_week, new Object[]{r2(context, (triple.getFirst().intValue() + 6) % 7)})}, 2));
            } else {
                s0 s0Var2 = s0.f92571a;
                format = String.format("%s %s", Arrays.copyOf(new Object[]{b7.b.v(context, triple.getSecond().intValue()), context.getString(c.h.mp_ad_eco_mode_on_someday, new Object[]{L1()})}, 2));
            }
        } else if (i10 == triple.getFirst().intValue()) {
            String v10 = b7.b.v(context, triple.getSecond().intValue());
            kotlin.jvm.internal.f0.o(v10, "{\n            TimestampU…dTriple.second)\n        }");
            return v10;
        } else if (triple.getFirst().intValue() - i10 == 1 || Z2(i10, triple.getFirst().intValue())) {
            s0 s0Var3 = s0.f92571a;
            format = String.format("%s %s", Arrays.copyOf(new Object[]{b7.b.v(context, triple.getSecond().intValue()), context.getString(c.k.common_tomorrow)}, 2));
        } else {
            s0 s0Var4 = s0.f92571a;
            format = String.format("%s %s", Arrays.copyOf(new Object[]{b7.b.v(context, triple.getSecond().intValue()), context.getString(c.h.mp_ad_eco_mode_on_someday, new Object[]{r2(context, (triple.getFirst().intValue() + 6) % 7)})}, 2));
        }
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }

    /* access modifiers changed from: private */
    public static final void s3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean t2(int i10, int i11, PowerModeBean powerModeBean) {
        return z2(i10, i11, powerModeBean);
    }

    private final boolean u2(int i10, int i11, PowerModeBean powerModeBean) {
        boolean z10 = true;
        int i12 = 0;
        while (i12 < 2) {
            ArrayList<Boolean> V0 = V0(i10, powerModeBean);
            int H1 = H1(V0, i12 == 0 ? i11 / 30 : 0, z10);
            if ((i12 == 0 && H1 >= 0) || (i12 == 1 && H1 == 0)) {
                return true;
            }
            i10 = (i10 + 1) % 7;
            Boolean bool = V0.get(V0.size() - 1);
            kotlin.jvm.internal.f0.o(bool, "dayList[dayList.size - 1]");
            z10 = bool.booleanValue();
            i12++;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Object u4(k kVar) {
        kotlin.jvm.internal.f0.p(kVar, "$tmp0");
        return kVar.invoke();
    }

    /* access modifiers changed from: private */
    public final void v2() {
        List<EcoModeDeviceItem> ecoModeList = this.f30856x.getEcoModeList();
        if (ecoModeList != null) {
            for (EcoModeDeviceItem next : ecoModeList) {
                String deviceId = next.getDeviceId();
                if (deviceId != null) {
                    if (this.J.get(deviceId) == null) {
                        this.J.put(deviceId, next);
                    } else {
                        EcoModeDeviceItem ecoModeDeviceItem = this.J.get(deviceId);
                        if (ecoModeDeviceItem != null) {
                            ecoModeDeviceItem.merge(next);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final g v4(PowerModeBean powerModeBean, EcoModeViewModel ecoModeViewModel, Object obj) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        String scheduleMode = powerModeBean.getScheduleMode();
        if (scheduleMode != null) {
            switch (scheduleMode.hashCode()) {
                case -1414557169:
                    if (scheduleMode.equals("always")) {
                        return ecoModeViewModel.w3(powerModeBean.getBeyondScheduleMode());
                    }
                    break;
                case -1349088399:
                    if (scheduleMode.equals("custom")) {
                        return ecoModeViewModel.y3(powerModeBean.getCustomTime(), powerModeBean.getBeyondScheduleMode());
                    }
                    break;
                case 95346201:
                    if (scheduleMode.equals("daily")) {
                        return ecoModeViewModel.A3(powerModeBean.getDailyTime(), powerModeBean.getBeyondScheduleMode());
                    }
                    break;
                case 1525159659:
                    if (scheduleMode.equals("workday")) {
                        return ecoModeViewModel.f4(powerModeBean.getWorkdayConfig(), powerModeBean.getWorkdayTime(), powerModeBean.getWeekendTime(), powerModeBean.getBeyondScheduleMode());
                    }
                    break;
            }
        }
        return ecoModeViewModel.w3(powerModeBean.getBeyondScheduleMode());
    }

    private final boolean w0(FeatureInfo featureInfo, FeatureInfo featureInfo2) {
        String str = null;
        if (kotlin.jvm.internal.f0.g(featureInfo != null ? featureInfo.getWifiPerformance() : null, featureInfo2 != null ? featureInfo2.getWifiPerformance() : null)) {
            if (kotlin.jvm.internal.f0.g(featureInfo != null ? featureInfo.getWifi56gPerformance() : null, featureInfo2 != null ? featureInfo2.getWifi56gPerformance() : null)) {
                if (kotlin.jvm.internal.f0.g(featureInfo != null ? featureInfo.getWanPort() : null, featureInfo2 != null ? featureInfo2.getWanPort() : null)) {
                    if (kotlin.jvm.internal.f0.g(featureInfo != null ? featureInfo.getLanPort() : null, featureInfo2 != null ? featureInfo2.getLanPort() : null)) {
                        if (kotlin.jvm.internal.f0.g(featureInfo != null ? featureInfo.getLed() : null, featureInfo2 != null ? featureInfo2.getLed() : null)) {
                            if (kotlin.jvm.internal.f0.g(featureInfo != null ? featureInfo.getVoip() : null, featureInfo2 != null ? featureInfo2.getVoip() : null)) {
                                String usb = featureInfo != null ? featureInfo.getUsb() : null;
                                if (featureInfo2 != null) {
                                    str = featureInfo2.getUsb();
                                }
                                if (kotlin.jvm.internal.f0.g(usb, str)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private final io.reactivex.a w3(String str) {
        PowerModeBean powerModeBean = new PowerModeBean();
        powerModeBean.setScheduleMode("always");
        if (N2()) {
            powerModeBean.setType(this.f30857y.getType());
            Boolean bool = Boolean.TRUE;
            EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo(powerModeBean, bool);
            if (L2()) {
                e(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, EcoModeAnalysis.ACTION_SET_UNIFY, ecoModeAdvancedSettingsInfo.toString());
                ecoModeAdvancedSettingsInfo.setAllSet(bool);
                ecoModeAdvancedSettingsInfo.setEcoModeList(this.f30856x.getEcoModeList());
            }
            return H3(ecoModeAdvancedSettingsInfo);
        }
        powerModeBean.setBeyondScheduleMode(str);
        return this.f30835c.h(powerModeBean);
    }

    /* access modifiers changed from: private */
    public static final void w4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x4(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    /* access modifiers changed from: private */
    public static final void y0(EcoModeViewModel ecoModeViewModel) {
        kotlin.jvm.internal.f0.p(ecoModeViewModel, "this$0");
        ecoModeViewModel.f30841i.n(Boolean.TRUE);
        ecoModeViewModel.o3();
    }

    private final boolean y2(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        return kotlin.jvm.internal.f0.g(ecoModeAdvancedSettingsInfo.getCanSkipSchedule(), Boolean.TRUE);
    }

    private final io.reactivex.a y3(List<List<Short>> list, String str) {
        PowerModeBean powerModeBean = new PowerModeBean();
        powerModeBean.setScheduleMode("custom");
        powerModeBean.setCustomTime(list);
        if (N2()) {
            powerModeBean.setType(this.f30857y.getType());
            Boolean bool = Boolean.TRUE;
            EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo(powerModeBean, bool);
            if (L2()) {
                ecoModeAdvancedSettingsInfo.setAllSet(bool);
                ecoModeAdvancedSettingsInfo.setEcoModeList(this.f30856x.getEcoModeList());
            }
            return H3(ecoModeAdvancedSettingsInfo);
        }
        powerModeBean.setBeyondScheduleMode(str);
        return this.f30835c.h(powerModeBean);
    }

    /* access modifiers changed from: private */
    public static final void y4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean z2(int i10, int i11, PowerModeBean powerModeBean) {
        ArrayList<Boolean> V0 = V0(i10, powerModeBean);
        int i12 = i11 / 30;
        if (i12 < V0.size() && V0.size() >= 48) {
            Boolean bool = V0.get(i12);
            kotlin.jvm.internal.f0.o(bool, "dayList[minute / GRANULARITY]");
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final void A0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        ecoModeAdvancedSettingsInfo.setAllSet(Boolean.FALSE);
        ecoModeAdvancedSettingsInfo.setEcoModeList(Collections.singletonList(new EcoModeDeviceItem(Boolean.TRUE, str, new PowerModeBean("auto_power"))));
        H3(ecoModeAdvancedSettingsInfo).L0(new i(this), new j(new EcoModeViewModel$configureDeviceToSmartMode$2(this)));
        if (L2()) {
            e(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, EcoModeAnalysis.ACTION_SET_INDIVIDUAL, new EcoModeAdvancedAnalysisBean(str, "auto_power").toString());
        }
    }

    @NotNull
    public final String A1(@NotNull Context context, @Nullable String str) {
        kotlin.jvm.internal.f0.p(context, "context");
        if (!kotlin.jvm.internal.f0.g(str, "normal") && kotlin.jvm.internal.f0.g(str, "eco")) {
            String string = context.getString(c.h.mp_ad_eco_minimal_performance);
            kotlin.jvm.internal.f0.o(string, "{\n                contex…erformance)\n            }");
            return string;
        }
        String string2 = context.getString(c.h.mp_ad_eco_normal_mode);
        kotlin.jvm.internal.f0.o(string2, "{\n                contex…ormal_mode)\n            }");
        return string2;
    }

    public final boolean A2(@Nullable EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        if ((ecoModeAdvancedSettingsInfo != null ? ecoModeAdvancedSettingsInfo.getPowerMode() : null) == null) {
            return true;
        }
        Calendar deviceCalendar = ecoModeAdvancedSettingsInfo.getDeviceCalendar();
        this.G = deviceCalendar;
        if (deviceCalendar == null) {
            return true;
        }
        kotlin.jvm.internal.f0.m(deviceCalendar);
        Calendar calendar = this.G;
        kotlin.jvm.internal.f0.m(calendar);
        Calendar calendar2 = this.G;
        kotlin.jvm.internal.f0.m(calendar2);
        PowerModeBean powerMode = ecoModeAdvancedSettingsInfo.getPowerMode();
        kotlin.jvm.internal.f0.m(powerMode);
        return z2(deviceCalendar.get(7) - 1, (calendar.get(11) * 60) + calendar2.get(12), powerMode);
    }

    public final void B3(int i10) {
        this.B = i10;
    }

    public final void B4(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        Boolean bool = Boolean.FALSE;
        ecoModeAdvancedSettingsInfo.setAllSet(bool);
        ecoModeAdvancedSettingsInfo.setEcoModeList(Collections.singletonList(new EcoModeDeviceItem(bool, str, (PowerModeBean) null, 4, (u) null)));
        H3(ecoModeAdvancedSettingsInfo).L0(new v0(this), new w0(new EcoModeViewModel$turnOffDeviceEcoMode$2(this)));
        if (L2() && this.L != null) {
            e(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, "ActionTurnOff", new EcoModeEntryAnalysisBean(ecoModeAdvancedSettingsInfo.isAllSet(), this.L).toString());
        }
    }

    public final void C3(boolean z10) {
        this.f30853u = z10;
    }

    public final void D0(int i10) {
        if (i10 == 0 || !(i10 == 1 || i10 == 2)) {
            E4("dashboard");
            return;
        }
        k4();
        if (N2()) {
            e("CategoryEcoMode", "ActionSkip", "dashboard");
        }
    }

    public final void D3(int i10) {
        this.I = i10;
    }

    public final void E3(boolean z10) {
        this.f30835c.c(z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E4(@org.jetbrains.annotations.Nullable java.lang.String r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r2 = new com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo
            r2.<init>()
            boolean r3 = r21.L2()
            if (r3 == 0) goto L_0x0081
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r3 = r0.f30856x
            java.lang.Boolean r3 = r3.isAllSet()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x0021
            r2.setAllSet(r4)
            goto L_0x0081
        L_0x0021:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.setAllSet(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.setEcoModeList(r3)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r3 = r0.f30856x
            java.util.List r3 = r3.getEcoModeList()
            if (r3 == 0) goto L_0x0086
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x003c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0086
            java.lang.Object r4 = r3.next()
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r4 = (com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem) r4
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r15 = new com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 2047(0x7ff, float:2.868E-42)
            r19 = 0
            r5 = r15
            r20 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            java.lang.String r4 = r4.getDeviceId()
            r5 = r20
            r5.setDeviceId(r4)
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r5.setEnable(r4)
            java.util.List r4 = r2.getEcoModeList()
            if (r4 == 0) goto L_0x003c
            r4.add(r5)
            goto L_0x003c
        L_0x0081:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.setEnable(r3)
        L_0x0086:
            io.reactivex.a r2 = r0.H3(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOffEcoModeAdvanced$2 r3 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOffEcoModeAdvanced$2
            r3.<init>(r0)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.s r4 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.s
            r4.<init>(r3)
            io.reactivex.a r2 = r2.R(r4)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.t r3 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.t
            r3.<init>(r0)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOffEcoModeAdvanced$4 r4 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOffEcoModeAdvanced$4
            r4.<init>(r0)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.u r5 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.u
            r5.<init>(r4)
            r2.L0(r3, r5)
            boolean r2 = r21.L2()
            java.lang.String r3 = "ActionTurnOff"
            if (r2 == 0) goto L_0x00c5
            if (r1 == 0) goto L_0x00c5
            com.tplink.apps.feature.ecomode.analysis.EcoModeEntryAnalysisBean r2 = new com.tplink.apps.feature.ecomode.analysis.EcoModeEntryAnalysisBean
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r2.<init>(r4, r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "CategoryEcoModeAuto"
            r0.e(r2, r3, r1)
            goto L_0x00db
        L_0x00c5:
            boolean r2 = r21.N2()
            if (r2 == 0) goto L_0x00db
            java.lang.String r2 = "dashboard"
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x00d4
            goto L_0x00d6
        L_0x00d4:
            java.lang.String r2 = "config"
        L_0x00d6:
            java.lang.String r1 = "CategoryEcoMode"
            r0.e(r1, r3, r2)
        L_0x00db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.E4(java.lang.String):void");
    }

    public final boolean F2() {
        int i10 = this.B;
        return 35 == i10 || 36 == i10 || 37 == i10 || 38 == i10 || 39 == i10 || 40 == i10 || 41 == i10;
    }

    public final void F3(@Nullable EcoModeDeviceItem ecoModeDeviceItem) {
        this.K = ecoModeDeviceItem;
    }

    public final void G0() {
        PowerModeBean powerModeBean;
        String ecoModeAdvancedAnalysisBean;
        String str;
        String str2;
        String str3 = null;
        if (this.M == null) {
            powerModeBean = this.f30857y;
        } else {
            EcoModeDeviceItem ecoModeDeviceItem = this.K;
            powerModeBean = ecoModeDeviceItem != null ? ecoModeDeviceItem.getPowerMode() : null;
        }
        if (powerModeBean != null) {
            str3 = powerModeBean.getScheduleMode();
        }
        if (kotlin.jvm.internal.f0.g("workday", str3)) {
            if (powerModeBean.getWorkdayConfig() == null) {
                powerModeBean.setWorkdayConfig((byte) 62);
            }
            if (powerModeBean.getWeekendTime() == null) {
                powerModeBean.setWeekendTime(new ArrayList());
            }
            if (powerModeBean.getWorkdayTime() == null) {
                powerModeBean.setWorkdayTime(new ArrayList());
            }
        }
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        if (!L2()) {
            ecoModeAdvancedSettingsInfo.setPowerMode(powerModeBean);
            ecoModeAdvancedSettingsInfo.setEnable(Boolean.TRUE);
        } else if (this.M == null) {
            Boolean bool = Boolean.TRUE;
            ecoModeAdvancedSettingsInfo.setAllSet(bool);
            ecoModeAdvancedSettingsInfo.setEnable(bool);
            ecoModeAdvancedSettingsInfo.setPowerMode(powerModeBean);
        } else {
            ecoModeAdvancedSettingsInfo.setAllSet(Boolean.FALSE);
            ecoModeAdvancedSettingsInfo.setEcoModeList(Collections.singletonList(this.K));
        }
        this.f30835c.j(ecoModeAdvancedSettingsInfo).L0(new s0(this), new x0(new EcoModeViewModel$firstGuideEcoModeAdvanced$2(this)));
        if (L2()) {
            ecoModeAdvancedAnalysisBean = new EcoModeAdvancedAnalysisBean(this.f30857y, Boolean.TRUE).toString();
            str = EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO;
            str2 = EcoModeAnalysis.ACTION_SET_UNIFY;
        } else if (N2()) {
            ecoModeAdvancedAnalysisBean = new EcoModeAdvancedAnalysisBean(this.f30857y, Boolean.TRUE).toString();
            str = "CategoryEcoMode";
            str2 = "ActionComplete";
        } else {
            return;
        }
        e(str, str2, ecoModeAdvancedAnalysisBean);
    }

    public final boolean G2(int i10) {
        return 35 == i10 || 36 == i10 || 37 == i10 || 38 == i10 || 39 == i10 || 40 == i10 || 41 == i10;
    }

    public final void G3(@NotNull EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        kotlin.jvm.internal.f0.p(ecoModeAdvancedSettingsInfo, "<set-?>");
        this.f30856x = ecoModeAdvancedSettingsInfo;
    }

    public final boolean I2(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeDeviceItem ecoModeDeviceItem = this.J.get(str);
        if (ecoModeDeviceItem != null) {
            return ecoModeDeviceItem.isDeviceConfigureChanged(this.K);
        }
        return false;
    }

    public final void I3(boolean z10) {
        this.f30854v = z10;
    }

    public final void J0() {
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = N2() ? new EcoModeAdvancedSettingsInfo(new PowerModeBean("normal_power", "always"), Boolean.TRUE) : new EcoModeAdvancedSettingsInfo(new PowerModeBean("auto", new SubOptionsInfo((Boolean) null, (Boolean) null, (Boolean) null, (FeatureInfo) null, (FeatureInfo) null, (FeatureInfo) null, this.D.getWifiPerformance(), this.D.getWifi56gPerformance(), this.D.getWanPort(), this.D.getLanPort(), this.D.getLed(), this.D.getVoip(), this.D.getUsb())), Boolean.TRUE);
        this.f30835c.j(ecoModeAdvancedSettingsInfo).M(new k0(this)).L0(new l0(this, ecoModeAdvancedSettingsInfo), new m0(new EcoModeViewModel$firstStartEcoModeAdvanced$3(this)));
    }

    public final boolean J2(@NotNull String str) {
        PowerModeBean powerMode;
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeDeviceItem ecoModeDeviceItem = this.J.get(str);
        if (ecoModeDeviceItem == null || (powerMode = ecoModeDeviceItem.getPowerMode()) == null) {
            return false;
        }
        EcoModeDeviceItem ecoModeDeviceItem2 = this.K;
        return powerMode.isScheduleTypeChanged(ecoModeDeviceItem2 != null ? ecoModeDeviceItem2.getPowerMode() : null);
    }

    public final void J3(@NotNull PowerModeBean powerModeBean) {
        kotlin.jvm.internal.f0.p(powerModeBean, "<set-?>");
        this.A = powerModeBean;
    }

    public final void J4() {
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        if (L2()) {
            Serializable a10 = com.tplink.libtputility.serialize.a.a(this.f30856x);
            kotlin.jvm.internal.f0.o(a10, "clone(ecoModeAdvanceBean)");
            ecoModeAdvancedSettingsInfo = (EcoModeAdvancedSettingsInfo) a10;
            ecoModeAdvancedSettingsInfo.checkTurnOnParams();
        } else {
            ecoModeAdvancedSettingsInfo.setEnable(Boolean.TRUE);
            ecoModeAdvancedSettingsInfo.setPowerMode((this.f30857y.getType() == null || this.f30857y.getScheduleMode() == null) ? new PowerModeBean("normal_power", "always") : this.f30857y);
        }
        H3(ecoModeAdvancedSettingsInfo).R(new z(new EcoModeViewModel$turnOnEco$1(this))).L0(new a0(this), new b0(new EcoModeViewModel$turnOnEco$3(this)));
        e("CategoryEcoMode", "ActionComplete", new EcoModeAdvancedAnalysisBean(this.f30857y, Boolean.TRUE).toString());
    }

    @NotNull
    public final String K1(@NotNull Context context, @Nullable EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo, @Nullable Integer num) {
        kotlin.jvm.internal.f0.p(context, "context");
        if (num == null) {
            return I1(context, ecoModeAdvancedSettingsInfo);
        }
        return I1(context, ecoModeAdvancedSettingsInfo) + A4(num, context);
    }

    public final boolean K2() {
        return this.f30853u;
    }

    public final void K3(@Nullable String str) {
        this.L = str;
    }

    public final boolean L2() {
        return this.f30835c.t();
    }

    public final void L3(@Nullable FeatureInfo featureInfo) {
        this.C = featureInfo;
    }

    @NotNull
    public final String M1(@NotNull Context context, @Nullable String str) {
        String str2;
        String str3;
        kotlin.jvm.internal.f0.p(context, "context");
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 3551) {
                if (hashCode != 100241) {
                    if (hashCode == 109935 && str.equals("off")) {
                        str3 = context.getString(c.k.common_off);
                        str2 = "{\n                contex…common_off)\n            }";
                    }
                } else if (str.equals("eco")) {
                    str3 = context.getString(c.h.mp_ad_eco_led_dim);
                    str2 = "{\n                contex…co_led_dim)\n            }";
                }
                kotlin.jvm.internal.f0.o(str3, str2);
                return str3;
            }
            boolean equals = str.equals("on");
        }
        String string = context.getString(c.k.common_on);
        kotlin.jvm.internal.f0.o(string, "{\n                contex….common_on)\n            }");
        return string;
    }

    public final boolean M2() {
        return this.f30854v;
    }

    public final void M3(@Nullable String str) {
        this.M = str;
    }

    @NotNull
    public final f0<Boolean> N1() {
        return this.f30844l;
    }

    public final boolean N2() {
        return this.f30835c.k();
    }

    public final void N3(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "powerModeType");
        this.f30857y.setType(str);
        this.f30851s.n(1);
    }

    public final void N4() {
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        ecoModeAdvancedSettingsInfo.setAllSet(Boolean.FALSE);
        ecoModeAdvancedSettingsInfo.setEcoModeList(this.f30856x.getEcoModeList());
        H3(ecoModeAdvancedSettingsInfo).L0(new t0(this), new u0(new EcoModeViewModel$turnOnEcoAutoIndividually$2(this)));
    }

    @Nullable
    public final String O1() {
        PowerModeBean powerMode = this.f30856x.getPowerMode();
        if (powerMode != null) {
            return powerMode.getType();
        }
        return null;
    }

    public final boolean O2() {
        return this.f30835c.a();
    }

    public final void O3(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        kotlin.jvm.internal.f0.p(str, "type");
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        PowerModeBean powerModeBean = (PowerModeBean) com.tplink.libtputility.serialize.a.a(this.f30857y);
        powerModeBean.setType(str);
        ecoModeAdvancedSettingsInfo.setPowerMode(powerModeBean);
        Boolean bool = Boolean.TRUE;
        ecoModeAdvancedSettingsInfo.setEnable(bool);
        if (L2()) {
            ecoModeAdvancedSettingsInfo.setAllSet(bool);
            ecoModeAdvancedSettingsInfo.setEcoModeList(this.f30856x.getEcoModeList());
        }
        H3(ecoModeAdvancedSettingsInfo).R(new f0(new EcoModeViewModel$setPowerModeAdvancedType$1(this))).L0(new g0(this), new i0(new EcoModeViewModel$setPowerModeAdvancedType$3(this)));
        this.f30841i.n(null);
        if (L2()) {
            str2 = new EcoModeAdvancedAnalysisBean(powerModeBean, bool).toString();
            str4 = EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO;
            str3 = EcoModeAnalysis.ACTION_SET_UNIFY;
        } else {
            str2 = new EcoModeAdvancedAnalysisBean(powerModeBean, bool).toString();
            str4 = "CategoryEcoMode";
            str3 = "ActionComplete";
        }
        e(str4, str3, str2);
    }

    public final void P0(@Nullable String str, @NotNull Context context) {
        EcoModeDeviceItem ecoModeDeviceItem;
        PowerModeBean powerMode;
        kotlin.jvm.internal.f0.p(context, "context");
        String str2 = this.M;
        if (str2 != null) {
            str = str2;
        }
        com.tplink.apps.feature.ecomode.advanced.bean.a aVar = null;
        if (!(str == null || str.length() == 0) ? !((ecoModeDeviceItem = this.J.get(str)) == null || (powerMode = ecoModeDeviceItem.getPowerMode()) == null) : (powerMode = this.f30856x.getPowerMode()) != null) {
            aVar = com.tplink.apps.feature.ecomode.advanced.widget.a.A(powerMode, this.f30856x.getDeviceCalendar(), context);
        }
        this.f30850r.n(aVar);
    }

    @NotNull
    public final PowerModeBean P1() {
        return this.f30857y;
    }

    public final boolean P2() {
        boolean z10 = true;
        if (this.f30837e.f() != null) {
            EcoModeAdvancedSettingsInfo f10 = this.f30837e.f();
            PowerModeBean powerModeBean = null;
            if ((f10 != null ? f10.getPowerMode() : null) != null) {
                EcoModeAdvancedSettingsInfo f11 = this.f30837e.f();
                if (f11 != null) {
                    powerModeBean = f11.getPowerMode();
                }
                kotlin.jvm.internal.f0.m(powerModeBean);
                if ((powerModeBean.getBeyondScheduleMode() != null && !kotlin.jvm.internal.f0.g(powerModeBean.getBeyondScheduleMode(), "") && !kotlin.jvm.internal.f0.g(this.A.getBeyondScheduleMode(), powerModeBean.getBeyondScheduleMode())) || ((powerModeBean.getBeyondScheduleMode() == null || kotlin.jvm.internal.f0.g(powerModeBean.getBeyondScheduleMode(), "")) && kotlin.jvm.internal.f0.g(this.A.getBeyondScheduleMode(), "auto"))) {
                    return (!kotlin.jvm.internal.f0.g("daily", this.A.getScheduleMode()) || !R2(this.A.getDailyTime())) && (!kotlin.jvm.internal.f0.g("workday", this.A.getScheduleMode()) || !R2(this.A.getWorkdayTime()) || !R2(this.A.getWeekendTime())) && (!kotlin.jvm.internal.f0.g("custom", this.A.getScheduleMode()) || !E2(this.A.getCustomTime()));
                }
                if (!kotlin.jvm.internal.f0.g(this.A.getScheduleMode(), powerModeBean.getScheduleMode()) && kotlin.jvm.internal.f0.g("always", this.A.getScheduleMode())) {
                    return true;
                }
                boolean R2 = R2(this.A.getDailyTime());
                if (kotlin.jvm.internal.f0.g("daily", this.A.getScheduleMode())) {
                    return H2(powerModeBean, this.A, R2);
                }
                if (!R2(this.A.getWorkdayTime()) || !R2(this.A.getWeekendTime())) {
                    z10 = false;
                }
                if (kotlin.jvm.internal.f0.g("workday", this.A.getScheduleMode())) {
                    return a3(powerModeBean, this.A, z10);
                }
                boolean E2 = E2(this.A.getCustomTime());
                if (kotlin.jvm.internal.f0.g("custom", this.A.getScheduleMode())) {
                    return C2(powerModeBean, this.A, E2);
                }
                return false;
            }
        }
        return true;
    }

    public final void P3(@NotNull String str, @NotNull FeatureInfo featureInfo) {
        kotlin.jvm.internal.f0.p(str, "type");
        kotlin.jvm.internal.f0.p(featureInfo, "featureInfo");
        this.f30835c.y(new com.tplink.apps.data.ecomode.advanced.model.a(str, featureInfo)).R(new v(new EcoModeViewModel$setPowerModeAdvancedType$4(this))).L0(new x(this), new y(new EcoModeViewModel$setPowerModeAdvancedType$6(this)));
    }

    public final int Q0(@Nullable String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -965653354) {
                if (hashCode != -687751078) {
                    if (hashCode == 491003821) {
                        boolean equals = str.equals("normal_power");
                    }
                } else if (str.equals("low_power")) {
                    return c.h.mp_ad_eco_mode_v2_efficient;
                }
            } else if (str.equals("super_low_power")) {
                return c.h.mp_ad_eco_mode_v2_standby;
            }
        }
        return c.h.mp_ad_eco_mode_v2_balanced;
    }

    public final int Q1(@Nullable String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1897319763) {
                if (hashCode != -1349088399) {
                    if (hashCode == 3005871) {
                        boolean equals = str.equals("auto");
                    }
                } else if (str.equals("custom")) {
                    return c.h.mp_ad_eco_mode_current_in_custom_tips;
                }
            } else if (str.equals("standby")) {
                return c.h.mp_ad_eco_mode_current_in_standby_tips;
            }
        }
        return c.h.mp_ad_eco_mode_current_in_smart_tips;
    }

    public final boolean Q2() {
        PowerModeBean powerMode;
        if (this.M == null) {
            powerMode = this.f30857y;
        } else {
            EcoModeDeviceItem ecoModeDeviceItem = this.K;
            powerMode = ecoModeDeviceItem != null ? ecoModeDeviceItem.getPowerMode() : null;
        }
        return T2(powerMode);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0245, code lost:
        if (r2 != null) goto L_0x0354;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0352, code lost:
        if (r2 != null) goto L_0x0354;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0137, code lost:
        if (r2 != null) goto L_0x0354;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Q4() {
        /*
            r5 = this;
            com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r0 = new com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setEnable(r1)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r5.f30857y
            r0.setPowerMode(r1)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r5.f30857y
            java.lang.String r1 = r1.getType()
            if (r1 == 0) goto L_0x035b
            int r2 = r1.hashCode()
            r3 = -1897319763(0xffffffff8ee932ad, float:-5.7487734E-30)
            r4 = 0
            if (r2 == r3) goto L_0x0249
            r3 = -1349088399(0xffffffffaf968b71, float:-2.738392E-10)
            if (r2 == r3) goto L_0x013b
            r3 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r2 == r3) goto L_0x002d
            goto L_0x035b
        L_0x002d:
            java.lang.String r2 = "auto"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0037
            goto L_0x035b
        L_0x0037:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0042
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0043
        L_0x0042:
            r1 = r4
        L_0x0043:
            if (r1 != 0) goto L_0x0046
            goto L_0x005d
        L_0x0046:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0059
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getAuto()
            if (r2 == 0) goto L_0x0059
            java.lang.String r2 = r2.getWifiPerformance()
            goto L_0x005a
        L_0x0059:
            r2 = r4
        L_0x005a:
            r1.setWifiPerformance(r2)
        L_0x005d:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0068
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0069
        L_0x0068:
            r1 = r4
        L_0x0069:
            if (r1 != 0) goto L_0x006c
            goto L_0x0083
        L_0x006c:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x007f
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getAuto()
            if (r2 == 0) goto L_0x007f
            java.lang.String r2 = r2.getWifi56gPerformance()
            goto L_0x0080
        L_0x007f:
            r2 = r4
        L_0x0080:
            r1.setWifi56gPerformance(r2)
        L_0x0083:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x008e
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x008f
        L_0x008e:
            r1 = r4
        L_0x008f:
            if (r1 != 0) goto L_0x0092
            goto L_0x00a9
        L_0x0092:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x00a5
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getAuto()
            if (r2 == 0) goto L_0x00a5
            java.lang.String r2 = r2.getWanPort()
            goto L_0x00a6
        L_0x00a5:
            r2 = r4
        L_0x00a6:
            r1.setWanPort(r2)
        L_0x00a9:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x00b4
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x00b5
        L_0x00b4:
            r1 = r4
        L_0x00b5:
            if (r1 != 0) goto L_0x00b8
            goto L_0x00cf
        L_0x00b8:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x00cb
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getAuto()
            if (r2 == 0) goto L_0x00cb
            java.lang.String r2 = r2.getLanPort()
            goto L_0x00cc
        L_0x00cb:
            r2 = r4
        L_0x00cc:
            r1.setLanPort(r2)
        L_0x00cf:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x00da
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x00db
        L_0x00da:
            r1 = r4
        L_0x00db:
            if (r1 != 0) goto L_0x00de
            goto L_0x00f5
        L_0x00de:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x00f1
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getAuto()
            if (r2 == 0) goto L_0x00f1
            java.lang.String r2 = r2.getLed()
            goto L_0x00f2
        L_0x00f1:
            r2 = r4
        L_0x00f2:
            r1.setLed(r2)
        L_0x00f5:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0100
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0101
        L_0x0100:
            r1 = r4
        L_0x0101:
            if (r1 != 0) goto L_0x0104
            goto L_0x011b
        L_0x0104:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0117
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getAuto()
            if (r2 == 0) goto L_0x0117
            java.lang.String r2 = r2.getVoip()
            goto L_0x0118
        L_0x0117:
            r2 = r4
        L_0x0118:
            r1.setVoip(r2)
        L_0x011b:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0126
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0127
        L_0x0126:
            r1 = r4
        L_0x0127:
            if (r1 != 0) goto L_0x012b
            goto L_0x035b
        L_0x012b:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0358
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getAuto()
            if (r2 == 0) goto L_0x0358
            goto L_0x0354
        L_0x013b:
            java.lang.String r2 = "custom"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0145
            goto L_0x035b
        L_0x0145:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0150
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0151
        L_0x0150:
            r1 = r4
        L_0x0151:
            if (r1 != 0) goto L_0x0154
            goto L_0x016b
        L_0x0154:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0167
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getCustom()
            if (r2 == 0) goto L_0x0167
            java.lang.String r2 = r2.getWifiPerformance()
            goto L_0x0168
        L_0x0167:
            r2 = r4
        L_0x0168:
            r1.setWifiPerformance(r2)
        L_0x016b:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0176
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0177
        L_0x0176:
            r1 = r4
        L_0x0177:
            if (r1 != 0) goto L_0x017a
            goto L_0x0191
        L_0x017a:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x018d
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getCustom()
            if (r2 == 0) goto L_0x018d
            java.lang.String r2 = r2.getWifi56gPerformance()
            goto L_0x018e
        L_0x018d:
            r2 = r4
        L_0x018e:
            r1.setWifi56gPerformance(r2)
        L_0x0191:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x019c
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x019d
        L_0x019c:
            r1 = r4
        L_0x019d:
            if (r1 != 0) goto L_0x01a0
            goto L_0x01b7
        L_0x01a0:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x01b3
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getCustom()
            if (r2 == 0) goto L_0x01b3
            java.lang.String r2 = r2.getWanPort()
            goto L_0x01b4
        L_0x01b3:
            r2 = r4
        L_0x01b4:
            r1.setWanPort(r2)
        L_0x01b7:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x01c2
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x01c3
        L_0x01c2:
            r1 = r4
        L_0x01c3:
            if (r1 != 0) goto L_0x01c6
            goto L_0x01dd
        L_0x01c6:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x01d9
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getCustom()
            if (r2 == 0) goto L_0x01d9
            java.lang.String r2 = r2.getLanPort()
            goto L_0x01da
        L_0x01d9:
            r2 = r4
        L_0x01da:
            r1.setLanPort(r2)
        L_0x01dd:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x01e8
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x01e9
        L_0x01e8:
            r1 = r4
        L_0x01e9:
            if (r1 != 0) goto L_0x01ec
            goto L_0x0203
        L_0x01ec:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x01ff
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getCustom()
            if (r2 == 0) goto L_0x01ff
            java.lang.String r2 = r2.getLed()
            goto L_0x0200
        L_0x01ff:
            r2 = r4
        L_0x0200:
            r1.setLed(r2)
        L_0x0203:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x020e
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x020f
        L_0x020e:
            r1 = r4
        L_0x020f:
            if (r1 != 0) goto L_0x0212
            goto L_0x0229
        L_0x0212:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0225
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getCustom()
            if (r2 == 0) goto L_0x0225
            java.lang.String r2 = r2.getVoip()
            goto L_0x0226
        L_0x0225:
            r2 = r4
        L_0x0226:
            r1.setVoip(r2)
        L_0x0229:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0234
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0235
        L_0x0234:
            r1 = r4
        L_0x0235:
            if (r1 != 0) goto L_0x0239
            goto L_0x035b
        L_0x0239:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0358
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getCustom()
            if (r2 == 0) goto L_0x0358
            goto L_0x0354
        L_0x0249:
            java.lang.String r2 = "standby"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0253
            goto L_0x035b
        L_0x0253:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x025e
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x025f
        L_0x025e:
            r1 = r4
        L_0x025f:
            if (r1 != 0) goto L_0x0262
            goto L_0x0279
        L_0x0262:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0275
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getStandby()
            if (r2 == 0) goto L_0x0275
            java.lang.String r2 = r2.getWifiPerformance()
            goto L_0x0276
        L_0x0275:
            r2 = r4
        L_0x0276:
            r1.setWifiPerformance(r2)
        L_0x0279:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0284
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0285
        L_0x0284:
            r1 = r4
        L_0x0285:
            if (r1 != 0) goto L_0x0288
            goto L_0x029f
        L_0x0288:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x029b
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getStandby()
            if (r2 == 0) goto L_0x029b
            java.lang.String r2 = r2.getWifi56gPerformance()
            goto L_0x029c
        L_0x029b:
            r2 = r4
        L_0x029c:
            r1.setWifi56gPerformance(r2)
        L_0x029f:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x02aa
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x02ab
        L_0x02aa:
            r1 = r4
        L_0x02ab:
            if (r1 != 0) goto L_0x02ae
            goto L_0x02c5
        L_0x02ae:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x02c1
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getStandby()
            if (r2 == 0) goto L_0x02c1
            java.lang.String r2 = r2.getWanPort()
            goto L_0x02c2
        L_0x02c1:
            r2 = r4
        L_0x02c2:
            r1.setWanPort(r2)
        L_0x02c5:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x02d0
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x02d1
        L_0x02d0:
            r1 = r4
        L_0x02d1:
            if (r1 != 0) goto L_0x02d4
            goto L_0x02eb
        L_0x02d4:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x02e7
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getStandby()
            if (r2 == 0) goto L_0x02e7
            java.lang.String r2 = r2.getLanPort()
            goto L_0x02e8
        L_0x02e7:
            r2 = r4
        L_0x02e8:
            r1.setLanPort(r2)
        L_0x02eb:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x02f6
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x02f7
        L_0x02f6:
            r1 = r4
        L_0x02f7:
            if (r1 != 0) goto L_0x02fa
            goto L_0x0311
        L_0x02fa:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x030d
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getStandby()
            if (r2 == 0) goto L_0x030d
            java.lang.String r2 = r2.getLed()
            goto L_0x030e
        L_0x030d:
            r2 = r4
        L_0x030e:
            r1.setLed(r2)
        L_0x0311:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x031c
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x031d
        L_0x031c:
            r1 = r4
        L_0x031d:
            if (r1 != 0) goto L_0x0320
            goto L_0x0337
        L_0x0320:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0333
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getStandby()
            if (r2 == 0) goto L_0x0333
            java.lang.String r2 = r2.getVoip()
            goto L_0x0334
        L_0x0333:
            r2 = r4
        L_0x0334:
            r1.setVoip(r2)
        L_0x0337:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r0.getPowerMode()
            if (r1 == 0) goto L_0x0342
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r1 = r1.getSubOptions()
            goto L_0x0343
        L_0x0342:
            r1 = r4
        L_0x0343:
            if (r1 != 0) goto L_0x0346
            goto L_0x035b
        L_0x0346:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r5.f30857y
            com.tplink.apps.data.ecomode.advanced.model.SubOptionsInfo r2 = r2.getSubOptions()
            if (r2 == 0) goto L_0x0358
            com.tplink.apps.data.ecomode.advanced.model.FeatureInfo r2 = r2.getStandby()
            if (r2 == 0) goto L_0x0358
        L_0x0354:
            java.lang.String r4 = r2.getUsb()
        L_0x0358:
            r1.setUsb(r4)
        L_0x035b:
            io.reactivex.a r0 = r5.H3(r0)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOnEcoModeAdvanced$1 r1 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOnEcoModeAdvanced$1
            r1.<init>(r5)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.f r2 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.f
            r2.<init>(r1)
            io.reactivex.a r0 = r0.R(r2)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.g r1 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.g
            r1.<init>(r5)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOnEcoModeAdvanced$3 r2 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel$turnOnEcoModeAdvanced$3
            r2.<init>(r5)
            com.tplink.apps.feature.ecomode.advanced.viewmodel.h r3 = new com.tplink.apps.feature.ecomode.advanced.viewmodel.h
            r3.<init>(r2)
            r0.L0(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.Q4():void");
    }

    public final int R0() {
        String type = this.f30857y.getType();
        if (type != null) {
            int hashCode = type.hashCode();
            if (hashCode != -965653354) {
                if (hashCode != -687751078) {
                    if (hashCode == -42890635 && type.equals("auto_power")) {
                        return c.h.mp_ad_eco_smart_mode;
                    }
                } else if (type.equals("low_power")) {
                    return c.h.mp_ad_eco_mode_v2_mode_efficient;
                }
            } else if (type.equals("super_low_power")) {
                return c.h.mp_ad_eco_mode_v2_mode_standby;
            }
        }
        return c.h.mp_ad_eco_mode_v2_mode_balanced;
    }

    public final int R1() {
        String type = this.f30857y.getType();
        return kotlin.jvm.internal.f0.g(type, "low_power") ? c.h.mp_ad_eco_mode_v2_estimate_25_percentage : kotlin.jvm.internal.f0.g(type, "super_low_power") ? c.h.mp_ad_eco_mode_v2_estimate_35_percentage : c.h.mp_ad_eco_mode_v2_estimate_10_percentage;
    }

    @NotNull
    public final FeatureInfo S0() {
        return this.D;
    }

    @Nullable
    public final String S1() {
        return this.f30858z;
    }

    @NotNull
    public final f0<Boolean> T0() {
        return this.f30845m;
    }

    @NotNull
    public final SingleLiveEvent2<com.tplink.apps.feature.ecomode.advanced.bean.a> T1() {
        return this.f30850r;
    }

    public final boolean T2(@Nullable PowerModeBean powerModeBean) {
        List<Short> weekendTime;
        if (powerModeBean == null) {
            return false;
        }
        if (kotlin.jvm.internal.f0.g("daily", powerModeBean.getScheduleMode())) {
            weekendTime = powerModeBean.getDailyTime();
        } else if (kotlin.jvm.internal.f0.g("workday", powerModeBean.getScheduleMode())) {
            if (powerModeBean.getWorkdayConfig() != null) {
                Byte workdayConfig = powerModeBean.getWorkdayConfig();
                if (workdayConfig != null && workdayConfig.byteValue() == 0) {
                    weekendTime = powerModeBean.getWeekendTime();
                }
            }
            if (powerModeBean.getWorkdayConfig() != null) {
                Byte workdayConfig2 = powerModeBean.getWorkdayConfig();
                if (workdayConfig2 != null && workdayConfig2.byteValue() == Byte.MAX_VALUE) {
                    return U2(powerModeBean.getWorkdayTime());
                }
            }
            return U2(powerModeBean.getWorkdayTime()) && U2(powerModeBean.getWeekendTime());
        } else if (kotlin.jvm.internal.f0.g("custom", powerModeBean.getScheduleMode())) {
            return D2(powerModeBean.getCustomTime());
        } else {
            return false;
        }
        return U2(weekendTime);
    }

    @NotNull
    public final io.reactivex.disposables.a U0() {
        return (io.reactivex.disposables.a) this.f30852t.getValue();
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> U1() {
        return this.f30846n;
    }

    public final boolean V2(@NotNull boolean[] zArr) {
        kotlin.jvm.internal.f0.p(zArr, "selectTimes");
        for (boolean z10 : zArr) {
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public final void V4(@Nullable String str) {
        FeatureInfo featureInfo;
        if (str == null) {
            str = this.f30857y.getType();
        }
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1897319763) {
                if (hashCode != -1349088399) {
                    if (hashCode == 3005871 && str.equals("auto")) {
                        featureInfo = new FeatureInfo(this.D.getWifiPerformance(), this.D.getWifi56gPerformance(), this.D.getWanPort(), this.D.getLanPort(), this.D.getLed(), this.D.getVoip(), this.D.getUsb());
                    } else {
                        return;
                    }
                } else if (str.equals("custom")) {
                    featureInfo = new FeatureInfo(this.F.getWifiPerformance(), this.F.getWifi56gPerformance(), this.F.getWanPort(), this.F.getLanPort(), this.F.getLed(), this.F.getVoip(), this.F.getUsb());
                } else {
                    return;
                }
            } else if (str.equals("standby")) {
                featureInfo = new FeatureInfo(this.E.getWifiPerformance(), this.E.getWifi56gPerformance(), this.E.getWanPort(), this.E.getLanPort(), this.E.getLed(), this.E.getVoip(), this.E.getUsb());
            } else {
                return;
            }
            this.C = featureInfo;
        }
    }

    @NotNull
    public final String W0(@NotNull Context context, @Nullable String str) {
        String string;
        String str2;
        kotlin.jvm.internal.f0.p(context, "context");
        if (kotlin.jvm.internal.f0.g(str, "auto")) {
            string = context.getString(c.h.mp_ad_eco_mode_smart);
            str2 = "{\n                contex…mode_smart)\n            }";
        } else if (kotlin.jvm.internal.f0.g(str, "off")) {
            string = context.getString(c.h.mp_ad_eco_mode_turn_off);
            str2 = "{\n                contex…e_turn_off)\n            }";
        } else {
            string = context.getString(c.h.mp_ad_eco_mode_turn_off);
            str2 = "context.getString(R.stri….mp_ad_eco_mode_turn_off)";
        }
        kotlin.jvm.internal.f0.o(string, str2);
        return string;
    }

    @NotNull
    public final d0<List<d>> W1() {
        return (d0) this.f30840h.getValue();
    }

    public final boolean W2() {
        EcoModeAdvancedSettingsInfo f10 = this.f30837e.f();
        boolean g10 = f10 != null ? kotlin.jvm.internal.f0.g(f10.getCanSkipSchedule(), Boolean.TRUE) : false;
        if (L2()) {
            if (!g10) {
                return false;
            }
            EcoModeAdvancedSettingsInfo f11 = this.f30837e.f();
            if (!(f11 != null ? kotlin.jvm.internal.f0.g(f11.isActive(), Boolean.TRUE) : false)) {
                return false;
            }
        } else if (!g10) {
            return false;
        } else {
            EcoModeAdvancedSettingsInfo f12 = this.f30837e.f();
            if (f12 != null && f12.isHideSkip()) {
                return false;
            }
        }
        return true;
    }

    public final void W3(@NotNull PowerModeBean powerModeBean) {
        kotlin.jvm.internal.f0.p(powerModeBean, "<set-?>");
        this.f30857y = powerModeBean;
    }

    @NotNull
    public final String X0(@NotNull Context context, @Nullable String str) {
        String str2;
        String str3;
        kotlin.jvm.internal.f0.p(context, "context");
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1897319763) {
                if (hashCode != -1349088399) {
                    if (hashCode == 3005871) {
                        boolean equals = str.equals("auto");
                    }
                } else if (str.equals("custom")) {
                    str3 = context.getString(c.h.mp_ad_eco_mode_custom);
                    str2 = "context.getString(R.string.mp_ad_eco_mode_custom)";
                }
            } else if (str.equals("standby")) {
                str3 = context.getString(c.h.mp_ad_eco_mode_standby);
                str2 = "context.getString(R.string.mp_ad_eco_mode_standby)";
            }
            kotlin.jvm.internal.f0.o(str3, str2);
            return str3;
        }
        String string = context.getString(c.h.mp_ad_eco_mode_smart);
        kotlin.jvm.internal.f0.o(string, "context.getString(R.string.mp_ad_eco_mode_smart)");
        return string;
    }

    @NotNull
    public final String X1(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        return N2() ? Y1(context) : Z1(context);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = r3.getPowerMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean X2(boolean r2, @org.jetbrains.annotations.Nullable com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r3) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x002c
            if (r3 == 0) goto L_0x000f
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r2 = r3.getPowerMode()
            if (r2 == 0) goto L_0x000f
            java.lang.String r2 = r2.getBeyondScheduleMode()
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            java.lang.String r0 = "auto"
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r0)
            if (r2 == 0) goto L_0x002a
            boolean r2 = r1.A2(r3)
            if (r2 == 0) goto L_0x002c
            java.lang.Boolean r2 = r3.getHasSkipSchedule()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r2 != 0) goto L_0x002c
        L_0x002a:
            r2 = 1
            goto L_0x002d
        L_0x002c:
            r2 = 0
        L_0x002d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.X2(boolean, com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo):boolean");
    }

    public final void X3(@NotNull String str, @NotNull FeatureInfo featureInfo) {
        kotlin.jvm.internal.f0.p(str, "type");
        kotlin.jvm.internal.f0.p(featureInfo, "featureInfo");
        this.f30835c.y(new com.tplink.apps.data.ecomode.advanced.model.a(str, featureInfo)).R(new c0(new EcoModeViewModel$setPowerModeFeatureAdvancedType$1(this))).L0(new d0(this, featureInfo), new e0(new EcoModeViewModel$setPowerModeFeatureAdvancedType$3(this)));
    }

    public final void X4(@NotNull FeatureInfo featureInfo) {
        kotlin.jvm.internal.f0.p(featureInfo, "featureInfo");
        SubOptionsInfo subOptions = this.f30857y.getSubOptions();
        if (subOptions != null) {
            subOptions.setWifiPerformance(featureInfo.getWifiPerformance());
        }
        SubOptionsInfo subOptions2 = this.f30857y.getSubOptions();
        if (subOptions2 != null) {
            subOptions2.setWifi56gPerformance(featureInfo.getWifi56gPerformance());
        }
        SubOptionsInfo subOptions3 = this.f30857y.getSubOptions();
        if (subOptions3 != null) {
            subOptions3.setWanPort(featureInfo.getWanPort());
        }
        SubOptionsInfo subOptions4 = this.f30857y.getSubOptions();
        if (subOptions4 != null) {
            subOptions4.setLanPort(featureInfo.getLanPort());
        }
        SubOptionsInfo subOptions5 = this.f30857y.getSubOptions();
        if (subOptions5 != null) {
            subOptions5.setLed(featureInfo.getLed());
        }
        SubOptionsInfo subOptions6 = this.f30857y.getSubOptions();
        if (subOptions6 != null) {
            subOptions6.setVoip(featureInfo.getVoip());
        }
        SubOptionsInfo subOptions7 = this.f30857y.getSubOptions();
        if (subOptions7 != null) {
            subOptions7.setUsb(featureInfo.getUsb());
        }
    }

    @NotNull
    public final FeatureInfo Y0() {
        return this.F;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r0 = r3.getPowerMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Y2(@org.jetbrains.annotations.Nullable com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x000d
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r3.getPowerMode()
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.getBeyondScheduleMode()
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            java.lang.String r1 = "auto"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x002a
            boolean r0 = r2.A2(r3)
            if (r0 == 0) goto L_0x0028
            java.lang.Boolean r3 = r3.getHasSkipSchedule()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r3 == 0) goto L_0x002a
        L_0x0028:
            r3 = 1
            goto L_0x002b
        L_0x002a:
            r3 = 0
        L_0x002b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.Y2(com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo):boolean");
    }

    @NotNull
    public final boolean[] Y4(@NotNull boolean[] zArr) {
        kotlin.jvm.internal.f0.p(zArr, "selectTimes");
        return V2(zArr) ? new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false} : new boolean[]{true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true};
    }

    public final int Z0() {
        return this.B;
    }

    public final void Z4(@NotNull EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        Integer num;
        kotlin.jvm.internal.f0.p(ecoModeAdvancedSettingsInfo, "ecoModeBean");
        boolean isDevicePhoneTimeDifferent = ecoModeAdvancedSettingsInfo.isDevicePhoneTimeDifferent();
        TimeZone timeZone = TimeZone.getDefault();
        Integer timezone = ecoModeAdvancedSettingsInfo.getTimezone();
        kotlin.jvm.internal.f0.m(timezone);
        if (timezone.intValue() * 60 * 1000 != timeZone.getRawOffset() || isDevicePhoneTimeDifferent) {
            num = ecoModeAdvancedSettingsInfo.getTimezone();
            kotlin.jvm.internal.f0.m(num);
        } else {
            num = null;
        }
        this.f30855w = num;
    }

    public final int a2() {
        if (this.f30853u) {
            PowerModeBean powerMode = this.f30856x.getPowerMode();
            if (!kotlin.jvm.internal.f0.g(powerMode != null ? powerMode.getBeyondScheduleMode() : null, "auto") || A2(this.f30856x)) {
                return c.h.mp_ad_eco_mode_skip_current_title;
            }
        }
        return c.h.mp_ad_eco_mode_skip_next_title;
    }

    public final int b1(@NotNull Calendar calendar) {
        kotlin.jvm.internal.f0.p(calendar, "deviceCalender");
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    @NotNull
    public final String b2(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        Pair<String, String> G1 = G1(context, this.f30856x);
        String string = context.getString(N2() ? c.h.mp_ad_eco_mode_v2_skip_next_message : c.h.mp_ad_eco_mode_skip_next_message, new Object[]{G1.getFirst(), G1.getSecond()});
        kotlin.jvm.internal.f0.o(string, "context.getString(\n     …st, pair.second\n        )");
        return string;
    }

    public final boolean b3() {
        return this.f30835c.g();
    }

    public final void b4(@Nullable String str) {
        this.f30858z = str;
    }

    @NotNull
    public final d0<Void> c1() {
        return this.f30849q;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000f, code lost:
        r2 = r2.getDeviceName();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String c2(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "deviceId"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.util.HashMap<java.lang.String, com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem> r0 = r1.J
            java.lang.Object r2 = r0.get(r2)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r2 = (com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem) r2
            if (r2 == 0) goto L_0x0015
            java.lang.String r2 = r2.getDeviceName()
            if (r2 != 0) goto L_0x0017
        L_0x0015:
            java.lang.String r2 = ""
        L_0x0017:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.c2(java.lang.String):java.lang.String");
    }

    public final boolean c3() {
        if (kotlin.jvm.internal.f0.g("daily", this.f30857y.getScheduleMode())) {
            return R2(this.f30857y.getDailyTime());
        }
        if (kotlin.jvm.internal.f0.g("workday", this.f30857y.getScheduleMode())) {
            return R2(this.f30857y.getWorkdayTime()) && R2(this.f30857y.getWeekendTime());
        }
        if (kotlin.jvm.internal.f0.g("custom", this.f30857y.getScheduleMode())) {
            return E2(this.f30857y.getCustomTime());
        }
        return false;
    }

    @NotNull
    public final HashMap<String, f0<com.tplink.apps.data.ecomode.advanced.model.c>> d1() {
        return this.f30848p;
    }

    @Nullable
    public final String d2(@NotNull String str) {
        PowerModeBean powerMode;
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeDeviceItem ecoModeDeviceItem = this.J.get(str);
        if (ecoModeDeviceItem == null || (powerMode = ecoModeDeviceItem.getPowerMode()) == null) {
            return null;
        }
        return powerMode.getType();
    }

    public final void d4(@NotNull FeatureInfo featureInfo) {
        kotlin.jvm.internal.f0.p(featureInfo, "<set-?>");
        this.E = featureInfo;
    }

    public final void e1(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        this.f30835c.A(str).subscribe();
    }

    @NotNull
    public final FeatureInfo e2() {
        return this.E;
    }

    public final void e4(@Nullable Integer num) {
        this.f30855w = num;
    }

    @NotNull
    public final String f1(@NotNull Context context, int i10, @Nullable EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        int i11;
        String str;
        String str2;
        kotlin.jvm.internal.f0.p(context, "context");
        boolean z10 = false;
        if (i10 == 0) {
            if (ecoModeAdvancedSettingsInfo != null && ecoModeAdvancedSettingsInfo.isEcoAutoMode()) {
                z10 = true;
            }
            i11 = (z10 || this.f30856x.isEcoLevel1()) ? c.h.mp_ad_eco_mode_turn_off_message : c.h.mp_ad_eco_mode_turnoff_l2l3_message;
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (ecoModeAdvancedSettingsInfo != null && ecoModeAdvancedSettingsInfo.isEcoAutoMode()) {
                    z10 = true;
                }
                str2 = context.getString(z10 ? c.h.mp_ad_eco_mode_turn_off_message : c.h.mp_ad_eco_mode_turnoff_l2l3_message);
                str = "context.getString(if (ec…ode_turnoff_l2l3_message)";
            } else {
                Pair<String, String> G1 = G1(context, ecoModeAdvancedSettingsInfo);
                str2 = context.getString(c.h.mp_ad_eco_mode_skip_next_message, new Object[]{G1.getFirst(), G1.getSecond()});
                str = "{\n                val pa…          )\n            }";
            }
            kotlin.jvm.internal.f0.o(str2, str);
            return str2;
        } else {
            if (ecoModeAdvancedSettingsInfo != null && ecoModeAdvancedSettingsInfo.isEcoAutoMode()) {
                z10 = true;
            }
            i11 = (z10 || this.f30856x.isEcoLevel1()) ? c.h.mp_ad_eco_mode_skip_current_message : c.h.mp_ad_eco_mode_skip_l2l3_message;
        }
        String string = context.getString(i11);
        kotlin.jvm.internal.f0.o(string, "context.getString(\n     …      }\n                )");
        return string;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> f2() {
        return this.f30839g;
    }

    @NotNull
    public final String g1(@NotNull Context context, int i10) {
        kotlin.jvm.internal.f0.p(context, "context");
        if (i10 == 0) {
            return "";
        }
        if (i10 == 1 || i10 != 2) {
            String string = context.getString(c.h.mp_ad_eco_mode_skip_current_title);
            kotlin.jvm.internal.f0.o(string, "context.getString(R.stri…_mode_skip_current_title)");
            return string;
        }
        String string2 = context.getString(c.h.mp_ad_eco_mode_skip_next_title);
        kotlin.jvm.internal.f0.o(string2, "context.getString(R.stri…eco_mode_skip_next_title)");
        return string2;
    }

    public final int g2(@Nullable String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1897319763) {
                if (hashCode != -1349088399) {
                    if (hashCode == 3005871) {
                        boolean equals = str.equals("auto");
                    }
                } else if (str.equals("custom")) {
                    return c.h.mp_ad_eco_mode_custom;
                }
            } else if (str.equals("standby")) {
                return c.h.mp_ad_eco_mode_standby;
            }
        }
        return c.h.mp_ad_eco_mode_smart;
    }

    public final int h1() {
        return this.I;
    }

    public final int h2(@Nullable String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1897319763) {
                if (hashCode != -1349088399) {
                    if (hashCode == 3005871) {
                        boolean equals = str.equals("auto");
                    }
                } else if (str.equals("custom")) {
                    return c.h.mp_ad_eco_mode_custom_content;
                }
            } else if (str.equals("standby")) {
                return c.h.mp_ad_eco_mode_standby_content;
            }
        }
        return c.k.common_smart;
    }

    @Nullable
    public final EcoModeDeviceItem i1() {
        return this.K;
    }

    public final void i4(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        this.f30835c.f(str).K0(new c(this, str));
    }

    @Nullable
    public final EcoModeDeviceItem j1(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        return this.J.get(str);
    }

    @NotNull
    public final d0<Pair<List<EcoModeDeviceItem>, List<EcoModeDeviceItem>>> j2() {
        return this.f30847o;
    }

    public final void j3() {
        p3().subscribe(new d(new EcoModeViewModel$requestEcoAdvancedData$1(this)), new e(new EcoModeViewModel$requestEcoAdvancedData$2(this)));
    }

    @NotNull
    public final EcoModeAdvancedSettingsInfo k1() {
        return this.f30856x;
    }

    public final void k2() {
        this.f30835c.w().subscribe();
    }

    public final void k4() {
        this.f30835c.f((String) null).L0(new q(this), new r(new EcoModeViewModel$skipSchedule$2(this)));
    }

    @NotNull
    public final d0<EcoModeAdvancedSettingsInfo> l1() {
        return this.f30837e;
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> l2() {
        return this.f30841i;
    }

    @NotNull
    public final PowerModeBean m1() {
        return this.A;
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> m2() {
        return this.f30842j;
    }

    public final void m3(@Nullable String str) {
        if (N2() && !this.H) {
            p3().subscribe(new j0(new EcoModeViewModel$requestEcoAdvancedDataWithUpload$1(this)));
            if (str == null) {
                r3();
            } else {
                e1(str);
            }
            this.H = true;
        }
    }

    public final int n1(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1414557169:
                    boolean equals = str.equals("always");
                    break;
                case -1349088399:
                    if (str.equals("custom")) {
                        return c.h.mp_ad_custom_days;
                    }
                    break;
                case 95346201:
                    if (str.equals("daily")) {
                        return c.h.mp_ad_every_day;
                    }
                    break;
                case 1525159659:
                    if (str.equals("workday")) {
                        return c.h.mp_ad_workday;
                    }
                    break;
            }
        }
        return c.h.mp_ad_eco_always_on;
    }

    @Nullable
    public final Integer n2() {
        return this.f30855w;
    }

    public final void n4() {
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        Boolean bool = Boolean.TRUE;
        ecoModeAdvancedSettingsInfo.setAllSet(bool);
        ecoModeAdvancedSettingsInfo.setEnable(bool);
        ecoModeAdvancedSettingsInfo.setPowerMode(new PowerModeBean("auto_power"));
        if (kotlin.jvm.internal.f0.g(this.f30856x.getHasSetEcoModeAuto(), Boolean.FALSE)) {
            ecoModeAdvancedSettingsInfo.setHasSetEcoModeAuto(bool);
        }
        H3(ecoModeAdvancedSettingsInfo).L0(new w(this), new h0(new EcoModeViewModel$startSmartEco$2(this)));
        if (L2()) {
            e(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, EcoModeAnalysis.ACTION_SET_UNIFY, new EcoModeAdvancedAnalysisBean("auto_power").toString());
        }
    }

    @NotNull
    public final String o1(@NotNull Context context, @Nullable String str) {
        kotlin.jvm.internal.f0.p(context, "context");
        if (!kotlin.jvm.internal.f0.g(str, "normal") && kotlin.jvm.internal.f0.g(str, "eco")) {
            String string = context.getString(c.k.common_disabled);
            kotlin.jvm.internal.f0.o(string, "{\n                contex…n_disabled)\n            }");
            return string;
        }
        String string2 = context.getString(c.k.common_enabled);
        kotlin.jvm.internal.f0.o(string2, "{\n                contex…on_enabled)\n            }");
        return string2;
    }

    @NotNull
    public final String o2(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        String string = context.getString(L2() ? (!this.f30856x.isEcoLevelHigh() || !this.f30856x.isEcoAutoActive()) ? c.h.mp_ad_eco_auto_turn_off_title_v2 : c.h.mp_ad_eco_mode_v2_turnoff_l2l3_message : N2() ? (this.f30856x.isEcoLevel1() || !this.f30856x.isEcoAutoActive()) ? c.h.mp_ad_eco_mode_v2_turn_off_message : c.h.mp_ad_eco_mode_v2_turnoff_l2l3_message : this.f30856x.isEcoAutoMode() ? c.h.mp_ad_eco_mode_turn_off_message : c.h.mp_ad_eco_mode_turnoff_l2l3_message);
        kotlin.jvm.internal.f0.o(string, "{\n            if (ecoMod…)\n            }\n        }");
        return string;
    }

    public final void o3() {
        j3();
        if (L2()) {
            e1("");
        } else {
            r3();
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        U0().e();
    }

    @NotNull
    public final f0<Boolean> p1() {
        return (f0) this.f30838f.getValue();
    }

    @NotNull
    public final String p2(@NotNull Context context) {
        String str;
        kotlin.jvm.internal.f0.p(context, "context");
        String str2 = "";
        if (L2()) {
            if (this.f30856x.isEcoLevelHigh() && this.f30856x.isEcoAutoActive()) {
                str2 = context.getString(c.h.mp_ad_eco_auto_turn_off_title_v2);
            }
            str = "{\n            if (ecoMod…\"\n            }\n        }";
        } else {
            if (N2() && !this.f30856x.isEcoLevel1() && this.f30856x.isEcoAutoActive()) {
                str2 = context.getString(c.h.mp_ad_eco_mode_v2_turn_off_message);
                str = "{\n                contex…ff_message)\n            }";
            }
            return str2;
        }
        kotlin.jvm.internal.f0.o(str2, str);
        return str2;
    }

    @Nullable
    public final String q1() {
        return this.L;
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> q2() {
        return this.f30843k;
    }

    public final void q3(@Nullable String str) {
        if (!N2() || this.H) {
            j3();
            if (str == null) {
                r3();
                return;
            }
            String str2 = this.M;
            if (str2 != null) {
                str = str2;
            }
            e1(str);
        }
    }

    public final void q4() {
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo;
        if (this.f30856x.getPowerMode() != null) {
            ecoModeAdvancedSettingsInfo = this.f30856x;
        } else {
            ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
            Boolean bool = Boolean.TRUE;
            ecoModeAdvancedSettingsInfo.setAllSet(bool);
            ecoModeAdvancedSettingsInfo.setEnable(bool);
            ecoModeAdvancedSettingsInfo.setPowerMode(new PowerModeBean("normal_power", "always"));
        }
        if (kotlin.jvm.internal.f0.g(this.f30856x.getHasSetEcoModeAuto(), Boolean.FALSE)) {
            ecoModeAdvancedSettingsInfo.setHasSetEcoModeAuto(Boolean.TRUE);
        }
        H3(ecoModeAdvancedSettingsInfo).L0(new a(this), new l(new EcoModeViewModel$stayFormerConfigure$2(this)));
        if (L2()) {
            e(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, EcoModeAnalysis.ACTION_SET_UNIFY, new EcoModeAdvancedAnalysisBean(ecoModeAdvancedSettingsInfo.getPowerMode(), ecoModeAdvancedSettingsInfo.getEnable()).toString());
        }
    }

    @Nullable
    public final FeatureInfo r1() {
        return this.C;
    }

    public final void r3() {
        this.f30835c.x().subscribe(new p(new EcoModeViewModel$requestPowerSavedPeriodData$1(this)));
    }

    public final void s2(@NotNull List<Short> list, byte b10) {
        kotlin.jvm.internal.f0.p(list, "selectTimes");
        c4(list);
        if (b10 != 0) {
            for (int i10 = 0; i10 < 7; i10++) {
                if (((b10 >> i10) & 1) == 1) {
                    E0(6 - i10, list);
                }
            }
        }
    }

    @NotNull
    public final f0<Integer> t1() {
        return this.f30851s;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = r0.getPowerMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t3(@org.jetbrains.annotations.NotNull java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "deviceId"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.util.HashMap<java.lang.String, com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem> r0 = r3.J
            java.lang.Object r4 = r0.get(r4)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r4 = (com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem) r4
            if (r4 == 0) goto L_0x0040
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r3.K
            r1 = 0
            if (r0 == 0) goto L_0x001f
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            if (r0 == 0) goto L_0x001f
            java.lang.String r0 = r0.getType()
            goto L_0x0020
        L_0x001f:
            r0 = r1
        L_0x0020:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r2 = r3.K
            if (r2 != 0) goto L_0x0025
            goto L_0x0032
        L_0x0025:
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = r4.getPowerMode()
            java.io.Serializable r4 = com.tplink.libtputility.serialize.a.a(r4)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r4 = (com.tplink.apps.data.ecomode.advanced.model.PowerModeBean) r4
            r2.setPowerMode(r4)
        L_0x0032:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r4 = r3.K
            if (r4 == 0) goto L_0x003a
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = r4.getPowerMode()
        L_0x003a:
            if (r1 != 0) goto L_0x003d
            goto L_0x0040
        L_0x003d:
            r1.setType(r0)
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.t3(java.lang.String):void");
    }

    public final void t4(@Nullable PowerModeBean powerModeBean) {
        if ((powerModeBean != null ? powerModeBean.getScheduleMode() : null) != null) {
            z.fromCallable(new n0(new EcoModeViewModel$switchEcoModeAdvancedScheduleType$1(powerModeBean))).flatMapCompletable(new o0(powerModeBean, this)).R(new p0(new EcoModeViewModel$switchEcoModeAdvancedScheduleType$3(this))).L0(new q0(this), new r0(new EcoModeViewModel$switchEcoModeAdvancedScheduleType$5(this)));
            if (N2()) {
                e("CategoryEcoMode", "ActionComplete", new EcoModeAdvancedAnalysisBean(this.f30857y, Boolean.TRUE).toString());
            }
        }
    }

    public final boolean u0(@Nullable FeatureInfo featureInfo) {
        String type = this.f30857y.getType();
        if (type == null) {
            return false;
        }
        int hashCode = type.hashCode();
        if (hashCode != -1897319763) {
            if (hashCode != -1349088399) {
                if (hashCode != 3005871 || !type.equals("auto") || w0(featureInfo, this.D)) {
                    return false;
                }
            } else if (!type.equals("custom") || w0(featureInfo, this.F)) {
                return false;
            }
        } else if (!type.equals("standby") || w0(featureInfo, this.E)) {
            return false;
        }
        return true;
    }

    @NotNull
    public final String u1(@NotNull Context context, @Nullable String str) {
        kotlin.jvm.internal.f0.p(context, "context");
        if (!kotlin.jvm.internal.f0.g(str, "normal") && kotlin.jvm.internal.f0.g(str, "eco")) {
            String string = context.getString(c.h.mp_ad_eco_idle_mode);
            kotlin.jvm.internal.f0.o(string, "{\n                contex…_idle_mode)\n            }");
            return string;
        }
        String string2 = context.getString(c.h.mp_ad_eco_normal_mode);
        kotlin.jvm.internal.f0.o(string2, "{\n                contex…ormal_mode)\n            }");
        return string2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0072, code lost:
        if (kotlin.jvm.internal.f0.g(r0.getType(), "auto_power") != false) goto L_0x0074;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u3() {
        /*
            r15 = this;
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            if (r0 != 0) goto L_0x001a
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = new com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 2047(0x7ff, float:2.868E-42)
            r14 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.K = r0
        L_0x001a:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setEnable(r1)
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            if (r0 != 0) goto L_0x003c
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r1 = new com.tplink.apps.data.ecomode.advanced.model.PowerModeBean
            r1.<init>()
            r0.setPowerMode(r1)
        L_0x003c:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getType()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0059
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0057
            goto L_0x0059
        L_0x0057:
            r0 = r1
            goto L_0x005a
        L_0x0059:
            r0 = r2
        L_0x005a:
            if (r0 != 0) goto L_0x0074
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getType()
            java.lang.String r3 = "auto_power"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x0085
        L_0x0074:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r3 = "normal_power"
            r0.setType(r3)
        L_0x0085:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r0 = r0.getScheduleMode()
            if (r0 == 0) goto L_0x009d
            int r0 = r0.length()
            if (r0 != 0) goto L_0x009e
        L_0x009d:
            r1 = r2
        L_0x009e:
            if (r1 == 0) goto L_0x00b1
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r15.K
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            kotlin.jvm.internal.f0.m(r0)
            java.lang.String r1 = "always"
            r0.setScheduleMode(r1)
        L_0x00b1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.u3():void");
    }

    public final boolean v0(@Nullable String str) {
        if (!kotlin.jvm.internal.f0.g(this.f30857y.getType(), str)) {
            return true;
        }
        if (this.C == null) {
            return false;
        }
        String str2 = null;
        if (kotlin.jvm.internal.f0.g(this.f30857y.getType(), "auto")) {
            FeatureInfo featureInfo = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo != null ? featureInfo.getWifiPerformance() : null, this.D.getWifiPerformance())) {
                return true;
            }
            FeatureInfo featureInfo2 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo2 != null ? featureInfo2.getWifi56gPerformance() : null, this.D.getWifi56gPerformance())) {
                return true;
            }
            FeatureInfo featureInfo3 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo3 != null ? featureInfo3.getWanPort() : null, this.D.getWanPort())) {
                return true;
            }
            FeatureInfo featureInfo4 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo4 != null ? featureInfo4.getLanPort() : null, this.D.getLanPort())) {
                return true;
            }
            FeatureInfo featureInfo5 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo5 != null ? featureInfo5.getLed() : null, this.D.getLed())) {
                return true;
            }
            FeatureInfo featureInfo6 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo6 != null ? featureInfo6.getVoip() : null, this.D.getVoip())) {
                return true;
            }
            FeatureInfo featureInfo7 = this.C;
            if (featureInfo7 != null) {
                str2 = featureInfo7.getUsb();
            }
            return !kotlin.jvm.internal.f0.g(str2, this.D.getUsb());
        } else if (kotlin.jvm.internal.f0.g(this.f30857y.getType(), "standby")) {
            FeatureInfo featureInfo8 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo8 != null ? featureInfo8.getWifiPerformance() : null, this.E.getWifiPerformance())) {
                return true;
            }
            FeatureInfo featureInfo9 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo9 != null ? featureInfo9.getWifi56gPerformance() : null, this.E.getWifi56gPerformance())) {
                return true;
            }
            FeatureInfo featureInfo10 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo10 != null ? featureInfo10.getWanPort() : null, this.E.getWanPort())) {
                return true;
            }
            FeatureInfo featureInfo11 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo11 != null ? featureInfo11.getLanPort() : null, this.E.getLanPort())) {
                return true;
            }
            FeatureInfo featureInfo12 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo12 != null ? featureInfo12.getLed() : null, this.E.getLed())) {
                return true;
            }
            FeatureInfo featureInfo13 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo13 != null ? featureInfo13.getVoip() : null, this.E.getVoip())) {
                return true;
            }
            FeatureInfo featureInfo14 = this.C;
            if (featureInfo14 != null) {
                str2 = featureInfo14.getUsb();
            }
            return !kotlin.jvm.internal.f0.g(str2, this.E.getUsb());
        } else if (!kotlin.jvm.internal.f0.g(this.f30857y.getType(), "custom")) {
            return false;
        } else {
            FeatureInfo featureInfo15 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo15 != null ? featureInfo15.getWifiPerformance() : null, this.F.getWifiPerformance())) {
                return true;
            }
            FeatureInfo featureInfo16 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo16 != null ? featureInfo16.getWifi56gPerformance() : null, this.F.getWifi56gPerformance())) {
                return true;
            }
            FeatureInfo featureInfo17 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo17 != null ? featureInfo17.getWanPort() : null, this.F.getWanPort())) {
                return true;
            }
            FeatureInfo featureInfo18 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo18 != null ? featureInfo18.getLanPort() : null, this.F.getLanPort())) {
                return true;
            }
            FeatureInfo featureInfo19 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo19 != null ? featureInfo19.getLed() : null, this.F.getLed())) {
                return true;
            }
            FeatureInfo featureInfo20 = this.C;
            if (!kotlin.jvm.internal.f0.g(featureInfo20 != null ? featureInfo20.getVoip() : null, this.F.getVoip())) {
                return true;
            }
            FeatureInfo featureInfo21 = this.C;
            if (featureInfo21 != null) {
                str2 = featureInfo21.getUsb();
            }
            return !kotlin.jvm.internal.f0.g(str2, this.F.getUsb());
        }
    }

    public final boolean v1(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeDeviceItem ecoModeDeviceItem = this.J.get(str);
        if (ecoModeDeviceItem != null) {
            return ecoModeDeviceItem.isItemEcoLevelHigh();
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        if (r0 == null) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v3(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "powerModeType"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = r1.M
            if (r0 != 0) goto L_0x000f
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r1.f30857y
        L_0x000b:
            r0.setType(r2)
            goto L_0x001b
        L_0x000f:
            com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r0 = r1.K
            if (r0 == 0) goto L_0x0018
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r0.getPowerMode()
            goto L_0x0019
        L_0x0018:
            r0 = 0
        L_0x0019:
            if (r0 != 0) goto L_0x000b
        L_0x001b:
            androidx.lifecycle.f0<java.lang.Integer> r2 = r1.f30851s
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel.v3(java.lang.String):void");
    }

    public final boolean w1() {
        return this.f30835c.b();
    }

    public final void w2() {
        String str;
        PowerModeBean powerModeBean;
        List<List<Short>> customTime;
        this.A.setScheduleMode(this.f30857y.getScheduleMode());
        if (this.f30857y.getBeyondScheduleMode() == null || kotlin.jvm.internal.f0.g(this.f30857y.getBeyondScheduleMode(), "")) {
            powerModeBean = this.A;
            str = "off";
        } else {
            powerModeBean = this.A;
            str = this.f30857y.getBeyondScheduleMode();
        }
        powerModeBean.setBeyondScheduleMode(str);
        this.A.setDailyTime(this.f30857y.getDailyTime());
        this.A.setWorkdayConfig(this.f30857y.getWorkdayConfig());
        this.A.setWorkdayTime(this.f30857y.getWorkdayTime());
        this.A.setWeekendTime(this.f30857y.getWeekendTime());
        Collection customTime2 = this.f30857y.getCustomTime();
        int i10 = 0;
        if (!(customTime2 == null || customTime2.isEmpty()) && (customTime = this.f30857y.getCustomTime()) != null) {
            for (List customTime3 : customTime) {
                this.A.setCustomTime(i10, customTime3);
                i10++;
            }
        }
    }

    public final void x0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo = new EcoModeAdvancedSettingsInfo();
        if (this.K == null) {
            this.K = new EcoModeDeviceItem(str, Boolean.TRUE, new PowerModeBean("normal_power", "always"), (Boolean) null, (Boolean) null);
        }
        ecoModeAdvancedSettingsInfo.setAllSet(Boolean.FALSE);
        ecoModeAdvancedSettingsInfo.setEcoModeList(Collections.singletonList(this.K));
        H3(ecoModeAdvancedSettingsInfo).L0(new k(this), new m(new EcoModeViewModel$configureDeviceEcoSettings$2(this)));
        if (L2()) {
            EcoModeDeviceItem j12 = j1(str);
            String deviceModel = j12 != null ? j12.getDeviceModel() : null;
            Boolean bool = Boolean.TRUE;
            EcoModeDeviceItem ecoModeDeviceItem = this.K;
            kotlin.jvm.internal.f0.m(ecoModeDeviceItem);
            e(EcoModeAnalysis.CATEGORY_ECO_MODE_AUTO, EcoModeAnalysis.ACTION_SET_INDIVIDUAL, new EcoModeAdvancedAnalysisBean(deviceModel, bool, ecoModeDeviceItem.getPowerMode()).toString());
        }
    }

    @NotNull
    public final String x1(@NotNull Context context, @Nullable String str) {
        String str2;
        String str3;
        kotlin.jvm.internal.f0.p(context, "context");
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 3551) {
                if (hashCode != 99464) {
                    if (hashCode == 109935 && str.equals("off")) {
                        str3 = context.getString(c.h.mp_ad_eco_led_off_mode);
                        str2 = "{\n                contex…d_off_mode)\n            }";
                    }
                } else if (str.equals("dim")) {
                    str3 = context.getString(c.h.mp_ad_eco_led_dim_mode);
                    str2 = "{\n                contex…d_dim_mode)\n            }";
                }
                kotlin.jvm.internal.f0.o(str3, str2);
                return str3;
            }
            boolean equals = str.equals("on");
        }
        String string = context.getString(c.h.mp_ad_eco_normal_brightness);
        kotlin.jvm.internal.f0.o(string, "{\n                contex…brightness)\n            }");
        return string;
    }

    public final void x2(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        EcoModeDeviceItem ecoModeDeviceItem = this.J.get(str);
        if (ecoModeDeviceItem != null) {
            this.K = (EcoModeDeviceItem) com.tplink.libtputility.serialize.a.a(ecoModeDeviceItem);
        }
    }

    public final void x3(@NotNull FeatureInfo featureInfo) {
        kotlin.jvm.internal.f0.p(featureInfo, "<set-?>");
        this.D = featureInfo;
    }

    @NotNull
    public final f0<Boolean> y1() {
        return (f0) this.f30836d.getValue();
    }

    @Nullable
    public final String z1() {
        return this.M;
    }

    public final void z3(@NotNull FeatureInfo featureInfo) {
        kotlin.jvm.internal.f0.p(featureInfo, "<set-?>");
        this.F = featureInfo;
    }

    @NotNull
    public final String z4(@Nullable Integer num) {
        if (num == null) {
            return "";
        }
        if (num.intValue() < 0) {
            return String.valueOf(num.intValue() / 60);
        }
        s0 s0Var = s0.f92571a;
        String format = String.format("%s%s", Arrays.copyOf(new Object[]{Marker.ANY_NON_NULL_MARKER, Integer.valueOf(num.intValue() / 60)}, 2));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }
}
