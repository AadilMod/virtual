package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vv2 {

    /* JADX INFO: renamed from: b */
    public static final vv2 f13560b = new vv2(null);

    /* JADX INFO: renamed from: a */
    public final String f13561a;

    public vv2(String str) {
        this.f13561a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vv2.class == obj.getClass()) {
            String str = ((vv2) obj).f13561a;
            String str2 = this.f13561a;
            if (str2 != null) {
                return str2.equals(str);
            }
            if (str == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f13561a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("User(uid:"), this.f13561a, ")");
    }
}
