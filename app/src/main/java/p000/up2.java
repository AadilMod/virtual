package p000;

/* JADX INFO: loaded from: classes.dex */
public final class up2 {

    /* JADX INFO: renamed from: a */
    public final String f12914a;

    /* JADX INFO: renamed from: b */
    public final String f12915b;

    public up2(String str, String str2) {
        this.f12914a = str;
        this.f12915b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof up2)) {
            return false;
        }
        up2 up2Var = (up2) obj;
        String str = up2Var.f12914a;
        if (hashCode() != up2Var.hashCode()) {
            return false;
        }
        String str2 = this.f12914a;
        return (str2 != null || str == null) && (str2 == null || str2.equals(str)) && this.f12915b.equals(up2Var.f12915b);
    }

    public final int hashCode() {
        String str = this.f12915b;
        String str2 = this.f12914a;
        if (str2 == null) {
            return str.hashCode();
        }
        return str.hashCode() + str2.hashCode();
    }
}
