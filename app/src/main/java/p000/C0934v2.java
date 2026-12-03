package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: v2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0934v2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0934v2> CREATOR = new ue3(13);

    /* JADX INFO: renamed from: a */
    public final int f13112a;

    /* JADX INFO: renamed from: b */
    public final List f13113b;

    public C0934v2(int i, ArrayList arrayList) {
        this.f13112a = i;
        do0.m2306i(arrayList);
        this.f13113b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f13112a);
        f40.m2907M(parcel, 2, this.f13113b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
