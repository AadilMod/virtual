package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k62 extends AbstractC0333f1 {
    public static final Parcelable.Creator<k62> CREATOR = new ww0(28);

    /* JADX INFO: renamed from: a */
    public final byte[] f6635a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6636b;

    /* JADX INFO: renamed from: c */
    public final String f6637c;

    /* JADX INFO: renamed from: d */
    public final String f6638d;

    /* JADX INFO: renamed from: e */
    public final List f6639e;

    /* JADX INFO: renamed from: f */
    public final String f6640f;

    /* JADX INFO: renamed from: m */
    public final String f6641m;

    public k62(byte[] bArr, byte[] bArr2, String str, String str2, List list, String str3, String str4) {
        boolean z;
        bArr.getClass();
        bArr2.getClass();
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        str4.getClass();
        this.f6635a = bArr;
        this.f6636b = bArr2;
        this.f6637c = str;
        this.f6638d = str2;
        this.f6639e = list;
        this.f6640f = str3;
        this.f6641m = str4;
        if (!al2.m260O(str2) && !list.isEmpty() && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (!al2.m260O((String) it.next())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        boolean z2 = !al2.m260O(this.f6637c) && this.f6638d.length() == 0 && this.f6639e.isEmpty();
        if (z || z2) {
            return;
        }
        String str5 = this.f6637c;
        String str6 = this.f6638d;
        List list2 = this.f6639e;
        StringBuilder sb = new StringBuilder(String.valueOf(list2).length() + String.valueOf(str5).length() + 31 + String.valueOf(str6).length() + 20 + 94);
        sb.append("Either type: ");
        sb.append(str5);
        sb.append(", or requestType: ");
        sb.append(str6);
        sb.append(" and protocolTypes: ");
        sb.append(list2);
        sb.append(" must be specified, but all were blank, or for protocolTypes, empty or full of blank elements.");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2900A(parcel, 1, this.f6635a, false);
        f40.m2900A(parcel, 2, this.f6636b, false);
        f40.m2904I(parcel, 3, this.f6637c, false);
        f40.m2904I(parcel, 4, this.f6638d, false);
        f40.m2905K(parcel, 5, this.f6639e);
        f40.m2904I(parcel, 6, this.f6640f, false);
        f40.m2904I(parcel, 7, this.f6641m, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
