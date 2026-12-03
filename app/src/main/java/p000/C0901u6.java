package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: u6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0901u6 extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0901u6> CREATOR = c83.f1608b;

    /* JADX INFO: renamed from: d */
    public static final C0901u6 f12656d;

    /* JADX INFO: renamed from: a */
    public final C1072yt f12657a;

    /* JADX INFO: renamed from: b */
    public final boolean f12658b;

    /* JADX INFO: renamed from: c */
    public boolean f12659c;

    static {
        C0901u6 c0901u6 = new C0901u6(null, false);
        c0901u6.f12659c = false;
        f12656d = c0901u6;
    }

    public C0901u6(C1072yt c1072yt, boolean z) {
        this.f12657a = c1072yt;
        this.f12658b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0901u6)) {
            return false;
        }
        C0901u6 c0901u6 = (C0901u6) obj;
        return gf2.m3360n(this.f12657a, c0901u6.f12657a) && this.f12659c == c0901u6.f12659c && this.f12658b == c0901u6.f12658b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12657a, Boolean.valueOf(this.f12659c), Boolean.valueOf(this.f12658b)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f12657a);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 31);
        sb.append("ApiMetadata(complianceOptions=");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.f12659c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2903H(parcel, 1, this.f12657a, i, false);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f12658b ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
