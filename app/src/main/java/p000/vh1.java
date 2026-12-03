package p000;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: classes.dex */
public class vh1 implements hf2, tu1, wy1, vm2, xd2, fo1, my2, pa3, Continuation, yo3, md0, ro3, bo3 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ vh1 f13382b = new vh1(19);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13383a;

    public /* synthetic */ vh1(int i) {
        this.f13383a = i;
    }

    @Override // p000.ro3
    /* JADX INFO: renamed from: b */
    public hg3 mo2721b(za3 za3Var) throws GeneralSecurityException {
        gf3 gf3Var;
        switch (this.f13383a) {
            case 25:
                String str = (String) za3Var.f15363c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    pt1.m6581o("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    hd3 hd3Var = (hd3) za3Var.f15362b;
                    md3 md3Var = md3.f7734a;
                    int i = dd3.f2952a;
                    String strM6438x = p93.m6436w(hd3Var, md3.f7734a).m6438x();
                    pg3 pg3Var = (pg3) za3Var.f15364d;
                    if (pg3Var == pg3.f10317c) {
                        gf3Var = gf3.f4479o;
                    } else {
                        if (pg3Var != pg3.f10319e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
                        }
                        gf3Var = gf3.f4480p;
                    }
                    return new qj3(strM6438x, gf3Var);
                } catch (vd3 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
                }
            default:
                String str2 = (String) za3Var.f15363c;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    pt1.m6581o("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                    return null;
                }
                try {
                    hd3 hd3Var2 = (hd3) za3Var.f15362b;
                    md3 md3Var2 = md3.f7734a;
                    int i2 = dd3.f2952a;
                    return zx0.m9286H(t93.m7468x(hd3Var2, md3.f7734a), (pg3) za3Var.f15364d);
                } catch (vd3 e2) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
                }
        }
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) {
        switch (this.f13383a) {
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                dj3 dj3Var = (dj3) ye3Var;
                sa3 sa3Var = dj3Var.f3021k;
                z42 z42Var = dj3Var.f3020j;
                try {
                    yk3.m8876c();
                    return new yk3(((sa3) z42Var.f15249a).m7231b(), sa3Var.m7231b(), yk3.m8876c().getProvider());
                } catch (GeneralSecurityException unused) {
                    return new ia3(1, ((sa3) z42Var.f15249a).m7231b(), sa3Var.m7231b());
                }
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                qi3 qi3Var = (qi3) ye3Var;
                return new ia3(((sa3) qi3Var.f10995j.f15249a).m7231b(), qi3Var.f10996k);
            default:
                dj3 dj3Var2 = (dj3) ye3Var;
                sa3 sa3Var2 = dj3Var2.f3021k;
                z42 z42Var2 = dj3Var2.f3020j;
                xo3 xo3Var = fj3.f4008a;
                try {
                    yk3.m8876c();
                    return new yk3(((sa3) z42Var2.f15249a).m7231b(), sa3Var2.m7231b(), yk3.m8876c().getProvider());
                } catch (GeneralSecurityException unused2) {
                    return new ia3(1, ((sa3) z42Var2.f15249a).m7231b(), sa3Var2.m7231b());
                }
        }
    }

    @Override // p000.md0
    /* JADX INFO: renamed from: d */
    public int mo2401d(Context context) {
        return od0.m5846a(context, "com.google.android.gms.providerinstaller.dynamite");
    }

    /* JADX INFO: renamed from: e */
    public float mo2792e(float f) {
        return 1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00b5 A[Catch: all -> 0x003d, TryCatch #11 {all -> 0x003d, blocks: (B:10:0x002d, B:12:0x0039, B:52:0x00be, B:17:0x0042, B:19:0x0049, B:21:0x004f, B:26:0x0055, B:28:0x0059, B:31:0x0062, B:33:0x006a, B:36:0x0071, B:43:0x009d, B:44:0x00a5, B:39:0x0078, B:41:0x007e, B:42:0x008f, B:47:0x00a8, B:50:0x00ab, B:51:0x00b5, B:18:0x0045), top: B:148:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x018c  */
    @Override // p000.md0
    /* JADX INFO: renamed from: f */
    public int mo2403f(Context context, boolean z) {
        int i;
        Cursor cursor;
        try {
            synchronized (od0.class) {
                Boolean bool = od0.f8942c;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        od0.m5850e(classLoader);
                                    } catch (ld0 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!od0.m5848c(context)) {
                                        return 0;
                                    }
                                    if (od0.f8944e) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iM5849d = od0.m5849d(context, z, true);
                                                String str = od0.f8943d;
                                                if (str != null && !str.isEmpty()) {
                                                    ClassLoader classLoaderM8828G = ye3.m8828G();
                                                    if (classLoaderM8828G == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            kd0.m4711c();
                                                            String str2 = od0.f8943d;
                                                            do0.m2306i(str2);
                                                            classLoaderM8828G = kd0.m4710b(ClassLoader.getSystemClassLoader(), str2);
                                                        } else {
                                                            String str3 = od0.f8943d;
                                                            do0.m2306i(str3);
                                                            classLoaderM8828G = new rh3(str3, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    od0.m5850e(classLoaderM8828G);
                                                    declaredField.set(null, classLoaderM8828G);
                                                    od0.f8942c = bool2;
                                                    return iM5849d;
                                                }
                                                return iM5849d;
                                            } catch (ld0 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                od0.f8942c = bool;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        String string = e.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return od0.m5849d(context, z, false);
                    } catch (ld0 e2) {
                        String message = e2.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                wm3 wm3VarM5851f = od0.m5851f(context);
                try {
                    if (wm3VarM5851f == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelM7637g = wm3VarM5851f.m7637g(wm3VarM5851f.m7638h(), 6);
                        int i2 = parcelM7637g.readInt();
                        parcelM7637g.recycle();
                        if (i2 < 3) {
                            if (i2 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(context);
                                Parcel parcelM7638h = wm3VarM5851f.m7638h();
                                xf3.m8550c(parcelM7638h, iObjectWrapperWrap);
                                parcelM7638h.writeString("com.google.android.gms.providerinstaller.dynamite");
                                parcelM7638h.writeInt(z ? 1 : 0);
                                Parcel parcelM7637g2 = wm3VarM5851f.m7637g(parcelM7638h, 5);
                                i = parcelM7637g2.readInt();
                                parcelM7637g2.recycle();
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                IObjectWrapper iObjectWrapperWrap2 = ObjectWrapper.wrap(context);
                                Parcel parcelM7638h2 = wm3VarM5851f.m7638h();
                                xf3.m8550c(parcelM7638h2, iObjectWrapperWrap2);
                                parcelM7638h2.writeString("com.google.android.gms.providerinstaller.dynamite");
                                parcelM7638h2.writeInt(z ? 1 : 0);
                                Parcel parcelM7637g3 = wm3VarM5851f.m7637g(parcelM7638h2, 3);
                                i = parcelM7637g3.readInt();
                                parcelM7637g3.recycle();
                            }
                            return i;
                        }
                        ThreadLocal threadLocal = od0.f8947h;
                        hm3 hm3Var = (hm3) threadLocal.get();
                        if (hm3Var != null && (cursor = hm3Var.f5077a) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(wm3VarM5851f.m8291m(ObjectWrapper.wrap(context), z, ((Long) od0.f8948i.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    int i3 = cursor3.getInt(0);
                                    if (i3 > 0) {
                                        hm3 hm3Var2 = (hm3) threadLocal.get();
                                        if (hm3Var2 == null || hm3Var2.f5077a != null) {
                                            z2 = false;
                                        } else {
                                            hm3Var2.f5077a = cursor3;
                                        }
                                        cursor2 = z2 ? null : cursor3;
                                    }
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    return i3;
                                }
                            } catch (RemoteException e3) {
                                e = e3;
                                cursor2 = cursor3;
                                String message2 = e.getMessage();
                                StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                sb3.append("Failed to retrieve remote module version: ");
                                sb3.append(message2);
                                Log.w("DynamiteModule", sb3.toString());
                                if (cursor2 == null) {
                                    return 0;
                                }
                                cursor2.close();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        }
                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    } catch (RemoteException e4) {
                        e = e4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            try {
                do0.m2306i(context);
            } catch (Exception e5) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e5);
            }
            throw th4;
        }
    }

    @Override // p000.pa3
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Object mo2257g(String str, Provider provider) {
        return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
    }

    @Override // p000.vm2
    public Object get() {
        return ProxySelector.getDefault();
    }

    @Override // p000.hf2
    /* JADX INFO: renamed from: h */
    public boolean mo165h(Object obj) {
        ((uh1) obj).getClass();
        return true;
    }

    @Override // p000.hf2
    /* JADX INFO: renamed from: i */
    public int mo166i(Object obj) {
        ((ot1) ((uh1) obj)).getClass();
        try {
            Class.forName("android.app.Application", false, ot1.class.getClassLoader());
            return 8;
        } catch (Exception unused) {
            return 3;
        }
    }

    @Override // p000.my2
    /* JADX INFO: renamed from: j */
    public void mo2258j(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    /* JADX INFO: renamed from: k */
    public long m7995k() {
        switch (this.f13383a) {
            case 13:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }

    @Override // p000.wy1
    /* JADX INFO: renamed from: l */
    public boolean mo2725l(Object obj) {
        return true;
    }

    @Override // p000.my2
    /* JADX INFO: renamed from: n */
    public void mo2261n(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new uk2(if2Var.m4066j(Uri.class, InputStream.class), 0);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) throws IOException {
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            "Error making request: ".concat(String.valueOf(task.getException()));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public ry0 mo1127c(ye3 ye3Var) {
        switch (this.f13383a) {
            case 28:
                return cy0.m2065G((fi3) ye3Var);
            default:
                return dy0.m2473z((ni3) ye3Var);
        }
    }

    @Override // p000.tu1
    /* JADX INFO: renamed from: a */
    public void mo7229a(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // p000.xd2
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // p000.xd2
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
