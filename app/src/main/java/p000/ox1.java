package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ox1 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final lg0 f10015a;

    /* JADX INFO: renamed from: b */
    public final double f10016b;

    public ox1(lg0 lg0Var, double d) {
        this.f10015a = lg0Var;
        this.f10016b = d;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Double.compare(this.f10016b, ((ox1) obj).f10016b);
    }
}
