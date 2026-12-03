package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: t6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0864t6 {

    /* JADX INFO: renamed from: a */
    public final int f12257a;

    /* JADX INFO: renamed from: b */
    public final C0097c8 f12258b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0521k6 f12259c;

    /* JADX INFO: renamed from: d */
    public final String f12260d;

    public C0864t6(C0097c8 c0097c8, InterfaceC0521k6 interfaceC0521k6, String str) {
        this.f12258b = c0097c8;
        this.f12259c = interfaceC0521k6;
        this.f12260d = str;
        this.f12257a = Arrays.hashCode(new Object[]{c0097c8, interfaceC0521k6, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0864t6)) {
            return false;
        }
        C0864t6 c0864t6 = (C0864t6) obj;
        return gf2.m3360n(this.f12258b, c0864t6.f12258b) && gf2.m3360n(this.f12259c, c0864t6.f12259c) && gf2.m3360n(this.f12260d, c0864t6.f12260d);
    }

    public final int hashCode() {
        return this.f12257a;
    }
}
