package p000;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class o53 extends AbstractC0333f1 implements g92 {
    public static final Parcelable.Creator<o53> CREATOR = new a72(13);

    /* JADX INFO: renamed from: a */
    public final int f8862a;

    /* JADX INFO: renamed from: b */
    public final int f8863b;

    /* JADX INFO: renamed from: c */
    public final Intent f8864c;

    public o53(int i, int i2, Intent intent) {
        this.f8862a = i;
        this.f8863b = i2;
        this.f8864c = intent;
    }

    @Override // p000.g92
    /* JADX INFO: renamed from: a */
    public final Status mo1512a() {
        return this.f8863b == 0 ? Status.f1889e : Status.f1893o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f8862a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f8863b);
        f40.m2903H(parcel, 3, this.f8864c, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
