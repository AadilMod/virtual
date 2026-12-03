package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class pa0 {

    /* JADX INFO: renamed from: a */
    public final String f10233a;

    /* JADX INFO: renamed from: b */
    public final int f10234b;

    /* JADX INFO: renamed from: c */
    public final int f10235c;

    public pa0(String str, int i, int i2) {
        this.f10233a = str;
        this.f10234b = i;
        this.f10235c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa0)) {
            return false;
        }
        pa0 pa0Var = (pa0) obj;
        return this.f10233a.equals(pa0Var.f10233a) && this.f10234b == pa0Var.f10234b && this.f10235c == pa0Var.f10235c;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f10234b);
        Integer numValueOf2 = Integer.valueOf(this.f10235c);
        Float fValueOf = Float.valueOf(1.0f);
        return Objects.hash(this.f10233a, numValueOf, numValueOf2, fValueOf, 0, 0, 0, fValueOf);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayShapeCompat{ spec=");
        sb.append(Integer.valueOf(this.f10233a.hashCode()));
        sb.append(" displayWidth=");
        sb.append(this.f10234b);
        sb.append(" displayHeight=");
        return li2.m5070k(sb, this.f10235c, " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}");
    }
}
