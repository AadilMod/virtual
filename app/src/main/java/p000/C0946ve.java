package p000;

/* JADX INFO: renamed from: ve */
/* JADX INFO: loaded from: classes.dex */
public final class C0946ve {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f13327h = 0;

    /* JADX INFO: renamed from: a */
    public final String f13328a;

    /* JADX INFO: renamed from: b */
    public final int f13329b;

    /* JADX INFO: renamed from: c */
    public final String f13330c;

    /* JADX INFO: renamed from: d */
    public final String f13331d;

    /* JADX INFO: renamed from: e */
    public final long f13332e;

    /* JADX INFO: renamed from: f */
    public final long f13333f;

    /* JADX INFO: renamed from: g */
    public final String f13334g;

    static {
        byte b = (byte) (((byte) (0 | 2)) | 1);
        if (b == 3) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        qm0.m6794d(sb, "Missing required properties:");
    }

    public C0946ve(String str, int i, String str2, String str3, long j, long j2, String str4) {
        this.f13328a = str;
        this.f13329b = i;
        this.f13330c = str2;
        this.f13331d = str3;
        this.f13332e = j;
        this.f13333f = j2;
        this.f13334g = str4;
    }

    /* JADX INFO: renamed from: a */
    public final C0909ue m7978a() {
        C0909ue c0909ue = new C0909ue();
        c0909ue.f12752a = this.f13328a;
        c0909ue.f12753b = this.f13329b;
        c0909ue.f12754c = this.f13330c;
        c0909ue.f12755d = this.f13331d;
        c0909ue.f12756e = this.f13332e;
        c0909ue.f12757f = this.f13333f;
        c0909ue.f12758g = this.f13334g;
        c0909ue.f12759h = (byte) 3;
        return c0909ue;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0946ve)) {
            return false;
        }
        C0946ve c0946ve = (C0946ve) obj;
        String str = c0946ve.f13328a;
        String str2 = this.f13328a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!li2.m5061b(this.f13329b, c0946ve.f13329b)) {
            return false;
        }
        String str3 = c0946ve.f13330c;
        String str4 = this.f13330c;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = c0946ve.f13331d;
        String str6 = this.f13331d;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (this.f13332e != c0946ve.f13332e || this.f13333f != c0946ve.f13333f) {
            return false;
        }
        String str7 = c0946ve.f13334g;
        String str8 = this.f13334g;
        if (str8 == null) {
            return str7 == null;
        }
        return str8.equals(str7);
    }

    public final int hashCode() {
        String str = this.f13328a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ li2.m5079t(this.f13329b)) * 1000003;
        String str2 = this.f13330c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f13331d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f13332e;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f13333f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.f13334g;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb.append(this.f13328a);
        sb.append(", registrationStatus=");
        int i = this.f13329b;
        if (i == 1) {
            str = "ATTEMPT_MIGRATION";
        } else if (i == 2) {
            str = "NOT_GENERATED";
        } else if (i == 3) {
            str = "UNREGISTERED";
        } else if (i != 4) {
            str = i != 5 ? "null" : "REGISTER_ERROR";
        } else {
            str = "REGISTERED";
        }
        sb.append(str);
        sb.append(", authToken=");
        sb.append(this.f13330c);
        sb.append(", refreshToken=");
        sb.append(this.f13331d);
        sb.append(", expiresInSecs=");
        sb.append(this.f13332e);
        sb.append(", tokenCreationEpochInSecs=");
        sb.append(this.f13333f);
        sb.append(", fisError=");
        return li2.m5071l(sb, this.f13334g, "}");
    }
}
