package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: uh */
/* JADX INFO: loaded from: classes.dex */
public final class C0912uh extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0912uh> CREATOR = new m73(8);

    /* JADX INFO: renamed from: a */
    public final boolean f12797a;

    public C0912uh(boolean z) {
        this.f12797a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0912uh) && this.f12797a == ((C0912uh) obj).f12797a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f12797a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12797a ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
