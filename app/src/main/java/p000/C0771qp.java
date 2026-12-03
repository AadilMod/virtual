package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: qp */
/* JADX INFO: loaded from: classes.dex */
public final class C0771qp implements InterfaceC1002wx {

    /* JADX INFO: renamed from: a */
    public final float f11090a;

    public C0771qp(float f) {
        this.f11090a = f;
    }

    @Override // p000.InterfaceC1002wx
    /* JADX INFO: renamed from: a */
    public final float mo4631a(RectF rectF) {
        return e20.m2535b(this.f11090a, 0.0f, Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0771qp) && this.f11090a == ((C0771qp) obj).f11090a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11090a)});
    }
}
