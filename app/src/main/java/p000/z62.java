package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class z62 extends AbstractC0333f1 {
    public static final Parcelable.Creator<z62> CREATOR = new a72(0);

    /* JADX INFO: renamed from: a */
    public final Bundle f15272a;

    /* JADX INFO: renamed from: b */
    public C0942va f15273b;

    /* JADX INFO: renamed from: c */
    public q70 f15274c;

    public z62(Bundle bundle) {
        this.f15272a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2959z(parcel, 2, this.f15272a);
        f40.m2926d0(parcel, iM2916W);
    }
}
