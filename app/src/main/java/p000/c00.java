package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c00 extends AbstractC0333f1 {
    public static final Parcelable.Creator<c00> CREATOR = new c83(23);

    /* JADX INFO: renamed from: a */
    public final String f1511a;

    /* JADX INFO: renamed from: b */
    public final Bundle f1512b;

    /* JADX INFO: renamed from: c */
    public final Bundle f1513c;

    /* JADX INFO: renamed from: d */
    public final String f1514d;

    /* JADX INFO: renamed from: e */
    public final String f1515e;

    /* JADX INFO: renamed from: f */
    public final String f1516f;

    public c00(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f1511a = str;
        this.f1512b = bundle;
        this.f1513c = bundle2;
        this.f1514d = str2;
        this.f1515e = str3;
        this.f1516f = str4;
        boolean z = (al2.m260O(str3) || al2.m260O(str4)) ? false : true;
        boolean z2 = !al2.m260O(str) && str3.length() == 0 && str4.length() == 0;
        if (z || z2) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
        sb.append("Either type: ");
        sb.append(str);
        sb.append(", or requestType: ");
        sb.append(str3);
        sb.append(" and protocolType: ");
        sb.append(str4);
        sb.append(" must be specified, but at least one contains an invalid blank value.");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f1511a, false);
        f40.m2959z(parcel, 2, this.f1512b);
        f40.m2959z(parcel, 3, this.f1513c);
        f40.m2904I(parcel, 4, this.f1514d, false);
        f40.m2904I(parcel, 5, this.f1515e, false);
        f40.m2904I(parcel, 6, this.f1516f, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
