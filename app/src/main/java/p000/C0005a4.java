package p000;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: a4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0005a4 implements Parcelable {
    public static final Parcelable.Creator<C0005a4> CREATOR = new c83(2);

    /* JADX INFO: renamed from: a */
    public final int f51a;

    /* JADX INFO: renamed from: b */
    public final Intent f52b;

    public C0005a4(Intent intent, int i) {
        this.f51a = i;
        this.f52b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i = this.f51a;
        if (i != -1) {
            strValueOf = i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb.append(strValueOf);
        sb.append(", data=");
        sb.append(this.f52b);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.f51a);
        Intent intent = this.f52b;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }
}
