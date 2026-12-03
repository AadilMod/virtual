package p000;

/* JADX INFO: loaded from: classes.dex */
public final class rq1 {

    /* JADX INFO: renamed from: a */
    public final int f11640a;

    /* JADX INFO: renamed from: b */
    public final float f11641b;

    /* JADX INFO: renamed from: c */
    public final float f11642c;

    /* JADX INFO: renamed from: d */
    public final float f11643d;

    /* JADX INFO: renamed from: e */
    public final long f11644e;

    public rq1(int i, float f, float f2, float f3, long j) {
        this.f11640a = i;
        this.f11641b = f;
        this.f11642c = f2;
        this.f11643d = f3;
        this.f11644e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rq1.class == obj.getClass()) {
            rq1 rq1Var = (rq1) obj;
            return this.f11642c == rq1Var.f11642c && this.f11643d == rq1Var.f11643d && this.f11641b == rq1Var.f11641b && this.f11640a == rq1Var.f11640a && this.f11644e == rq1Var.f11644e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11644e) + ((Integer.hashCode(this.f11640a) + ((Float.hashCode(this.f11641b) + ((Float.hashCode(this.f11643d) + (Float.hashCode(this.f11642c) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.f11642c + ", touchY=" + this.f11643d + ", progress=" + this.f11641b + ", swipeEdge=" + this.f11640a + ", frameTimeMillis=" + this.f11644e + ')';
    }
}
