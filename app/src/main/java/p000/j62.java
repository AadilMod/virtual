package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j62 extends AbstractC0333f1 {
    public static final Parcelable.Creator<j62> CREATOR = new in3(6);

    /* JADX INFO: renamed from: a */
    public final String f6033a;

    /* JADX INFO: renamed from: b */
    public final String f6034b;

    /* JADX INFO: renamed from: c */
    public final String f6035c;

    /* JADX INFO: renamed from: d */
    public final String f6036d;

    /* JADX INFO: renamed from: e */
    public final String f6037e;

    /* JADX INFO: renamed from: f */
    public int f6038f;

    /* JADX INFO: renamed from: m */
    public final String f6039m;

    public j62(String str, String str2, String str3, String str4, String str5) {
        this.f6033a = str;
        this.f6034b = str2;
        this.f6035c = str3;
        this.f6036d = str4;
        this.f6037e = str5;
        this.f6039m = "fcm-26.0.1";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f6033a, false);
        f40.m2904I(parcel, 2, this.f6034b, false);
        f40.m2904I(parcel, 3, this.f6035c, false);
        f40.m2904I(parcel, 4, this.f6036d, false);
        f40.m2904I(parcel, 5, this.f6037e, false);
        int i2 = this.f6038f;
        f40.m2915V(parcel, 6, 4);
        parcel.writeInt(i2);
        f40.m2904I(parcel, 7, this.f6039m, false);
        f40.m2926d0(parcel, iM2916W);
    }

    public j62(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        this.f6033a = str;
        this.f6034b = str2;
        this.f6035c = str3;
        this.f6036d = str4;
        this.f6037e = str5;
        this.f6038f = i;
        this.f6039m = str6;
    }
}
