package p000;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: renamed from: x6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1012x6 extends ks0 implements InterfaceC0060b7 {

    /* JADX INFO: renamed from: F */
    public LayoutInflaterFactory2C0752q7 f14257F;

    public AbstractActivityC1012x6() {
        ((ev1) this.f8038d.f3683c).m2825I("androidx:appcompat", new C0938v6(this));
        m5465k(new C0975w6(this));
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m5467m();
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        layoutInflaterFactory2C0752q7.m6676u();
        ((ViewGroup) layoutInflaterFactory2C0752q7.f10746G.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C0752q7.f10781s.m5264a(layoutInflaterFactory2C0752q7.f10780r.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0191  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01df  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:127:0x0210  */
    /* JADX WARN: Code duplicated, block: B:129:0x021a  */
    /* JADX WARN: Code duplicated, block: B:130:0x021e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0221 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x023b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    /* JADX WARN: Code duplicated, block: B:84:0x013f  */
    /* JADX WARN: Code duplicated, block: B:87:0x014b  */
    /* JADX WARN: Code duplicated, block: B:90:0x015a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0169  */
    /* JADX WARN: Code duplicated, block: B:96:0x0178  */
    /* JADX WARN: Code duplicated, block: B:99:0x0183  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        Configuration configuration3;
        C0622mx c0622mx;
        Resources.Theme theme;
        Method method;
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        LocaleList locales;
        LocaleList locales2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        layoutInflaterFactory2C0752q7.f10759T = true;
        int i37 = layoutInflaterFactory2C0752q7.f10763X;
        if (i37 == -100) {
            i37 = AbstractC0450i7.f5399b;
        }
        int iM6662A = layoutInflaterFactory2C0752q7.m6662A(context, i37);
        if (AbstractC0450i7.m3977a(context) && AbstractC0450i7.m3977a(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (AbstractC0450i7.f5406o) {
                    try {
                        ef1 ef1Var = AbstractC0450i7.f5400c;
                        if (ef1Var == null) {
                            if (AbstractC0450i7.f5401d == null) {
                                AbstractC0450i7.f5401d = ef1.m2696a(e20.m2517J(context));
                            }
                            if (!AbstractC0450i7.f5401d.f3481a.f3911a.isEmpty()) {
                                AbstractC0450i7.f5400c = AbstractC0450i7.f5401d;
                            }
                        } else if (!ef1Var.equals(AbstractC0450i7.f5401d)) {
                            ef1 ef1Var2 = AbstractC0450i7.f5400c;
                            AbstractC0450i7.f5401d = ef1Var2;
                            e20.m2512E(context, ef1Var2.f3481a.f3911a.toLanguageTags());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!AbstractC0450i7.f5403f) {
                AbstractC0450i7.f5398a.execute(new RunnableC0339f7(context, 0));
            }
        }
        ef1 ef1VarM6660n = LayoutInflaterFactory2C0752q7.m6660n(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C0752q7.m6661r(context, iM6662A, ef1VarM6660n, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof C0622mx) {
                    try {
                        ((C0622mx) context).m5476a(LayoutInflaterFactory2C0752q7.m6661r(context, iM6662A, ef1VarM6660n, null, false));
                    } catch (IllegalStateException unused2) {
                        if (LayoutInflaterFactory2C0752q7.f10739o0) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            if (configuration.equals(configuration2)) {
                                configuration3 = null;
                            } else {
                                configuration3 = new Configuration();
                                configuration3.fontScale = 0.0f;
                                if (configuration.diff(configuration2) != 0) {
                                    f = configuration.fontScale;
                                    f2 = configuration2.fontScale;
                                    if (f != f2) {
                                        configuration3.fontScale = f2;
                                    }
                                    i = configuration.mcc;
                                    i2 = configuration2.mcc;
                                    if (i != i2) {
                                        configuration3.mcc = i2;
                                    }
                                    i3 = configuration.mnc;
                                    i4 = configuration2.mnc;
                                    if (i3 != i4) {
                                        configuration3.mnc = i4;
                                    }
                                    locales = configuration.getLocales();
                                    locales2 = configuration2.getLocales();
                                    if (!locales.equals(locales2)) {
                                        configuration3.setLocales(locales2);
                                        configuration3.locale = configuration2.locale;
                                    }
                                    i5 = configuration.touchscreen;
                                    i6 = configuration2.touchscreen;
                                    if (i5 != i6) {
                                        configuration3.touchscreen = i6;
                                    }
                                    i7 = configuration.keyboard;
                                    i8 = configuration2.keyboard;
                                    if (i7 != i8) {
                                        configuration3.keyboard = i8;
                                    }
                                    i9 = configuration.keyboardHidden;
                                    i10 = configuration2.keyboardHidden;
                                    if (i9 != i10) {
                                        configuration3.keyboardHidden = i10;
                                    }
                                    i11 = configuration.navigation;
                                    i12 = configuration2.navigation;
                                    if (i11 != i12) {
                                        configuration3.navigation = i12;
                                    }
                                    i13 = configuration.navigationHidden;
                                    i14 = configuration2.navigationHidden;
                                    if (i13 != i14) {
                                        configuration3.navigationHidden = i14;
                                    }
                                    i15 = configuration.orientation;
                                    i16 = configuration2.orientation;
                                    if (i15 != i16) {
                                        configuration3.orientation = i16;
                                    }
                                    i17 = configuration.screenLayout & 15;
                                    i18 = configuration2.screenLayout & 15;
                                    if (i17 != i18) {
                                        configuration3.screenLayout |= i18;
                                    }
                                    i19 = configuration.screenLayout & 192;
                                    i20 = configuration2.screenLayout & 192;
                                    if (i19 != i20) {
                                        configuration3.screenLayout |= i20;
                                    }
                                    i21 = configuration.screenLayout & 48;
                                    i22 = configuration2.screenLayout & 48;
                                    if (i21 != i22) {
                                        configuration3.screenLayout |= i22;
                                    }
                                    i23 = configuration.screenLayout & 768;
                                    i24 = configuration2.screenLayout & 768;
                                    if (i23 != i24) {
                                        configuration3.screenLayout |= i24;
                                    }
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                            configuration3.colorMode |= configuration2.colorMode & 3;
                                        }
                                        if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                            configuration3.colorMode |= configuration2.colorMode & 12;
                                        }
                                    }
                                    i25 = configuration.uiMode & 15;
                                    i26 = configuration2.uiMode & 15;
                                    if (i25 != i26) {
                                        configuration3.uiMode |= i26;
                                    }
                                    i27 = configuration.uiMode & 48;
                                    i28 = configuration2.uiMode & 48;
                                    if (i27 != i28) {
                                        configuration3.uiMode |= i28;
                                    }
                                    i29 = configuration.screenWidthDp;
                                    i30 = configuration2.screenWidthDp;
                                    if (i29 != i30) {
                                        configuration3.screenWidthDp = i30;
                                    }
                                    i31 = configuration.screenHeightDp;
                                    i32 = configuration2.screenHeightDp;
                                    if (i31 != i32) {
                                        configuration3.screenHeightDp = i32;
                                    }
                                    i33 = configuration.smallestScreenWidthDp;
                                    i34 = configuration2.smallestScreenWidthDp;
                                    if (i33 != i34) {
                                        configuration3.smallestScreenWidthDp = i34;
                                    }
                                    i35 = configuration.densityDpi;
                                    i36 = configuration2.densityDpi;
                                    if (i35 != i36) {
                                        configuration3.densityDpi = i36;
                                    }
                                }
                            }
                            Configuration configurationM6661r = LayoutInflaterFactory2C0752q7.m6661r(context, iM6662A, ef1VarM6660n, configuration3, true);
                            c0622mx = new C0622mx(context, com.aadil.virtual.R.style.Theme_AppCompat_Empty);
                            c0622mx.m5476a(configurationM6661r);
                            try {
                                if (context.getTheme() != null) {
                                    theme = c0622mx.getTheme();
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        AbstractC0978w9.m8201e(theme);
                                    } else {
                                        synchronized (xx0.f14614p) {
                                            if (!xx0.f14616r) {
                                                try {
                                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                                    xx0.f14615q = declaredMethod;
                                                    declaredMethod.setAccessible(true);
                                                } catch (NoSuchMethodException unused3) {
                                                }
                                                xx0.f14616r = true;
                                            }
                                            method = xx0.f14615q;
                                            if (method != null) {
                                                try {
                                                    method.invoke(theme, null);
                                                } catch (IllegalAccessException | InvocationTargetException unused4) {
                                                    xx0.f14615q = null;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (NullPointerException unused5) {
                            }
                            context = c0622mx;
                        }
                    }
                } else if (LayoutInflaterFactory2C0752q7.f10739o0) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f2 = configuration2.fontScale;
                            if (f != f2) {
                                configuration3.fontScale = f2;
                            }
                            i = configuration.mcc;
                            i2 = configuration2.mcc;
                            if (i != i2) {
                                configuration3.mcc = i2;
                            }
                            i3 = configuration.mnc;
                            i4 = configuration2.mnc;
                            if (i3 != i4) {
                                configuration3.mnc = i4;
                            }
                            locales = configuration.getLocales();
                            locales2 = configuration2.getLocales();
                            if (!locales.equals(locales2)) {
                                configuration3.setLocales(locales2);
                                configuration3.locale = configuration2.locale;
                            }
                            i5 = configuration.touchscreen;
                            i6 = configuration2.touchscreen;
                            if (i5 != i6) {
                                configuration3.touchscreen = i6;
                            }
                            i7 = configuration.keyboard;
                            i8 = configuration2.keyboard;
                            if (i7 != i8) {
                                configuration3.keyboard = i8;
                            }
                            i9 = configuration.keyboardHidden;
                            i10 = configuration2.keyboardHidden;
                            if (i9 != i10) {
                                configuration3.keyboardHidden = i10;
                            }
                            i11 = configuration.navigation;
                            i12 = configuration2.navigation;
                            if (i11 != i12) {
                                configuration3.navigation = i12;
                            }
                            i13 = configuration.navigationHidden;
                            i14 = configuration2.navigationHidden;
                            if (i13 != i14) {
                                configuration3.navigationHidden = i14;
                            }
                            i15 = configuration.orientation;
                            i16 = configuration2.orientation;
                            if (i15 != i16) {
                                configuration3.orientation = i16;
                            }
                            i17 = configuration.screenLayout & 15;
                            i18 = configuration2.screenLayout & 15;
                            if (i17 != i18) {
                                configuration3.screenLayout |= i18;
                            }
                            i19 = configuration.screenLayout & 192;
                            i20 = configuration2.screenLayout & 192;
                            if (i19 != i20) {
                                configuration3.screenLayout |= i20;
                            }
                            i21 = configuration.screenLayout & 48;
                            i22 = configuration2.screenLayout & 48;
                            if (i21 != i22) {
                                configuration3.screenLayout |= i22;
                            }
                            i23 = configuration.screenLayout & 768;
                            i24 = configuration2.screenLayout & 768;
                            if (i23 != i24) {
                                configuration3.screenLayout |= i24;
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                    configuration3.colorMode |= configuration2.colorMode & 3;
                                }
                                if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                    configuration3.colorMode |= configuration2.colorMode & 12;
                                }
                            }
                            i25 = configuration.uiMode & 15;
                            i26 = configuration2.uiMode & 15;
                            if (i25 != i26) {
                                configuration3.uiMode |= i26;
                            }
                            i27 = configuration.uiMode & 48;
                            i28 = configuration2.uiMode & 48;
                            if (i27 != i28) {
                                configuration3.uiMode |= i28;
                            }
                            i29 = configuration.screenWidthDp;
                            i30 = configuration2.screenWidthDp;
                            if (i29 != i30) {
                                configuration3.screenWidthDp = i30;
                            }
                            i31 = configuration.screenHeightDp;
                            i32 = configuration2.screenHeightDp;
                            if (i31 != i32) {
                                configuration3.screenHeightDp = i32;
                            }
                            i33 = configuration.smallestScreenWidthDp;
                            i34 = configuration2.smallestScreenWidthDp;
                            if (i33 != i34) {
                                configuration3.smallestScreenWidthDp = i34;
                            }
                            i35 = configuration.densityDpi;
                            i36 = configuration2.densityDpi;
                            if (i35 != i36) {
                                configuration3.densityDpi = i36;
                            }
                        }
                    } else {
                        configuration3 = null;
                    }
                    Configuration configurationM6661r2 = LayoutInflaterFactory2C0752q7.m6661r(context, iM6662A, ef1VarM6660n, configuration3, true);
                    c0622mx = new C0622mx(context, com.aadil.virtual.R.style.Theme_AppCompat_Empty);
                    c0622mx.m5476a(configurationM6661r2);
                    if (context.getTheme() != null) {
                        theme = c0622mx.getTheme();
                        if (Build.VERSION.SDK_INT >= 29) {
                            AbstractC0978w9.m8201e(theme);
                        } else {
                            synchronized (xx0.f14614p) {
                                if (!xx0.f14616r) {
                                    Method declaredMethod2 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    xx0.f14615q = declaredMethod2;
                                    declaredMethod2.setAccessible(true);
                                    xx0.f14616r = true;
                                }
                                method = xx0.f14615q;
                                if (method != null) {
                                    method.invoke(theme, null);
                                }
                            }
                        }
                    }
                    context = c0622mx;
                }
            }
        } else if (context instanceof C0622mx) {
            ((C0622mx) context).m5476a(LayoutInflaterFactory2C0752q7.m6661r(context, iM6662A, ef1VarM6660n, null, false));
        } else if (LayoutInflaterFactory2C0752q7.f10739o0) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f = configuration.fontScale;
                    f2 = configuration2.fontScale;
                    if (f != f2) {
                        configuration3.fontScale = f2;
                    }
                    i = configuration.mcc;
                    i2 = configuration2.mcc;
                    if (i != i2) {
                        configuration3.mcc = i2;
                    }
                    i3 = configuration.mnc;
                    i4 = configuration2.mnc;
                    if (i3 != i4) {
                        configuration3.mnc = i4;
                    }
                    locales = configuration.getLocales();
                    locales2 = configuration2.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration3.setLocales(locales2);
                        configuration3.locale = configuration2.locale;
                    }
                    i5 = configuration.touchscreen;
                    i6 = configuration2.touchscreen;
                    if (i5 != i6) {
                        configuration3.touchscreen = i6;
                    }
                    i7 = configuration.keyboard;
                    i8 = configuration2.keyboard;
                    if (i7 != i8) {
                        configuration3.keyboard = i8;
                    }
                    i9 = configuration.keyboardHidden;
                    i10 = configuration2.keyboardHidden;
                    if (i9 != i10) {
                        configuration3.keyboardHidden = i10;
                    }
                    i11 = configuration.navigation;
                    i12 = configuration2.navigation;
                    if (i11 != i12) {
                        configuration3.navigation = i12;
                    }
                    i13 = configuration.navigationHidden;
                    i14 = configuration2.navigationHidden;
                    if (i13 != i14) {
                        configuration3.navigationHidden = i14;
                    }
                    i15 = configuration.orientation;
                    i16 = configuration2.orientation;
                    if (i15 != i16) {
                        configuration3.orientation = i16;
                    }
                    i17 = configuration.screenLayout & 15;
                    i18 = configuration2.screenLayout & 15;
                    if (i17 != i18) {
                        configuration3.screenLayout |= i18;
                    }
                    i19 = configuration.screenLayout & 192;
                    i20 = configuration2.screenLayout & 192;
                    if (i19 != i20) {
                        configuration3.screenLayout |= i20;
                    }
                    i21 = configuration.screenLayout & 48;
                    i22 = configuration2.screenLayout & 48;
                    if (i21 != i22) {
                        configuration3.screenLayout |= i22;
                    }
                    i23 = configuration.screenLayout & 768;
                    i24 = configuration2.screenLayout & 768;
                    if (i23 != i24) {
                        configuration3.screenLayout |= i24;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                            configuration3.colorMode |= configuration2.colorMode & 3;
                        }
                        if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                            configuration3.colorMode |= configuration2.colorMode & 12;
                        }
                    }
                    i25 = configuration.uiMode & 15;
                    i26 = configuration2.uiMode & 15;
                    if (i25 != i26) {
                        configuration3.uiMode |= i26;
                    }
                    i27 = configuration.uiMode & 48;
                    i28 = configuration2.uiMode & 48;
                    if (i27 != i28) {
                        configuration3.uiMode |= i28;
                    }
                    i29 = configuration.screenWidthDp;
                    i30 = configuration2.screenWidthDp;
                    if (i29 != i30) {
                        configuration3.screenWidthDp = i30;
                    }
                    i31 = configuration.screenHeightDp;
                    i32 = configuration2.screenHeightDp;
                    if (i31 != i32) {
                        configuration3.screenHeightDp = i32;
                    }
                    i33 = configuration.smallestScreenWidthDp;
                    i34 = configuration2.smallestScreenWidthDp;
                    if (i33 != i34) {
                        configuration3.smallestScreenWidthDp = i34;
                    }
                    i35 = configuration.densityDpi;
                    i36 = configuration2.densityDpi;
                    if (i35 != i36) {
                        configuration3.densityDpi = i36;
                    }
                }
            } else {
                configuration3 = null;
            }
            Configuration configurationM6661r3 = LayoutInflaterFactory2C0752q7.m6661r(context, iM6662A, ef1VarM6660n, configuration3, true);
            c0622mx = new C0622mx(context, com.aadil.virtual.R.style.Theme_AppCompat_Empty);
            c0622mx.m5476a(configurationM6661r3);
            if (context.getTheme() != null) {
                theme = c0622mx.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC0978w9.m8201e(theme);
                } else {
                    synchronized (xx0.f14614p) {
                        if (!xx0.f14616r) {
                            Method declaredMethod3 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            xx0.f14615q = declaredMethod3;
                            declaredMethod3.setAccessible(true);
                            xx0.f14616r = true;
                        }
                        method = xx0.f14615q;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    }
                }
            }
            context = c0622mx;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        ((LayoutInflaterFactory2C0752q7) m8477p()).m6680y();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // p000.AbstractActivityC0582lu, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((LayoutInflaterFactory2C0752q7) m8477p()).m6680y();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        layoutInflaterFactory2C0752q7.m6676u();
        return layoutInflaterFactory2C0752q7.f10780r.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        if (layoutInflaterFactory2C0752q7.f10783u == null) {
            layoutInflaterFactory2C0752q7.m6680y();
            v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
            layoutInflaterFactory2C0752q7.f10783u = new an2(v13Var != null ? v13Var.m7868b() : layoutInflaterFactory2C0752q7.f10779q);
        }
        return layoutInflaterFactory2C0752q7.f10783u;
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        if (layoutInflaterFactory2C0752q7.f10782t != null) {
            layoutInflaterFactory2C0752q7.m6680y();
            layoutInflaterFactory2C0752q7.f10782t.getClass();
            layoutInflaterFactory2C0752q7.m6681z(0);
        }
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        if (layoutInflaterFactory2C0752q7.f10750K && layoutInflaterFactory2C0752q7.f10745F) {
            layoutInflaterFactory2C0752q7.m6680y();
            v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
            if (v13Var != null) {
                v13Var.m7871e(v13Var.f13088a.getResources().getBoolean(com.aadil.virtual.R.bool.abc_action_bar_embed_tabs));
            }
        }
        C0902u7 c0902u7M7646a = C0902u7.m7646a();
        Context context = layoutInflaterFactory2C0752q7.f10779q;
        synchronized (c0902u7M7646a) {
            u82 u82Var = c0902u7M7646a.f12683a;
            synchronized (u82Var) {
                ig1 ig1Var = (ig1) u82Var.f12701b.get(context);
                if (ig1Var != null) {
                    ig1Var.m4088a();
                }
            }
        }
        layoutInflaterFactory2C0752q7.f10762W = new Configuration(layoutInflaterFactory2C0752q7.f10779q.getResources().getConfiguration());
        layoutInflaterFactory2C0752q7.m6669l(false, false);
    }

    @Override // p000.ks0, android.app.Activity
    public void onDestroy() throws Exception {
        super.onDestroy();
        m8477p().mo3980c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // p000.ks0, p000.AbstractActivityC0619mu, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent intentM1250o;
        if (!super.onMenuItemSelected(i, menuItem)) {
            LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
            layoutInflaterFactory2C0752q7.m6680y();
            v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
            if (menuItem.getItemId() != 16908332 || v13Var == null || (((rr2) v13Var.f13092e).f11648b & 4) == 0 || (intentM1250o = by0.m1250o(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(intentM1250o)) {
                navigateUpTo(intentM1250o);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentM1250o2 = by0.m1250o(this);
            if (intentM1250o2 == null) {
                intentM1250o2 = by0.m1250o(this);
            }
            if (intentM1250o2 != null) {
                ComponentName component = intentM1250o2.getComponent();
                if (component == null) {
                    component = intentM1250o2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent intentM1251p = by0.m1251p(this, component);
                    while (intentM1251p != null) {
                        arrayList.add(size, intentM1251p);
                        intentM1251p = by0.m1251p(this, intentM1251p.getComponent());
                    }
                    arrayList.add(intentM1250o2);
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            if (arrayList.isEmpty()) {
                C0933v1.m7860g("No intents added to TaskStackBuilder; cannot startActivities");
                return false;
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C0752q7) m8477p()).m6676u();
    }

    @Override // p000.ks0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        layoutInflaterFactory2C0752q7.m6680y();
        v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
        if (v13Var != null) {
            v13Var.f13107t = true;
        }
    }

    @Override // p000.ks0, android.app.Activity
    public void onStart() {
        super.onStart();
        ((LayoutInflaterFactory2C0752q7) m8477p()).m6669l(true, false);
    }

    @Override // p000.ks0, android.app.Activity
    public void onStop() {
        super.onStop();
        LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7 = (LayoutInflaterFactory2C0752q7) m8477p();
        layoutInflaterFactory2C0752q7.m6680y();
        v13 v13Var = layoutInflaterFactory2C0752q7.f10782t;
        if (v13Var != null) {
            v13Var.f13107t = false;
            ba0 ba0Var = v13Var.f13106s;
            if (ba0Var != null) {
                ba0Var.m998a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m8477p().mo3985j(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        ((LayoutInflaterFactory2C0752q7) m8477p()).m6680y();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC0450i7 m8477p() {
        if (this.f14257F == null) {
            ExecutorC0376g7 executorC0376g7 = AbstractC0450i7.f5398a;
            this.f14257F = new LayoutInflaterFactory2C0752q7(this, null, this, this);
        }
        return this.f14257F;
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity
    public final void setContentView(int i) {
        m5467m();
        m8477p().mo3982f(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((LayoutInflaterFactory2C0752q7) m8477p()).f10764Y = i;
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity
    public void setContentView(View view) {
        m5467m();
        m8477p().mo3983g(view);
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m5467m();
        m8477p().mo3984i(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }
}
