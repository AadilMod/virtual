package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class rt2 extends gf2 {
    /* JADX INFO: renamed from: S */
    public static Font m7085S(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM7086V = m7086V(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iM7086V2 = m7086V(fontStyle, font2.getStyle());
            if (iM7086V2 < iM7086V) {
                font = font2;
                iM7086V = iM7086V2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: V */
    public static int m7086V(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    /* JADX INFO: renamed from: T */
    public final FontFamily m7087T(pr0[] pr0VarArr, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (pr0 pr0Var : pr0VarArr) {
            if (Objects.equals(pr0Var.f10452a.getScheme(), "systemfont")) {
                fontBuild = mo7088U(pr0Var);
            } else {
                try {
                    Uri uri = pr0Var.f10452a;
                    String str = pr0Var.f10456e;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(pr0Var.f10454c).setSlant(pr0Var.f10455d ? 1 : 0).setTtcIndex(pr0Var.f10453b);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                    fontBuild = null;
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: U */
    public Font mo7088U(pr0 pr0Var) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: h */
    public final Typeface mo3370h(Context context, mr0 mr0Var, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (nr0 nr0Var : mr0Var.f7995a) {
                try {
                    Font fontBuild = new Font.Builder(resources, nr0Var.f8650f).setWeight(nr0Var.f8646b).setSlant(nr0Var.f8647c ? 1 : 0).setTtcIndex(nr0Var.f8649e).setFontVariationSettings(nr0Var.f8648d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m7085S(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: i */
    public final Typeface mo3371i(Context context, pr0[] pr0VarArr, int i) {
        try {
            FontFamily fontFamilyM7087T = m7087T(pr0VarArr, context.getContentResolver());
            if (fontFamilyM7087T == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyM7087T).setStyle(m7085S(fontFamilyM7087T, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: j */
    public final Typeface mo3372j(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM7087T = m7087T((pr0[]) list.get(0), contentResolver);
            if (fontFamilyM7087T == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM7087T);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamilyM7087T2 = m7087T((pr0[]) list.get(i2), contentResolver);
                if (fontFamilyM7087T2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM7087T2);
                }
            }
            return customFallbackBuilder.setStyle(m7085S(fontFamilyM7087T, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: k */
    public final Typeface mo3373k(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }
}
