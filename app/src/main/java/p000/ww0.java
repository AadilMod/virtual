package p000;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.identitycredentials.ImportCredentialsForDeviceSetupRequest;
import com.google.android.gms.identitycredentials.ImportCredentialsRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000.ww0;

/* JADX INFO: loaded from: classes.dex */
public final class ww0 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14135a;

    public /* synthetic */ ww0(int i) {
        this.f14135a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Uri mediaUri;
        Bundle bundle;
        ArrayList arrayListM2559n = null;
        byte[] bArrM2545g = null;
        PendingIntent pendingIntent = null;
        PendingIntent pendingIntent2 = null;
        String strM2553k = null;
        Bundle bundleM2543f = null;
        String strM2553k2 = null;
        Bundle bundleM2543f2 = null;
        Bundle bundleM2543f3 = null;
        Bundle bundleM2543f4 = null;
        switch (this.f14135a) {
            case 0:
                int iM2532Z = e20.m2532Z(parcel);
                Bundle bundleM2543f5 = null;
                String strM2553k3 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < iM2532Z) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        arrayListM2559n = e20.m2559n(parcel, i, c00.CREATOR);
                    } else if (c == 2) {
                        bundleM2543f5 = e20.m2543f(parcel, i);
                    } else if (c == 3) {
                        strM2553k3 = e20.m2553k(parcel, i);
                    } else if (c != 4) {
                        e20.m2527U(parcel, i);
                    } else {
                        resultReceiver = (ResultReceiver) e20.m2551j(parcel, i, ResultReceiver.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z);
                return new GetCredentialRequest(arrayListM2559n, bundleM2543f5, strM2553k3, resultReceiver);
            case 1:
                int iM2532Z2 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z2) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 1) {
                        e20.m2527U(parcel, i2);
                    } else {
                        bundleM2543f4 = e20.m2543f(parcel, i2);
                    }
                }
                e20.m2563s(parcel, iM2532Z2);
                return new yw0(bundleM2543f4);
            case 2:
                int iM2532Z3 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z3) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 1) {
                        e20.m2527U(parcel, i3);
                    } else {
                        bundleM2543f3 = e20.m2543f(parcel, i3);
                    }
                }
                e20.m2563s(parcel, iM2532Z3);
                return new cx0(bundleM2543f3);
            case 3:
                int iM2532Z4 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z4) {
                    int i4 = parcel.readInt();
                    if (((char) i4) != 1) {
                        e20.m2527U(parcel, i4);
                    } else {
                        bundleM2543f2 = e20.m2543f(parcel, i4);
                    }
                }
                e20.m2563s(parcel, iM2532Z4);
                return new dx0(bundleM2543f2);
            case 4:
                int iM2532Z5 = e20.m2532Z(parcel);
                Uri uri = null;
                Bundle bundleM2543f6 = null;
                while (parcel.dataPosition() < iM2532Z5) {
                    int i5 = parcel.readInt();
                    char c2 = (char) i5;
                    if (c2 == 1) {
                        strM2553k2 = e20.m2553k(parcel, i5);
                    } else if (c2 == 2) {
                        uri = (Uri) e20.m2551j(parcel, i5, Uri.CREATOR);
                    } else if (c2 != 3) {
                        e20.m2527U(parcel, i5);
                    } else {
                        bundleM2543f6 = e20.m2543f(parcel, i5);
                    }
                }
                e20.m2563s(parcel, iM2532Z5);
                return new ImportCredentialsForDeviceSetupRequest(strM2553k2, uri, bundleM2543f6);
            case 5:
                int iM2532Z6 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z6) {
                    int i6 = parcel.readInt();
                    if (((char) i6) != 1) {
                        e20.m2527U(parcel, i6);
                    } else {
                        bundleM2543f = e20.m2543f(parcel, i6);
                    }
                }
                e20.m2563s(parcel, iM2532Z6);
                return new h41(bundleM2543f);
            case 6:
                int iM2532Z7 = e20.m2532Z(parcel);
                Uri uri2 = null;
                while (parcel.dataPosition() < iM2532Z7) {
                    int i7 = parcel.readInt();
                    char c3 = (char) i7;
                    if (c3 == 1) {
                        strM2553k = e20.m2553k(parcel, i7);
                    } else if (c3 != 2) {
                        e20.m2527U(parcel, i7);
                    } else {
                        uri2 = (Uri) e20.m2551j(parcel, i7, Uri.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z7);
                return new ImportCredentialsRequest(strM2553k, uri2);
            case 7:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new u61((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 8:
                bd1 bd1Var = new bd1();
                bd1Var.f1251a = parcel.readInt();
                bd1Var.f1252b = parcel.readInt();
                bd1Var.f1253c = parcel.readInt() == 1;
                return bd1Var;
            case 9:
                nj1 nj1Var = new nj1(parcel);
                nj1Var.f8497a = ((Integer) parcel.readValue(nj1.class.getClassLoader())).intValue();
                return nj1Var;
            case 10:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new ww0(10);

                    /* JADX INFO: renamed from: a */
                    public final int f374a;

                    /* JADX INFO: renamed from: b */
                    public final MediaDescriptionCompat f375b;

                    {
                        this.f374a = parcel.readInt();
                        this.f375b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.f374a + ", mDescription=" + this.f375b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i8) {
                        parcel2.writeInt(this.f374a);
                        this.f375b.writeToParcel(parcel2, i8);
                    }
                };
            case 11:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle extras = mediaDescription.getExtras();
                if (extras != null) {
                    extras.setClassLoader(xk1.class.getClassLoader());
                    mediaUri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
                } else {
                    mediaUri = null;
                }
                if (mediaUri == null) {
                    bundle = extras;
                } else if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                    bundle = null;
                } else {
                    extras.remove("android.support.v4.media.description.MEDIA_URI");
                    extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = extras;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                mediaDescriptionCompat.f384o = objCreateFromParcel;
                return mediaDescriptionCompat;
            case 12:
                return new MediaMetadataCompat(parcel);
            case 13:
                return new MediaSessionCompat$QueueItem(parcel);
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                mediaSessionCompat$ResultReceiverWrapper.f390a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return mediaSessionCompat$ResultReceiverWrapper;
            case 15:
                final Parcelable parcelable2 = parcel.readParcelable(null);
                return new Parcelable(parcelable2) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new ww0(15);

                    /* JADX INFO: renamed from: a */
                    public final Object f391a;

                    {
                        this.f391a = parcelable2;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        Object obj2 = ((MediaSessionCompat$Token) obj).f391a;
                        Object obj3 = this.f391a;
                        if (obj3 == null) {
                            return obj2 == null;
                        }
                        if (obj2 == null) {
                            return false;
                        }
                        return obj3.equals(obj2);
                    }

                    public final int hashCode() {
                        Object obj = this.f391a;
                        if (obj == null) {
                            return 0;
                        }
                        return obj.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i8) {
                        parcel2.writeParcelable((Parcelable) this.f391a, i8);
                    }
                };
            case 16:
                kq1 kq1Var = new kq1();
                kq1Var.f6905a = parcel.readInt();
                kq1Var.f6906b = (yv1) parcel.readParcelable(kq1.class.getClassLoader());
                return kq1Var;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                ar1 ar1Var = new ar1(parcel);
                ar1Var.f944a = parcel.readInt();
                return ar1Var;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new ParcelImpl(parcel);
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f392a = parcel.readInt();
                parcelableVolumeInfo.f394c = parcel.readInt();
                parcelableVolumeInfo.f395d = parcel.readInt();
                parcelableVolumeInfo.f396e = parcel.readInt();
                parcelableVolumeInfo.f393b = parcel.readInt();
                return parcelableVolumeInfo;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                int iM2532Z8 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z8) {
                    int i8 = parcel.readInt();
                    if (((char) i8) != 1) {
                        e20.m2527U(parcel, i8);
                    } else {
                        pendingIntent2 = (PendingIntent) e20.m2551j(parcel, i8, PendingIntent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z8);
                return new nw1(pendingIntent2);
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                int iM2532Z9 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z9) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 1) {
                        e20.m2527U(parcel, i9);
                    } else {
                        pendingIntent = (PendingIntent) e20.m2551j(parcel, i9, PendingIntent.CREATOR);
                    }
                }
                e20.m2563s(parcel, iM2532Z9);
                return new ow1(pendingIntent);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                return new PlaybackStateCompat(parcel);
            case 23:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 24:
                int iM2532Z10 = e20.m2532Z(parcel);
                String strM2553k4 = "";
                byte[] bArrM2545g2 = null;
                byte[] bArrM2545g3 = null;
                String strM2553k5 = null;
                String strM2553k6 = null;
                while (parcel.dataPosition() < iM2532Z10) {
                    int i10 = parcel.readInt();
                    char c4 = (char) i10;
                    if (c4 == 1) {
                        bArrM2545g2 = e20.m2545g(parcel, i10);
                    } else if (c4 == 2) {
                        bArrM2545g3 = e20.m2545g(parcel, i10);
                    } else if (c4 == 3) {
                        strM2553k5 = e20.m2553k(parcel, i10);
                    } else if (c4 == 4) {
                        strM2553k6 = e20.m2553k(parcel, i10);
                    } else if (c4 != 5) {
                        e20.m2527U(parcel, i10);
                    } else {
                        strM2553k4 = e20.m2553k(parcel, i10);
                    }
                }
                e20.m2563s(parcel, iM2532Z10);
                return new f62(bArrM2545g2, bArrM2545g3, strM2553k5, strM2553k6, strM2553k4);
            case 25:
                int iM2532Z11 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z11) {
                    e20.m2527U(parcel, parcel.readInt());
                }
                e20.m2563s(parcel, iM2532Z11);
                return new g62();
            case 26:
                int iM2532Z12 = e20.m2532Z(parcel);
                byte[] bArrM2545g4 = null;
                String strM2553k7 = null;
                while (parcel.dataPosition() < iM2532Z12) {
                    int i11 = parcel.readInt();
                    char c5 = (char) i11;
                    if (c5 == 1) {
                        bArrM2545g = e20.m2545g(parcel, i11);
                    } else if (c5 == 2) {
                        bArrM2545g4 = e20.m2545g(parcel, i11);
                    } else if (c5 != 3) {
                        e20.m2527U(parcel, i11);
                    } else {
                        strM2553k7 = e20.m2553k(parcel, i11);
                    }
                }
                e20.m2563s(parcel, iM2532Z12);
                return new h62(bArrM2545g, bArrM2545g4, strM2553k7);
            case 27:
                int iM2532Z13 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z13) {
                    e20.m2527U(parcel, parcel.readInt());
                }
                e20.m2563s(parcel, iM2532Z13);
                return new i62();
            case 28:
                int iM2532Z14 = e20.m2532Z(parcel);
                List listM2555l = Collections.EMPTY_LIST;
                String strM2553k8 = "";
                String strM2553k9 = strM2553k8;
                String strM2553k10 = strM2553k9;
                String strM2553k11 = strM2553k10;
                byte[] bArrM2545g5 = null;
                byte[] bArrM2545g6 = null;
                while (parcel.dataPosition() < iM2532Z14) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            bArrM2545g5 = e20.m2545g(parcel, i12);
                            break;
                        case 2:
                            bArrM2545g6 = e20.m2545g(parcel, i12);
                            break;
                        case 3:
                            strM2553k8 = e20.m2553k(parcel, i12);
                            break;
                        case 4:
                            strM2553k9 = e20.m2553k(parcel, i12);
                            break;
                        case 5:
                            listM2555l = e20.m2555l(parcel, i12);
                            break;
                        case 6:
                            strM2553k10 = e20.m2553k(parcel, i12);
                            break;
                        case 7:
                            strM2553k11 = e20.m2553k(parcel, i12);
                            break;
                        default:
                            e20.m2527U(parcel, i12);
                            break;
                    }
                }
                e20.m2563s(parcel, iM2532Z14);
                return new k62(bArrM2545g5, bArrM2545g6, strM2553k8, strM2553k9, listM2555l, strM2553k10, strM2553k11);
            default:
                int iM2532Z15 = e20.m2532Z(parcel);
                while (parcel.dataPosition() < iM2532Z15) {
                    e20.m2527U(parcel, parcel.readInt());
                }
                e20.m2563s(parcel, iM2532Z15);
                return new l62();
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f14135a) {
            case 0:
                return new GetCredentialRequest[i];
            case 1:
                return new yw0[i];
            case 2:
                return new cx0[i];
            case 3:
                return new dx0[i];
            case 4:
                return new ImportCredentialsForDeviceSetupRequest[i];
            case 5:
                return new h41[i];
            case 6:
                return new ImportCredentialsRequest[i];
            case 7:
                return new u61[i];
            case 8:
                return new bd1[i];
            case 9:
                return new nj1[i];
            case 10:
                return new MediaBrowserCompat$MediaItem[i];
            case 11:
                return new MediaDescriptionCompat[i];
            case 12:
                return new MediaMetadataCompat[i];
            case 13:
                return new MediaSessionCompat$QueueItem[i];
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return new MediaSessionCompat$ResultReceiverWrapper[i];
            case 15:
                return new MediaSessionCompat$Token[i];
            case 16:
                return new kq1[i];
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new ar1[i];
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new ParcelImpl[i];
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                return new ParcelableVolumeInfo[i];
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                return new nw1[i];
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return new ow1[i];
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                return new PlaybackStateCompat[i];
            case 23:
                return new RatingCompat[i];
            case 24:
                return new f62[i];
            case 25:
                return new g62[i];
            case 26:
                return new h62[i];
            case 27:
                return new i62[i];
            case 28:
                return new k62[i];
            default:
                return new l62[i];
        }
    }
}
