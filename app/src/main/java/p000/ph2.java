package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class ph2 implements ai1, ky0 {

    /* JADX INFO: renamed from: e */
    public static volatile ph2 f10333e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10334a;

    /* JADX INFO: renamed from: b */
    public boolean f10335b;

    /* JADX INFO: renamed from: c */
    public Object f10336c;

    /* JADX INFO: renamed from: d */
    public Object f10337d;

    public ph2(int i) {
        this.f10334a = i;
        switch (i) {
            case 4:
                this.f10336c = Collections.newSetFromMap(new WeakHashMap());
                this.f10337d = new HashSet();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6480a(ph2 ph2Var, C0490jc c0490jc) {
        String str = (String) c0490jc.f6118a.get(lg0.f7225f);
        if (str == null) {
            str = (String) c0490jc.f6118a.get(ye3.f14925d);
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b */
    public static String m6481b(ph2 ph2Var, ce2 ce2Var) {
        int iOrdinal;
        if (ce2Var == null || (iOrdinal = ce2Var.ordinal()) == 0) {
            return "none";
        }
        if (iOrdinal == 1) {
            return "integrity_only";
        }
        if (iOrdinal == 2) {
            return "privacy_and_integrity";
        }
        p41.m6413m(ce2Var, "Unknown SecurityLevel: ");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static d41 m6482d(o22 o22Var, b41 b41Var) {
        d41 d41Var = new d41(Collections.EMPTY_LIST, o22Var.m5758a());
        Iterator it = b41Var.iterator();
        while (it.hasNext()) {
            kp1 kp1Var = (kp1) ((Map.Entry) it.next()).getValue();
            if (o22Var.m5759b(kp1Var)) {
                d41Var = d41Var.m2183a(kp1Var);
            }
        }
        return d41Var;
    }

    /* JADX INFO: renamed from: g */
    public static ph2 m6483g(Context context) {
        if (f10333e == null) {
            synchronized (ph2.class) {
                try {
                    if (f10333e == null) {
                        f10333e = new ph2(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10333e;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6484j(o22 o22Var, int i, d41 d41Var, gi2 gi2Var) {
        o22Var.getClass();
        boolean z = o22Var instanceof m22;
        if (!z) {
            return false;
        }
        if (!z) {
            if (o22Var instanceof n22) {
                return false;
            }
            p41.m6402a();
            return false;
        }
        Iterator it = ((m22) o22Var).f7595a.m5542b().iterator();
        while (it.hasNext()) {
            if (((cj2) it.next()).f1721a.equals("limit")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public b41 m6485c(d41 d41Var, o22 o22Var, C0309ee c0309ee) {
        b41 b41VarM4037J = ((if2) this.f10336c).m4037J(o22Var, c0309ee, null);
        Iterator it = d41Var.iterator();
        while (true) {
            C0078bp c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                return b41VarM4037J;
            }
            kp1 kp1Var = (kp1) c0078bp.next();
            b41VarM4037J = b41VarM4037J.mo915w(kp1Var.f6890a, kp1Var);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m6486e(r72 r72Var) {
        boolean z = true;
        if (r72Var == null) {
            return true;
        }
        boolean zRemove = ((Set) this.f10336c).remove(r72Var);
        if (!((HashSet) this.f10337d).remove(r72Var) && !zRemove) {
            z = false;
        }
        if (z) {
            r72Var.clear();
        }
        return z;
    }

    /* JADX INFO: renamed from: f */
    public IllegalArgumentException m6487f(String str) {
        String str2;
        nk0 nk0Var = (nk0) this.f10337d;
        if (nk0Var == null || nk0Var.isEmpty()) {
            str2 = "";
        } else {
            str2 = " (found in field " + nk0Var.mo5642q() + ")";
        }
        return new IllegalArgumentException(hl0.m3742g("Invalid data. ", str, str2));
    }

    @Override // p000.ky0
    public Object get() {
        if (this.f10335b) {
            C0933v1.m7860g("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        v41.m7884c("Glide registry");
        this.f10335b = true;
        try {
            return r43.m6900h((ComponentCallbacks2C0115a) this.f10336c, (ArrayList) this.f10337d);
        } finally {
            this.f10335b = false;
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m6488h() {
        String str;
        int i = ((d10) this.f10336c).f2809b;
        int iM5079t = li2.m5079t(i);
        if (iM5079t == 0 || iM5079t == 1 || iM5079t == 2) {
            return true;
        }
        if (iM5079t == 3 || iM5079t == 4) {
            return false;
        }
        if (i == 1) {
            str = "Set";
        } else if (i == 2) {
            str = "MergeSet";
        } else if (i == 3) {
            str = "Update";
        } else if (i == 4) {
            str = "Argument";
        } else {
            if (i != 5) {
                throw null;
            }
            str = "ArrayArgument";
        }
        iw2.m4262l("Unexpected case for UserDataSource: %s", str);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public void m6489i() {
        if (this.f10335b || ((HashSet) this.f10337d).isEmpty()) {
            return;
        }
        y90 y90Var = (y90) this.f10336c;
        i12 i12Var = (i12) y90Var.f14797d;
        boolean z = false;
        y90Var.f14795b = ((ConnectivityManager) i12Var.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) i12Var.get()).registerDefaultNetworkCallback((C0300e5) y90Var.f14798e);
            z = true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
        }
        this.f10335b = z;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x028c  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:114:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:122:0x0325  */
    /* JADX WARN: Code duplicated, block: B:124:0x0346  */
    /* JADX WARN: Code duplicated, block: B:125:0x034b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0352  */
    /* JADX WARN: Code duplicated, block: B:129:0x0354  */
    /* JADX WARN: Code duplicated, block: B:132:0x035c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0370  */
    /* JADX WARN: Code duplicated, block: B:135:0x039b  */
    /* JADX WARN: Code duplicated, block: B:139:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c4 A[LOOP:12: B:140:0x03c2->B:141:0x03c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202  */
    /* JADX WARN: Code duplicated, block: B:86:0x0206  */
    /* JADX WARN: Code duplicated, block: B:90:0x0213  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:98:0x0254  */
    /* JADX WARN: Code duplicated, block: B:99:0x0259  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v60, types: [if2] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX INFO: renamed from: k */
    public b41 m6490k(o22 o22Var) {
        int i;
        i22 i22Var;
        ap2 ap2Var;
        boolean z;
        ArrayList arrayList;
        int i2;
        ?? SingletonList;
        LinkedHashMap linkedHashMap;
        ArrayList arrayListM2232b;
        int size;
        int i3;
        ?? Values;
        ArrayList arrayList2;
        ArrayList arrayListM2232b2;
        int size2;
        boolean zBooleanValue;
        int i4;
        C0645nj c0645nj;
        ArrayList arrayList3;
        ArrayList arrayListM2232b3;
        int size3;
        boolean zBooleanValue2;
        int i5;
        Object[] objArrM3673b;
        String str;
        Object[] objArrM3673b2;
        String str2;
        Object[] objArrM3673b3;
        int i6;
        int size4;
        int iMax;
        StringBuilder sbM4609f;
        StringBuilder sb;
        int size5;
        int i7;
        int length;
        Object[] objArr;
        int i8;
        int i9;
        int length2;
        int i10;
        byte[] bArrCopyOf;
        C0383ge c0383ge;
        boolean zM5061b;
        C0645nj c0645nj2;
        Pair pairM599a;
        C0383ge c0383ge2;
        boolean zM5061b2;
        C0645nj c0645nj3;
        Pair pairM600b;
        int i11;
        nk0 nk0Var;
        int i12;
        ArrayList arrayListM601c;
        ArrayList arrayList4;
        int size6;
        int i13;
        gx2 gx2Var;
        int iOrdinal;
        ?? r4;
        o22Var.getClass();
        int i14 = 1;
        b41 b41Var = null;
        int i15 = 0;
        if (o22Var instanceof m22) {
            xx0.m8677e(1, "QueryEngine", "Skipping using indexes for pipelines.", new Object[0]);
            return null;
        }
        i22 i22Var2 = ((n22) o22Var).f8147a;
        if (i22Var2.m3960e()) {
            return null;
        }
        ap2 ap2VarM3961f = i22Var2.m3961f();
        hb2 hb2Var = (hb2) this.f10337d;
        List<ap2> listM3679g = hb2Var.m3679g(ap2VarM3961f);
        int i16 = 3;
        for (ap2 ap2Var2 : listM3679g) {
            C0273de c0273deM3677d = hb2Var.m3677d(ap2Var2);
            if (c0273deM3677d == null) {
                i16 = i14;
                break;
            }
            int size7 = c0273deM3677d.f2956c.size();
            HashSet hashSet = new HashSet();
            b41 b41Var2 = b41Var;
            Iterator it = ap2Var2.f918c.iterator();
            int i17 = i15;
            while (it.hasNext()) {
                for (lk0 lk0Var : ((zl0) it.next()).mo5094c()) {
                    nk0 nk0Var2 = lk0Var.f7318c;
                    kk0 kk0Var = lk0Var.f7316a;
                    if (!nk0Var2.equals(nk0.f8512b)) {
                        if (kk0Var.equals(kk0.ARRAY_CONTAINS) || kk0Var.equals(kk0.ARRAY_CONTAINS_ANY)) {
                            i17 = 1;
                        } else {
                            hashSet.add(lk0Var.f7318c);
                        }
                    }
                }
            }
            for (yu1 yu1Var : ap2Var2.f917b) {
                if (!yu1Var.f15131b.equals(nk0.f8512b)) {
                    hashSet.add(yu1Var.f15131b);
                }
            }
            if (size7 < hashSet.size() + i17) {
                i16 = 2;
            }
            b41Var = b41Var2;
            i14 = 1;
            i15 = 0;
        }
        b41 b41Var3 = b41Var;
        long j = -1;
        if (ap2VarM3961f.f921f != -1) {
            i = 1;
            if (listM3679g.size() > 1 && i16 == 3) {
                i16 = 2;
            }
        } else {
            i = 1;
        }
        if (li2.m5061b(i16, i)) {
            return b41Var3;
        }
        hb2 hb2Var2 = (hb2) this.f10337d;
        iw2.m4271v(hb2Var2.f4908h, "IndexManager not started", new Object[0]);
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator it2 = hb2Var2.m3679g(ap2VarM3961f).iterator();
        while (true) {
            if (!it2.hasNext()) {
                int size8 = arrayList7.size();
                int i18 = 0;
                while (i18 < size8) {
                    Object obj = arrayList7.get(i18);
                    int i19 = i18 + 1;
                    Pair pair = (Pair) obj;
                    long j2 = j;
                    ap2 ap2Var3 = (ap2) pair.first;
                    C0273de c0273de = (C0273de) pair.second;
                    ap2Var3.getClass();
                    C0383ge c0383geM2231a = c0273de.m2231a();
                    if (c0383geM2231a == null) {
                        arrayList = arrayList7;
                        i2 = size8;
                    } else {
                        ArrayList arrayListM601c2 = ap2Var3.m601c(c0383geM2231a.f4452a);
                        arrayList = arrayList7;
                        int size9 = arrayListM601c2.size();
                        i2 = size8;
                        int i20 = 0;
                        while (true) {
                            if (i20 < size9) {
                                Object obj2 = arrayListM601c2.get(i20);
                                int i21 = i20 + 1;
                                int i22 = size9;
                                lk0 lk0Var2 = (lk0) obj2;
                                kk0 kk0Var2 = lk0Var2.f7316a;
                                gx2 gx2Var2 = lk0Var2.f7317b;
                                int iOrdinal2 = kk0Var2.ordinal();
                                if (iOrdinal2 == 6) {
                                    SingletonList = Collections.singletonList(gx2Var2);
                                    break;
                                }
                                if (iOrdinal2 == 7) {
                                    SingletonList = gx2Var2.m3547G().mo2206a();
                                    break;
                                }
                                i20 = i21;
                                size9 = i22;
                            }
                        }
                        linkedHashMap = new LinkedHashMap();
                        arrayListM2232b = c0273de.m2232b();
                        size = arrayListM2232b.size();
                        i22 i22Var3 = i22Var2;
                        i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                Values = b41Var3;
                                break;
                            }
                            Object obj3 = arrayListM2232b.get(i3);
                            i11 = i3 + 1;
                            nk0Var = ((C0383ge) obj3).f4452a;
                            i12 = size;
                            arrayListM601c = ap2Var3.m601c(nk0Var);
                            arrayList4 = arrayListM2232b;
                            size6 = arrayListM601c.size();
                            i13 = 0;
                            while (true) {
                                if (i13 < size6) {
                                    Object obj4 = arrayListM601c.get(i13);
                                    int i23 = i13 + 1;
                                    lk0 lk0Var3 = (lk0) obj4;
                                    ArrayList arrayList8 = arrayListM601c;
                                    kk0 kk0Var3 = lk0Var3.f7316a;
                                    gx2Var = lk0Var3.f7317b;
                                    iOrdinal = kk0Var3.ordinal();
                                    int i24 = size6;
                                    if (iOrdinal == 2) {
                                        if (iOrdinal == 3) {
                                            if (iOrdinal != 8) {
                                                linkedHashMap.put(nk0Var, gx2Var);
                                            } else if (iOrdinal != 9) {
                                            }
                                        }
                                        linkedHashMap.put(nk0Var, gx2Var);
                                        Values = linkedHashMap.values();
                                        break;
                                    }
                                    linkedHashMap.put(nk0Var, gx2Var);
                                    arrayListM601c = arrayList8;
                                    i13 = i23;
                                    size6 = i24;
                                } else {
                                    size = i12;
                                    i3 = i11;
                                    arrayListM2232b = arrayList4;
                                }
                            }
                        }
                        arrayList2 = new ArrayList();
                        arrayListM2232b2 = c0273de.m2232b();
                        size2 = arrayListM2232b2.size();
                        zBooleanValue = true;
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj5 = arrayListM2232b2.get(i4);
                            int i25 = i4 + 1;
                            ArrayList arrayList9 = arrayListM2232b2;
                            c0383ge2 = (C0383ge) obj5;
                            int i26 = size2;
                            zM5061b2 = li2.m5061b(c0383ge2.f4453b, 1);
                            c0645nj3 = ap2Var3.f922g;
                            if (zM5061b2) {
                                pairM600b = ap2Var3.m599a(c0383ge2, c0645nj3);
                            } else {
                                pairM600b = ap2Var3.m600b(c0383ge2, c0645nj3);
                            }
                            arrayList2.add((gx2) pairM600b.first);
                            zBooleanValue &= ((Boolean) pairM600b.second).booleanValue();
                            size2 = i26;
                            arrayListM2232b2 = arrayList9;
                            i4 = i25;
                        }
                        c0645nj = new C0645nj(arrayList2, zBooleanValue);
                        arrayList3 = new ArrayList();
                        arrayListM2232b3 = c0273de.m2232b();
                        size3 = arrayListM2232b3.size();
                        ap2 ap2Var4 = ap2VarM3961f;
                        zBooleanValue2 = true;
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj6 = arrayListM2232b3.get(i5);
                            int i27 = i5 + 1;
                            ArrayList arrayList10 = arrayListM2232b3;
                            c0383ge = (C0383ge) obj6;
                            int i28 = size3;
                            zM5061b = li2.m5061b(c0383ge.f4453b, 1);
                            c0645nj2 = ap2Var3.f923h;
                            if (zM5061b) {
                                pairM599a = ap2Var3.m600b(c0383ge, c0645nj2);
                            } else {
                                pairM599a = ap2Var3.m599a(c0383ge, c0645nj2);
                            }
                            arrayList3.add((gx2) pairM599a.first);
                            zBooleanValue2 &= ((Boolean) pairM599a.second).booleanValue();
                            size3 = i28;
                            arrayListM2232b3 = arrayList10;
                            i5 = i27;
                        }
                        xx0.m8677e(1, "hb2", "Using index '%s' to execute '%s' (Arrays: %s, Lower bound: %s, Upper bound: %s)", c0273de, ap2Var3, SingletonList, c0645nj, new C0645nj(arrayList3, zBooleanValue2));
                        objArrM3673b = hb2.m3673b(c0273de, ap2Var3, c0645nj.f8494b);
                        if (c0645nj.f8493a) {
                            str = ">=";
                        } else {
                            str = ">";
                        }
                        objArrM3673b2 = hb2.m3673b(c0273de, ap2Var3, arrayList3);
                        if (zBooleanValue2) {
                            str2 = "<=";
                        } else {
                            str2 = "<";
                        }
                        objArrM3673b3 = hb2.m3673b(c0273de, ap2Var3, Values);
                        i6 = c0273de.f2954a;
                        if (SingletonList != 0) {
                            size4 = SingletonList.size();
                        } else {
                            size4 = 1;
                        }
                        iMax = Math.max(objArrM3673b.length, objArrM3673b2.length) * size4;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SELECT document_key, directional_value FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value ");
                        sb2.append(str);
                        sb2.append(" ? AND directional_value ");
                        sb2.append(str2);
                        sb2.append(" ? ");
                        sbM4609f = jw2.m4609f(sb2, iMax, " UNION ");
                        sb = sbM4609f;
                        if (objArrM3673b3 != null) {
                            StringBuilder sb3 = new StringBuilder("SELECT document_key, directional_value FROM (");
                            sb3.append((CharSequence) sbM4609f);
                            sb3.append(") WHERE directional_value NOT IN (");
                            sb3.append((CharSequence) jw2.m4609f("?", objArrM3673b3.length, ", "));
                            sb3.append(")");
                            sb = sb3;
                        }
                        if (SingletonList != 0) {
                            size5 = SingletonList.size();
                        } else {
                            size5 = 1;
                        }
                        i7 = iMax / size5;
                        int i29 = iMax * 5;
                        if (objArrM3673b3 != null) {
                            length = objArrM3673b3.length;
                        } else {
                            length = 0;
                        }
                        objArr = new Object[i29 + length];
                        i8 = 0;
                        i9 = 0;
                        while (i8 < iMax) {
                            objArr[i9] = Integer.valueOf(i6);
                            int i30 = i9 + 2;
                            Object[] objArr2 = objArrM3673b2;
                            objArr[i9 + 1] = hb2Var2.f4903c;
                            int i31 = i9 + 3;
                            if (SingletonList != 0) {
                                gx2 gx2Var3 = (gx2) SingletonList.get(i8 / i7);
                                h51 h51Var = new h51();
                                f40 f40VarM3613a = h51Var.m3613a(1);
                                AbstractC0694on.m6249q(gx2Var3, f40VarM3613a);
                                f40VarM3613a.mo2962E();
                                ug1 ug1Var = h51Var.f4838a;
                                bArrCopyOf = Arrays.copyOf((byte[]) ug1Var.f12786c, ug1Var.f12785b);
                            } else {
                                bArrCopyOf = hb2.f4900k;
                            }
                            objArr[i30] = bArrCopyOf;
                            int i32 = i9 + 4;
                            int i33 = i8 % i7;
                            objArr[i31] = objArrM3673b[i33];
                            i9 += 5;
                            objArr[i32] = objArr2[i33];
                            i8++;
                            objArrM3673b2 = objArr2;
                            objArrM3673b = objArrM3673b;
                            sb = sb;
                        }
                        StringBuilder sb4 = sb;
                        if (objArrM3673b3 != null) {
                            length2 = objArrM3673b3.length;
                            i10 = 0;
                            while (i10 < length2) {
                                objArr[i9] = objArrM3673b3[i10];
                                i10++;
                                i9++;
                            }
                        }
                        ArrayList arrayList11 = new ArrayList();
                        arrayList11.add(sb4.toString());
                        arrayList11.addAll(Arrays.asList(objArr));
                        Object[] array = arrayList11.toArray();
                        arrayList5.add(String.valueOf(array[0]));
                        arrayList6.addAll(Arrays.asList(array).subList(1, array.length));
                        j = j2;
                        arrayList7 = arrayList;
                        size8 = i2;
                        i18 = i19;
                        i22Var2 = i22Var3;
                        ap2VarM3961f = ap2Var4;
                    }
                    SingletonList = b41Var3;
                    linkedHashMap = new LinkedHashMap();
                    arrayListM2232b = c0273de.m2232b();
                    size = arrayListM2232b.size();
                    i22 i22Var4 = i22Var2;
                    i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            Values = b41Var3;
                            break;
                        }
                        Object obj7 = arrayListM2232b.get(i3);
                        i11 = i3 + 1;
                        nk0Var = ((C0383ge) obj7).f4452a;
                        i12 = size;
                        arrayListM601c = ap2Var3.m601c(nk0Var);
                        arrayList4 = arrayListM2232b;
                        size6 = arrayListM601c.size();
                        i13 = 0;
                        while (true) {
                            if (i13 < size6) {
                                Object obj8 = arrayListM601c.get(i13);
                                int i210 = i13 + 1;
                                lk0 lk0Var4 = (lk0) obj8;
                                ArrayList arrayList12 = arrayListM601c;
                                kk0 kk0Var4 = lk0Var4.f7316a;
                                gx2Var = lk0Var4.f7317b;
                                iOrdinal = kk0Var4.ordinal();
                                int i211 = size6;
                                if (iOrdinal == 2) {
                                    if (iOrdinal == 3) {
                                        if (iOrdinal != 8) {
                                            linkedHashMap.put(nk0Var, gx2Var);
                                        } else if (iOrdinal != 9) {
                                        }
                                    }
                                    linkedHashMap.put(nk0Var, gx2Var);
                                    Values = linkedHashMap.values();
                                    break;
                                }
                                linkedHashMap.put(nk0Var, gx2Var);
                                arrayListM601c = arrayList12;
                                i13 = i210;
                                size6 = i211;
                            } else {
                                size = i12;
                                i3 = i11;
                                arrayListM2232b = arrayList4;
                            }
                        }
                    }
                    arrayList2 = new ArrayList();
                    arrayListM2232b2 = c0273de.m2232b();
                    size2 = arrayListM2232b2.size();
                    zBooleanValue = true;
                    i4 = 0;
                    while (i4 < size2) {
                        Object obj9 = arrayListM2232b2.get(i4);
                        int i212 = i4 + 1;
                        ArrayList arrayList13 = arrayListM2232b2;
                        c0383ge2 = (C0383ge) obj9;
                        int i213 = size2;
                        zM5061b2 = li2.m5061b(c0383ge2.f4453b, 1);
                        c0645nj3 = ap2Var3.f922g;
                        if (zM5061b2) {
                            pairM600b = ap2Var3.m599a(c0383ge2, c0645nj3);
                        } else {
                            pairM600b = ap2Var3.m600b(c0383ge2, c0645nj3);
                        }
                        arrayList2.add((gx2) pairM600b.first);
                        zBooleanValue &= ((Boolean) pairM600b.second).booleanValue();
                        size2 = i213;
                        arrayListM2232b2 = arrayList13;
                        i4 = i212;
                    }
                    c0645nj = new C0645nj(arrayList2, zBooleanValue);
                    arrayList3 = new ArrayList();
                    arrayListM2232b3 = c0273de.m2232b();
                    size3 = arrayListM2232b3.size();
                    ap2 ap2Var5 = ap2VarM3961f;
                    zBooleanValue2 = true;
                    i5 = 0;
                    while (i5 < size3) {
                        Object obj10 = arrayListM2232b3.get(i5);
                        int i214 = i5 + 1;
                        ArrayList arrayList14 = arrayListM2232b3;
                        c0383ge = (C0383ge) obj10;
                        int i215 = size3;
                        zM5061b = li2.m5061b(c0383ge.f4453b, 1);
                        c0645nj2 = ap2Var3.f923h;
                        if (zM5061b) {
                            pairM599a = ap2Var3.m600b(c0383ge, c0645nj2);
                        } else {
                            pairM599a = ap2Var3.m599a(c0383ge, c0645nj2);
                        }
                        arrayList3.add((gx2) pairM599a.first);
                        zBooleanValue2 &= ((Boolean) pairM599a.second).booleanValue();
                        size3 = i215;
                        arrayListM2232b3 = arrayList14;
                        i5 = i214;
                    }
                    xx0.m8677e(1, "hb2", "Using index '%s' to execute '%s' (Arrays: %s, Lower bound: %s, Upper bound: %s)", c0273de, ap2Var3, SingletonList, c0645nj, new C0645nj(arrayList3, zBooleanValue2));
                    objArrM3673b = hb2.m3673b(c0273de, ap2Var3, c0645nj.f8494b);
                    if (c0645nj.f8493a) {
                        str = ">=";
                    } else {
                        str = ">";
                    }
                    objArrM3673b2 = hb2.m3673b(c0273de, ap2Var3, arrayList3);
                    if (zBooleanValue2) {
                        str2 = "<=";
                    } else {
                        str2 = "<";
                    }
                    objArrM3673b3 = hb2.m3673b(c0273de, ap2Var3, Values);
                    i6 = c0273de.f2954a;
                    if (SingletonList != 0) {
                        size4 = SingletonList.size();
                    } else {
                        size4 = 1;
                    }
                    iMax = Math.max(objArrM3673b.length, objArrM3673b2.length) * size4;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("SELECT document_key, directional_value FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value ");
                    sb5.append(str);
                    sb5.append(" ? AND directional_value ");
                    sb5.append(str2);
                    sb5.append(" ? ");
                    sbM4609f = jw2.m4609f(sb5, iMax, " UNION ");
                    sb = sbM4609f;
                    if (objArrM3673b3 != null) {
                        StringBuilder sb6 = new StringBuilder("SELECT document_key, directional_value FROM (");
                        sb6.append((CharSequence) sbM4609f);
                        sb6.append(") WHERE directional_value NOT IN (");
                        sb6.append((CharSequence) jw2.m4609f("?", objArrM3673b3.length, ", "));
                        sb6.append(")");
                        sb = sb6;
                    }
                    if (SingletonList != 0) {
                        size5 = SingletonList.size();
                    } else {
                        size5 = 1;
                    }
                    i7 = iMax / size5;
                    int i216 = iMax * 5;
                    if (objArrM3673b3 != null) {
                        length = objArrM3673b3.length;
                    } else {
                        length = 0;
                    }
                    objArr = new Object[i216 + length];
                    i8 = 0;
                    i9 = 0;
                    while (i8 < iMax) {
                        objArr[i9] = Integer.valueOf(i6);
                        int i34 = i9 + 2;
                        Object[] objArr3 = objArrM3673b2;
                        objArr[i9 + 1] = hb2Var2.f4903c;
                        int i35 = i9 + 3;
                        if (SingletonList != 0) {
                            gx2 gx2Var4 = (gx2) SingletonList.get(i8 / i7);
                            h51 h51Var2 = new h51();
                            f40 f40VarM3613a2 = h51Var2.m3613a(1);
                            AbstractC0694on.m6249q(gx2Var4, f40VarM3613a2);
                            f40VarM3613a2.mo2962E();
                            ug1 ug1Var2 = h51Var2.f4838a;
                            bArrCopyOf = Arrays.copyOf((byte[]) ug1Var2.f12786c, ug1Var2.f12785b);
                        } else {
                            bArrCopyOf = hb2.f4900k;
                        }
                        objArr[i34] = bArrCopyOf;
                        int i36 = i9 + 4;
                        int i37 = i8 % i7;
                        objArr[i35] = objArrM3673b[i37];
                        i9 += 5;
                        objArr[i36] = objArr3[i37];
                        i8++;
                        objArrM3673b2 = objArr3;
                        objArrM3673b = objArrM3673b;
                        sb = sb;
                    }
                    StringBuilder sb7 = sb;
                    if (objArrM3673b3 != null) {
                        length2 = objArrM3673b3.length;
                        i10 = 0;
                        while (i10 < length2) {
                            objArr[i9] = objArrM3673b3[i10];
                            i10++;
                            i9++;
                        }
                    }
                    ArrayList arrayList15 = new ArrayList();
                    arrayList15.add(sb7.toString());
                    arrayList15.addAll(Arrays.asList(objArr));
                    Object[] array2 = arrayList15.toArray();
                    arrayList5.add(String.valueOf(array2[0]));
                    arrayList6.addAll(Arrays.asList(array2).subList(1, array2.length));
                    j = j2;
                    arrayList7 = arrayList;
                    size8 = i2;
                    i18 = i19;
                    i22Var2 = i22Var4;
                    ap2VarM3961f = ap2Var5;
                }
                i22Var = i22Var2;
                long j3 = j;
                StringBuilder sb8 = new StringBuilder();
                sb8.append(TextUtils.join(" UNION ", arrayList5));
                sb8.append("ORDER BY directional_value, document_key ");
                ap2Var = ap2VarM3961f;
                List list = ap2Var.f917b;
                long j4 = ap2Var.f921f;
                sb8.append(li2.m5061b(((yu1) list.get(list.size() - 1)).f15130a, 1) ? "asc " : "desc ");
                String strM3742g = hl0.m3742g("SELECT DISTINCT document_key FROM (", sb8.toString(), ")");
                if (j4 != j3) {
                    strM3742g = strM3742g + " LIMIT " + j4;
                }
                iw2.m4271v(arrayList6.size() < 1000, "Cannot perform query with more than 999 bind elements", new Object[0]);
                s31 s31VarM5840g = hb2Var2.f4901a.m5840g(strM3742g);
                s31VarM5840g.m7203m(arrayList6.toArray());
                ArrayList arrayList16 = new ArrayList();
                Cursor cursorM7194V = s31VarM5840g.m7194V();
                while (cursorM7194V.moveToNext()) {
                    try {
                        arrayList16.add(new jb0(v82.m7942z(cursorM7194V.getString(0))));
                    } catch (Throwable th) {
                        if (cursorM7194V == null) {
                            throw th;
                        }
                        try {
                            cursorM7194V.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                cursorM7194V.close();
                z = true;
                xx0.m8677e(1, "hb2", "Index scan returned %s documents", Integer.valueOf(arrayList16.size()));
                r4 = arrayList16;
                break;
            }
            ap2 ap2Var6 = (ap2) it2.next();
            C0273de c0273deM3677d2 = hb2Var2.m3677d(ap2Var6);
            if (c0273deM3677d2 == null) {
                i22Var = i22Var2;
                ap2Var = ap2VarM3961f;
                r4 = b41Var3;
                z = true;
                break;
            }
            arrayList7.add(Pair.create(ap2Var6, c0273deM3677d2));
        }
        iw2.m4271v(r4 != 0 ? z : false, "index manager must return results for partial and full indexes.", new Object[0]);
        b41 b41VarM4035H = ((if2) this.f10336c).m4035H(r4);
        hb2 hb2Var3 = (hb2) this.f10337d;
        hb2Var3.getClass();
        ArrayList arrayList17 = new ArrayList();
        Iterator it3 = hb2Var3.m3679g(ap2Var).iterator();
        while (it3.hasNext()) {
            C0273de c0273deM3677d3 = hb2Var3.m3677d((ap2) it3.next());
            if (c0273deM3677d3 != null) {
                arrayList17.add(c0273deM3677d3);
            }
        }
        C0309ee c0309eeM3674f = hb2.m3674f(arrayList17);
        d41 d41VarM6482d = m6482d(o22Var, b41VarM4035H);
        if (!m6484j(o22Var, r4.size(), d41VarM6482d, c0309eeM3674f.f3468a)) {
            return m6485c(d41VarM6482d, o22Var, c0309eeM3674f);
        }
        i22 i22Var5 = i22Var;
        v82 v82Var = i22Var5.f5344e;
        List list2 = i22Var5.f5343d;
        List list3 = Collections.EMPTY_LIST;
        return m6490k(new n22(new i22(v82Var, list2)));
    }

    /* JADX INFO: renamed from: l */
    public void m6491l(ScheduledFuture scheduledFuture) {
        boolean z;
        synchronized (this.f10336c) {
            try {
                z = this.f10335b;
                if (!z) {
                    this.f10337d = scheduledFuture;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            scheduledFuture.cancel(false);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m6492m(boolean z) {
        w71 w71Var = (w71) this.f10337d;
        w71Var.f13746m.execute(new r71(0, w71Var, (t71) this.f10336c, z));
    }

    /* JADX INFO: renamed from: n */
    public void m6493n(ak2 ak2Var, r90 r90Var) {
        w71 w71Var = (w71) this.f10337d;
        w71Var.f13743j.mo6260k(2, "{0} SHUTDOWN with {1}", ((t71) this.f10336c).mo3090c(), w71.m8151i(ak2Var));
        this.f10335b = true;
        w71Var.f13746m.execute(new RunnableC0624mz(this, r90Var, ak2Var, 4, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public void m6494o() {
        wx0.m8393q("transportShutdown() must be called before transportTerminated().", this.f10335b);
        w71 w71Var = (w71) this.f10337d;
        AbstractC0694on abstractC0694on = w71Var.f13743j;
        t71 t71Var = (t71) this.f10336c;
        abstractC0694on.mo6260k(2, "{0} Terminated", t71Var.mo3090c());
        fo2 fo2Var = w71Var.f13746m;
        fo2Var.execute(new r71(0, w71Var, t71Var, 0 == true ? 1 : 0));
        Iterator it = w71Var.f13745l.iterator();
        if (!it.hasNext()) {
            fo2Var.execute(new u71(this, 1));
        } else if (it.next() != null) {
            qm0.m6792b();
        } else {
            t71Var.getAttributes();
            throw null;
        }
    }

    public String toString() {
        switch (this.f10334a) {
            case 4:
                return super.toString() + "{numRequests=" + ((Set) this.f10336c).size() + ", isPaused=" + this.f10335b + "}";
            default:
                return super.toString();
        }
    }

    public ph2(Context context) {
        this.f10334a = 0;
        this.f10337d = new HashSet();
        this.f10336c = new y90(new i12(new o90(context, 2)), new oh2(this));
    }

    public ph2(ComponentCallbacks2C0115a componentCallbacks2C0115a, ArrayList arrayList, gf2 gf2Var) {
        this.f10334a = 3;
        this.f10336c = componentCallbacks2C0115a;
        this.f10337d = arrayList;
    }

    public ph2(d10 d10Var, nk0 nk0Var, boolean z) {
        this.f10334a = 6;
        this.f10336c = d10Var;
        this.f10337d = nk0Var;
        this.f10335b = z;
    }

    public ph2(w71 w71Var, t71 t71Var) {
        this.f10334a = 1;
        this.f10337d = w71Var;
        this.f10335b = false;
        this.f10336c = t71Var;
    }

    public ph2(Object obj) {
        this.f10334a = 5;
        this.f10336c = obj;
    }
}
