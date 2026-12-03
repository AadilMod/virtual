package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u61 implements Parcelable {
    public static final Parcelable.Creator<u61> CREATOR = new ww0(7);

    /* JADX INFO: renamed from: a */
    public final IntentSender f12670a;

    /* JADX INFO: renamed from: b */
    public final Intent f12671b;

    /* JADX INFO: renamed from: c */
    public final int f12672c;

    /* JADX INFO: renamed from: d */
    public final int f12673d;

    public u61(IntentSender intentSender, Intent intent, int i, int i2) {
        this.f12670a = intentSender;
        this.f12671b = intent;
        this.f12672c = i;
        this.f12673d = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.f12670a, i);
        parcel.writeParcelable(this.f12671b, i);
        parcel.writeInt(this.f12672c);
        parcel.writeInt(this.f12673d);
    }
}
