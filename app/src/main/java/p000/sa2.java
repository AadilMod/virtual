package p000;

import android.graphics.Point;

/* JADX INFO: loaded from: classes.dex */
public final class sa2 {

    /* JADX INFO: renamed from: a */
    public final int f11883a;

    /* JADX INFO: renamed from: b */
    public final int f11884b;

    /* JADX INFO: renamed from: c */
    public final Point f11885c;

    public sa2(int i, int i2, Point point) {
        int i3 = point.x;
        int i4 = point.y;
        this.f11883a = i;
        this.f11884b = i2;
        this.f11885c = new Point(i3, i4);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sa2) {
            sa2 sa2Var = (sa2) obj;
            if (this.f11883a == sa2Var.f11883a && this.f11884b == sa2Var.f11884b && this.f11885c.equals(sa2Var.f11885c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f11885c.hashCode() + (((this.f11883a * 31) + this.f11884b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("RoundedCornerCompat{position=");
        int i = this.f11883a;
        if (i == 0) {
            str = "TopLeft";
        } else if (i == 1) {
            str = "TopRight";
        } else if (i != 2) {
            str = i != 3 ? "Invalid" : "BottomLeft";
        } else {
            str = "BottomRight";
        }
        sb.append(str);
        sb.append(", radius=");
        sb.append(this.f11884b);
        sb.append(", center=");
        sb.append(this.f11885c);
        sb.append('}');
        return sb.toString();
    }
}
