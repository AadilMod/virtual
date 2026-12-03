package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class mi3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<mi3> CREATOR = new ue3(20);

    /* JADX INFO: renamed from: a */
    public final pj3 f7828a;

    /* JADX INFO: renamed from: b */
    public final pj3 f7829b;

    public mi3(pj3 pj3Var, pj3 pj3Var2) {
        this.f7828a = pj3Var;
        this.f7829b = pj3Var2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mi3)) {
            return false;
        }
        mi3 mi3Var = (mi3) obj;
        return gf2.m3360n(this.f7828a, mi3Var.f7828a) && gf2.m3360n(this.f7829b, mi3Var.f7829b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7828a, this.f7829b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        pj3 pj3Var = this.f7828a;
        f40.m2900A(parcel, 1, pj3Var == null ? null : pj3Var.m6500x(), false);
        pj3 pj3Var2 = this.f7829b;
        f40.m2900A(parcel, 2, pj3Var2 != null ? pj3Var2.m6500x() : null, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
