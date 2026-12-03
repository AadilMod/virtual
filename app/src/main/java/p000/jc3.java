package p000;

/* JADX INFO: loaded from: classes.dex */
public final class jc3 {

    /* JADX INFO: renamed from: a */
    public final String f6131a;

    /* JADX INFO: renamed from: b */
    public final String f6132b;

    public jc3(String str, String str2) {
        this.f6131a = str;
        this.f6132b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jc3) {
            jc3 jc3Var = (jc3) obj;
            String str = jc3Var.f6131a;
            String str2 = this.f6131a;
            if (str2 != null ? str2.equals(str) : str == null) {
                String str3 = jc3Var.f6132b;
                String str4 = this.f6132b;
                if (str4 != null ? str4.equals(str3) : str3 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6131a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f6132b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "RecaptchaEnforcementState{provider=" + this.f6131a + ", enforcementState=" + this.f6132b + '}';
    }
}
