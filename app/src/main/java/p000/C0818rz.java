package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: rz */
/* JADX INFO: loaded from: classes.dex */
public final class C0818rz extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0818rz> CREATOR = new c83(19);

    /* JADX INFO: renamed from: a */
    public final String f11747a;

    /* JADX INFO: renamed from: b */
    public final Bundle f11748b;

    /* JADX INFO: renamed from: c */
    public final Bundle f11749c;

    /* JADX INFO: renamed from: d */
    public final String f11750d;

    /* JADX INFO: renamed from: e */
    public final String f11751e;

    /* JADX INFO: renamed from: f */
    public final ResultReceiver f11752f;

    public C0818rz(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        this.f11747a = str;
        this.f11748b = bundle;
        this.f11749c = bundle2;
        this.f11750d = str2;
        this.f11751e = str3;
        this.f11752f = resultReceiver;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f11747a, false);
        f40.m2959z(parcel, 2, this.f11748b);
        f40.m2959z(parcel, 3, this.f11749c);
        f40.m2904I(parcel, 4, this.f11750d, false);
        f40.m2904I(parcel, 5, this.f11751e, false);
        f40.m2903H(parcel, 6, this.f11752f, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
