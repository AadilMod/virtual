package p000;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p22 {

    /* JADX INFO: renamed from: f */
    public static final p22 f10092f = new p22();

    /* JADX INFO: renamed from: a */
    public final rr1 f10093a = null;

    /* JADX INFO: renamed from: b */
    public final C1067yo f10094b = null;

    /* JADX INFO: renamed from: c */
    public final rr1 f10095c = null;

    /* JADX INFO: renamed from: d */
    public final C1067yo f10096d = null;

    /* JADX INFO: renamed from: e */
    public final e51 f10097e = qz1.f11298a;

    /* JADX INFO: renamed from: a */
    public final HashMap m6392a() {
        HashMap map = new HashMap();
        if (m6393b()) {
            map.put("sp", this.f10093a.getValue());
            C1067yo c1067yo = this.f10094b;
            if (c1067yo != null) {
                map.put("sn", c1067yo.f15063a);
            }
        }
        rr1 rr1Var = this.f10095c;
        if (rr1Var != null) {
            map.put("ep", rr1Var.getValue());
            C1067yo c1067yo2 = this.f10096d;
            if (c1067yo2 != null) {
                map.put("en", c1067yo2.f15063a);
            }
        }
        qz1 qz1Var = qz1.f11298a;
        e51 e51Var = this.f10097e;
        if (!e51Var.equals(qz1Var)) {
            map.put("i", e51Var.mo2589a());
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6393b() {
        return this.f10093a != null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6394c() {
        return m6393b();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6395d() {
        return !m6393b() && this.f10095c == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p22.class != obj.getClass()) {
            return false;
        }
        p22 p22Var = (p22) obj;
        if (!this.f10097e.equals(p22Var.f10097e)) {
            return false;
        }
        C1067yo c1067yo = p22Var.f10096d;
        C1067yo c1067yo2 = this.f10096d;
        if (c1067yo2 != null) {
            if (!c1067yo2.equals(c1067yo)) {
                return false;
            }
        } else if (c1067yo != null) {
            return false;
        }
        rr1 rr1Var = p22Var.f10095c;
        rr1 rr1Var2 = this.f10095c;
        if (rr1Var2 != null) {
            if (!rr1Var2.equals(rr1Var)) {
                return false;
            }
        } else if (rr1Var != null) {
            return false;
        }
        C1067yo c1067yo3 = p22Var.f10094b;
        C1067yo c1067yo4 = this.f10094b;
        if (c1067yo4 != null) {
            if (!c1067yo4.equals(c1067yo3)) {
                return false;
            }
        } else if (c1067yo3 != null) {
            return false;
        }
        rr1 rr1Var3 = p22Var.f10093a;
        rr1 rr1Var4 = this.f10093a;
        if (rr1Var4 != null) {
            if (!rr1Var4.equals(rr1Var3)) {
                return false;
            }
        } else if (rr1Var3 != null) {
            return false;
        }
        return m6394c() == p22Var.m6394c();
    }

    public final int hashCode() {
        int i = ((0 * 31) + (m6394c() ? 1231 : 1237)) * 31;
        rr1 rr1Var = this.f10093a;
        int iHashCode = (i + (rr1Var != null ? rr1Var.hashCode() : 0)) * 31;
        C1067yo c1067yo = this.f10094b;
        int iHashCode2 = (iHashCode + (c1067yo != null ? c1067yo.f15063a.hashCode() : 0)) * 31;
        rr1 rr1Var2 = this.f10095c;
        int iHashCode3 = (iHashCode2 + (rr1Var2 != null ? rr1Var2.hashCode() : 0)) * 31;
        C1067yo c1067yo2 = this.f10096d;
        return this.f10097e.hashCode() + ((iHashCode3 + (c1067yo2 != null ? c1067yo2.f15063a.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return m6392a().toString();
    }
}
