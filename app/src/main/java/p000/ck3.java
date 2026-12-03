package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ck3 extends ek3 {

    /* JADX INFO: renamed from: a */
    public final String f1729a;

    public ck3(String str) {
        this.f1729a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ek3 ek3Var = (ek3) obj;
        int iZza = ek3Var.zza();
        int iM2748d = ek3.m2748d((byte) 96);
        if (iM2748d != iZza) {
            return iM2748d - ek3Var.zza();
        }
        String str = ((ck3) ek3Var).f1729a;
        int length = str.length();
        String str2 = this.f1729a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ck3.class == obj.getClass()) {
            return this.f1729a.equals(((ck3) obj).f1729a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ek3.m2748d((byte) 96)), this.f1729a});
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("\""), this.f1729a, "\"");
    }

    @Override // p000.ek3
    public final int zza() {
        return ek3.m2748d((byte) 96);
    }
}
