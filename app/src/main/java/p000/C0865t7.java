package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.button.MaterialButton;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: t7 */
/* JADX INFO: loaded from: classes.dex */
public final class C0865t7 implements InterfaceC0656nu, fc3 {

    /* JADX INFO: renamed from: a */
    public Object f12272a;

    /* JADX INFO: renamed from: b */
    public Object f12273b;

    /* JADX INFO: renamed from: c */
    public Object f12274c;

    /* JADX INFO: renamed from: d */
    public Object f12275d;

    /* JADX INFO: renamed from: e */
    public Object f12276e;

    /* JADX INFO: renamed from: f */
    public Object f12277f;

    public C0865t7(int i) {
        switch (i) {
            case 8:
                this.f12272a = null;
                this.f12273b = null;
                this.f12274c = null;
                this.f12275d = null;
                this.f12276e = null;
                this.f12277f = ji3.f6202e;
                break;
            case 9:
                this.f12272a = null;
                this.f12273b = null;
                this.f12274c = null;
                this.f12275d = null;
                this.f12276e = ii3.f5597u;
                this.f12277f = null;
                break;
            default:
                this.f12272a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
                this.f12273b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.f12274c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
                this.f12275d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
                this.f12276e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f12277f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m7425i(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static ColorStateList m7426j(Context context, int i) {
        int iM4194c = iq2.m4194c(context, R.attr.colorControlHighlight);
        int iM4193b = iq2.m4193b(context, R.attr.colorButtonNormal);
        int[] iArr = iq2.f5733b;
        int[] iArr2 = iq2.f5735d;
        int iM8323b = AbstractC0997ws.m8323b(iM4194c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, iq2.f5734c, iq2.f5737f}, new int[]{iM4193b, iM8323b, AbstractC0997ws.m8323b(iM4194c, i), i});
    }

    /* JADX INFO: renamed from: m */
    public static LayerDrawable m7427m(u82 u82Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableM7661d = u82Var.m7661d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableM7661d2 = u82Var.m7661d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableM7661d instanceof BitmapDrawable) && drawableM7661d.getIntrinsicWidth() == dimensionPixelSize && drawableM7661d.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableM7661d;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableM7661d.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM7661d.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableM7661d2 instanceof BitmapDrawable) && drawableM7661d2.getIntrinsicWidth() == dimensionPixelSize && drawableM7661d2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableM7661d2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableM7661d2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM7661d2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    /* JADX INFO: renamed from: u */
    public static void m7428u(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = C0902u7.f12681b;
        }
        drawableMutate.setColorFilter(C0902u7.m7647c(i, mode));
    }

