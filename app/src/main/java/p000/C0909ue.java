package p000;

/* JADX INFO: renamed from: ue */
/* JADX INFO: loaded from: classes.dex */
public final class C0909ue {

    /* JADX INFO: renamed from: a */
    public String f12752a;

    /* JADX INFO: renamed from: b */
    public int f12753b;

    /* JADX INFO: renamed from: c */
    public String f12754c;

    /* JADX INFO: renamed from: d */
    public String f12755d;

    /* JADX INFO: renamed from: e */
    public long f12756e;

    /* JADX INFO: renamed from: f */
    public long f12757f;

    /* JADX INFO: renamed from: g */
    public String f12758g;

    /* JADX INFO: renamed from: h */
    public byte f12759h;

    /* JADX INFO: renamed from: a */
    public final C0946ve m7684a() {
        if (this.f12759h == 3 && this.f12753b != 0) {
            return new C0946ve(this.f12752a, this.f12753b, this.f12754c, this.f12755d, this.f12756e, this.f12757f, this.f12758g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f12753b == 0) {
            sb.append(" registrationStatus");
        }
        if ((this.f12759h & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((this.f12759h & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        qm0.m6794d(sb, "Missing required properties:");
        return null;
    }
}
