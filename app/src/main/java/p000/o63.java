package p000;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o63 extends AbstractC0333f1 implements g92 {
    public static final Parcelable.Creator<o63> CREATOR = new a72(21);

    /* JADX INFO: renamed from: a */
    public final List f8878a;

    /* JADX INFO: renamed from: b */
    public final String f8879b;

    public o63(String str, ArrayList arrayList) {
        this.f8878a = arrayList;
        this.f8879b = str;
    }

    @Override // p000.g92
    /* JADX INFO: renamed from: a */
    public final Status mo1512a() {
        return this.f8879b != null ? Status.f1889e : Status.f1893o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2905K(parcel, 1, this.f8878a);
        f40.m2904I(parcel, 2, this.f8879b, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
