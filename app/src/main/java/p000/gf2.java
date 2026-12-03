package p000;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class gf2 {

    /* JADX INFO: renamed from: f */
    public static d13 f4468f;

    /* JADX INFO: renamed from: m */
    public static final so3 f4469m;

    /* JADX INFO: renamed from: n */
    public static final qo3 f4470n;

    /* JADX INFO: renamed from: o */
    public static final ao3 f4471o;

    /* JADX INFO: renamed from: a */
    public static final ji3 f4463a = new ji3("UNDEFINED", 5);

    /* JADX INFO: renamed from: b */
    public static final ji3 f4464b = new ji3("REUSABLE_CLAIMED", 5);

    /* JADX INFO: renamed from: c */
    public static final int[] f4465c = {R.attr.theme, com.aadil.virtual.R.attr.theme};

    /* JADX INFO: renamed from: d */
    public static final int[] f4466d = {com.aadil.virtual.R.attr.materialThemeOverlay};

    /* JADX INFO: renamed from: e */
    public static final Object f4467e = new Object();

    /* JADX INFO: renamed from: p */
    public static final yn3 f4472p = new yn3("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new rk3(5));

    static {
        int i = 4;
        f4469m = new so3(pk3.class, new sk3(i));
        f4470n = new qo3("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new tk3(i));
        f4471o = new ao3(mk3.class, new uk3(i));
    }

    public gf2(int i) {
        switch (i) {
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                break;
            default:
                new ConcurrentHashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: A */
    public static up1 m3336A(List list, ve1 ve1Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ef2 ef2Var = (ef2) it.next();
            String str = ef2Var.f3482a;
            ue1 ue1VarM7982b = ve1Var.m7982b(str);
            if (ue1VarM7982b != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(gf2.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                up1 up1VarMo1029c = ue1VarM7982b.mo1029c(ef2Var.f3483b);
                return up1VarMo1029c.f12912a != null ? up1VarMo1029c : new up1(new ff2(ue1VarM7982b, up1VarMo1029c.f12913b));
            }
            arrayList.add(str);
        }
        return new up1(ak2.f302g.m242h("None of " + arrayList + " specified by Service Config are available."));
    }

    /* JADX INFO: renamed from: D */
    public static ComponentName m3337D(Context context, Intent intent) {
        synchronized (f4467e) {
            try {
                m3353b(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    f4468f.m2154a();
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public static r61 m3338E(t61 t61Var, int i) {
        t61Var.getClass();
        m3354c(i > 0, Integer.valueOf(i));
        int i2 = t61Var.f11380a;
        int i3 = t61Var.f11381b;
        if (t61Var.f11382c <= 0) {
            i = -i;
        }
        return new r61(i2, i3, i);
    }

    /* JADX INFO: renamed from: F */
    public static fg1 m3339F(hg1 hg1Var, long j) {
        hg1Var.getClass();
        m3354c(j > 0, Long.valueOf(j));
        long j2 = hg1Var.f3940a;
        long j3 = hg1Var.f3941b;
        if (hg1Var.f3942c <= 0) {
            j = -j;
        }
        return new fg1(j2, j3, j);
    }

    /* JADX INFO: renamed from: G */
    public static t61 m3340G(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new t61(i, i2 - 1, 1);
        }
        t61 t61Var = t61.f12264d;
        return t61.f12264d;
    }

    /* JADX INFO: renamed from: H */
    public static hg1 m3341H(long j) {
        return j <= Long.MIN_VALUE ? hg1.f4964d : new hg1(0L, j - 1);
    }

    /* JADX INFO: renamed from: I */
    public static List m3342I(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() != 1) {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
            String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
            arrayList.add(new ef2(cy0.m2089s(map, str), str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: J */
    public static Context m3343J(Context context, AttributeSet attributeSet, int i, int i2) {
        return m3344K(context, attributeSet, i, i2, new int[0]);
    }

    /* JADX INFO: renamed from: K */
    public static Context m3344K(Context context, AttributeSet attributeSet, int i, int i2, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4466d, i, i2);
        int[] iArr2 = {typedArrayObtainStyledAttributes.getResourceId(0, 0)};
        typedArrayObtainStyledAttributes.recycle();
        int i3 = iArr2[0];
        boolean z = (context instanceof C0622mx) && ((C0622mx) context).f8081a == i3;
        if (i3 == 0 || z) {
            return context;
        }
        C0622mx c0622mx = new C0622mx(context, i3);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            for (int i4 = 0; i4 < iArr.length; i4++) {
                iArr3[i4] = typedArrayObtainStyledAttributes2.getResourceId(i4, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr3[i5];
            if (i6 != 0) {
                c0622mx.getTheme().applyStyle(i6, true);
            }
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f4465c);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            c0622mx.getTheme().applyStyle(resourceId, true);
        }
        return c0622mx;
    }

    /* JADX INFO: renamed from: L */
    public static ry0 m3345L(mk3 mk3Var) {
        da3 da3VarM2623v = ea3.m2623v();
        byte[] bArrM7231b = ((sa3) mk3Var.f7892j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        da3VarM2623v.m5854c();
        ea3.m2625y((ea3) da3VarM2623v.f8956b, gd3VarM3685y);
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((ea3) da3VarM2623v.m5853b()).m1022d(), mg3.f7773d, m3350Q(mk3Var.f7891i.f10369a), mk3Var.f7894l);
    }

    /* JADX INFO: renamed from: M */
    public static za3 m3346M(pk3 pk3Var) throws GeneralSecurityException {
        return za3.m9098b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", fa3.m3020v().m1022d(), m3350Q(pk3Var.f10369a));
    }

    /* JADX INFO: renamed from: N */
    public static final xd3 m3347N(Object obj, Object obj2) {
        xd3 xd3VarM8538b = (xd3) obj;
        xd3 xd3Var = (xd3) obj2;
        if (!xd3Var.isEmpty()) {
            if (!xd3VarM8538b.f14362a) {
                xd3VarM8538b = xd3VarM8538b.m8538b();
            }
            xd3VarM8538b.m8539d();
            if (!xd3Var.isEmpty()) {
                xd3VarM8538b.putAll(xd3Var);
            }
        }
        return xd3VarM8538b;
    }

    /* JADX INFO: renamed from: O */
    public static mk3 m3348O(ry0 ry0Var) throws GeneralSecurityException {
        if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            pt1.m6581o("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            ea3 ea3VarM2624w = ea3.m2624w(hd3Var, md3.f7734a);
            if (ea3VarM2624w.m2626u() == 0) {
                return mk3.m5380P(m3351R((pg3) ry0Var.f11745e), new z42(sa3.m7230a(ea3VarM2624w.m2627x().m3687B())), (Integer) ry0Var.f11746f);
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (vd3 unused) {
            xv2.m8669l("Parsing XChaCha20Poly1305Key failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: P */
    public static pk3 m3349P(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            pt1.m6581o("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            if (fa3.m3021w(hd3Var, md3.f7734a).m3022u() == 0) {
                return new pk3(m3351R((pg3) za3Var.f15364d));
            }
            xv2.m8669l("Only version 0 parameters are accepted");
            return null;
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static pg3 m3350Q(gf3 gf3Var) throws GeneralSecurityException {
        if (gf3Var == gf3.f4481q) {
            return pg3.f10317c;
        }
        if (gf3Var == gf3.f4482r) {
            return pg3.f10320f;
        }
        if (gf3Var == gf3.f4483s) {
            return pg3.f10319e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(gf3Var.f4485b));
    }

    /* JADX INFO: renamed from: R */
    public static gf3 m3351R(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10317c) {
            return gf3.f4481q;
        }
        if (pg3Var == pg3.f10320f || pg3Var == pg3.f10318d) {
            return gf3.f4482r;
        }
        if (pg3Var == pg3.f10319e) {
            return gf3.f4483s;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: a */
    public static int m3352a(int i) {
        if (i < 3) {
            iw2.m4257g(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(((double) i) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    public static void m3353b(Context context) {
        if (f4468f == null) {
            d13 d13Var = new d13(context);
            f4468f = d13Var;
            synchronized (d13Var.f2819a) {
                d13Var.f2825g = true;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m3354c(boolean z, Number number) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }

    /* JADX INFO: renamed from: d */
    public static int m3355d(int i, int i2) {
        if (i2 < 0) {
            pt1.m6581o(li2.m5066g("Cannot coerce value to an empty range: maximum ", i2, " is less than minimum 0."));
            return 0;
        }
        if (i < 0) {
            return 0;
        }
        return i > i2 ? i2 : i;
    }

    /* JADX INFO: renamed from: e */
    public static long m3356e(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    /* JADX INFO: renamed from: f */
    public static void m3357f(Intent intent) {
        synchronized (f4467e) {
            try {
                if (f4468f != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    f4468f.m2156c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m3358l(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            C0083bu c0083bu = (C0083bu) obj;
            r10 r10Var = new r10(c0083bu);
            for (d22 d22Var : c0083bu.f1448b) {
                boolean z = c0083bu.f1451e == 0;
                s10 s10Var = new s10(d22Var, !z);
                if (!map.containsKey(s10Var)) {
                    map.put(s10Var, new HashSet());
                }
                Set set = (Set) map.get(s10Var);
                if (!set.isEmpty() && z) {
                    pt1.m6579m(d22Var, ".", "Multiple components provide ");
                    return;
                }
                set.add(r10Var);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (r10 r10Var2 : (Set) it.next()) {
                for (g70 g70Var : r10Var2.f11321a.f1449c) {
                    if (g70Var.f4383c == 0) {
                        Set<r10> set2 = (Set) map.get(new s10(g70Var.f4381a, g70Var.f4382b == 2));
                        if (set2 != null) {
                            for (r10 r10Var3 : set2) {
                                r10Var2.f11322b.add(r10Var3);
                                r10Var3.f11323c.add(r10Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<r10> hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        for (r10 r10Var4 : hashSet) {
            if (r10Var4.f11323c.isEmpty()) {
                hashSet2.add(r10Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            r10 r10Var5 = (r10) hashSet2.iterator().next();
            hashSet2.remove(r10Var5);
            i++;
            for (r10 r10Var6 : r10Var5.f11322b) {
                r10Var6.f11323c.remove(r10Var5);
                if (r10Var6.f11323c.isEmpty()) {
                    hashSet2.add(r10Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (r10 r10Var7 : hashSet) {
            if (!r10Var7.f11323c.isEmpty() && !r10Var7.f11322b.isEmpty()) {
                arrayList2.add(r10Var7.f11321a);
            }
        }
        throw new i70("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()), 2);
    }

    /* JADX INFO: renamed from: m */
    public static final jg0 m3359m(Enum[] enumArr) {
        enumArr.getClass();
        return new jg0(enumArr);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m3360n(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static pr0 m3361o(pr0[] pr0VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        pr0 pr0Var = null;
        int i3 = Integer.MAX_VALUE;
        for (pr0 pr0Var2 : pr0VarArr) {
            int iAbs = (Math.abs(pr0Var2.f10454c - i2) * 2) + (pr0Var2.f10455d == z ? 0 : 1);
            if (pr0Var == null || i3 > iAbs) {
                pr0Var = pr0Var2;
                i3 = iAbs;
            }
        }
        return pr0Var;
    }

    /* JADX INFO: renamed from: p */
    public static Set m3362p(Map map, String str) {
        zj2 zj2VarValueOf;
        List listM2084n = cy0.m2084n(map, str);
        if (listM2084n == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(zj2.class);
        for (Object obj : listM2084n) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                yx0.m8981v(obj, "Status code %s is not integral", ((double) iIntValue) == d.doubleValue());
                zj2VarValueOf = ak2.m236d(iIntValue).f312a;
                yx0.m8981v(obj, "Status code %s is not valid", zj2VarValueOf.f15587a == d.intValue());
            } else {
                if (!(obj instanceof String)) {
                    StringBuilder sb = new StringBuilder("Can not convert status code ");
                    sb.append(obj);
                    Class<?> cls = obj.getClass();
                    sb.append(" to Status.Code, because its type is ");
                    sb.append(cls);
                    throw new C0961vt(sb.toString(), 10);
                }
                try {
                    zj2VarValueOf = zj2.valueOf((String) obj);
                } catch (IllegalArgumentException e) {
                    throw new C0961vt(10, "Status code " + obj + " is not valid", e);
                }
            }
            enumSetNoneOf.add(zj2VarValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    /* JADX INFO: renamed from: q */
    public static List m3363q(Map map) {
        String strM2091u;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List listM2084n = cy0.m2084n(map, "loadBalancingConfig");
            if (listM2084n == null) {
                listM2084n = null;
            } else {
                cy0.m2079h(listM2084n);
            }
            arrayList.addAll(listM2084n);
        }
        if (arrayList.isEmpty() && (strM2091u = cy0.m2091u(map, "loadBalancingPolicy")) != null) {
            arrayList.add(Collections.singletonMap(strM2091u.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: t */
    public static io2 m3364t(tt0 tt0Var) {
        tt0Var.getClass();
        return new io2(tt0Var);
    }

    /* JADX INFO: renamed from: v */
    public static String m3365v(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            pt1.m6581o("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: x */
    public static final void m3366x(InterfaceC0659nx interfaceC0659nx, Object obj) throws ea0 {
        if (!(interfaceC0659nx instanceof fa0)) {
            interfaceC0659nx.resumeWith(obj);
            return;
        }
        fa0 fa0Var = (fa0) interfaceC0659nx;
        AbstractC0256cy abstractC0256cy = fa0Var.f3852d;
        AbstractC0704ox abstractC0704ox = fa0Var.f3853e;
        Throwable thM3010a = f92.m3010a(obj);
        Object c0924ut = thM3010a == null ? obj : new C0924ut(thM3010a, false);
        if (m3368z(abstractC0256cy, abstractC0704ox.getContext())) {
            fa0Var.f3854f = c0924ut;
            fa0Var.f4887c = 1;
            m3367y(abstractC0256cy, abstractC0704ox.getContext(), fa0Var);
            return;
        }
        zg0 zg0VarM5135a = lq2.m5135a();
        if (zg0VarM5135a.f15486c >= 4294967296L) {
            fa0Var.f3854f = c0924ut;
            fa0Var.f4887c = 1;
            C0416ha c0416ha = zg0VarM5135a.f15488e;
            if (c0416ha == null) {
                c0416ha = new C0416ha();
                zg0VarM5135a.f15488e = c0416ha;
            }
            c0416ha.addLast(fa0Var);
            return;
        }
        zg0VarM5135a.m9185A(true);
        try {
            c91 c91Var = (c91) abstractC0704ox.getContext().get(w11.f13681e);
            if (c91Var == null || c91Var.isActive()) {
                Object obj2 = fa0Var.f3855m;
                InterfaceC1113zx context = abstractC0704ox.getContext();
                Object objM7899x = v41.m7899x(context, obj2);
                au2 au2VarM1232G = objM7899x != v41.f13146i ? by0.m1232G(abstractC0704ox, context, objM7899x) : null;
                try {
                    abstractC0704ox.resumeWith(obj);
                    if (au2VarM1232G == null || au2VarM1232G.m736Y()) {
                        v41.m7896s(context, objM7899x);
                    }
                } catch (Throwable th) {
                    if (au2VarM1232G == null || au2VarM1232G.m736Y()) {
                        v41.m7896s(context, objM7899x);
                    }
                    throw th;
                }
            } else {
                fa0Var.resumeWith(iw2.m4260j(c91Var.getCancellationException()));
            }
            while (zg0VarM5135a.m9186C()) {
            }
        } catch (Throwable th2) {
            try {
                fa0Var.m3668h(th2);
            } finally {
                zg0VarM5135a.m9187z(true);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m3367y(AbstractC0256cy abstractC0256cy, InterfaceC1113zx interfaceC1113zx, Runnable runnable) throws ea0 {
        try {
            abstractC0256cy.mo1306w(interfaceC1113zx, runnable);
        } catch (Throwable th) {
            throw new ea0(th, abstractC0256cy, interfaceC1113zx);
        }
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m3368z(AbstractC0256cy abstractC0256cy, InterfaceC1113zx interfaceC1113zx) throws ea0 {
        try {
            return abstractC0256cy.mo2058x(interfaceC1113zx);
        } catch (Throwable th) {
            throw new ea0(th, abstractC0256cy, interfaceC1113zx);
        }
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo888C(boolean z);

    /* JADX INFO: renamed from: g */
    public int m3369g(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (mo3374u(str.charAt(i2))) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: h */
    public abstract Typeface mo3370h(Context context, mr0 mr0Var, Resources resources, int i);

    /* JADX INFO: renamed from: i */
    public abstract Typeface mo3371i(Context context, pr0[] pr0VarArr, int i);

    /* JADX INFO: renamed from: j */
    public Typeface mo3372j(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* JADX INFO: renamed from: k */
    public Typeface mo3373k(Context context, Resources resources, int i, String str, int i2) {
        File fileM5180y = lt2.m5180y(context);
        if (fileM5180y == null) {
            return null;
        }
        try {
            if (lt2.m5166k(fileM5180y, resources, i)) {
                return Typeface.createFromFile(fileM5180y.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM5180y.delete();
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo890r();

    /* JADX INFO: renamed from: s */
    public abstract boolean mo891s();

    /* JADX INFO: renamed from: u */
    public abstract boolean mo3374u(char c);

    /* JADX INFO: renamed from: w */
    public abstract int m3375w();

    /* JADX INFO: renamed from: B */
    public void mo53B(boolean z) {
    }
}
