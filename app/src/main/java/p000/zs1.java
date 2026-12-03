package p000;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zs1 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final Object f15720a;

    /* JADX INFO: renamed from: b */
    public volatile gx2 f15721b;

    /* JADX INFO: renamed from: c */
    public gx2 f15722c;

    /* JADX INFO: renamed from: d */
    public final HashMap f15723d;

    public zs1(gx2 gx2Var) {
        this.f15720a = new Object();
        this.f15723d = new HashMap();
        iw2.m4271v(gx2Var.m3563X(), "ObjectValues should be backed by a MapValue", new Object[0]);
        iw2.m4271v(!cy0.m2095z(gx2Var), "ServerTimestamps should not be used as an ObjectValue", new Object[0]);
        this.f15721b = gx2Var;
    }

    /* JADX INFO: renamed from: a */
    public static ri1 m9250a(gx2 gx2Var, nk0 nk0Var, Map map) {
        gx2 gx2VarM9252d = m9252d(nk0Var, gx2Var);
        rx2 rx2Var = rx2.f11715a;
        pi1 pi1VarM7002z = (gx2VarM9252d == null || !gx2VarM9252d.m3563X()) ? ri1.m7002z() : (pi1) gx2VarM9252d.m3555P().m4891s();
        boolean z = false;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                ri1 ri1VarM9250a = m9250a(gx2Var, (nk0) nk0Var.m7279d(str), (Map) value);
                if (ri1VarM9250a != null) {
                    fx2 fx2VarM3539b0 = gx2.m3539b0();
                    fx2VarM3539b0.m3194l(ri1VarM9250a);
                    pi1VarM7002z.m6495h((gx2) fx2VarM3539b0.m3525b(), str);
                    z = true;
                }
            } else {
                if (value instanceof gx2) {
                    pi1VarM7002z.m6495h((gx2) value, str);
                } else {
                    pi1VarM7002z.getClass();
                    Objects.requireNonNull(str);
                    if (((ri1) pi1VarM7002z.f4710b).m7004w().containsKey(str)) {
                        iw2.m4271v(value == null, "Expected entry to be a Map, a Value or null", new Object[0]);
                        pi1VarM7002z.m3527d();
                        ri1.m7000t((ri1) pi1VarM7002z.f4710b).remove(str);
                    }
                }
                z = true;
            }
        }
        if (z) {
            return (ri1) pi1VarM7002z.m3525b();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static mk0 m9251c(ri1 ri1Var) {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : ri1Var.m7004w().entrySet()) {
            nk0 nk0Var = new nk0(Collections.singletonList((String) entry.getKey()));
            gx2 gx2Var = (gx2) entry.getValue();
            rx2 rx2Var = rx2.f11715a;
            if (gx2Var == null || !gx2Var.m3563X()) {
                hashSet.add(nk0Var);
            } else {
                Set set = m9251c(((gx2) entry.getValue()).m3555P()).f7889a;
                if (set.isEmpty()) {
                    hashSet.add(nk0Var);
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        hashSet.add((nk0) nk0Var.m7278a((nk0) it.next()));
                    }
                }
            }
        }
        return new mk0(hashSet);
    }

    /* JADX INFO: renamed from: d */
    public static gx2 m9252d(nk0 nk0Var, gx2 gx2Var) {
        if (nk0Var.isEmpty()) {
            return gx2Var;
        }
        for (int i = 0; i < nk0Var.f11958a.size() - 1; i++) {
            gx2Var = gx2Var.m3555P().m7005x(nk0Var.m7282v(i));
            rx2 rx2Var = rx2.f11715a;
            if (gx2Var == null || !gx2Var.m3563X()) {
                return null;
            }
        }
        return gx2Var.m3555P().m7005x(nk0Var.m7281u());
    }

    /* JADX INFO: renamed from: i */
    public static void m9253i(HashMap map, nk0 nk0Var, gx2 gx2Var) {
        Map map2;
        Map map3;
        int i = 0;
        Map map4 = map;
        while (i < nk0Var.f11958a.size() - 1) {
            String strM7282v = nk0Var.m7282v(i);
            Object obj = map4.get(strM7282v);
            if (obj instanceof Map) {
                map2 = (Map) obj;
            } else {
                if (obj instanceof gx2) {
                    gx2 gx2Var2 = (gx2) obj;
                    if (gx2Var2.m3563X()) {
                        HashMap map5 = new HashMap(gx2Var2.m3555P().m7004w());
                        map4.put(strM7282v, map5);
                        map3 = map5;
                    }
                    i++;
                    map4 = map3;
                }
                map2 = new HashMap();
                map4.put(strM7282v, map2);
            }
            map3 = map2;
            i++;
            map4 = map3;
        }
        map4.put(nk0Var.m7281u(), gx2Var);
    }

    /* JADX INFO: renamed from: b */
    public final gx2 m9254b() {
        gx2 gx2Var;
        gx2 gx2Var2 = this.f15721b;
        if (gx2Var2 != null) {
            return gx2Var2;
        }
        synchronized (this.f15720a) {
            try {
                gx2Var = this.f15721b;
                if (gx2Var == null) {
                    boolean zIsEmpty = this.f15723d.isEmpty();
                    gx2 gx2Var3 = this.f15722c;
                    if (zIsEmpty) {
                        gx2Var = gx2Var3;
                    } else {
                        ri1 ri1VarM9250a = m9250a(gx2Var3, nk0.f8515e, this.f15723d);
                        if (ri1VarM9250a == null) {
                            gx2Var = this.f15722c;
                        } else {
                            fx2 fx2VarM3539b0 = gx2.m3539b0();
                            fx2VarM3539b0.m3194l(ri1VarM9250a);
                            gx2Var = (gx2) fx2VarM3539b0.m3525b();
                        }
                    }
                    this.f15721b = gx2Var;
                    this.f15722c = null;
                    this.f15723d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gx2Var;
    }

    public final Object clone() {
        return new zs1(m9254b());
    }

    /* JADX INFO: renamed from: e */
    public final gx2 m9255e(nk0 nk0Var) {
        return m9252d(nk0Var, m9254b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zs1) {
            return rx2.m7132r(m9254b(), ((zs1) obj).m9254b());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m9256f(nk0 nk0Var, gx2 gx2Var) {
        iw2.m4271v(!nk0Var.isEmpty(), "Cannot set field for empty path on ObjectValue", new Object[0]);
        m9258h(nk0Var, gx2Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m9257g(HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            nk0 nk0Var = (nk0) entry.getKey();
            if (entry.getValue() == null) {
                iw2.m4271v(!nk0Var.isEmpty(), "Cannot delete field for empty path on ObjectValue", new Object[0]);
                m9258h(nk0Var, null);
            } else {
                m9256f(nk0Var, (gx2) entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m9258h(nk0 nk0Var, gx2 gx2Var) {
        synchronized (this.f15720a) {
            try {
                if (this.f15721b != null) {
                    this.f15722c = this.f15721b;
                    this.f15721b = null;
                }
                m9253i(this.f15723d, nk0Var, gx2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int hashCode() {
        return m9254b().hashCode();
    }

    public final String toString() {
        return "ObjectValue{internalValue=" + rx2.m7115a(m9254b()) + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zs1() {
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3194l(ri1.m7001u());
        this((gx2) fx2VarM3539b0.m3525b());
    }
}
