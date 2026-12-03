package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class gm3 {

    /* JADX INFO: renamed from: a */
    public final String f4574a;

    /* JADX INFO: renamed from: b */
    public final String f4575b;

    /* JADX INFO: renamed from: c */
    public final boolean f4576c;

    public gm3(String str, boolean z) {
        do0.m2304g(str);
        this.f4574a = str;
        do0.m2304g("com.google.android.gms");
        this.f4575b = "com.google.android.gms";
        this.f4576c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gm3)) {
            return false;
        }
        gm3 gm3Var = (gm3) obj;
        return gf2.m3360n(this.f4574a, gm3Var.f4574a) && gf2.m3360n(this.f4575b, gm3Var.f4575b) && gf2.m3360n(null, null) && this.f4576c == gm3Var.f4576c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4574a, this.f4575b, null, 4225, Boolean.valueOf(this.f4576c)});
    }

    public final String toString() {
        String str = this.f4574a;
        if (str != null) {
            return str;
        }
        do0.m2306i(null);
        throw null;
    }
}
