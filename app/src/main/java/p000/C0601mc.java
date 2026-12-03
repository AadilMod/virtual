package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: mc */
/* JADX INFO: loaded from: classes.dex */
public final class C0601mc extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0601mc> CREATOR = new ue3(17);

    /* JADX INFO: renamed from: a */
    public final boolean f7714a;

    public C0601mc(boolean z) {
        this.f7714a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0601mc) && this.f7714a == ((C0601mc) obj).f7714a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f7714a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f7714a ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
