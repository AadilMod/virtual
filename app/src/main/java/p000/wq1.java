package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wq1 extends cy0 {

    /* JADX INFO: renamed from: A */
    public final rq1 f14018A;

    public wq1(rq1 rq1Var) {
        rq1Var.getClass();
        this.f14018A = rq1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wq1.class == obj.getClass() && mb1.m5298b(this.f14018A, ((wq1) obj).f14018A);
    }

    public final int hashCode() {
        return this.f14018A.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.f14018A + ", direction=-1)";
    }
}
