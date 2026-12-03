package p000;

/* JADX INFO: loaded from: classes.dex */
public final class v70 {

    /* JADX INFO: renamed from: a */
    public final String f13191a;

    /* JADX INFO: renamed from: b */
    public final String f13192b;

    public v70(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f13191a = str;
        this.f13192b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v70)) {
            return false;
        }
        v70 v70Var = (v70) obj;
        return mb1.m5298b(this.f13191a, v70Var.f13191a) && mb1.m5298b(this.f13192b, v70Var.f13192b);
    }

    public final int hashCode() {
        return this.f13192b.hashCode() + (this.f13191a.hashCode() * 31);
    }

    public final String toString() {
        return li2.m5069j("PhoneApp(pkg=", this.f13191a, ", label=", this.f13192b, ")");
    }
}
