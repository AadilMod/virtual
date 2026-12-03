package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zv2 {

    /* JADX INFO: renamed from: a */
    public final long f15751a;

    /* JADX INFO: renamed from: b */
    public final iw1 f15752b;

    /* JADX INFO: renamed from: c */
    public final rr1 f15753c;

    /* JADX INFO: renamed from: d */
    public final C0363fv f15754d;

    public zv2(long j, iw1 iw1Var, rr1 rr1Var) {
        this.f15751a = j;
        this.f15752b = iw1Var;
        this.f15753c = rr1Var;
        this.f15754d = null;
    }

    /* JADX INFO: renamed from: a */
    public final C0363fv m9276a() {
        C0363fv c0363fv = this.f15754d;
        if (c0363fv != null) {
            return c0363fv;
        }
        pt1.m6581o("Can't access merge when write is an overwrite!");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final rr1 m9277b() {
        rr1 rr1Var = this.f15753c;
        if (rr1Var != null) {
            return rr1Var;
        }
        pt1.m6581o("Can't access overwrite when write is a merge!");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9278c() {
        return this.f15753c != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zv2.class != obj.getClass()) {
            return false;
        }
        zv2 zv2Var = (zv2) obj;
        if (this.f15751a != zv2Var.f15751a || !this.f15752b.equals(zv2Var.f15752b)) {
            return false;
        }
        rr1 rr1Var = zv2Var.f15753c;
        rr1 rr1Var2 = this.f15753c;
        if (rr1Var2 != null) {
            if (!rr1Var2.equals(rr1Var)) {
                return false;
            }
        } else if (rr1Var != null) {
            return false;
        }
        C0363fv c0363fv = zv2Var.f15754d;
        C0363fv c0363fv2 = this.f15754d;
        if (c0363fv2 != null) {
            return c0363fv2.equals(c0363fv);
        }
        return c0363fv == null;
    }

    public final int hashCode() {
        int iHashCode = (this.f15752b.hashCode() + ((Boolean.TRUE.hashCode() + (Long.valueOf(this.f15751a).hashCode() * 31)) * 31)) * 31;
        rr1 rr1Var = this.f15753c;
        int iHashCode2 = (iHashCode + (rr1Var != null ? rr1Var.hashCode() : 0)) * 31;
        C0363fv c0363fv = this.f15754d;
        return iHashCode2 + (c0363fv != null ? c0363fv.hashCode() : 0);
    }

    public final String toString() {
        return "UserWriteRecord{id=" + this.f15751a + " path=" + this.f15752b + " visible=true overwrite=" + this.f15753c + " merge=" + this.f15754d + "}";
    }

    public zv2(long j, iw1 iw1Var, C0363fv c0363fv) {
        this.f15751a = j;
        this.f15752b = iw1Var;
        this.f15753c = null;
        this.f15754d = c0363fv;
    }
}
