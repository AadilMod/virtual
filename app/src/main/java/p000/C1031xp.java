package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: xp */
/* JADX INFO: loaded from: classes.dex */
public final class C1031xp extends AbstractC0333f1 {
    public static final Parcelable.Creator<C1031xp> CREATOR = new c83(8);

    /* JADX INFO: renamed from: a */
    public final boolean f14533a;

    /* JADX INFO: renamed from: b */
    public final C0994wp f14534b;

    public C1031xp(boolean z, C0994wp c0994wp) {
        this.f14533a = z;
        this.f14534b = c0994wp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f14533a ? 1 : 0);
        f40.m2903H(parcel, 2, this.f14534b, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
