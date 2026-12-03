package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class r43 {

    /* JADX INFO: renamed from: a */
    public static final String[] f11360a = {"standard", "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: b */
    public static final ji3 f11361b = new ji3("NO_OWNER", 5);

    /* JADX INFO: renamed from: c */
    public static final rj0 f11362c;

    /* JADX INFO: renamed from: d */
    public static final rj0 f11363d;

    /* JADX INFO: renamed from: e */
    public static final rj0[] f11364e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f11365f;

    static {
        rj0 rj0Var = new rj0("CLIENT_TELEMETRY", 1L);
        f11362c = rj0Var;
        rj0 rj0Var2 = new rj0("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        f11363d = rj0Var2;
        f11364e = new rj0[]{rj0Var, rj0Var2};
        f11365f = new byte[0];
    }

    /* JADX INFO: renamed from: a */
    public static final ArrayList m6893a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f53 f53Var = (f53) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", f53Var.f3798a);
            bundle.putLong("event_timestamp", f53Var.f3799b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static void m6894b(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = u81.f12696a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = iy1.f5872a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6895c(StringBuilder sb, Object obj, vt0 vt0Var) {
        if (vt0Var != null) {
            sb.append((CharSequence) vt0Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6896d(long j, C0802rj c0802rj, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            pt1.m6581o("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((C0110cl) arrayList4.get(i8)).mo1437q() < i7) {
                pt1.m6581o("Failed requirement.");
                return;
            }
        }
        C0110cl c0110cl = (C0110cl) arrayList.get(i2);
        C0110cl c0110cl2 = (C0110cl) arrayList4.get(i3 - 1);
        if (i7 == c0110cl.mo1437q()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            C0110cl c0110cl3 = (C0110cl) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            c0110cl = c0110cl3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (c0110cl.mo1441w(i7) == c0110cl2.mo1441w(i7)) {
            int iMin = Math.min(c0110cl.mo1437q(), c0110cl2.mo1437q());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && c0110cl.mo1441w(i11) == c0110cl2.mo1441w(i11); i11++) {
                i10++;
            }
            long j3 = (c0802rj.f11564b / 4) + j + 2 + ((long) i10) + 1;
            c0802rj.m7024M(-i10);
            c0802rj.m7024M(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                c0802rj.m7024M(c0110cl.mo1441w(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((C0110cl) arrayList4.get(i4)).mo1437q()) {
                    c0802rj.m7024M(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    C0933v1.m7860g("Check failed.");
                    return;
                }
            }
            C0802rj c0802rj2 = new C0802rj();
            c0802rj.m7024M(((int) ((c0802rj2.f11564b / 4) + j3)) * (-1));
            m6896d(j3, c0802rj2, i12, arrayList4, i4, i3, arrayList5);
            c0802rj.m7020I(c0802rj2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((C0110cl) arrayList4.get(i14 - 1)).mo1441w(i7) != ((C0110cl) arrayList4.get(i14)).mo1441w(i7)) {
                i13++;
            }
        }
        long j4 = (c0802rj.f11564b / 4) + j + 2 + ((long) (i13 * 2));
        c0802rj.m7024M(i13);
        c0802rj.m7024M(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int iMo1441w = ((C0110cl) arrayList4.get(i15)).mo1441w(i7);
            if (i15 == i4 || iMo1441w != ((C0110cl) arrayList4.get(i15 - 1)).mo1441w(i7)) {
                c0802rj.m7024M(iMo1441w & 255);
            }
        }
        C0802rj c0802rj3 = new C0802rj();
        int i16 = i4;
        while (i16 < i3) {
            byte bMo1441w = ((C0110cl) arrayList4.get(i16)).mo1441w(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bMo1441w != ((C0110cl) arrayList4.get(i18)).mo1441w(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((C0110cl) arrayList4.get(i16)).mo1437q()) {
                c0802rj.m7024M(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
            } else {
                c0802rj.m7024M(((int) ((c0802rj3.f11564b / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i18;
                m6896d(j2, c0802rj3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        c0802rj.m7020I(c0802rj3);
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
      (r0v0 int) from 0x0007: SWITCH (r0v0 int)
     case -1811142716: goto B:118:0x0130
     case -1811142715: goto B:113:0x0123
     case -1811142714: goto B:108:0x0116
     case -1811142713: goto B:103:0x0109
     case -1811142712: goto B:98:0x00fc
     case -1811142711: goto B:93:0x00ef
     case -1811142710: goto B:88:0x00e2
     case -1811142709: goto B:83:0x00d5
     case -1811142708: goto B:78:0x00c8
     case -1811142707: goto B:73:0x00bb
     default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
      (r0v0 int) from 0x000a: SWITCH (r0v0 int)
     case -1811142685: goto B:68:0x00ae
     case -1811142684: goto B:63:0x00a1
     case -1811142683: goto B:58:0x0094
     default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
      (r0v0 int) from 0x000d: SWITCH (r0v0 int)
     case 80123371: goto B:53:0x0087
     case 80123372: goto B:48:0x007a
     case 80123373: goto B:43:0x006d
     case 80123374: goto B:38:0x0060
     case 80123375: goto B:33:0x0053
     case 80123376: goto B:28:0x0046
     case 80123377: goto B:23:0x0039
     case 80123378: goto B:18:0x002c
     case 80123379: goto B:13:0x001f
     case 80123380: goto B:8:0x0012
     default: goto B:331:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: e */
    public static String m6897e(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "kotlin.Double.Companion";
            case "java.lang.Integer":
                return "kotlin.Int";
            case "java.lang.Cloneable":
                return "kotlin.Cloneable";
            case "java.lang.annotation.Annotation":
                return "kotlin.Annotation";
            case "java.lang.Comparable":
                return "kotlin.Comparable";
            case "java.util.Map":
                return "kotlin.collections.Map";
            case "java.util.Set":
                return "kotlin.collections.Set";
            case "double":
                return "kotlin.Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "kotlin.Byte.Companion";
            case "java.lang.CharSequence":
                return "kotlin.CharSequence";
            case "java.util.Collection":
                return "kotlin.collections.Collection";
            case "java.lang.Float":
                return "kotlin.Float";
            case "java.lang.Short":
                return "kotlin.Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "kotlin.Char.Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "kotlin.Long.Companion";
            case "java.util.Map$Entry":
                return "kotlin.collections.Map.Entry";
            case "int":
                return "kotlin.Int";
            case "byte":
                return "kotlin.Byte";
            case "char":
                return "kotlin.Char";
            case "long":
                return "kotlin.Long";
            case "boolean":
                return "kotlin.Boolean";
            case "java.util.List":
                return "kotlin.collections.List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "kotlin.Short.Companion";
            case "float":
                return "kotlin.Float";
            case "short":
                return "kotlin.Short";
            case "java.lang.Character":
                return "kotlin.Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "kotlin.Enum.Companion";
            case "java.lang.Boolean":
                return "kotlin.Boolean";
            case "java.lang.Byte":
                return "kotlin.Byte";
            case "java.lang.Enum":
                return "kotlin.Enum";
            case "java.lang.Long":
                return "kotlin.Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "kotlin.Float.Companion";
            case "java.util.Iterator":
                return "kotlin.collections.Iterator";
            case "java.util.ListIterator":
                return "kotlin.collections.ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "kotlin.String.Companion";
            case "java.lang.Double":
                return "kotlin.Double";
            case "java.lang.Number":
                return "kotlin.Number";
            case "java.lang.Object":
                return "kotlin.Any";
            case "java.lang.String":
                return "kotlin.String";
            case "java.lang.Iterable":
                return "kotlin.collections.Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "kotlin.Boolean.Companion";
            case "java.lang.Throwable":
                return "kotlin.Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "kotlin.Int.Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: f */
    public static C0083bu m6898f(String str, String str2) {
        C0603me c0603me = new C0603me(str, str2);
        C0046au c0046auM1199b = C0083bu.m1199b(C0603me.class);
        c0046auM1199b.f1013e = 1;
        c0046auM1199b.f1014f = new C1109zt(c0603me, 0);
        return c0046auM1199b.m727b();
    }

    /* JADX INFO: renamed from: g */
    public static gr0 m6899g(Context context) {
        ProviderInfo providerInfo;
        er0 er0Var;
        ApplicationInfo applicationInfo;
        int i = 16;
        po2 r40Var = Build.VERSION.SDK_INT >= 28 ? new r40(i) : new po2(i);
        PackageManager packageManager = context.getPackageManager();
        by0.m1241f(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            er0Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrMo6539E = r40Var.mo6539E(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrMo6539E) {
                    arrayList.add(signature.toByteArray());
                }
                er0Var = new er0(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                er0Var = null;
            }
        }
        if (er0Var == null) {
            return null;
        }
        return new gr0(new fr0(context, er0Var));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:31:0x013a  */
    /* JADX WARN: Code duplicated, block: B:33:0x014a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0151  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:53:0x0184  */
    /* JADX WARN: Code duplicated, block: B:56:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:59:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x04f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x04f1  */
    /* JADX INFO: renamed from: h */
    public static n62 m6900h(ComponentCallbacks2C0115a componentCallbacks2C0115a, ArrayList arrayList) {
        m82 c0389gk;
        m82 c0350fi;
        C0350fi c0350fi2;
        byte b;
        String str;
        Iterator it;
        w11 w11Var;
        te0 te0Var;
        if2 if2Var;
        InterfaceC0533ki interfaceC0533ki = componentCallbacks2C0115a.f1832a;
        cw1 cw1Var = componentCallbacks2C0115a.f1835d;
        Context applicationContext = componentCallbacks2C0115a.f1834c.getApplicationContext();
        C0777qv c0777qv = componentCallbacks2C0115a.f1834c.f3711h;
        n62 n62Var = new n62();
        b50 b50Var = new b50();
        p11 p11Var = n62Var.f8252g;
        synchronized (p11Var) {
            p11Var.f10064a.add(b50Var);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            ai0 ai0Var = new ai0();
            p11 p11Var2 = n62Var.f8252g;
            synchronized (p11Var2) {
                p11Var2.f10064a.add(ai0Var);
            }
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListM5556e = n62Var.m5556e();
        C0498jk c0498jk = new C0498jk(applicationContext, arrayListM5556e, interfaceC0533ki, cw1Var);
        ny2 ny2Var = new ny2(interfaceC0533ki, new eh1(15));
        ic0 ic0Var = new ic0(n62Var.m5556e(), resources.getDisplayMetrics(), interfaceC0533ki, cw1Var);
        if (i >= 29 && ((Map) c0777qv.f11180b).containsKey(wx0.class)) {
            c0350fi = new x51(arrayListM5556e, ((Map) c0777qv.f11180b).containsKey(cy0.class), cw1Var, ((Map) c0777qv.f11180b).containsKey(by0.class));
            c0389gk = new C0460ii(1);
            c0350fi2 = ((Map) c0777qv.f11180b).containsKey(xx0.class) ? new C0350fi(applicationContext) : null;
            if (i >= 28) {
                n62Var.m5555d("Animation", InputStream.class, Drawable.class, new C0974w5(new C0097c8(6, arrayListM5556e, cw1Var), 1));
                b = 0;
                n62Var.m5555d("Animation", ByteBuffer.class, Drawable.class, new C0974w5(new C0097c8(6, arrayListM5556e, cw1Var), b));
            } else {
                b = 0;
            }
            o82 o82Var = new o82(applicationContext);
            C0424hi c0424hi = new C0424hi(cw1Var);
            ug1 ug1Var = new ug1(4, b);
            w11 w11Var2 = new w11(24);
            ContentResolver contentResolver = applicationContext.getContentResolver();
            n62Var.m5552a(ByteBuffer.class, new w11(11));
            n62Var.m5552a(InputStream.class, new s82(cw1Var));
            n62Var.m5555d("Bitmap", ByteBuffer.class, Bitmap.class, c0389gk);
            n62Var.m5555d("Bitmap", InputStream.class, Bitmap.class, c0350fi);
            if (c0350fi2 != null) {
                n62Var.m5559h(Bitmap.class, c0350fi2);
                w11Var = w11.f13683m;
                te0Var = n62Var.f8246a;
                synchronized (te0Var) {
                    if2Var = (if2) te0Var.f12359b;
                    synchronized (if2Var) {
                        try {
                            ((ArrayList) if2Var.f5506b).add(0, new ep1(Uri.class, Uri.class, w11Var));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ((xb0) te0Var.f12360c).f14317a.clear();
                }
            }
            str = Build.FINGERPRINT;
            if (!"robolectric".equals(str)) {
                n62Var.m5555d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C0389gk(ic0Var, 1));
            }
            n62Var.m5555d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new ny2(interfaceC0533ki, new vh1(14)));
            n62Var.m5555d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, ny2Var);
            w11 w11Var3 = w11.f13683m;
            n62Var.m5554c(Bitmap.class, Bitmap.class, w11Var3);
            n62Var.m5555d("Bitmap", Bitmap.class, Bitmap.class, new zk0(1));
            n62Var.m5553b(Bitmap.class, c0424hi);
            n62Var.m5555d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C0350fi(resources, c0389gk));
            n62Var.m5555d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C0350fi(resources, c0350fi));
            n62Var.m5555d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C0350fi(resources, ny2Var));
            if (c0350fi2 != null) {
                n62Var.m5559h(BitmapDrawable.class, new C0350fi(resources, c0350fi2));
            }
            n62Var.m5553b(BitmapDrawable.class, new C0097c8(16, interfaceC0533ki, c0424hi));
            n62Var.m5555d("Animation", InputStream.class, jx0.class, new ok2(arrayListM5556e, c0498jk, cw1Var));
            n62Var.m5555d("Animation", ByteBuffer.class, jx0.class, c0498jk);
            n62Var.m5553b(jx0.class, new po2(24));
            n62Var.m5554c(lj2.class, lj2.class, w11Var3);
            n62Var.m5555d("Bitmap", lj2.class, Bitmap.class, new C0460ii(interfaceC0533ki));
            n62Var.m5555d("legacy_append", Uri.class, Drawable.class, o82Var);
            n62Var.m5555d("legacy_append", Uri.class, Bitmap.class, new C0350fi(1, o82Var, interfaceC0533ki));
            n62Var.m5560i(new C0535kk(0));
            n62Var.m5554c(File.class, ByteBuffer.class, new po2(11));
            int i2 = 21;
            n62Var.m5554c(File.class, InputStream.class, new cl0(new po2(i2)));
            n62Var.m5555d("legacy_append", File.class, File.class, new zk0(0));
            n62Var.m5554c(File.class, ParcelFileDescriptor.class, new cl0(new w11(i2)));
            n62Var.m5554c(File.class, File.class, w11Var3);
            n62Var.m5560i(new y51(cw1Var));
            if (!"robolectric".equals(str)) {
                n62Var.m5560i(new C0535kk(2));
            }
            o90 o90Var = new o90(applicationContext, 0);
            n90 n90Var = new n90(applicationContext, 0);
            w10 w10Var = new w10(applicationContext, 1);
            Class cls = Integer.TYPE;
            n62Var.m5554c(cls, InputStream.class, o90Var);
            n62Var.m5554c(Integer.class, InputStream.class, o90Var);
            n62Var.m5554c(cls, AssetFileDescriptor.class, n90Var);
            n62Var.m5554c(Integer.class, AssetFileDescriptor.class, n90Var);
            n62Var.m5554c(cls, Drawable.class, w10Var);
            n62Var.m5554c(Integer.class, Drawable.class, w10Var);
            n62Var.m5554c(Uri.class, InputStream.class, new w10(applicationContext, 3));
            n62Var.m5554c(Uri.class, AssetFileDescriptor.class, new n90(applicationContext, 3));
            s82 s82Var = new s82(resources);
            wz1 wz1Var = new wz1(resources, 4);
            C0387gi c0387gi = new C0387gi(resources);
            n62Var.m5554c(Integer.class, Uri.class, s82Var);
            n62Var.m5554c(cls, Uri.class, s82Var);
            n62Var.m5554c(Integer.class, AssetFileDescriptor.class, wz1Var);
            n62Var.m5554c(cls, AssetFileDescriptor.class, wz1Var);
            n62Var.m5554c(Integer.class, InputStream.class, c0387gi);
            n62Var.m5554c(cls, InputStream.class, c0387gi);
            n62Var.m5554c(String.class, InputStream.class, new ja2(14));
            n62Var.m5554c(Uri.class, InputStream.class, new ja2(14));
            int i3 = 11;
            n62Var.m5554c(String.class, InputStream.class, new vh1(i3));
            n62Var.m5554c(String.class, ParcelFileDescriptor.class, new eh1(i3));
            n62Var.m5554c(String.class, AssetFileDescriptor.class, new sg1(i3));
            n62Var.m5554c(Uri.class, InputStream.class, new C0777qv(applicationContext.getAssets(), 8));
            n62Var.m5554c(Uri.class, AssetFileDescriptor.class, new ja2(applicationContext.getAssets(), 7));
            n62Var.m5554c(Uri.class, InputStream.class, new k00(applicationContext));
            n62Var.m5554c(Uri.class, InputStream.class, new n90(applicationContext, 1));
            if (i >= 29) {
                n62Var.m5554c(Uri.class, InputStream.class, new w12(applicationContext, InputStream.class));
                n62Var.m5554c(Uri.class, ParcelFileDescriptor.class, new w12(applicationContext, ParcelFileDescriptor.class));
            }
            boolean zContainsKey = ((Map) c0777qv.f11180b).containsKey(dy0.class);
            n62Var.m5554c(Uri.class, InputStream.class, new pv2(contentResolver, zContainsKey, 2));
            n62Var.m5554c(Uri.class, ParcelFileDescriptor.class, new pv2(contentResolver, zContainsKey, 1));
            n62Var.m5554c(Uri.class, AssetFileDescriptor.class, new pv2(contentResolver, zContainsKey, 0));
            n62Var.m5554c(Uri.class, InputStream.class, new sg1(14));
            n62Var.m5554c(URL.class, InputStream.class, new di1(13));
            n62Var.m5554c(Uri.class, File.class, new o90(applicationContext, 1));
            n62Var.m5554c(ly0.class, InputStream.class, new my0(19));
            n62Var.m5554c(byte[].class, ByteBuffer.class, new po2(10));
            n62Var.m5554c(byte[].class, InputStream.class, new ae0(11));
            n62Var.m5554c(Uri.class, Uri.class, w11Var3);
            n62Var.m5554c(Drawable.class, Drawable.class, w11Var3);
            n62Var.m5555d("legacy_append", Drawable.class, Drawable.class, new zk0(2));
            n62Var.m5561j(Bitmap.class, BitmapDrawable.class, new C0387gi(resources));
            n62Var.m5561j(Bitmap.class, byte[].class, ug1Var);
            n62Var.m5561j(Drawable.class, byte[].class, new o51(interfaceC0533ki, ug1Var, w11Var2, i2));
            n62Var.m5561j(jx0.class, byte[].class, w11Var2);
            ny2 ny2Var2 = new ny2(interfaceC0533ki, new di1(14));
            n62Var.m5555d("legacy_append", ByteBuffer.class, Bitmap.class, ny2Var2);
            n62Var.m5555d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C0350fi(resources, ny2Var2));
            it = arrayList.iterator();
            if (it.hasNext()) {
                throw hl0.m3739d(it);
            }
            return n62Var;
        }
        c0389gk = new C0389gk(ic0Var, 0);
        c0350fi = new C0350fi(2, ic0Var, cw1Var);
        if (i >= 28) {
            n62Var.m5555d("Animation", InputStream.class, Drawable.class, new C0974w5(new C0097c8(6, arrayListM5556e, cw1Var), 1));
            b = 0;
            n62Var.m5555d("Animation", ByteBuffer.class, Drawable.class, new C0974w5(new C0097c8(6, arrayListM5556e, cw1Var), b));
        } else {
            b = 0;
        }
        o82 o82Var2 = new o82(applicationContext);
        C0424hi c0424hi2 = new C0424hi(cw1Var);
        ug1 ug1Var2 = new ug1(4, b);
        w11 w11Var4 = new w11(24);
        ContentResolver contentResolver2 = applicationContext.getContentResolver();
        n62Var.m5552a(ByteBuffer.class, new w11(11));
        n62Var.m5552a(InputStream.class, new s82(cw1Var));
        n62Var.m5555d("Bitmap", ByteBuffer.class, Bitmap.class, c0389gk);
        n62Var.m5555d("Bitmap", InputStream.class, Bitmap.class, c0350fi);
        if (c0350fi2 != null) {
            n62Var.m5559h(Bitmap.class, c0350fi2);
            w11Var = w11.f13683m;
            te0Var = n62Var.f8246a;
            synchronized (te0Var) {
                if2Var = (if2) te0Var.f12359b;
                synchronized (if2Var) {
                    ((ArrayList) if2Var.f5506b).add(0, new ep1(Uri.class, Uri.class, w11Var));
                    ((xb0) te0Var.f12360c).f14317a.clear();
                }
            }
        }
        str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            n62Var.m5555d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C0389gk(ic0Var, 1));
        }
        n62Var.m5555d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new ny2(interfaceC0533ki, new vh1(14)));
        n62Var.m5555d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, ny2Var);
        w11 w11Var5 = w11.f13683m;
        n62Var.m5554c(Bitmap.class, Bitmap.class, w11Var5);
        n62Var.m5555d("Bitmap", Bitmap.class, Bitmap.class, new zk0(1));
        n62Var.m5553b(Bitmap.class, c0424hi2);
        n62Var.m5555d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C0350fi(resources, c0389gk));
        n62Var.m5555d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C0350fi(resources, c0350fi));
        n62Var.m5555d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C0350fi(resources, ny2Var));
        if (c0350fi2 != null) {
            n62Var.m5559h(BitmapDrawable.class, new C0350fi(resources, c0350fi2));
        }
        n62Var.m5553b(BitmapDrawable.class, new C0097c8(16, interfaceC0533ki, c0424hi2));
        n62Var.m5555d("Animation", InputStream.class, jx0.class, new ok2(arrayListM5556e, c0498jk, cw1Var));
        n62Var.m5555d("Animation", ByteBuffer.class, jx0.class, c0498jk);
        n62Var.m5553b(jx0.class, new po2(24));
        n62Var.m5554c(lj2.class, lj2.class, w11Var5);
        n62Var.m5555d("Bitmap", lj2.class, Bitmap.class, new C0460ii(interfaceC0533ki));
        n62Var.m5555d("legacy_append", Uri.class, Drawable.class, o82Var2);
        n62Var.m5555d("legacy_append", Uri.class, Bitmap.class, new C0350fi(1, o82Var2, interfaceC0533ki));
        n62Var.m5560i(new C0535kk(0));
        n62Var.m5554c(File.class, ByteBuffer.class, new po2(11));
        int i4 = 21;
        n62Var.m5554c(File.class, InputStream.class, new cl0(new po2(i4)));
        n62Var.m5555d("legacy_append", File.class, File.class, new zk0(0));
        n62Var.m5554c(File.class, ParcelFileDescriptor.class, new cl0(new w11(i4)));
        n62Var.m5554c(File.class, File.class, w11Var5);
        n62Var.m5560i(new y51(cw1Var));
        if (!"robolectric".equals(str)) {
            n62Var.m5560i(new C0535kk(2));
        }
        o90 o90Var2 = new o90(applicationContext, 0);
        n90 n90Var2 = new n90(applicationContext, 0);
        w10 w10Var2 = new w10(applicationContext, 1);
        Class cls2 = Integer.TYPE;
        n62Var.m5554c(cls2, InputStream.class, o90Var2);
        n62Var.m5554c(Integer.class, InputStream.class, o90Var2);
        n62Var.m5554c(cls2, AssetFileDescriptor.class, n90Var2);
        n62Var.m5554c(Integer.class, AssetFileDescriptor.class, n90Var2);
        n62Var.m5554c(cls2, Drawable.class, w10Var2);
        n62Var.m5554c(Integer.class, Drawable.class, w10Var2);
        n62Var.m5554c(Uri.class, InputStream.class, new w10(applicationContext, 3));
        n62Var.m5554c(Uri.class, AssetFileDescriptor.class, new n90(applicationContext, 3));
        s82 s82Var2 = new s82(resources);
        wz1 wz1Var2 = new wz1(resources, 4);
        C0387gi c0387gi2 = new C0387gi(resources);
        n62Var.m5554c(Integer.class, Uri.class, s82Var2);
        n62Var.m5554c(cls2, Uri.class, s82Var2);
        n62Var.m5554c(Integer.class, AssetFileDescriptor.class, wz1Var2);
        n62Var.m5554c(cls2, AssetFileDescriptor.class, wz1Var2);
        n62Var.m5554c(Integer.class, InputStream.class, c0387gi2);
        n62Var.m5554c(cls2, InputStream.class, c0387gi2);
        n62Var.m5554c(String.class, InputStream.class, new ja2(14));
        n62Var.m5554c(Uri.class, InputStream.class, new ja2(14));
        int i5 = 11;
        n62Var.m5554c(String.class, InputStream.class, new vh1(i5));
        n62Var.m5554c(String.class, ParcelFileDescriptor.class, new eh1(i5));
        n62Var.m5554c(String.class, AssetFileDescriptor.class, new sg1(i5));
        n62Var.m5554c(Uri.class, InputStream.class, new C0777qv(applicationContext.getAssets(), 8));
        n62Var.m5554c(Uri.class, AssetFileDescriptor.class, new ja2(applicationContext.getAssets(), 7));
        n62Var.m5554c(Uri.class, InputStream.class, new k00(applicationContext));
        n62Var.m5554c(Uri.class, InputStream.class, new n90(applicationContext, 1));
        if (i >= 29) {
            n62Var.m5554c(Uri.class, InputStream.class, new w12(applicationContext, InputStream.class));
            n62Var.m5554c(Uri.class, ParcelFileDescriptor.class, new w12(applicationContext, ParcelFileDescriptor.class));
        }
        boolean zContainsKey2 = ((Map) c0777qv.f11180b).containsKey(dy0.class);
        n62Var.m5554c(Uri.class, InputStream.class, new pv2(contentResolver2, zContainsKey2, 2));
        n62Var.m5554c(Uri.class, ParcelFileDescriptor.class, new pv2(contentResolver2, zContainsKey2, 1));
        n62Var.m5554c(Uri.class, AssetFileDescriptor.class, new pv2(contentResolver2, zContainsKey2, 0));
        n62Var.m5554c(Uri.class, InputStream.class, new sg1(14));
        n62Var.m5554c(URL.class, InputStream.class, new di1(13));
        n62Var.m5554c(Uri.class, File.class, new o90(applicationContext, 1));
        n62Var.m5554c(ly0.class, InputStream.class, new my0(19));
        n62Var.m5554c(byte[].class, ByteBuffer.class, new po2(10));
        n62Var.m5554c(byte[].class, InputStream.class, new ae0(11));
        n62Var.m5554c(Uri.class, Uri.class, w11Var5);
        n62Var.m5554c(Drawable.class, Drawable.class, w11Var5);
        n62Var.m5555d("legacy_append", Drawable.class, Drawable.class, new zk0(2));
        n62Var.m5561j(Bitmap.class, BitmapDrawable.class, new C0387gi(resources));
        n62Var.m5561j(Bitmap.class, byte[].class, ug1Var2);
        n62Var.m5561j(Drawable.class, byte[].class, new o51(interfaceC0533ki, ug1Var2, w11Var4, i4));
        n62Var.m5561j(jx0.class, byte[].class, w11Var4);
        ny2 ny2Var3 = new ny2(interfaceC0533ki, new di1(14));
        n62Var.m5555d("legacy_append", ByteBuffer.class, Bitmap.class, ny2Var3);
        n62Var.m5555d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C0350fi(resources, ny2Var3));
        it = arrayList.iterator();
        if (it.hasNext()) {
            return n62Var;
        }
        throw hl0.m3739d(it);
    }

    /* JADX INFO: renamed from: i */
    public static C0083bu m6901i(String str, sb1 sb1Var) {
        C0046au c0046auM1199b = C0083bu.m1199b(C0603me.class);
        c0046auM1199b.f1013e = 1;
        c0046auM1199b.m726a(g70.m3277b(Context.class));
        c0046auM1199b.f1014f = new C0058b5(19, str, sb1Var);
        return c0046auM1199b.m727b();
    }

    /* JADX INFO: renamed from: m */
    public static final int m6902m(C1016xa c1016xa, Object obj, int i) {
        int i2 = c1016xa.f14305c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iM7885d = v41.m7885d(i2, i, c1016xa.f14303a);
            if (iM7885d < 0 || mb1.m5298b(obj, c1016xa.f14304b[iM7885d])) {
                return iM7885d;
            }
            int i3 = iM7885d + 1;
            while (i3 < i2 && c1016xa.f14303a[i3] == i) {
                if (mb1.m5298b(obj, c1016xa.f14304b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iM7885d - 1; i4 >= 0 && c1016xa.f14303a[i4] == i; i4--) {
                if (mb1.m5298b(obj, c1016xa.f14304b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: n */
    public static Typeface m6903n(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, e20.m2537c(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    /* JADX INFO: renamed from: o */
    public static wu1 m6904o(C0110cl... c0110clArr) {
        int i;
        if (c0110clArr.length == 0) {
            return new wu1(new C0110cl[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(new C0305ea(c0110clArr, false));
        AbstractC0848ss.m7350I(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(-1);
        }
        int length = c0110clArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            C0110cl c0110cl = c0110clArr[i3];
            int i5 = i4 + 1;
            int size2 = arrayList.size();
            int size3 = arrayList.size();
            if (size2 < 0) {
                pt1.m6581o(li2.m5066g("fromIndex (0) is greater than toIndex (", size2, ")."));
                return null;
            }
            if (size2 > size3) {
                throw new IndexOutOfBoundsException("toIndex (" + size2 + ") is greater than size (" + size3 + ").");
            }
            int i6 = size2 - 1;
            int i7 = 0;
            while (true) {
                if (i7 > i6) {
                    i = -(i7 + 1);
                    break;
                }
                i = (i7 + i6) >>> 1;
                int iM2539d = e20.m2539d((Comparable) arrayList.get(i), c0110cl);
                if (iM2539d >= 0) {
                    if (iM2539d <= 0) {
                        break;
                    }
                    i6 = i - 1;
                } else {
                    i7 = i + 1;
                }
            }
            arrayList2.set(i, Integer.valueOf(i4));
            i3++;
            i4 = i5;
        }
        if (((C0110cl) arrayList.get(0)).mo1437q() <= 0) {
            pt1.m6581o("the empty byte string is not a supported option");
            return null;
        }
        int i8 = 0;
        while (i8 < arrayList.size()) {
            C0110cl c0110cl2 = (C0110cl) arrayList.get(i8);
            int i9 = i8 + 1;
            int i10 = i9;
            while (i10 < arrayList.size()) {
                C0110cl c0110cl3 = (C0110cl) arrayList.get(i10);
                c0110cl3.getClass();
                c0110cl2.getClass();
                if (!c0110cl3.mo1443z(0, c0110cl2, c0110cl2.mo1437q())) {
                    break;
                }
                if (c0110cl3.mo1437q() == c0110cl2.mo1437q()) {
                    throw new IllegalArgumentException(("duplicate option: " + c0110cl3).toString());
                }
                if (((Number) arrayList2.get(i10)).intValue() > ((Number) arrayList2.get(i8)).intValue()) {
                    arrayList.remove(i10);
                    ((Number) arrayList2.remove(i10)).intValue();
                } else {
                    i10++;
                }
            }
            i8 = i9;
        }
        C0802rj c0802rj = new C0802rj();
        m6896d(0L, c0802rj, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i11 = (int) (c0802rj.f11564b / 4);
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = c0802rj.readInt();
        }
        return new wu1((C0110cl[]) Arrays.copyOf(c0110clArr, c0110clArr.length), iArr);
    }

    /* JADX INFO: renamed from: p */
    public static TypedValue m6905p(Resources.Theme theme, int i) {
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m6906q(Resources.Theme theme, int i, boolean z) {
        TypedValue typedValueM6905p = m6905p(theme, i);
        if (typedValueM6905p == null || typedValueM6905p.type != 18) {
            return z;
        }
        return typedValueM6905p.data != 0;
    }

    /* JADX INFO: renamed from: r */
    public static TypedValue m6907r(int i, Context context, String str) {
        TypedValue typedValueM6905p = m6905p(context.getTheme(), i);
        if (typedValueM6905p != null) {
            return typedValueM6905p;
        }
        p41.m6410j("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i)});
        return null;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
      (r0v0 int) from 0x0007: SWITCH (r0v0 int)
     case -1811142716: goto B:118:0x0130
     case -1811142715: goto B:113:0x0123
     case -1811142714: goto B:108:0x0116
     case -1811142713: goto B:103:0x0109
     case -1811142712: goto B:98:0x00fc
     case -1811142711: goto B:93:0x00ef
     case -1811142710: goto B:88:0x00e2
     case -1811142709: goto B:83:0x00d5
     case -1811142708: goto B:78:0x00c8
     case -1811142707: goto B:73:0x00bb
     default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
      (r0v0 int) from 0x000a: SWITCH (r0v0 int)
     case -1811142685: goto B:68:0x00ae
     case -1811142684: goto B:63:0x00a1
     case -1811142683: goto B:58:0x0094
     default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
      (r0v0 int) from 0x000d: SWITCH (r0v0 int)
     case 80123371: goto B:53:0x0087
     case 80123372: goto B:48:0x007a
     case 80123373: goto B:43:0x006d
     case 80123374: goto B:38:0x0060
     case 80123375: goto B:33:0x0053
     case 80123376: goto B:28:0x0046
     case 80123377: goto B:23:0x0039
     case 80123378: goto B:18:0x002c
     case 80123379: goto B:13:0x001f
     case 80123380: goto B:8:0x0012
     default: goto B:313:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: s */
    public static String m6908s(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "Companion";
            case "java.lang.Integer":
                return "Int";
            case "java.lang.Cloneable":
                return "Cloneable";
            case "java.lang.annotation.Annotation":
                return "Annotation";
            case "java.lang.Comparable":
                return "Comparable";
            case "java.util.Map":
                return "Map";
            case "java.util.Set":
                return "Set";
            case "double":
                return "Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "Companion";
            case "java.lang.CharSequence":
                return "CharSequence";
            case "java.util.Collection":
                return "Collection";
            case "java.lang.Float":
                return "Float";
            case "java.lang.Short":
                return "Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "Companion";
            case "java.util.Map$Entry":
                return "Entry";
            case "int":
                return "Int";
            case "byte":
                return "Byte";
            case "char":
                return "Char";
            case "long":
                return "Long";
            case "boolean":
                return "Boolean";
            case "java.util.List":
                return "List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "Companion";
            case "float":
                return "Float";
            case "short":
                return "Short";
            case "java.lang.Character":
                return "Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "Companion";
            case "java.lang.Boolean":
                return "Boolean";
            case "java.lang.Byte":
                return "Byte";
            case "java.lang.Enum":
                return "Enum";
            case "java.lang.Long":
                return "Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "Companion";
            case "java.util.Iterator":
                return "Iterator";
            case "java.util.ListIterator":
                return "ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "Companion";
            case "java.lang.Double":
                return "Double";
            case "java.lang.Number":
                return "Number";
            case "java.lang.Object":
                return "Any";
            case "java.lang.String":
                return "String";
            case "java.lang.Iterable":
                return "Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "Companion";
            case "java.lang.Throwable":
                return "Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: t */
    public static yl3 m6909t(xl3 xl3Var, Integer num) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        ul3 ul3Var = xl3Var.f14490a;
        if (ul3Var == ul3.f12867b) {
            eCParameterSpec = sn3.f12068a;
        } else if (ul3Var == ul3.f12868c) {
            eCParameterSpec = sn3.f12069b;
        } else {
            if (ul3Var != ul3.f12869d) {
                throw new GeneralSecurityException("Unsupported curve type: ".concat(String.valueOf(ul3Var)));
            }
            eCParameterSpec = sn3.f12070c;
        }
        ja2 ja2Var = ja2.f6094q;
        List list = Collections.EMPTY_LIST;
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) ja2Var.m4424E("EC");
        keyPairGenerator.initialize(eCParameterSpec);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        return yl3.m8894R(zl3.m9224Q(xl3Var, ((ECPublicKey) keyPairGenerateKeyPair.getPublic()).getW(), num), new s82(((ECPrivateKey) keyPairGenerateKeyPair.getPrivate()).getS()));
    }

    /* JADX INFO: renamed from: u */
    public static sm3 m6910u(xl3 xl3Var) throws GeneralSecurityException {
        hg3 hg3Var = xl3Var.f14494e;
        if (hg3Var instanceof si3) {
            return new dv1((si3) hg3Var);
        }
        if (hg3Var instanceof ki3) {
            return new ug1((ki3) hg3Var);
        }
        if (hg3Var instanceof ml3) {
            return new ug1((ml3) hg3Var);
        }
        throw new GeneralSecurityException("Unsupported DEM parameters: ".concat(String.valueOf(hg3Var)));
    }

    /* JADX INFO: renamed from: v */
    public static final void m6911v(StringBuilder sb, Iterator it, sg1 sg1Var) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(sg1.m7286l(entry.getKey()));
            sb.append(" : ");
            sb.append(sg1.m7286l(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(sg1.m7286l(entry2.getKey()));
                sb.append(" : ");
                sb.append(sg1.m7286l(entry2.getValue()));
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract int mo5209j(View view, ViewGroup.MarginLayoutParams marginLayoutParams);

    /* JADX INFO: renamed from: k */
    public abstract int mo5210k();

    /* JADX INFO: renamed from: l */
    public abstract ViewPropertyAnimator mo5211l(View view, int i);
}
