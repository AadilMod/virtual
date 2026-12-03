package p000;

import android.R;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: on */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0694on {

    /* JADX INFO: renamed from: a */
    public static final int[] f9861a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* JADX INFO: renamed from: b */
    public static final int[] f9862b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* JADX INFO: renamed from: c */
    public static final int[] f9863c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* JADX INFO: renamed from: d */
    public static final int[] f9864d = {R.attr.name, R.attr.pathData, R.attr.fillType};

    /* JADX INFO: renamed from: e */
    public static final int[] f9865e = {R.attr.drawable};

    /* JADX INFO: renamed from: f */
    public static final int[] f9866f = {R.attr.name, R.attr.animation};

    /* JADX INFO: renamed from: g */
    public static final ExecutorC0413h7 f9867g = new ExecutorC0413h7(1);

    /* JADX INFO: renamed from: h */
    public static final ExecutorC0413h7 f9868h = new ExecutorC0413h7(2);

    /* JADX INFO: renamed from: i */
    public static final di1 f9869i = new di1(4);

    /* JADX INFO: renamed from: j */
    public static final Object f9870j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile tm0 f9871k;

    /* JADX INFO: renamed from: l */
    public static final so3 f9872l;

    /* JADX INFO: renamed from: m */
    public static final qo3 f9873m;

    /* JADX INFO: renamed from: n */
    public static final ao3 f9874n;

    /* JADX INFO: renamed from: o */
    public static final yn3 f9875o;

    /* JADX INFO: renamed from: p */
    public static volatile boolean f9876p;

    static {
        int i = 15;
        f9872l = new so3(mp3.class, new tk3(i));
        f9873m = new qo3("type.googleapis.com/google.crypto.tink.AesCmacKey", new uk3(i));
        int i2 = 16;
        f9874n = new ao3(kp3.class, new rk3(i2));
        f9875o = new yn3("type.googleapis.com/google.crypto.tink.AesCmacKey", new sk3(i2));
    }

    /* JADX INFO: renamed from: A */
    public static pg3 m6232A(ii3 ii3Var) throws GeneralSecurityException {
        if (ii3Var == ii3.f5598v) {
            return pg3.f10317c;
        }
        if (ii3Var == ii3.f5599w) {
            return pg3.f10320f;
        }
        if (ii3Var == ii3.f5601y) {
            return pg3.f10319e;
        }
        if (ii3Var == ii3.f5600x) {
            return pg3.f10318d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ii3Var)));
    }

    /* JADX INFO: renamed from: B */
    public static String m6233B(int i, int i2, String str) {
        if (i < 0) {
            return e20.m2542e0("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return e20.m2542e0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        pt1.m6581o(hl0.m3740e(i2, "negative size: "));
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static ii3 m6234C(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10317c) {
            return ii3.f5598v;
        }
        if (pg3Var == pg3.f10320f) {
            return ii3.f5599w;
        }
        if (pg3Var == pg3.f10318d) {
            return ii3.f5600x;
        }
        if (pg3Var == pg3.f10319e) {
            return ii3.f5601y;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: a */
    public static final Object m6235a(d60[] d60VarArr, cn2 cn2Var) {
        if (d60VarArr.length == 0) {
            return hf0.f4949a;
        }
        C0384gf c0384gf = new C0384gf(d60VarArr);
        C0464im c0464im = new C0464im(1, xx0.m8681j(cn2Var));
        c0464im.m4171t();
        int length = d60VarArr.length;
        C0274df[] c0274dfArr = new C0274df[length];
        for (int i = 0; i < length; i++) {
            d60 d60Var = d60VarArr[i];
            d60Var.start();
            C0274df c0274df = new C0274df(c0384gf, c0464im);
            c0274df.f2977o = ay0.m757x(d60Var, true, c0274df);
            c0274dfArr[i] = c0274df;
        }
        C0347ff c0347ff = new C0347ff(c0274dfArr);
        for (int i2 = 0; i2 < length; i2++) {
            c0274dfArr[i2].m2242t(c0347ff);
        }
        if (c0464im.m4170s() instanceof zr1) {
            c0464im.m4173v(c0347ff);
        } else {
            c0347ff.m3054b();
        }
        return c0464im.m4169r();
    }

    /* JADX INFO: renamed from: b */
    public static ld1 m6236b(ld1 ld1Var) {
        ld1Var.m5018v();
        ld1Var.f7193c = true;
        return ld1Var.f7192b > 0 ? ld1Var : ld1.f7190d;
    }

    /* JADX INFO: renamed from: c */
    public static bd2 m6237c(Callable callable) {
        try {
            Object objCall = callable.call();
            xk1.m8604v(objCall, "Scheduler Callable result can't be null");
            return (bd2) objCall;
        } catch (Throwable th) {
            throw kh0.m4782c(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static i73 m6238d(Context context) {
        do0.m2306i(context);
        return new i73(context, new y73());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6239e(byte b) {
        return b > -65;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m6240f(List list, AbstractC0704ox abstractC0704ox) {
        C0493jf c0493jf;
        Iterator it;
        if (abstractC0704ox instanceof C0493jf) {
            c0493jf = (C0493jf) abstractC0704ox;
            int i = c0493jf.f6168c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0493jf.f6168c = i - Integer.MIN_VALUE;
            } else {
                c0493jf = new C0493jf(abstractC0704ox);
            }
        } else {
            c0493jf = new C0493jf(abstractC0704ox);
        }
        Object obj = c0493jf.f6167b;
        int i2 = c0493jf.f6168c;
        if (i2 == 0) {
            iw2.m4236H(obj);
            it = list.iterator();
        } else {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = c0493jf.f6166a;
            iw2.m4236H(obj);
        }
        while (it.hasNext()) {
            c91 c91Var = (c91) it.next();
            c0493jf.f6166a = it;
            c0493jf.f6168c = 1;
            Object objJoin = c91Var.join(c0493jf);
            EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
            if (objJoin == enumC0475iy) {
                return enumC0475iy;
            }
        }
        return fu2.f4218a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:19:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public static final java.lang.Object m6241g(p000.c91[] r6, p000.AbstractC0704ox r7) {
        /*
            boolean r0 = r7 instanceof p000.C0421hf
            if (r0 == 0) goto L13
            r0 = r7
            hf r0 = (p000.C0421hf) r0
            int r1 = r0.f4948e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4948e = r1
            goto L18
        L13:
            hf r0 = new hf
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f4947d
            int r1 = r0.f4948e
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2e
            int r6 = r0.f4946c
            int r1 = r0.f4945b
            java.lang.Object[] r3 = r0.f4944a
            c91[] r3 = (p000.c91[]) r3
            p000.iw2.m4236H(r7)
            r7 = r3
            goto L52
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0933v1.m7860g(r6)
            r6 = 0
            return r6
        L35:
            p000.iw2.m4236H(r7)
            int r7 = r6.length
            r1 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L3d:
            if (r1 >= r6) goto L54
            r3 = r7[r1]
            r0.f4944a = r7
            r0.f4945b = r1
            r0.f4946c = r6
            r0.f4948e = r2
            java.lang.Object r3 = r3.join(r0)
            iy r4 = p000.EnumC0475iy.f5865a
            if (r3 != r4) goto L52
            return r4
        L52:
            int r1 = r1 + r2
            goto L3d
        L54:
            fu2 r6 = p000.fu2.f4218a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0694on.m6241g(c91[], ox):java.lang.Object");
    }

    /* JADX INFO: renamed from: h */
    public static float m6242h(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    /* JADX INFO: renamed from: i */
    public static List m6243i(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    /* JADX INFO: renamed from: l */
    public static x61 m6244l(Object obj, long j) {
        x61 x61Var = (x61) yu2.f15134c.m8352h(obj, j);
        if (((AbstractC0932v0) x61Var).f13068a) {
            return x61Var;
        }
        int size = x61Var.size();
        x61 x61VarMo5804c = x61Var.mo5804c(size == 0 ? 10 : size * 2);
        yu2.m8958n(obj, j, x61VarMo5804c);
        return x61VarMo5804c;
    }

    /* JADX INFO: renamed from: m */
    public static void m6245m(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m6246n(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof ou1) && !(th instanceof xn1) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof C1036xu)) {
            th = new C0885tr("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th, th);
        }
        th.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m6247o(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX INFO: renamed from: p */
    public static void m6248p(double d, f40 f40Var) {
        if (Double.isNaN(d)) {
            f40Var.mo2963F(13L);
            return;
        }
        f40Var.mo2963F(15L);
        if (d == -0.0d) {
            f40Var.mo2961C(0.0d);
        } else {
            f40Var.mo2961C(d);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m6249q(gx2 gx2Var, f40 f40Var) {
        switch (li2.m5079t(gx2Var.m3559T())) {
            case 0:
                f40Var.mo2963F(5L);
                break;
            case 1:
                f40Var.mo2963F(10L);
                f40Var.mo2963F(gx2Var.m3548H() ? 1L : 0L);
                break;
            case 2:
                f40Var.mo2963F(15L);
                f40Var.mo2961C(gx2Var.m3554O());
                break;
            case 3:
                m6248p(gx2Var.m3550K(), f40Var);
                break;
            case 4:
                er2 er2VarM3558S = gx2Var.m3558S();
                f40Var.mo2963F(20L);
                f40Var.mo2963F(er2VarM3558S.m2798x());
                f40Var.mo2963F(er2VarM3558S.m2797w());
                break;
            case 5:
                String strM3557R = gx2Var.m3557R();
                f40Var.mo2963F(25L);
                f40Var.mo2964J(strM3557R);
                f40Var.mo2963F(2L);
                break;
            case 6:
                f40Var.mo2963F(30L);
                f40Var.mo2960B(gx2Var.m3549I());
                f40Var.mo2963F(2L);
                break;
            case 7:
                String strM3556Q = gx2Var.m3556Q();
                f40Var.mo2963F(37L);
                ArrayList arrayList = new ArrayList();
                for (String str : strM3556Q.split("/")) {
                    if (!str.isEmpty()) {
                        arrayList.add(str);
                    }
                }
                v82 v82VarM7941y = v82.m7941y(arrayList);
                int size = v82VarM7941y.f11958a.size();
                for (int i = 5; i < size; i++) {
                    String strM7282v = v82VarM7941y.m7282v(i);
                    f40Var.mo2963F(60L);
                    f40Var.mo2964J(strM7282v);
                }
                break;
            case 8:
                bb1 bb1VarM3553N = gx2Var.m3553N();
                f40Var.mo2963F(45L);
                f40Var.mo2961C(bb1VarM3553N.m1008w());
                f40Var.mo2961C(bb1VarM3553N.m1009x());
                break;
            case 9:
                C0306eb c0306ebM3547G = gx2Var.m3547G();
                f40Var.mo2963F(50L);
                Iterator it = c0306ebM3547G.mo2206a().iterator();
                while (it.hasNext()) {
                    m6249q((gx2) it.next(), f40Var);
                }
                f40Var.mo2963F(2L);
                break;
            case 10:
                switch (rx2.m7123i(gx2Var).ordinal()) {
                    case 0:
                        ri1 ri1VarM3555P = gx2Var.m3555P();
                        f40Var.mo2963F(47L);
                        Map mapM7004w = ((gx2) ri1VarM3555P.m7004w().get("__regex__")).m3555P().m7004w();
                        f40Var.mo2964J(((gx2) mapM7004w.get("pattern")).m3557R());
                        f40Var.mo2964J(((gx2) mapM7004w.get("options")).m3557R());
                        f40Var.mo2963F(2L);
                        break;
                    case 1:
                        ri1 ri1VarM3555P2 = gx2Var.m3555P();
                        f40Var.mo2963F(43L);
                        byte[] bytes = ((gx2) ri1VarM3555P2.m7004w().get("__oid__")).m3557R().getBytes();
                        C1100zk c1100zk = AbstractC0074bl.f1327b;
                        f40Var.mo2960B(AbstractC0074bl.m1078w(bytes, 0, bytes.length));
                        break;
                    case 2:
                        ri1 ri1VarM3555P3 = gx2Var.m3555P();
                        f40Var.mo2963F(15L);
                        f40Var.mo2961C(((gx2) ri1VarM3555P3.m7004w().get("__int__")).m3554O());
                        break;
                    case 3:
                        m6248p(Double.parseDouble(((gx2) gx2Var.m3555P().m7004w().get("__decimal128__")).m3557R()), f40Var);
                        break;
                    case 4:
                        ri1 ri1VarM3555P4 = gx2Var.m3555P();
                        f40Var.mo2963F(22L);
                        Map mapM7004w2 = ((gx2) ri1VarM3555P4.m7004w().get("__request_timestamp__")).m3555P().m7004w();
                        f40Var.mo2963F((((gx2) mapM7004w2.get("seconds")).m3554O() << 32) | (((gx2) mapM7004w2.get("increment")).m3554O() & 4294967295L));
                        break;
                    case 5:
                        AbstractC0074bl abstractC0074blM3549I = ((gx2) gx2Var.m3555P().m7004w().get("__binary__")).m3549I();
                        if ((abstractC0074blM3549I.mo1090s(0) & 255) == 0) {
                            f40Var.mo2963F(30L);
                            f40Var.mo2960B(abstractC0074blM3549I.mo1085F(1, abstractC0074blM3549I.size()));
                        } else {
                            f40Var.mo2963F(31L);
                            f40Var.mo2960B(abstractC0074blM3549I);
                        }
                        f40Var.mo2963F(2L);
                        break;
                    case 6:
                        f40Var.mo2963F(7L);
                        break;
                    case 7:
                        f40Var.mo2963F(999L);
                        break;
                    case 8:
                        f40Var.mo2963F(2147483647L);
                        break;
                    case 9:
                        Map mapM7004w3 = gx2Var.m3555P().m7004w();
                        f40Var.mo2963F(53L);
                        int iM2635z = ((gx2) mapM7004w3.get("value")).m3547G().m2635z();
                        f40Var.mo2963F(15L);
                        f40Var.mo2963F(iM2635z);
                        f40Var.mo2963F(25L);
                        f40Var.mo2964J("value");
                        m6249q((gx2) mapM7004w3.get("value"), f40Var);
                        break;
                    default:
                        ri1 ri1VarM3555P5 = gx2Var.m3555P();
                        f40Var.mo2963F(55L);
                        for (Map.Entry entry : ri1VarM3555P5.m7004w().entrySet()) {
                            String str2 = (String) entry.getKey();
                            gx2 gx2Var2 = (gx2) entry.getValue();
                            f40Var.mo2963F(25L);
                            f40Var.mo2964J(str2);
                            m6249q(gx2Var2, f40Var);
                        }
                        f40Var.mo2963F(2L);
                        break;
                }
                break;
            default:
                pt1.m6581o("unknown index value type ".concat(hl0.m3747l(gx2Var.m3559T())));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0166 A[Catch: all -> 0x0163, TRY_ENTER, TryCatch #3 {all -> 0x0163, blocks: (B:94:0x0142, B:96:0x014e, B:107:0x0166, B:108:0x016b), top: B:257:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0177 A[Catch: IllegalStateException -> 0x015d, IOException -> 0x015f, FileNotFoundException -> 0x0161, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x0161, IOException -> 0x015f, IllegalStateException -> 0x015d, blocks: (B:92:0x013a, B:97:0x0158, B:115:0x0177, B:113:0x0174, B:112:0x0171), top: B:299:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:122:0x018d  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b0 A[Catch: all -> 0x01be, TRY_LEAVE, TryCatch #22 {all -> 0x01be, blocks: (B:130:0x01a4, B:132:0x01b0, B:141:0x01c1), top: B:275:0x01a4, outer: #37 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01c1 A[Catch: all -> 0x01be, TRY_ENTER, TRY_LEAVE, TryCatch #22 {all -> 0x01be, blocks: (B:130:0x01a4, B:132:0x01b0, B:141:0x01c1), top: B:275:0x01a4, outer: #37 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x01de  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:166:0x020a A[Catch: all -> 0x0248, TryCatch #27 {all -> 0x0248, blocks: (B:164:0x0204, B:166:0x020a, B:167:0x020e, B:169:0x0214), top: B:279:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0214 A[Catch: all -> 0x0248, TRY_LEAVE, TryCatch #27 {all -> 0x0248, blocks: (B:164:0x0204, B:166:0x020a, B:167:0x020e, B:169:0x0214), top: B:279:0x0204 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x0299  */
    /* JADX WARN: Code duplicated, block: B:239:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:246:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:257:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0204 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0219 A[EDGE_INSN: B:300:0x0219->B:171:0x0219 BREAK  A[LOOP:0: B:167:0x020e->B:301:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9 A[Catch: all -> 0x00fc, IllegalStateException -> 0x00ff, IOException -> 0x0101, TRY_LEAVE, TryCatch #34 {IOException -> 0x0101, IllegalStateException -> 0x00ff, blocks: (B:53:0x00df, B:55:0x00e9, B:66:0x0103, B:67:0x0108), top: B:298:0x00df, outer: #19 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0103 A[Catch: all -> 0x00fc, IllegalStateException -> 0x00ff, IOException -> 0x0101, TRY_ENTER, TryCatch #34 {IOException -> 0x0101, IllegalStateException -> 0x00ff, blocks: (B:53:0x00df, B:55:0x00e9, B:66:0x0103, B:67:0x0108), top: B:298:0x00df, outer: #19 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x014e A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #3 {all -> 0x0163, blocks: (B:94:0x0142, B:96:0x014e, B:107:0x0166, B:108:0x016b), top: B:257:0x0142 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v25, types: [int] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX INFO: renamed from: r */
    public static void m6250r(Context context, Executor executor, xz1 xz1Var, boolean z) {
        boolean z2;
        ?? M7939a;
        w80[] w80VarArrM2523P;
        w80[] w80VarArr;
        xz1 xz1Var2;
        w80[] w80VarArr2;
        byte[] bArr;
        ?? r7;
        byte[] bArr2;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr3;
        int i;
        ?? r9;
        boolean z4;
        ?? byteArrayOutputStream;
        ?? r10;
        v80 v80Var;
        ?? r11;
        String str;
        FileInputStream fileInputStreamM7939a;
        ?? r12;
        ?? r13;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                xz1Var.mo2260m(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    context.getPackageName();
                    zz1.m9312c(context, false);
                    return;
                }
            }
            context.getPackageName();
            byte[] bArr4 = e20.f3296c;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            v80 v80Var2 = new v80(assets, executor, xz1Var, name, file2);
            byte[] bArr5 = v80Var2.f13198c;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            v80Var2.f13201f = true;
                            M7939a = v80Var2.m7939a(assets, "dexopt/baseline.prof");
                            if (M7939a != 0) {
                                if (Arrays.equals(bArr4, xk1.m8601s(M7939a, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                w80VarArrM2523P = e20.m2523P(M7939a, xk1.m8601s(M7939a, 4), v80Var2.f13200e);
                                M7939a.close();
                                v80Var2.f13202g = w80VarArrM2523P;
                            }
                            w80VarArr = v80Var2.f13202g;
                            if (w80VarArr != null) {
                                str = "dexopt/baseline.profm";
                                fileInputStreamM7939a = v80Var2.m7939a(assets, "dexopt/baseline.profm");
                                r11 = str;
                                if (fileInputStreamM7939a == null) {
                                    if (fileInputStreamM7939a != null) {
                                        fileInputStreamM7939a.close();
                                        r11 = str;
                                    }
                                    v80Var = null;
                                    M7939a = r11;
                                } else {
                                    if (Arrays.equals(e20.f3297d, xk1.m8601s(fileInputStreamM7939a, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] bArrM8601s = xk1.m8601s(fileInputStreamM7939a, 4);
                                    v80Var2.f13202g = e20.m2520M(fileInputStreamM7939a, bArrM8601s, bArr5, w80VarArr);
                                    fileInputStreamM7939a.close();
                                    v80Var = v80Var2;
                                    M7939a = bArrM8601s;
                                }
                                if (v80Var != null) {
                                    v80Var2 = v80Var;
                                }
                            }
                            xz1Var2 = v80Var2.f13197b;
                            w80VarArr2 = v80Var2.f13202g;
                            bArr = v80Var2.f13198c;
                            r7 = M7939a;
                            r7 = M7939a;
                            if (w80VarArr2 != null) {
                                byteArrayOutputStream = v80Var2.f13201f;
                                if (byteArrayOutputStream != 0) {
                                    C0933v1.m7860g("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr4);
                                byteArrayOutputStream.write(bArr);
                                if (e20.m2529W(byteArrayOutputStream, bArr, w80VarArr2)) {
                                    v80Var2.f13203h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r10 = byteArrayOutputStream;
                                    v80Var2.f13202g = null;
                                    r7 = r10;
                                } else {
                                    xz1Var2.mo2260m(5, null);
                                    v80Var2.f13202g = null;
                                    byteArrayOutputStream.close();
                                    r7 = byteArrayOutputStream;
                                }
                            }
                            bArr2 = v80Var2.f13203h;
                            if (bArr2 != null) {
                                if (v80Var2.f13201f) {
                                    C0933v1.m7860g("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                fileOutputStream = new FileOutputStream(v80Var2.f13199d);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr3 = new byte[512];
                                        while (true) {
                                            i = byteArrayInputStream.read(bArr3);
                                            if (i > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr3, 0, i);
                                        }
                                        r9 = 1;
                                        v80Var2.m7940b(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        v80Var2.f13203h = null;
                                        v80Var2.f13202g = null;
                                        z3 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z3 = false;
                            r9 = 1;
                            if (z3) {
                                m6245m(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r12 = r9;
                        } else {
                            v80Var2.m7940b(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        v80Var2.m7940b(4, null);
                    }
                } else if (file2.canWrite()) {
                    v80Var2.f13201f = true;
                    try {
                        M7939a = v80Var2.m7939a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        xz1Var.mo2260m(6, e);
                        M7939a = 0;
                    } catch (IOException e2) {
                        xz1Var.mo2260m(7, e2);
                        M7939a = 0;
                    }
                    try {
                        if (M7939a != 0) {
                            try {
                                if (Arrays.equals(bArr4, xk1.m8601s(M7939a, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                w80VarArrM2523P = e20.m2523P(M7939a, xk1.m8601s(M7939a, 4), v80Var2.f13200e);
                                try {
                                    M7939a.close();
                                } catch (IOException e3) {
                                    xz1Var.mo2260m(7, e3);
                                }
                                v80Var2.f13202g = w80VarArrM2523P;
                            } catch (IOException e4) {
                                xz1Var.mo2260m(7, e4);
                                try {
                                    M7939a.close();
                                } catch (IOException e5) {
                                    xz1Var.mo2260m(7, e5);
                                }
                                w80VarArrM2523P = null;
                            } catch (IllegalStateException e6) {
                                xz1Var.mo2260m(8, e6);
                                M7939a.close();
                                w80VarArrM2523P = null;
                            }
                        }
                        w80VarArr = v80Var2.f13202g;
                        if (w80VarArr != null && ((M7939a = Build.VERSION.SDK_INT) >= 31 || M7939a == 24 || M7939a == 25)) {
                            try {
                                str = "dexopt/baseline.profm";
                                fileInputStreamM7939a = v80Var2.m7939a(assets, "dexopt/baseline.profm");
                                r11 = str;
                                if (fileInputStreamM7939a == null) {
                                    try {
                                        if (Arrays.equals(e20.f3297d, xk1.m8601s(fileInputStreamM7939a, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrM8601s2 = xk1.m8601s(fileInputStreamM7939a, 4);
                                        v80Var2.f13202g = e20.m2520M(fileInputStreamM7939a, bArrM8601s2, bArr5, w80VarArr);
                                        fileInputStreamM7939a.close();
                                        v80Var = v80Var2;
                                        M7939a = bArrM8601s2;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStreamM7939a.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamM7939a != null) {
                                        fileInputStreamM7939a.close();
                                        r11 = str;
                                    }
                                    v80Var = null;
                                    M7939a = r11;
                                }
                            } catch (FileNotFoundException e7) {
                                xz1Var.mo2260m(9, e7);
                                r11 = M7939a;
                            } catch (IOException e8) {
                                xz1Var.mo2260m(7, e8);
                                r11 = M7939a;
                            } catch (IllegalStateException e9) {
                                v80Var2.f13202g = null;
                                xz1Var.mo2260m(8, e9);
                                r11 = M7939a;
                            }
                            if (v80Var != null) {
                                v80Var2 = v80Var;
                            }
                        }
                        xz1Var2 = v80Var2.f13197b;
                        w80VarArr2 = v80Var2.f13202g;
                        bArr = v80Var2.f13198c;
                        r7 = M7939a;
                        r7 = M7939a;
                        if (w80VarArr2 != null && bArr != null) {
                            byteArrayOutputStream = v80Var2.f13201f;
                            if (byteArrayOutputStream != 0) {
                                C0933v1.m7860g("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr4);
                                    byteArrayOutputStream.write(bArr);
                                    if (e20.m2529W(byteArrayOutputStream, bArr, w80VarArr2)) {
                                        xz1Var2.mo2260m(5, null);
                                        v80Var2.f13202g = null;
                                        byteArrayOutputStream.close();
                                        r7 = byteArrayOutputStream;
                                    } else {
                                        v80Var2.f13203h = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r10 = byteArrayOutputStream;
                                        v80Var2.f13202g = null;
                                        r7 = r10;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e10) {
                                xz1Var2.mo2260m(7, e10);
                                r10 = byteArrayOutputStream;
                            } catch (IllegalStateException e11) {
                                xz1Var2.mo2260m(8, e11);
                                r10 = byteArrayOutputStream;
                            }
                        }
                        bArr2 = v80Var2.f13203h;
                        if (bArr2 != null) {
                            z3 = false;
                            r9 = 1;
                        } else {
                            try {
                                if (v80Var2.f13201f) {
                                    C0933v1.m7860g("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream(v80Var2.f13199d);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr3 = new byte[512];
                                                                                while (true) {
                                                                                    i = byteArrayInputStream.read(bArr3);
                                                                                    if (i > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr3, 0, i);
                                                                                    }
                                                                                }
                                                                                r9 = 1;
                                                                                v80Var2.m7940b(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                v80Var2.f13203h = null;
                                                                                v80Var2.f13202g = null;
                                                                                z3 = true;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            Throwable th10 = th;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th10;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                th10.addSuppressed(th11);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    Throwable th13 = th;
                                                                    if (channel == null) {
                                                                        throw th13;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th13;
                                                                    } catch (Throwable th14) {
                                                                        th13.addSuppressed(th14);
                                                                        throw th13;
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th18) {
                                                            th2.addSuppressed(th18);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    th.addSuppressed(th21);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e12) {
                                        e = e12;
                                        v80Var2.m7940b(6, e);
                                        r8 = r7;
                                        v80Var2.f13203h = null;
                                        v80Var2.f13202g = null;
                                        z3 = false;
                                        r9 = r8;
                                    } catch (IOException e13) {
                                        e = e13;
                                        v80Var2.m7940b(7, e);
                                        r8 = r7;
                                        v80Var2.f13203h = null;
                                        v80Var2.f13202g = null;
                                        z3 = false;
                                        r9 = r8;
                                    }
                                } catch (FileNotFoundException e14) {
                                    e = e14;
                                    r7 = 1;
                                    v80Var2.m7940b(6, e);
                                    r8 = r7;
                                    v80Var2.f13203h = null;
                                    v80Var2.f13202g = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e15) {
                                    e = e15;
                                    r7 = 1;
                                    v80Var2.m7940b(7, e);
                                    r8 = r7;
                                    v80Var2.f13203h = null;
                                    v80Var2.f13202g = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (Throwable th23) {
                                v80Var2.f13203h = null;
                                v80Var2.f13202g = null;
                                throw th23;
                            }
                        }
                        if (z3) {
                            m6245m(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r12 = r9;
                    } catch (Throwable th24) {
                        try {
                            M7939a.close();
                            throw th24;
                        } catch (IOException e16) {
                            xz1Var.mo2260m(7, e16);
                            throw th24;
                        }
                    }
                } else {
                    v80Var2.m7940b(4, null);
                }
                if (z4 || !z) {
                    r13 = 0;
                } else {
                    r13 = r12;
                }
                zz1.m9312c(context, r13);
            }
            v80Var2.m7940b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r12 = z2;
            if (z4) {
                r13 = 0;
            } else {
                r13 = 0;
            }
            zz1.m9312c(context, r13);
        } catch (PackageManager.NameNotFoundException e17) {
            xz1Var.mo2260m(7, e17);
            zz1.m9312c(context, false);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m6251s(int i, int i2) {
        String strM2542e0;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM2542e0 = e20.m2542e0("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    pt1.m6581o(hl0.m3740e(i2, "negative size: "));
                    return;
                }
                strM2542e0 = e20.m2542e0("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM2542e0);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m6252t(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (i < 0 || byteBuffer2.remaining() < i || byteBuffer3.remaining() < i || byteBuffer.remaining() < i) {
            pt1.m6581o("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* JADX INFO: renamed from: u */
    public static byte[] m6253u(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        pt1.m6581o("n must not be negative");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static byte[] m6254v(BigInteger bigInteger, int i) throws GeneralSecurityException {
        if (bigInteger.signum() == -1) {
            pt1.m6581o("integer must be nonnegative");
            return null;
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i) {
            return byteArray;
        }
        int i2 = i + 1;
        if (length > i2) {
            xv2.m8669l("integer too large");
            return null;
        }
        if (length != i2) {
            byte[] bArr = new byte[i];
            System.arraycopy(byteArray, 0, bArr, i - length, length);
            return bArr;
        }
        if (byteArray[0] == 0) {
            return Arrays.copyOfRange(byteArray, 1, length);
        }
        xv2.m8669l("integer too large");
        return null;
    }

    /* JADX INFO: renamed from: w */
    public static byte[] m6255w(byte[]... bArr) throws GeneralSecurityException {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= bArr.length) {
                byte[] bArr2 = new byte[i2];
                int i3 = 0;
                for (byte[] bArr3 : bArr) {
                    int length = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i3, length);
                    i3 += length;
                }
                return bArr2;
            }
            int length2 = bArr[i].length;
            if (i2 > Integer.MAX_VALUE - length2) {
                xv2.m8669l("exceeded size limit");
                return null;
            }
            i2 += length2;
            i++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final byte[] m6256x(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length == bArr2.length) {
            return m6257y(bArr, 0, bArr2, length);
        }
        pt1.m6581o("The lengths of x and y should match.");
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static final byte[] m6257y(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (bArr.length - i2 < i || bArr2.length - i2 < 0) {
            pt1.m6581o("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return null;
        }
        byte[] bArr3 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr3[i3] = (byte) (bArr[i3 + i] ^ bArr2[i3]);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: z */
    public static void m6258z(int i, int i2, int i3) {
        String strM6233B;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM6233B = m6233B(i, i3, "start index");
            } else {
                strM6233B = (i2 < 0 || i2 > i3) ? m6233B(i2, i3, "end index") : e20.m2542e0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM6233B);
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo6259j(int i, String str);

    /* JADX INFO: renamed from: k */
    public abstract void mo6260k(int i, String str, Object... objArr);
}
