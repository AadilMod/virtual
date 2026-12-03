package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: wp */
/* JADX INFO: loaded from: classes.dex */
public final class C0994wp extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0994wp> CREATOR = new c83(16);

    /* JADX INFO: renamed from: a */
    public final boolean f14004a;

    /* JADX INFO: renamed from: b */
    public final String f14005b;

    /* JADX INFO: renamed from: c */
    public final List f14006c;

    public C0994wp(boolean z, String str, ArrayList arrayList) {
        str.getClass();
        arrayList.getClass();
        this.f14004a = z;
        this.f14005b = str;
        this.f14006c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f14004a ? 1 : 0);
        f40.m2904I(parcel, 2, this.f14005b, false);
        f40.m2905K(parcel, 3, this.f14006c);
        f40.m2926d0(parcel, iM2916W);
    }
}
