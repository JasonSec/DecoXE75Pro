package kotlin.io.path;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.tpm5.component.more.wan.b;
import gm.l;
import java.io.IOException;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.FileStore;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.d1;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u001a\r\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0000H\b\u001a\u0014\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007\u001a\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007\u001a\u001f\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\tH\b\u001a0\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a(\u0010\u0012\u001a\u00020\t*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a(\u0010\u0014\u001a\u00020\t*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\b\u0014\u0010\u0013\u001a(\u0010\u0015\u001a\u00020\t*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\b\u0015\u0010\u0013\u001a(\u0010\u0016\u001a\u00020\t*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\b\u0016\u0010\u0013\u001a\r\u0010\u0017\u001a\u00020\t*\u00020\u0000H\b\u001a\r\u0010\u0018\u001a\u00020\t*\u00020\u0000H\b\u001a\r\u0010\u0019\u001a\u00020\t*\u00020\u0000H\b\u001a\r\u0010\u001a\u001a\u00020\t*\u00020\u0000H\b\u001a\r\u0010\u001b\u001a\u00020\t*\u00020\u0000H\b\u001a\u0015\u0010\u001d\u001a\u00020\t*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\b\u001a\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00000\u001f*\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u0002H\u0007\u001aA\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010!*\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00022\u0018\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000#\u0012\u0004\u0012\u00028\u00000\"H\bø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a.\u0010)\u001a\u00020'*\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00022\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0\"H\bø\u0001\u0000\u001a\r\u0010+\u001a\u00020**\u00020\u0000H\b\u001a\r\u0010,\u001a\u00020'*\u00020\u0000H\b\u001a\r\u0010-\u001a\u00020\t*\u00020\u0000H\b\u001a0\u00100\u001a\u00020\u0000*\u00020\u00002\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\b¢\u0006\u0004\b0\u00101\u001a0\u00102\u001a\u00020\u0000*\u00020\u00002\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\b¢\u0006\u0004\b2\u00101\u001a0\u00103\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\b¢\u0006\u0004\b3\u0010\u0010\u001a\u001f\u00104\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\tH\b\u001a\r\u00106\u001a\u000205*\u00020\u0000H\b\u001a2\u00109\u001a\u0004\u0018\u000108*\u00020\u00002\u0006\u00107\u001a\u00020\u00022\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\b9\u0010:\u001a:\u0010<\u001a\u00020\u0000*\u00020\u00002\u0006\u00107\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u0001082\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\b<\u0010=\u001a6\u0010@\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010?\u0018\u0001*\u00020>*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\b@\u0010A\u001a4\u0010B\u001a\u00028\u0000\"\n\b\u0000\u0010?\u0018\u0001*\u00020>*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\bB\u0010A\u001a\u001c\u0010G\u001a\u00020F2\u0006\u0010C\u001a\u00020\u00002\n\u0010E\u001a\u0006\u0012\u0002\b\u00030DH\u0001\u001a4\u0010J\u001a\u00028\u0000\"\n\b\u0000\u0010I\u0018\u0001*\u00020H*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\bJ\u0010K\u001a>\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u0001080L*\u00020\u00002\u0006\u0010/\u001a\u00020\u00022\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\bM\u0010N\u001a(\u0010P\u001a\u00020O*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\bP\u0010Q\u001a\u0015\u0010R\u001a\u00020\u0000*\u00020\u00002\u0006\u0010;\u001a\u00020OH\b\u001a*\u0010T\u001a\u0004\u0018\u00010S*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\bT\u0010U\u001a\u0015\u0010V\u001a\u00020\u0000*\u00020\u00002\u0006\u0010;\u001a\u00020SH\b\u001a.\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0W*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\f\"\u00020\u0011H\b¢\u0006\u0004\bY\u0010Z\u001a\u001b\u0010[\u001a\u00020\u0000*\u00020\u00002\f\u0010;\u001a\b\u0012\u0004\u0012\u00020X0WH\b\u001a\u0015\u0010\\\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\b\u001a8\u0010]\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\b¢\u0006\u0004\b]\u0010^\u001a\r\u0010_\u001a\u00020\u0000*\u00020\u0000H\b\u001a0\u0010`\u001a\u00020\u0000*\u00020\u00002\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\b¢\u0006\u0004\b`\u00101\u001aD\u0010c\u001a\u00020\u00002\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u00022\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\b¢\u0006\u0004\bc\u0010d\u001aM\u0010f\u001a\u00020\u00002\b\u0010e\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u00022\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\u0007¢\u0006\u0004\bf\u0010g\u001a8\u0010!\u001a\u00020\u00002\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00022\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\b¢\u0006\u0004\b!\u0010h\u001aA\u0010i\u001a\u00020\u00002\b\u0010e\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00022\u001a\u0010/\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030.0\f\"\u0006\u0012\u0002\b\u00030.H\u0007¢\u0006\u0004\bi\u0010j\u001a\u0015\u0010k\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\n\u001a\u0015\u0010l\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0002H\n\u001a\u0011\u0010m\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0002H\b\u001a,\u0010o\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\f\"\u00020\u0002H\b¢\u0006\u0004\bo\u0010p\u001a\r\u0010r\u001a\u00020\u0000*\u00020qH\b\u001a-\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00000#*\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020s0\f\"\u00020sH\u0007¢\u0006\u0004\bt\u0010u\u001a.\u0010{\u001a\u00020'*\u00020\u00002\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00000v2\b\b\u0002\u0010y\u001a\u00020x2\b\b\u0002\u0010z\u001a\u00020\tH\u0007\u001aF\u0010\u001a\u00020'*\u00020\u00002\b\b\u0002\u0010y\u001a\u00020x2\b\b\u0002\u0010z\u001a\u00020\t2\u0017\u0010~\u001a\u0013\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u00020'0\"¢\u0006\u0002\b}H\u0007\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0003 \u0001\u001a5\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000v2\u0017\u0010~\u001a\u0013\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u00020'0\"¢\u0006\u0002\b}H\u0007\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\"#\u0010\u0001\u001a\u00020\u0002*\u00020\u00008FX\u0004¢\u0006\u0010\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"#\u0010\u0001\u001a\u00020\u0002*\u00020\u00008FX\u0004¢\u0006\u0010\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"#\u0010\u0001\u001a\u00020\u0002*\u00020\u00008FX\u0004¢\u0006\u0010\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"$\u0010\u0001\u001a\u00020\u0002*\u00020\u00008Æ\u0002X\u0004¢\u0006\u0010\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"#\u0010\u0001\u001a\u00020\u0002*\u00020\u00008FX\u0004¢\u0006\u0010\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"$\u0010\u0001\u001a\u00020\u0002*\u00020\u00008Æ\u0002X\u0004¢\u0006\u0010\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0001"}, d2 = {"Ljava/nio/file/Path;", "J", "", "K", "base", "V0", "X0", "W0", "target", "", "overwrite", "L", "", "Ljava/nio/file/CopyOption;", "options", "M", "(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;", "Ljava/nio/file/LinkOption;", "f0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z", "R0", "I0", "E0", "K0", "F0", "G0", "H0", "L0", "other", "J0", "glob", "", "M0", "T", "Lkotlin/Function1;", "Lkotlin/sequences/m;", "block", "d1", "(Ljava/nio/file/Path;Ljava/lang/String;Lgm/l;)Ljava/lang/Object;", "Lkotlin/d1;", "action", "m0", "", "j0", "b0", "c0", "Ljava/nio/file/attribute/FileAttribute;", "attributes", "P", "(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "O", "P0", "O0", "Ljava/nio/file/FileStore;", "k0", "attribute", "", "o0", "(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;", "value", "Y0", "(Ljava/nio/file/Path;Ljava/lang/String;Ljava/lang/Object;[Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;", "Ljava/nio/file/attribute/FileAttributeView;", "V", "i0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/FileAttributeView;", "h0", "path", "Ljava/lang/Class;", "attributeViewClass", "", "g0", "Ljava/nio/file/attribute/BasicFileAttributes;", "A", "S0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/BasicFileAttributes;", "", "T0", "(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/LinkOption;)Ljava/util/Map;", "Ljava/nio/file/attribute/FileTime;", "v0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/FileTime;", "Z0", "Ljava/nio/file/attribute/UserPrincipal;", "A0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/UserPrincipal;", "a1", "", "Ljava/nio/file/attribute/PosixFilePermission;", "D0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/util/Set;", "b1", "R", "S", "(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "U0", "Q", "prefix", "suffix", "X", "(Ljava/lang/String;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "directory", "Y", "(Ljava/nio/file/Path;Ljava/lang/String;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "(Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "U", "(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "e0", "d0", "H", "subpaths", "I", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;", "Ljava/net/URI;", "c1", "Lkotlin/io/path/PathWalkOption;", "j1", "(Ljava/nio/file/Path;[Lkotlin/io/path/PathWalkOption;)Lkotlin/sequences/m;", "Ljava/nio/file/FileVisitor;", "visitor", "", "maxDepth", "followLinks", "g1", "Lkotlin/io/path/d;", "Lkotlin/ExtensionFunctionType;", "builderAction", "f1", "l0", "w0", "(Ljava/nio/file/Path;)Ljava/lang/String;", "getName$annotations", "(Ljava/nio/file/Path;)V", "name", "y0", "getNameWithoutExtension$annotations", "nameWithoutExtension", "p0", "getExtension$annotations", "extension", "B0", "getPathString$annotations", "pathString", "t0", "getInvariantSeparatorsPathString$annotations", "invariantSeparatorsPathString", "r0", "getInvariantSeparatorsPath$annotations", "invariantSeparatorsPath", "kotlin-stdlib-jdk7"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/io/path/PathsKt")
class q1 extends g0 {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final UserPrincipal A0(Path path, LinkOption... linkOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        return Files.getOwner(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    private static final String B0(Path path) {
        f0.p(path, "<this>");
        return path.toString();
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static /* synthetic */ void C0(Path path) {
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Set<PosixFilePermission> D0(Path path, LinkOption... linkOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        Set<PosixFilePermission> a10 = Files.getPosixFilePermissions(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        f0.o(a10, "getPosixFilePermissions(this, *options)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean E0(Path path, LinkOption... linkOptionArr) {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        return Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean F0(Path path) {
        f0.p(path, "<this>");
        return Files.isExecutable(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean G0(Path path) throws IOException {
        f0.p(path, "<this>");
        return Files.isHidden(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path H(String str) {
        f0.p(str, "path");
        Path a10 = Paths.get(str, new String[0]);
        f0.o(a10, "get(path)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean H0(Path path) {
        f0.p(path, "<this>");
        return Files.isReadable(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path I(String str, String... strArr) {
        f0.p(str, "base");
        f0.p(strArr, "subpaths");
        Path a10 = Paths.get(str, (String[]) Arrays.copyOf(strArr, strArr.length));
        f0.o(a10, "get(base, *subpaths)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean I0(Path path, LinkOption... linkOptionArr) {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        return Files.isRegularFile(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path J(Path path) {
        f0.p(path, "<this>");
        Path a10 = path.toAbsolutePath();
        f0.o(a10, "toAbsolutePath()");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean J0(Path path, Path path2) throws IOException {
        f0.p(path, "<this>");
        f0.p(path2, "other");
        return Files.isSameFile(path, path2);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final String K(Path path) {
        f0.p(path, "<this>");
        return path.toAbsolutePath().toString();
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean K0(Path path) {
        f0.p(path, "<this>");
        return Files.isSymbolicLink(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path L(Path path, Path path2, boolean z10) throws IOException {
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path a10 = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        f0.o(a10, "copy(this, target, *options)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean L0(Path path) {
        f0.p(path, "<this>");
        return Files.isWritable(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path M(Path path, Path path2, CopyOption... copyOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        f0.p(copyOptionArr, "options");
        Path a10 = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        f0.o(a10, "copy(this, target, *options)");
        return a10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        kotlin.io.b.a(r1, r2);
     */
    @kotlin.SinceKotlin(version = "1.5")
    @org.jetbrains.annotations.NotNull
    @kotlin.WasExperimental(markerClass = {kotlin.io.path.ExperimentalPathApi.class})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<java.nio.file.Path> M0(@org.jetbrains.annotations.NotNull java.nio.file.Path r1, @org.jetbrains.annotations.NotNull java.lang.String r2) throws java.io.IOException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "glob"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.nio.file.DirectoryStream r1 = java.nio.file.Files.newDirectoryStream(r1, r2)
            java.lang.String r2 = "it"
            kotlin.jvm.internal.f0.o(r1, r2)     // Catch:{ all -> 0x001c }
            java.util.List r2 = kotlin.collections.CollectionsKt___CollectionsKt.Q5(r1)     // Catch:{ all -> 0x001c }
            r0 = 0
            kotlin.io.b.a(r1, r0)
            return r2
        L_0x001c:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x001e }
        L_0x001e:
            r0 = move-exception
            kotlin.io.b.a(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.q1.M0(java.nio.file.Path, java.lang.String):java.util.List");
    }

    static /* synthetic */ Path N(Path path, Path path2, boolean z10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path a10 = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        f0.o(a10, "copy(this, target, *options)");
        return a10;
    }

    public static /* synthetic */ List N0(Path path, String str, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            str = "*";
        }
        return M0(path, str);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path O(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createDirectories(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createDirectories(this, *attributes)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path O0(Path path, Path path2, boolean z10) throws IOException {
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path a10 = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        f0.o(a10, "move(this, target, *options)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path P(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createDirectory(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createDirectory(this, *attributes)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path P0(Path path, Path path2, CopyOption... copyOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        f0.p(copyOptionArr, "options");
        Path a10 = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        f0.o(a10, "move(this, target, *options)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path Q(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createFile(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createFile(this, *attributes)");
        return a10;
    }

    static /* synthetic */ Path Q0(Path path, Path path2, boolean z10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path a10 = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        f0.o(a10, "move(this, target, *options)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path R(Path path, Path path2) throws IOException {
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        Path a10 = Files.createLink(path, path2);
        f0.o(a10, "createLink(this, target)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean R0(Path path, LinkOption... linkOptionArr) {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        return Files.notExists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path S(Path path, Path path2, FileAttribute<?>... fileAttributeArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(path2, v.a.M);
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createSymbolicLink(path, path2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createSymbolicLink(this, target, *attributes)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final /* synthetic */ <A extends BasicFileAttributes> A S0(Path path, LinkOption... linkOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        f0.y(4, "A");
        A a10 = Files.readAttributes(path, BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        f0.o(a10, "readAttributes(this, A::class.java, *options)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path T(String str, FileAttribute<?>... fileAttributeArr) throws IOException {
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createTempDirectory(prefix, *attributes)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Map<String, Object> T0(Path path, String str, LinkOption... linkOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(str, "attributes");
        f0.p(linkOptionArr, "options");
        Map<String, Object> a10 = Files.readAttributes(path, str, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        f0.o(a10, "readAttributes(this, attributes, *options)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @NotNull
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final Path U(@Nullable Path path, @Nullable String str, @NotNull FileAttribute<?>... fileAttributeArr) throws IOException {
        String str2;
        Path path2;
        f0.p(fileAttributeArr, "attributes");
        if (path != null) {
            path2 = Files.createTempDirectory(path, str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
            str2 = "createTempDirectory(dire…ory, prefix, *attributes)";
        } else {
            path2 = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
            str2 = "createTempDirectory(prefix, *attributes)";
        }
        f0.o(path2, str2);
        return path2;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path U0(Path path) throws IOException {
        f0.p(path, "<this>");
        Path a10 = Files.readSymbolicLink(path);
        f0.o(a10, "readSymbolicLink(this)");
        return a10;
    }

    static /* synthetic */ Path V(String str, FileAttribute[] fileAttributeArr, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createTempDirectory(prefix, *attributes)");
        return a10;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final Path V0(@NotNull Path path, @NotNull Path path2) {
        f0.p(path, "<this>");
        f0.p(path2, "base");
        try {
            return r.f92485a.a(path, path2);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(e10.getMessage() + "\nthis path: " + path + "\nbase path: " + path2, e10);
        }
    }

    public static /* synthetic */ Path W(Path path, String str, FileAttribute[] fileAttributeArr, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return U(path, str, fileAttributeArr);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final Path W0(@NotNull Path path, @NotNull Path path2) {
        f0.p(path, "<this>");
        f0.p(path2, "base");
        try {
            return r.f92485a.a(path, path2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path X(String str, String str2, FileAttribute<?>... fileAttributeArr) throws IOException {
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createTempFile(prefix, suffix, *attributes)");
        return a10;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final Path X0(@NotNull Path path, @NotNull Path path2) {
        f0.p(path, "<this>");
        f0.p(path2, "base");
        Path W0 = W0(path, path2);
        return W0 == null ? path : W0;
    }

    @SinceKotlin(version = "1.5")
    @NotNull
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final Path Y(@Nullable Path path, @Nullable String str, @Nullable String str2, @NotNull FileAttribute<?>... fileAttributeArr) throws IOException {
        String str3;
        Path path2;
        f0.p(fileAttributeArr, "attributes");
        if (path != null) {
            path2 = Files.createTempFile(path, str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
            str3 = "createTempFile(directory…fix, suffix, *attributes)";
        } else {
            path2 = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
            str3 = "createTempFile(prefix, suffix, *attributes)";
        }
        f0.o(path2, str3);
        return path2;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path Y0(Path path, String str, Object obj, LinkOption... linkOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(str, "attribute");
        f0.p(linkOptionArr, "options");
        Path a10 = Files.setAttribute(path, str, obj, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        f0.o(a10, "setAttribute(this, attribute, value, *options)");
        return a10;
    }

    static /* synthetic */ Path Z(String str, String str2, FileAttribute[] fileAttributeArr, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        f0.p(fileAttributeArr, "attributes");
        Path a10 = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        f0.o(a10, "createTempFile(prefix, suffix, *attributes)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path Z0(Path path, FileTime fileTime) throws IOException {
        f0.p(path, "<this>");
        f0.p(fileTime, "value");
        Path a10 = Files.setLastModifiedTime(path, fileTime);
        f0.o(a10, "setLastModifiedTime(this, value)");
        return a10;
    }

    public static /* synthetic */ Path a0(Path path, String str, String str2, FileAttribute[] fileAttributeArr, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return Y(path, str, str2, fileAttributeArr);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path a1(Path path, UserPrincipal userPrincipal) throws IOException {
        f0.p(path, "<this>");
        f0.p(userPrincipal, "value");
        Path a10 = Files.setOwner(path, userPrincipal);
        f0.o(a10, "setOwner(this, value)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final void b0(Path path) throws IOException {
        f0.p(path, "<this>");
        Files.delete(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path b1(Path path, Set<? extends PosixFilePermission> set) throws IOException {
        f0.p(path, "<this>");
        f0.p(set, "value");
        Path a10 = Files.setPosixFilePermissions(path, set);
        f0.o(a10, "setPosixFilePermissions(this, value)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean c0(Path path) throws IOException {
        f0.p(path, "<this>");
        return Files.deleteIfExists(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path c1(URI uri) {
        f0.p(uri, "<this>");
        Path a10 = Paths.get(uri);
        f0.o(a10, "get(this)");
        return a10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path d0(Path path, String str) {
        f0.p(path, "<this>");
        f0.p(str, "other");
        Path a10 = path.resolve(str);
        f0.o(a10, "this.resolve(other)");
        return a10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0038, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002f, code lost:
        kotlin.jvm.internal.c0.d(1);
        kotlin.io.b.a(r1, r3);
        kotlin.jvm.internal.c0.c(1);
     */
    @kotlin.SinceKotlin(version = "1.5")
    @kotlin.internal.InlineOnly
    @kotlin.WasExperimental(markerClass = {kotlin.io.path.ExperimentalPathApi.class})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <T> T d1(java.nio.file.Path r1, java.lang.String r2, gm.l<? super kotlin.sequences.m<? extends java.nio.file.Path>, ? extends T> r3) throws java.io.IOException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "glob"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.nio.file.DirectoryStream r1 = java.nio.file.Files.newDirectoryStream(r1, r2)
            r2 = 1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.f0.o(r1, r0)     // Catch:{ all -> 0x002c }
            kotlin.sequences.m r0 = kotlin.collections.CollectionsKt___CollectionsKt.v1(r1)     // Catch:{ all -> 0x002c }
            java.lang.Object r3 = r3.invoke(r0)     // Catch:{ all -> 0x002c }
            kotlin.jvm.internal.c0.d(r2)
            r0 = 0
            kotlin.io.b.a(r1, r0)
            kotlin.jvm.internal.c0.c(r2)
            return r3
        L_0x002c:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x002e }
        L_0x002e:
            r0 = move-exception
            kotlin.jvm.internal.c0.d(r2)
            kotlin.io.b.a(r1, r3)
            kotlin.jvm.internal.c0.c(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.q1.d1(java.nio.file.Path, java.lang.String, gm.l):java.lang.Object");
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Path e0(Path path, Path path2) {
        f0.p(path, "<this>");
        f0.p(path2, "other");
        Path a10 = path.resolve(path2);
        f0.o(a10, "this.resolve(other)");
        return a10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        kotlin.jvm.internal.c0.d(1);
        kotlin.io.b.a(r0, r1);
        kotlin.jvm.internal.c0.c(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003d, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object e1(java.nio.file.Path r0, java.lang.String r1, gm.l r2, int r3, java.lang.Object r4) throws java.io.IOException {
        /*
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L_0x0006
            java.lang.String r1 = "*"
        L_0x0006:
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.f0.p(r0, r3)
            java.lang.String r3 = "glob"
            kotlin.jvm.internal.f0.p(r1, r3)
            java.lang.String r3 = "block"
            kotlin.jvm.internal.f0.p(r2, r3)
            java.nio.file.DirectoryStream r0 = java.nio.file.Files.newDirectoryStream(r0, r1)
            java.lang.String r1 = "it"
            kotlin.jvm.internal.f0.o(r0, r1)     // Catch:{ all -> 0x0031 }
            kotlin.sequences.m r1 = kotlin.collections.CollectionsKt___CollectionsKt.v1(r0)     // Catch:{ all -> 0x0031 }
            java.lang.Object r1 = r2.invoke(r1)     // Catch:{ all -> 0x0031 }
            kotlin.jvm.internal.c0.d(r4)
            r2 = 0
            kotlin.io.b.a(r0, r2)
            kotlin.jvm.internal.c0.c(r4)
            return r1
        L_0x0031:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0033 }
        L_0x0033:
            r2 = move-exception
            kotlin.jvm.internal.c0.d(r4)
            kotlin.io.b.a(r0, r1)
            kotlin.jvm.internal.c0.c(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.q1.e1(java.nio.file.Path, java.lang.String, gm.l, int, java.lang.Object):java.lang.Object");
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final boolean f0(Path path, LinkOption... linkOptionArr) {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        return Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalPathApi
    public static final void f1(@NotNull Path path, int i10, boolean z10, @NotNull l<? super d, d1> lVar) {
        f0.p(path, "<this>");
        f0.p(lVar, "builderAction");
        g1(path, l0(lVar), i10, z10);
    }

    @NotNull
    @PublishedApi
    public static final Void g0(@NotNull Path path, @NotNull Class<?> cls) {
        f0.p(path, "path");
        f0.p(cls, "attributeViewClass");
        throw new UnsupportedOperationException("The desired attribute view type " + cls + " is not available for the file " + path + '.');
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalPathApi
    public static final void g1(@NotNull Path path, @NotNull FileVisitor<Path> fileVisitor, int i10, boolean z10) {
        f0.p(path, "<this>");
        f0.p(fileVisitor, "visitor");
        Path unused = Files.walkFileTree(path, z10 ? e1.f(FileVisitOption.FOLLOW_LINKS) : f1.k(), i10, fileVisitor);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final /* synthetic */ <V extends FileAttributeView> V h0(Path path, LinkOption... linkOptionArr) {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        f0.y(4, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        V a10 = Files.getFileAttributeView(path, FileAttributeView.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        if (a10 != null) {
            return a10;
        }
        f0.y(4, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        g0(path, FileAttributeView.class);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void h1(Path path, int i10, boolean z10, l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        f1(path, i10, z10, lVar);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final /* synthetic */ <V extends FileAttributeView> V i0(Path path, LinkOption... linkOptionArr) {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        f0.y(4, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        return Files.getFileAttributeView(path, FileAttributeView.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    public static /* synthetic */ void i1(Path path, FileVisitor fileVisitor, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        g1(path, fileVisitor, i10, z10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final long j0(Path path) throws IOException {
        f0.p(path, "<this>");
        return Files.size(path);
    }

    @SinceKotlin(version = "1.7")
    @NotNull
    @ExperimentalPathApi
    public static final m<Path> j1(@NotNull Path path, @NotNull PathWalkOption... pathWalkOptionArr) {
        f0.p(path, "<this>");
        f0.p(pathWalkOptionArr, "options");
        return new PathTreeWalk(path, pathWalkOptionArr);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final FileStore k0(Path path) throws IOException {
        f0.p(path, "<this>");
        FileStore a10 = Files.getFileStore(path);
        f0.o(a10, "getFileStore(this)");
        return a10;
    }

    @SinceKotlin(version = "1.7")
    @NotNull
    @ExperimentalPathApi
    public static final FileVisitor<Path> l0(@NotNull l<? super d, d1> lVar) {
        f0.p(lVar, "builderAction");
        e eVar = new e();
        lVar.invoke(eVar);
        return eVar.e();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003b, code lost:
        kotlin.jvm.internal.c0.d(1);
        kotlin.io.b.a(r2, r4);
        kotlin.jvm.internal.c0.c(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0044, code lost:
        throw r0;
     */
    @kotlin.SinceKotlin(version = "1.5")
    @kotlin.internal.InlineOnly
    @kotlin.WasExperimental(markerClass = {kotlin.io.path.ExperimentalPathApi.class})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final void m0(java.nio.file.Path r2, java.lang.String r3, gm.l<? super java.nio.file.Path, kotlin.d1> r4) throws java.io.IOException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "glob"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.nio.file.DirectoryStream r2 = java.nio.file.Files.newDirectoryStream(r2, r3)
            r3 = 1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.f0.o(r2, r0)     // Catch:{ all -> 0x0038 }
            java.util.Iterator r0 = r2.iterator()     // Catch:{ all -> 0x0038 }
        L_0x001d:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0038 }
            if (r1 == 0) goto L_0x002b
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0038 }
            r4.invoke(r1)     // Catch:{ all -> 0x0038 }
            goto L_0x001d
        L_0x002b:
            kotlin.d1 r4 = kotlin.d1.f92397a     // Catch:{ all -> 0x0038 }
            kotlin.jvm.internal.c0.d(r3)
            r4 = 0
            kotlin.io.b.a(r2, r4)
            kotlin.jvm.internal.c0.c(r3)
            return
        L_0x0038:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x003a }
        L_0x003a:
            r0 = move-exception
            kotlin.jvm.internal.c0.d(r3)
            kotlin.io.b.a(r2, r4)
            kotlin.jvm.internal.c0.c(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.q1.m0(java.nio.file.Path, java.lang.String, gm.l):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003f, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0040, code lost:
        kotlin.jvm.internal.c0.d(1);
        kotlin.io.b.a(r0, r1);
        kotlin.jvm.internal.c0.c(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ void n0(java.nio.file.Path r0, java.lang.String r1, gm.l r2, int r3, java.lang.Object r4) throws java.io.IOException {
        /*
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L_0x0006
            java.lang.String r1 = "*"
        L_0x0006:
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.f0.p(r0, r3)
            java.lang.String r3 = "glob"
            kotlin.jvm.internal.f0.p(r1, r3)
            java.lang.String r3 = "action"
            kotlin.jvm.internal.f0.p(r2, r3)
            java.nio.file.DirectoryStream r0 = java.nio.file.Files.newDirectoryStream(r0, r1)
            java.lang.String r1 = "it"
            kotlin.jvm.internal.f0.o(r0, r1)     // Catch:{ all -> 0x003d }
            java.util.Iterator r1 = r0.iterator()     // Catch:{ all -> 0x003d }
        L_0x0022:
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x003d }
            if (r3 == 0) goto L_0x0030
            java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x003d }
            r2.invoke(r3)     // Catch:{ all -> 0x003d }
            goto L_0x0022
        L_0x0030:
            kotlin.d1 r1 = kotlin.d1.f92397a     // Catch:{ all -> 0x003d }
            kotlin.jvm.internal.c0.d(r4)
            r1 = 0
            kotlin.io.b.a(r0, r1)
            kotlin.jvm.internal.c0.c(r4)
            return
        L_0x003d:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x003f }
        L_0x003f:
            r2 = move-exception
            kotlin.jvm.internal.c0.d(r4)
            kotlin.io.b.a(r0, r1)
            kotlin.jvm.internal.c0.c(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.q1.n0(java.nio.file.Path, java.lang.String, gm.l, int, java.lang.Object):void");
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final Object o0(Path path, String str, LinkOption... linkOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(str, "attribute");
        f0.p(linkOptionArr, "options");
        return Files.getAttribute(path, str, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        r2 = kotlin.text.StringsKt__StringsKt.q5((r2 = r2.toString()), '.', "");
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String p0(@org.jetbrains.annotations.NotNull java.nio.file.Path r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.nio.file.Path r2 = r2.getFileName()
            java.lang.String r0 = ""
            if (r2 == 0) goto L_0x001d
            java.lang.String r2 = r2.toString()
            if (r2 == 0) goto L_0x001d
            r1 = 46
            java.lang.String r2 = kotlin.text.StringsKt__StringsKt.q5(r2, r1, r0)
            if (r2 != 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r0 = r2
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.q1.p0(java.nio.file.Path):java.lang.String");
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static /* synthetic */ void q0(Path path) {
    }

    private static final String r0(Path path) {
        f0.p(path, "<this>");
        return t0(path);
    }

    @SinceKotlin(version = "1.4")
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use invariantSeparatorsPathString property instead.", replaceWith = @ReplaceWith(expression = "invariantSeparatorsPathString", imports = {}))
    @InlineOnly
    @ExperimentalPathApi
    public static /* synthetic */ void s0(Path path) {
    }

    @NotNull
    public static final String t0(@NotNull Path path) {
        f0.p(path, "<this>");
        String a10 = path.getFileSystem().getSeparator();
        if (f0.g(a10, b.K)) {
            return path.toString();
        }
        String obj = path.toString();
        f0.o(a10, "separator");
        return u.k2(obj, a10, b.K, false, 4, (Object) null);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static /* synthetic */ void u0(Path path) {
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    private static final FileTime v0(Path path, LinkOption... linkOptionArr) throws IOException {
        f0.p(path, "<this>");
        f0.p(linkOptionArr, "options");
        FileTime a10 = Files.getLastModifiedTime(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        f0.o(a10, "getLastModifiedTime(this, *options)");
        return a10;
    }

    @NotNull
    public static final String w0(@NotNull Path path) {
        f0.p(path, "<this>");
        Path a10 = path.getFileName();
        String obj = a10 != null ? a10.toString() : null;
        return obj == null ? "" : obj;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static /* synthetic */ void x0(Path path) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r3 = kotlin.text.StringsKt__StringsKt.B5((r3 = r3.toString()), com.alibaba.android.arouter.utils.b.f17338h, (java.lang.String) null, 2, (java.lang.Object) null);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String y0(@org.jetbrains.annotations.NotNull java.nio.file.Path r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.nio.file.Path r3 = r3.getFileName()
            if (r3 == 0) goto L_0x001b
            java.lang.String r3 = r3.toString()
            if (r3 == 0) goto L_0x001b
            java.lang.String r0 = "."
            r1 = 2
            r2 = 0
            java.lang.String r3 = kotlin.text.StringsKt__StringsKt.B5(r3, r0, r2, r1, r2)
            if (r3 != 0) goto L_0x001d
        L_0x001b:
            java.lang.String r3 = ""
        L_0x001d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.q1.y0(java.nio.file.Path):java.lang.String");
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static /* synthetic */ void z0(Path path) {
    }
}
