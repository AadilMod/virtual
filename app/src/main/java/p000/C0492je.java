package p000;

/* JADX INFO: renamed from: je */
/* JADX INFO: loaded from: classes.dex */
public final class C0492je {

    /* JADX INFO: renamed from: a */
    public final String f6150a;

    /* JADX INFO: renamed from: b */
    public final C0566le f6151b;

    public C0492je(String str, C0566le c0566le) {
        if (str == null) {
            C0933v1.m7865l("Null installationId");
            throw null;
        }
        this.f6150a = str;
        if (c0566le != null) {
            this.f6151b = c0566le;
        } else {
            C0933v1.m7865l("Null installationTokenResult");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0492je) {
            C0492je c0492je = (C0492je) obj;
            if (this.f6150a.equals(c0492je.f6150a) && this.f6151b.equals(c0492je.f6151b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6151b.hashCode() ^ ((this.f6150a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "InstallationIdResult{installationId=" + this.f6150a + ", installationTokenResult=" + this.f6151b + "}";
    }
}
