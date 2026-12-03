package p000;

/* JADX INFO: renamed from: ce */
/* JADX INFO: loaded from: classes.dex */
public final class C0103ce extends vi0 {

    /* JADX INFO: renamed from: a */
    public final C0067be f1662a;

    public C0103ce(C0067be c0067be) {
        this.f1662a = c0067be;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vi0)) {
            return false;
        }
        return this.f1662a.equals(((C0103ce) ((vi0) obj)).f1662a);
    }

    public final int hashCode() {
        return this.f1662a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f1662a + "}";
    }
}
