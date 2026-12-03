package p000;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class st2 extends rt2 {
    @Override // p000.rt2
    /* JADX INFO: renamed from: U */
    public final Font mo7088U(pr0 pr0Var) {
        Font fontM5463d;
        Uri uri = pr0Var.f10452a;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = pr0Var.f10456e;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (fontM5463d = mt2.m5463d(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return fontM5463d;
                }
                try {
                    return new Font.Builder(fontM5463d).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
