package p000;

import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class v41 {

    /* JADX INFO: renamed from: a */
    public static volatile pn1 f13138a = null;

    /* JADX INFO: renamed from: d */
    public static final ii3 f13141d;

    /* JADX INFO: renamed from: e */
    public static final te0 f13142e;

    /* JADX INFO: renamed from: f */
    public static final te0 f13143f;

    /* JADX INFO: renamed from: g */
    public static final ii3 f13144g;

    /* JADX INFO: renamed from: h */
    public static final ii3 f13145h;

    /* JADX INFO: renamed from: m */
    public static final so3 f13150m;

    /* JADX INFO: renamed from: n */
    public static final qo3 f13151n;

    /* JADX INFO: renamed from: o */
    public static final ao3 f13152o;

    /* JADX INFO: renamed from: p */
    public static final yn3 f13153p;

    /* JADX INFO: renamed from: q */
    public static long f13154q = 0;

    /* JADX INFO: renamed from: r */
    public static Method f13155r = null;

    /* JADX INFO: renamed from: s */
    public static boolean f13156s = true;

    /* JADX INFO: renamed from: t */
    public static Field f13157t;

    /* JADX INFO: renamed from: u */
    public static boolean f13158u;

    /* JADX INFO: renamed from: b */
    public static final int[] f13139b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f13140c = new Object[0];

    /* JADX INFO: renamed from: i */
    public static final ji3 f13146i = new ji3("NO_THREAD_ELEMENTS", 5);

    /* JADX INFO: renamed from: j */
    public static final C0453ia f13147j = new C0453ia(8);

    /* JADX INFO: renamed from: k */
    public static final C0453ia f13148k = new C0453ia(9);

    /* JADX INFO: renamed from: l */
    public static final C0453ia f13149l = new C0453ia(10);

    static {
        int i = 0;
        int i2 = 5;
        f13141d = new ii3("internal:health-checking-config", i2);
        int i3 = 19;
        f13142e = new te0(i3, "internal:health-check-consumer-listener", (Object) null);
        f13143f = new te0(i3, "internal:disable-subchannel-reconnect", Boolean.FALSE);
        f13144g = new ii3("internal:has-health-check-producer-listener", i2);
        f13145h = new ii3("io.grpc.IS_PETIOLE_POLICY", i2);
        f13150m = new so3(si3.class, new rk3(i));
        f13151n = new qo3("type.googleapis.com/google.crypto.tink.AesGcmKey", new sk3(i));
        f13152o = new ao3(qi3.class, new tk3(i));
        f13153p = new yn3("type.googleapis.com/google.crypto.tink.AesGcmKey", new uk3(i));
    }

    /* JADX INFO: renamed from: A */
    public static ib3 m7875A(Exception exc, String str, String str2) {
        String message = exc.getMessage();
        StringBuilder sbM5074o = li2.m5074o("Failed to parse ", str, " for string [", str2, "] with exception: ");
        sbM5074o.append(message);
        Log.e(str, sbM5074o.toString());
        return new ib3("Failed to parse " + str + " for string [" + str2 + ']', exc);
    }

    /* JADX INFO: renamed from: B */
    public static za3 m7876B(si3 si3Var) throws GeneralSecurityException {
        pg3 pg3VarM7881G = m7881G(si3Var.f11979b);
        hr3 hr3VarM4196w = ir3.m4196w();
        int i = si3Var.f11978a;
        hr3VarM4196w.m5854c();
        ((ir3) hr3VarM4196w.f8956b).zzd = i;
        return za3.m9098b("type.googleapis.com/google.crypto.tink.AesGcmKey", ((ir3) hr3VarM4196w.m5853b()).m1022d(), pg3VarM7881G);
    }

    /* JADX INFO: renamed from: C */
    public static Object m7877C(Class cls, String str, sy2... sy2VarArr) {
        int length = sy2VarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        for (int i = 0; i < sy2VarArr.length; i++) {
            sy2 sy2Var = sy2VarArr[i];
            sy2Var.getClass();
            clsArr[i] = (Class) sy2Var.f12164b;
            objArr[i] = sy2VarArr[i].f12165c;
        }
        return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
    }

    /* JADX INFO: renamed from: D */
    public static qi3 m7878D(ry0 ry0Var) throws GeneralSecurityException {
        if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            pt1.m6581o("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            dr3 dr3VarM2359w = dr3.m2359w(hd3Var, md3.f7734a);
            if (dr3VarM2359w.m2361u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            ya3 ya3Var = new ya3(7);
            ya3Var.m8781d(dr3VarM2359w.m2362x().mo2674q());
            ya3Var.m8778a();
            ya3Var.m8782e();
            ya3Var.f14819e = m7882H((pg3) ry0Var.f11745e);
            si3 si3VarM8786i = ya3Var.m8786i();
            za3 za3Var = new za3(8, false);
            za3Var.f15362b = si3VarM8786i;
            za3Var.f15363c = new z42(sa3.m7230a(dr3VarM2359w.m2362x().m3687B()));
            za3Var.f15364d = (Integer) ry0Var.f11746f;
            return za3Var.m9103f();
        } catch (vd3 unused) {
            xv2.m8669l("Parsing AesGcmKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m7879E(JSONObject jSONObject, String str, String str2) throws JSONException {
        jSONObject.put(str, str2);
        jSONObject.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
        jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
    }

    /* JADX INFO: renamed from: F */
    public static si3 m7880F(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            pt1.m6581o("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            ir3 ir3VarM4197x = ir3.m4197x(hd3Var, md3.f7734a);
            if (ir3VarM4197x.m4200v() != 0) {
                xv2.m8669l("Only version 0 parameters are accepted");
                return null;
            }
            ya3 ya3Var = new ya3(7);
            ya3Var.m8781d(ir3VarM4197x.m4199u());
            ya3Var.m8778a();
            ya3Var.m8782e();
            ya3Var.f14819e = m7882H((pg3) za3Var.f15364d);
            return ya3Var.m8786i();
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: G */
    public static pg3 m7881G(mg3 mg3Var) throws GeneralSecurityException {
        if (mg3Var == mg3.f7777n) {
            return pg3.f10317c;
        }
        if (mg3Var == mg3.f7778o) {
            return pg3.f10320f;
        }
        if (mg3Var == mg3.f7779p) {
            return pg3.f10319e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(mg3Var)));
    }

    /* JADX INFO: renamed from: H */
    public static mg3 m7882H(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10317c) {
            return mg3.f7777n;
        }
        if (pg3Var == pg3.f10320f || pg3Var == pg3.f10318d) {
            return mg3.f7778o;
        }
        if (pg3Var == pg3.f10319e) {
            return mg3.f7779p;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: a */
    public static final C0585lx m7883a(InterfaceC1113zx interfaceC1113zx) {
        if (interfaceC1113zx.get(w11.f13681e) == null) {
            interfaceC1113zx = interfaceC1113zx.plus(new e91());
        }
        return new C0585lx(interfaceC1113zx);
    }

    /* JADX INFO: renamed from: c */
    public static void m7884c(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: d */
    public static final int m7885d(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: e */
    public static final int m7886e(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    /* JADX INFO: renamed from: g */
    public static final Object m7887g(ju0 ju0Var, InterfaceC0659nx interfaceC0659nx) {
        td2 td2Var = new td2(interfaceC0659nx, interfaceC0659nx.getContext());
        return ye3.m8824C(td2Var, true, td2Var, ju0Var);
    }

    /* JADX INFO: renamed from: h */
    public static oz2 m7888h(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (oz2) objNewInstance;
            } catch (IllegalAccessException e) {
                pt1.m6577k("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                pt1.m6577k("Cannot create an instance of ", cls, e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            pt1.m6577k("Cannot create an instance of ", cls, e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m7889i(lb1 lb1Var) {
        long length = 8;
        if (!(lb1Var instanceof ec0) && !(lb1Var instanceof eg1)) {
            if (lb1Var instanceof C0950vi) {
                length = 4;
            } else {
                if (!(lb1Var instanceof vk2)) {
                    pt1.m6580n(lb1Var.getClass(), "Unknown leaf node type: ");
                    return 0L;
                }
                length = ((long) ((vk2) lb1Var).f13405c.length()) + 2;
            }
        }
        if (lb1Var.f7167a.isEmpty()) {
            return length;
        }
        return m7889i((lb1) lb1Var.f7167a) + length + 24;
    }

    /* JADX INFO: renamed from: j */
    public static long m7890j(rr1 rr1Var) {
        if (rr1Var.isEmpty()) {
            return 4L;
        }
        if (rr1Var.mo1773j()) {
            return m7889i((lb1) rr1Var);
        }
        mb1.m5310r("Unexpected node type: " + rr1Var.getClass(), rr1Var instanceof C0247cp);
        Iterator it = rr1Var.iterator();
        long length = 1;
        while (it.hasNext()) {
            zp1 zp1Var = (zp1) it.next();
            length = length + ((long) zp1Var.f15691a.f15063a.length()) + 4 + m7890j(zp1Var.f15692b);
        }
        if (rr1Var.mo1769f().isEmpty()) {
            return length;
        }
        return m7889i((lb1) rr1Var.mo1769f()) + length + 12;
    }

    /* JADX INFO: renamed from: k */
    public static C0826s6 m7891k(Status status) {
        return status.f1896c != null ? new h82(status) : new C0826s6(status);
    }

    /* JADX INFO: renamed from: l */
    public static Set m7892l() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* JADX INFO: renamed from: m */
    public static final int m7893m(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                pt1.m6581o("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m7894p() {
        if (Build.VERSION.SDK_INT >= 29) {
            return cs2.m1882a();
        }
        try {
            if (f13155r == null) {
                f13154q = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f13155r = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f13155r.invoke(null, Long.valueOf(f13154q))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            qm0.m6797h(cause);
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public static List m7895q(Class cls, Iterator it, vm2 vm2Var, hf2 hf2Var) {
        if (!(it instanceof ListIterator)) {
            try {
                Class.forName("android.app.Application", false, cls.getClassLoader());
                Iterable<Class> iterable = (Iterable) vm2Var.get();
                ArrayList arrayList = new ArrayList();
                for (Class cls2 : iterable) {
                    Object objNewInstance = null;
                    try {
                        objNewInstance = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                    } catch (ClassCastException unused) {
                    } catch (Throwable th) {
                        throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
                    }
                    if (objNewInstance != null) {
                        arrayList.add(objNewInstance);
                    }
                }
                it = arrayList.iterator();
            } catch (Exception unused2) {
                if (!it.hasNext()) {
                    it = ServiceLoader.load(cls).iterator();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        while (it.hasNext()) {
            Object next = it.next();
            if (hf2Var.mo165h(next)) {
                arrayList2.add(next);
            }
        }
        Collections.sort(arrayList2, Collections.reverseOrder(new xg0(hf2Var, 3)));
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: s */
    public static final void m7896s(InterfaceC1113zx interfaceC1113zx, Object obj) {
        if (obj == f13146i) {
            return;
        }
        if (!(obj instanceof nq2)) {
            interfaceC1113zx.fold(null, f13148k).getClass();
            qm0.m6792b();
            return;
        }
        InterfaceC0965vx[] interfaceC0965vxArr = ((nq2) obj).f8644b;
        int length = interfaceC0965vxArr.length - 1;
        if (length < 0) {
            return;
        }
        InterfaceC0965vx interfaceC0965vx = interfaceC0965vxArr[length];
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public static void m7897t(C0097c8 c0097c8, float f) {
        float f2;
        float f3;
        na2 na2Var = (na2) c0097c8.f1599b;
        AbstractC0693om abstractC0693om = (AbstractC0693om) c0097c8.f1600c;
        boolean useCompatPadding = abstractC0693om.getUseCompatPadding();
        boolean preventCornerOverlap = abstractC0693om.getPreventCornerOverlap();
        if (f != na2Var.f8334e || na2Var.f8335f != useCompatPadding || na2Var.f8336g != preventCornerOverlap) {
            na2Var.f8334e = f;
            na2Var.f8335f = useCompatPadding;
            na2Var.f8336g = preventCornerOverlap;
            na2Var.m5601b(null);
            na2Var.invalidateSelf();
        }
        if (!abstractC0693om.getUseCompatPadding()) {
            c0097c8.m1325C(0, 0, 0, 0);
            return;
        }
        na2 na2Var2 = (na2) c0097c8.f1599b;
        float f4 = na2Var2.f8334e;
        float f5 = na2Var2.f8330a;
        if (abstractC0693om.getPreventCornerOverlap()) {
            f2 = (float) (((1.0d - oa2.f8915a) * ((double) f5)) + ((double) f4));
        } else {
            int i = oa2.f8916b;
            f2 = f4;
        }
        int iCeil = (int) Math.ceil(f2);
        if (abstractC0693om.getPreventCornerOverlap()) {
            f3 = (float) (((1.0d - oa2.f8915a) * ((double) f5)) + ((double) (f4 * 1.5f)));
        } else {
            f3 = f4 * 1.5f;
        }
        int iCeil2 = (int) Math.ceil(f3);
        c0097c8.m1325C(iCeil, iCeil2, iCeil, iCeil2);
    }

    /* JADX INFO: renamed from: w */
    public static final Object m7898w(InterfaceC1113zx interfaceC1113zx) {
        Object objFold = interfaceC1113zx.fold(0, f13147j);
        objFold.getClass();
        return objFold;
    }

    /* JADX INFO: renamed from: x */
    public static final Object m7899x(InterfaceC1113zx interfaceC1113zx, Object obj) {
        if (obj == null) {
            obj = m7898w(interfaceC1113zx);
        }
        if (obj == 0) {
            return f13146i;
        }
        if (obj instanceof Integer) {
            return interfaceC1113zx.fold(new nq2(((Number) obj).intValue(), interfaceC1113zx), f13149l);
        }
        qm0.m6792b();
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static ry0 m7900y(qi3 qi3Var) {
        cr3 cr3VarM2358v = dr3.m2358v();
        byte[] bArrM7231b = ((sa3) qi3Var.f10995j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        cr3VarM2358v.m5854c();
        dr3.m2360y((dr3) cr3VarM2358v.f8956b, gd3VarM3685y);
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.AesGcmKey", ((dr3) cr3VarM2358v.m5853b()).m1022d(), mg3.f7773d, m7881G(qi3Var.f10994i.f11979b), qi3Var.f10997l);
    }

    /* JADX INFO: renamed from: z */
    public static final Bundle m7901z(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_SERVER_CLIENT_ID", str);
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_NONCE", null);
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_HOSTED_DOMAIN_FILTER", null);
        bundle.putBoolean("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_AUTO_SELECT_ENABLED", true);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GOOGLE_ID_TOKEN_SUBTYPE", "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL");
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public abstract ak2 mo596b(re1 re1Var);

    /* JADX INFO: renamed from: f */
    public abstract ah1 mo3612f();

    /* JADX INFO: renamed from: n */
    public float mo7153n(View view) {
        if (f13156s) {
            try {
                return n03.m5510a(view);
            } catch (NoSuchMethodError unused) {
                f13156s = false;
            }
        }
        return view.getAlpha();
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo597o(ak2 ak2Var);

    /* JADX INFO: renamed from: u */
    public void mo7154u(View view, float f) {
        if (f13156s) {
            try {
                n03.m5511b(view, f);
                return;
            } catch (NoSuchMethodError unused) {
                f13156s = false;
            }
        }
        view.setAlpha(f);
    }

    /* JADX INFO: renamed from: v */
    public abstract void mo598v();

    /* JADX INFO: renamed from: r */
    public void mo1015r() {
    }
}
