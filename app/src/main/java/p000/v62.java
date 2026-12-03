package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v62 implements InterfaceC1002wx {

    /* JADX INFO: renamed from: a */
    public final float f13188a;

    public v62(float f) {
        this.f13188a = f;
    }

    @Override // p000.InterfaceC1002wx
    /* JADX INFO: renamed from: a */
    public final float mo4631a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f13188a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v62) && this.f13188a == ((v62) obj).f13188a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f13188a)});
    }

    public final String toString() {
        return li2.m5070k(new StringBuilder(), (int) (this.f13188a * 100.0f), "%");
    }
}