    /* JADX INFO: renamed from: A */
    public ki3 m7429A() throws GeneralSecurityException {
        if (((Integer) this.f12272a) == null) {
            xv2.m8669l("AES key size is not set");
            return null;
        }
        if (((Integer) this.f12273b) == null) {
            xv2.m8669l("HMAC key size is not set");
            return null;
        }
        if (((Integer) this.f12274c) == null) {
            xv2.m8669l("iv size is not set");
            return null;
        }
        Integer num = (Integer) this.f12275d;
        if (num == null) {
            xv2.m8669l("tag size is not set");
            return null;
        }
        if (((ii3) this.f12276e) == null) {
            xv2.m8669l("hash type is not set");
            return null;
        }
        int iIntValue = num.intValue();
        ii3 ii3Var = (ii3) this.f12276e;
        if (ii3Var == ii3.f5585c) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (ii3Var == ii3.f5586d) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (ii3Var == ii3.f5587e) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (ii3Var == ii3.f5588f) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (ii3Var != ii3.f5589m) {
                xv2.m8669l("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new ki3(((Integer) this.f12272a).intValue(), ((Integer) this.f12273b).intValue(), ((Integer) this.f12274c).intValue(), ((Integer) this.f12275d).intValue(), (ji3) this.f12277f, (ii3) this.f12276e);
    }

    /* JADX INFO: renamed from: B */
    public xl3 m7430B() throws GeneralSecurityException {
        ul3 ul3Var = (ul3) this.f12272a;
        if (ul3Var == null) {
            xv2.m8669l("Elliptic curve type is not set");
            return null;
        }
        if (((vl3) this.f12273b) == null) {
            xv2.m8669l("Hash type is not set");
            return null;
        }
        if (((hg3) this.f12275d) == null) {
            xv2.m8669l("DEM parameters are not set");
            return null;
        }
        ul3 ul3Var2 = ul3.f12870e;
        if (ul3Var != ul3Var2 && ((wl3) this.f12274c) == null) {
            xv2.m8669l("Point format is not set");
            return null;
        }
        if (ul3Var != ul3Var2 || ((wl3) this.f12274c) == null) {
            return new xl3((ul3) this.f12272a, (vl3) this.f12273b, (wl3) this.f12274c, (hg3) this.f12275d, (ii3) this.f12276e, (sa3) this.f12277f);
        }
        xv2.m8669l("For Curve25519 point format must not be set");
        return null;
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: a */
    public Object mo5687a(Class cls) {
        if (!((Set) this.f12272a).contains(d22.m2178a(cls))) {
            pt1.m6582p(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object objMo5687a = ((InterfaceC0656nu) this.f12277f).mo5687a(cls);
        if (!cls.equals(s12.class)) {
            return objMo5687a;
        }
        return new b92();
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: b */
    public d12 mo5688b(d22 d22Var) {
        if (((Set) this.f12276e).contains(d22Var)) {
            return ((InterfaceC0656nu) this.f12277f).mo5688b(d22Var);
        }
        pt1.m6582p(d22Var, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: c */
    public Set mo5689c(d22 d22Var) {
        if (((Set) this.f12275d).contains(d22Var)) {
            return ((InterfaceC0656nu) this.f12277f).mo5689c(d22Var);
        }
        pt1.m6582p(d22Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: d */
    public d12 mo5690d(Class cls) {
        return mo5692f(d22.m2178a(cls));
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: e */
    public vu1 mo5691e(d22 d22Var) {
        if (((Set) this.f12274c).contains(d22Var)) {
            return ((InterfaceC0656nu) this.f12277f).mo5691e(d22Var);
        }
        pt1.m6582p(d22Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: f */
    public d12 mo5692f(d22 d22Var) {
        if (((Set) this.f12273b).contains(d22Var)) {
            return ((InterfaceC0656nu) this.f12277f).mo5692f(d22Var);
        }
        pt1.m6582p(d22Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: g */
    public Object mo5693g(d22 d22Var) {
        if (((Set) this.f12272a).contains(d22Var)) {
            return ((InterfaceC0656nu) this.f12277f).mo5693g(d22Var);
        }
        pt1.m6582p(d22Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // p000.InterfaceC0656nu
    /* JADX INFO: renamed from: h */
    public vu1 mo5694h(Class cls) {
        return mo5691e(d22.m2178a(cls));
    }

    /* JADX INFO: renamed from: k */
    public lp2 m7431k(int i) {
        HashMap map = (HashMap) this.f12273b;
        lp2 lp2Var = (lp2) map.get(Integer.valueOf(i));
        if (lp2Var != null) {
            return lp2Var;
        }
        lp2 lp2Var2 = new lp2();
        map.put(Integer.valueOf(i), lp2Var2);
        return lp2Var2;
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public void mo821l(cc3 cc3Var) {
        String str = ((pc3) cc3Var).f10274b;
        sc3 sc3Var = new sc3((String) this.f12272a, (String) this.f12273b, (String) this.f12274c, (String) this.f12275d, str, 0);
        z42 z42Var = (z42) this.f12277f;
        s31 s31Var = new s31(z42Var, (sy2) this.f12276e, this);
        C0925uu c0925uu = (C0925uu) z42Var.f15249a;
        c0925uu.getClass();
        ac3 ac3Var = (ac3) c0925uu.f12994a;
        by0.m1234I(ac3Var.m6625t("/signupNewUser", (String) c0925uu.f12999f), sc3Var, s31Var, new tc3(), (ya3) ac3Var.f10622b);
    }

    /* JADX INFO: renamed from: n */
    public ColorStateList m7432n(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return by0.m1248m(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return by0.m1248m(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return m7426j(context, iq2.m4194c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return m7426j(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return m7426j(context, iq2.m4194c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return by0.m1248m(context, R.color.abc_tint_spinner);
            }
            if (m7425i((int[]) this.f12273b, i)) {
                return iq2.m4195d(context, R.attr.colorControlNormal);
            }
            if (m7425i((int[]) this.f12276e, i)) {
                return by0.m1248m(context, R.color.abc_tint_default);
            }
            if (m7425i((int[]) this.f12277f, i)) {
                return by0.m1248m(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return by0.m1248m(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListM4195d = iq2.m4195d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListM4195d == null || !colorStateListM4195d.isStateful()) {
            iArr[0] = iq2.f5733b;
            iArr2[0] = iq2.m4193b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = iq2.f5736e;
            iArr2[1] = iq2.m4194c(context, R.attr.colorControlActivated);
            iArr[2] = iq2.f5737f;
            iArr2[2] = iq2.m4194c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = iq2.f5733b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListM4195d.getColorForState(iArr3, 0);
            iArr[1] = iq2.f5736e;
            iArr2[1] = iq2.m4194c(context, R.attr.colorControlActivated);
            iArr[2] = iq2.f5737f;
            iArr2[2] = colorStateListM4195d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX INFO: renamed from: o */
    public boolean m7433o(int i) {
        return m7435q(i) != null;
    }

    /* JADX INFO: renamed from: p */
    public void m7434p(C0374g5 c0374g5) {
        EnumC0254cw enumC0254cwMo205i = c0374g5.f4360a.mo205i();
        xx0.m8677e(1, "GrpcCallProvider", "Current gRPC connectivity state: " + enumC0254cwMo205i, new Object[0]);
        if (((o51) this.f12275d) != null) {
            xx0.m8677e(1, "GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
            ((o51) this.f12275d).m5795q();
            this.f12275d = null;
        }
        if (enumC0254cwMo205i == EnumC0254cw.f2725a) {
            xx0.m8677e(1, "GrpcCallProvider", "Setting the connectivityAttemptTimer", new Object[0]);
            this.f12275d = ((C0980wb) this.f12273b).m8221b(EnumC0943vb.f13259n, 15000L, new r01(this, c0374g5, 3));
        }
        c0374g5.mo206j(enumC0254cwMo205i, new r01(this, c0374g5, 4));
    }

    /* JADX INFO: renamed from: q */
    public ip2 m7435q(int i) {
        lp2 lp2Var = (lp2) ((HashMap) this.f12273b).get(Integer.valueOf(i));
        if (lp2Var == null || lp2Var.f7399a == 0) {
            return (ip2) ((HashMap) ((na0) this.f12272a).f8323e).get(Integer.valueOf(i));
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public void m7436r(int i, jb0 jb0Var, kp1 kp1Var) {
        if (m7433o(i)) {
            lp2 lp2VarM7431k = m7431k(i);
            HashMap map = lp2VarM7431k.f7400b;
            if (((ja2) ((na0) this.f12272a).f8321c).m4433y(i).f2849a.mo907a(jb0Var)) {
                lp2VarM7431k.f7401c = true;
                map.put(jb0Var, vb0.f13262a);
            } else {
                lp2VarM7431k.f7401c = true;
                map.remove(jb0Var);
            }
            Set hashSet = (Set) ((HashMap) this.f12275d).get(jb0Var);
            if (hashSet == null) {
                hashSet = new HashSet();
                ((HashMap) this.f12275d).put(jb0Var, hashSet);
            }
            hashSet.add(Integer.valueOf(i));
            if (kp1Var != null) {
                ((HashMap) this.f12274c).put(jb0Var, kp1Var);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m7437s(int i) {
        HashMap map = (HashMap) this.f12273b;
        iw2.m4271v(map.get(Integer.valueOf(i)) != null && ((lp2) map.get(Integer.valueOf(i))).f7399a == 0, "Should only reset active targets", new Object[0]);
        map.put(Integer.valueOf(i), new lp2());
        Iterator it = ((ja2) ((na0) this.f12272a).f8321c).m4433y(i).iterator();
        while (true) {
            C0078bp c0078bp = (C0078bp) it;
            if (!((Iterator) c0078bp.f1368b).hasNext()) {
                return;
            } else {
                m7436r(i, (jb0) c0078bp.next(), null);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m7438t(String str, Bundle bundle, boolean z) {
        String str2;
        String strEncodeToString;
        int iM8472a;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        hm0 hm0Var = (hm0) this.f12272a;
        hm0Var.m3763b();
        bundle.putString("gmp_app_id", hm0Var.f5068c.f13459b);
        bundle.putString("gmsv", Integer.toString(((C0291dx) this.f12273b).m2412f()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((C0291dx) this.f12273b).m2409a());
        C0291dx c0291dx = (C0291dx) this.f12273b;
        synchronized (c0291dx) {
            try {
                if (((String) c0291dx.f3217f) == null) {
                    c0291dx.m2415i();
                }
                str2 = (String) c0291dx.f3217f;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("app_ver_name", str2);
        hm0 hm0Var2 = (hm0) this.f12272a;
        hm0Var2.m3763b();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(hm0Var2.f5067b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        if (z) {
            hm0 hm0Var3 = (hm0) this.f12272a;
            hm0Var3.m3763b();
            bundle.putString("Goog-Api-Key", hm0Var3.f5068c.f13458a);
        }
        try {
            String str3 = ((C0566le) Tasks.await(((ln0) ((mn0) this.f12277f)).m5107d())).f7200a;
            if (TextUtils.isEmpty(str3)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str3);
            }
        } catch (InterruptedException e) {
            e = e;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e2) {
            e = e2;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((ln0) ((mn0) this.f12277f)).m5106c()));
        bundle.putString("cliv", "fcm-26.0.1");
        y11 y11Var = (y11) ((d12) this.f12276e).get();
        b60 b60Var = (b60) ((d12) this.f12275d).get();
        if (y11Var == null || b60Var == null || (iM8472a = ((x40) y11Var).m8472a()) == 1) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(li2.m5079t(iM8472a)));
        bundle.putString("Firebase-Client", b60Var.m969a());
    }

    /* JADX INFO: renamed from: v */
    public void m7439v(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.f12272a = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: w */
    public void m7440w(hg3 hg3Var) throws GeneralSecurityException {
        if (!xl3.f14489g.contains(hg3Var)) {
            throw new GeneralSecurityException(hl0.m3742g("Invalid DEM parameters ", hg3Var.toString(), "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported."));
        }
        this.f12275d = hg3Var;
    }

    /* JADX INFO: renamed from: x */
    public void m7441x(int i) throws InvalidAlgorithmParameterException {
        if (i < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i)));
        }
        this.f12273b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: y */
    public void m7442y(int i) throws GeneralSecurityException {
        if (i < 12 || i > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i)));
        }
        this.f12274c = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: z */
    public void m7443z(int i) throws GeneralSecurityException {
        if (i < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
        }
        this.f12275d = Integer.valueOf(i);
    }

    @Override // p000.fc3
    public void zza(String str) {
        ((sy2) this.f12276e).zzh(mb1.m5288F(str));
    }

    public /* synthetic */ C0865t7(LinearLayout linearLayout, MaterialButton materialButton, View view, View view2, View view3, TextView textView) {
        this.f12272a = linearLayout;
        this.f12273b = materialButton;
        this.f12274c = view;
        this.f12275d = view2;
        this.f12276e = view3;
        this.f12277f = textView;
    }
}
