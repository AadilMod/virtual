package com.aadil.virtual.helper;

import p000.al2;
import p000.mb1;

/* JADX INFO: loaded from: classes.dex */
public final class NativeBridge {
    public static final int IDX_DECRYPT = 3;
    public static final int IDX_ENCRYPT = 2;
    public static final int IDX_LINK = 1;
    public static final int IDX_POST = 5;
    public static final int IDX_UPDATE = 4;
    public static final NativeBridge INSTANCE = new NativeBridge();
    private static final String LIB = "AadilVirtual";
    public static final int STR_DF_EMAIL = 12;
    public static final int STR_DF_KEY = 13;
    public static final int STR_DF_PROJECT = 14;
    private static volatile boolean loaded;

    private NativeBridge() {
    }

    private final void ensureLoaded() {
        if (loaded) {
            return;
        }
        System.loadLibrary(LIB);
        loaded = true;
    }

    public static /* synthetic */ String getKotlinData$default(NativeBridge nativeBridge, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        return nativeBridge.getKotlinData(i, str, str2, str3, str4);
    }

    public static final native String getNativeData(int i, String str, String str2, String str3, String str4);

    public static final native String getNativeString(int i);

    public final String decrypt(String str) {
        if (str == null || al2.m260O(str)) {
            return null;
        }
        return getKotlinData$default(this, 3, al2.m275d0(str).toString(), null, null, null, 28, null);
    }

    public final String getKotlinData(int i, String str, String str2, String str3, String str4) {
        try {
            ensureLoaded();
            String nativeData = getNativeData(i, str, str2, str3, str4);
            if (al2.m260O(nativeData)) {
                return null;
            }
            return nativeData;
        } catch (Throwable unused) {
        }
    }

    public final String getKotlinString(int i) {
        try {
            ensureLoaded();
            String nativeString = getNativeString(i);
            if (al2.m260O(nativeString)) {
                return null;
            }
            return nativeString;
        } catch (Throwable unused) {
        }
    }

    public final Boolean updateRequired(int i) {
        String kotlinData$default = getKotlinData$default(this, 4, String.valueOf(i), null, null, null, 28, null);
        if (mb1.m5298b(kotlinData$default, "1")) {
            return Boolean.TRUE;
        }
        if (mb1.m5298b(kotlinData$default, "0")) {
            return Boolean.FALSE;
        }
        return null;
    }
}
