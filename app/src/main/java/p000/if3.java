package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class if3 extends AbstractC0333f1 {
    public static final Parcelable.Creator<if3> CREATOR = new ue3(10);

    /* JADX INFO: renamed from: a */
    public final List f5510a;

    /* JADX INFO: renamed from: b */
    public final List f5511b;

    public if3(ArrayList arrayList, ArrayList arrayList2) {
        this.f5510a = arrayList == null ? new ArrayList() : arrayList;
        this.f5511b = arrayList2 == null ? new ArrayList() : arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2907M(parcel, 1, this.f5510a, false);
        f40.m2907M(parcel, 2, this.f5511b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
