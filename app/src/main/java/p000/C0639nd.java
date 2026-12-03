package p000;

/* JADX INFO: renamed from: nd */
/* JADX INFO: loaded from: classes.dex */
public final class C0639nd {

    /* JADX INFO: renamed from: a */
    public int f8379a;

    /* JADX INFO: renamed from: b */
    public int f8380b;

    /* JADX INFO: renamed from: c */
    public float f8381c;

    /* JADX INFO: renamed from: d */
    public float f8382d;

    /* JADX INFO: renamed from: e */
    public long f8383e;

    /* JADX INFO: renamed from: f */
    public long f8384f;

    /* JADX INFO: renamed from: g */
    public long f8385g;

    /* JADX INFO: renamed from: h */
    public float f8386h;

    /* JADX INFO: renamed from: i */
    public int f8387i;

    /* JADX INFO: renamed from: a */
    public final float m5605a(long j) {
        long j2 = this.f8383e;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.f8385g;
        if (j3 < 0 || j < j3) {
            return ae1.m170b((j - j2) / this.f8379a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.f8386h;
        return (ae1.m170b((j - j3) / this.f8387i, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
