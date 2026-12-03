package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: k4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0519k4 implements InterfaceC1002wx {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1002wx f6531a;

    /* JADX INFO: renamed from: b */
    public final float f6532b;

    public C0519k4(float f, InterfaceC1002wx interfaceC1002wx) {
        while (interfaceC1002wx instanceof C0519k4) {
            interfaceC1002wx = ((C0519k4) interfaceC1002wx).f6531a;
            f += ((C0519k4) interfaceC1002wx).f6532b;
        }
        this.f6531a = interfaceC1002wx;
        this.f6532b = f;
    }

    @Override // p000.InterfaceC1002wx
    /* JADX INFO: renamed from: a */
    public final float mo4631a(RectF rectF) {
        return Math.max(0.0f, this.f6531a.mo4631a(rectF) + this.f6532b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0519k4)) {
            return false;
        }
        C0519k4 c0519k4 = (C0519k4) obj;
        return this.f6531a.equals(c0519k4.f6531a) && this.f6532b == c0519k4.f6532b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6531a, Float.valueOf(this.f6532b)});
    }
}
