package p000;

/* JADX INFO: loaded from: classes.dex */
public final class n31 {

    /* JADX INFO: renamed from: a */
    public final String f8173a;

    public n31(String str) {
        this.f8173a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n31)) {
            return false;
        }
        String str = ((n31) obj).f8173a;
        String str2 = this.f8173a;
        return str2.hashCode() == str.hashCode() && str2.equals(str);
    }

    public final int hashCode() {
        return this.f8173a.hashCode();
    }
}
