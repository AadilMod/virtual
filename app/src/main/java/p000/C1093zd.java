package p000;

/* JADX INFO: renamed from: zd */
/* JADX INFO: loaded from: classes.dex */
public final class C1093zd {

    /* JADX INFO: renamed from: f */
    public static final C1093zd f15395f = new C1093zd(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a */
    public final long f15396a;

    /* JADX INFO: renamed from: b */
    public final int f15397b;

    /* JADX INFO: renamed from: c */
    public final int f15398c;

    /* JADX INFO: renamed from: d */
    public final long f15399d;

    /* JADX INFO: renamed from: e */
    public final int f15400e;

    public C1093zd(long j, int i, int i2, long j2, int i3) {
        this.f15396a = j;
        this.f15397b = i;
        this.f15398c = i2;
        this.f15399d = j2;
        this.f15400e = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1093zd) {
            C1093zd c1093zd = (C1093zd) obj;
            if (this.f15396a == c1093zd.f15396a && this.f15397b == c1093zd.f15397b && this.f15398c == c1093zd.f15398c && this.f15399d == c1093zd.f15399d && this.f15400e == c1093zd.f15400e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f15396a;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f15397b) * 1000003) ^ this.f15398c) * 1000003;
        long j2 = this.f15399d;
        return this.f15400e ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f15396a);
        sb.append(", loadBatchSize=");
        sb.append(this.f15397b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f15398c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f15399d);
        sb.append(", maxBlobByteSizePerRow=");
        return li2.m5070k(sb, this.f15400e, "}");
    }
}
