package p000;

/* JADX INFO: renamed from: me */
/* JADX INFO: loaded from: classes.dex */
public final class C0603me {

    /* JADX INFO: renamed from: a */
    public final String f7735a;

    /* JADX INFO: renamed from: b */
    public final String f7736b;

    public C0603me(String str, String str2) {
        this.f7735a = str;
        if (str2 != null) {
            this.f7736b = str2;
        } else {
            C0933v1.m7865l("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0603me)) {
            return false;
        }
        C0603me c0603me = (C0603me) obj;
        return this.f7735a.equals(c0603me.f7735a) && this.f7736b.equals(c0603me.f7736b);
    }

    public final int hashCode() {
        return this.f7736b.hashCode() ^ ((this.f7735a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f7735a);
        sb.append(", version=");
        return li2.m5071l(sb, this.f7736b, "}");
    }
}
