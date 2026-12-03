package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: n */
/* JADX INFO: loaded from: classes.dex */
public final class C0625n implements InterfaceC1002wx {

    /* JADX INFO: renamed from: a */
    public final float f8114a;

    public C0625n(float f) {
        this.f8114a = f;
    }

    @Override // p000.InterfaceC1002wx
    /* JADX INFO: renamed from: a */
    public final float mo4631a(RectF rectF) {
        return this.f8114a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0625n) && this.f8114a == ((C0625n) obj).f8114a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8114a)});
    }

    public final String toString() {
        return this.f8114a + "px";
    }
}
