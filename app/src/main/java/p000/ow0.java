package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ow0 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final double f10007a;

    /* JADX INFO: renamed from: b */
    public final double f10008b;

    public ow0(double d, double d2) {
        if (Double.isNaN(d) || d < -90.0d || d > 90.0d) {
            pt1.m6581o("Latitude must be in the range of [-90, 90]");
            throw null;
        }
        if (Double.isNaN(d2) || d2 < -180.0d || d2 > 180.0d) {
            pt1.m6581o("Longitude must be in the range of [-180, 180]");
            throw null;
        }
        this.f10007a = d;
        this.f10008b = d2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ow0 ow0Var = (ow0) obj;
        int iM5307k = mb1.m5307k(this.f10007a, ow0Var.f10007a);
        return iM5307k == 0 ? mb1.m5307k(this.f10008b, ow0Var.f10008b) : iM5307k;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ow0)) {
            return false;
        }
        ow0 ow0Var = (ow0) obj;
        return this.f10007a == ow0Var.f10007a && this.f10008b == ow0Var.f10008b;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f10007a);
        int i = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f10008b);
        return (i * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final String toString() {
        return "GeoPoint { latitude=" + this.f10007a + ", longitude=" + this.f10008b + " }";
    }
}
