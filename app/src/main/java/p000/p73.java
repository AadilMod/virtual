package p000;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p73 implements InterfaceC0521k6 {

    /* JADX INFO: renamed from: c */
    public static final p73 f10209c;

    /* JADX INFO: renamed from: a */
    public final boolean f10210a;

    /* JADX INFO: renamed from: b */
    public final String f10211b;

    static {
        sy2 sy2Var = new sy2(11, false);
        sy2Var.f12164b = Boolean.FALSE;
        f10209c = new p73(sy2Var);
    }

    public p73(sy2 sy2Var) {
        this.f10210a = ((Boolean) sy2Var.f12164b).booleanValue();
        this.f10211b = (String) sy2Var.f12165c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p73)) {
            return false;
        }
        p73 p73Var = (p73) obj;
        return gf2.m3360n(null, null) && this.f10210a == p73Var.f10210a && gf2.m3360n(this.f10211b, p73Var.f10211b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f10210a), this.f10211b});
    }
}
