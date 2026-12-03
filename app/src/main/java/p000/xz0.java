package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xz0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14634a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f14635b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ i01 f14636c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f14637d;

    public /* synthetic */ xz0(i01 i01Var, boolean z, ArrayList arrayList) {
        this.f14636c = i01Var;
        this.f14635b = z;
        this.f14637d = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01c6 A[PHI: r18
      0x01c6: PHI (r18v3 java.util.ArrayList) = (r18v0 java.util.ArrayList), (r18v4 java.util.ArrayList) binds: [B:53:0x01d2, B:49:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x01ca A[PHI: r18
      0x01ca: PHI (r18v1 java.util.ArrayList) = (r18v0 java.util.ArrayList), (r18v4 java.util.ArrayList) binds: [B:53:0x01d2, B:49:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.tt0
    public final Object invoke() {
        int i;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        String strValueOf;
        View viewM3920Y;
        int i2 = this.f14634a;
        fu2 fu2Var = fu2.f4218a;
        Object obj = this.f14637d;
        i01 i01Var = this.f14636c;
        boolean z3 = this.f14635b;
        switch (i2) {
            case 0:
                ArrayList arrayList2 = (ArrayList) obj;
                C0463il c0463il = i01Var.f5308e0;
                c0463il.getClass();
                ((TextView) c0463il.f5649g).setText(z3 ? "Each slot is a separate space with its own Google account. Add Google services to a slot, then sign in with your Google account. Games use the slot marked 'Used by Mods'. Developer slots are only used in Developer mode." : "Each slot is a separate space with its own Google account. Add Google services to a slot, then sign in with your Google account. Games use the slot marked 'Used by Mods'.");
                Context contextM3841R = i01Var.m3841R();
                C0463il c0463il2 = i01Var.f5308e0;
                c0463il2.getClass();
                ((LinearLayout) c0463il2.f5648f).removeAllViews();
                dx2 dx2Var = dx2.f3223a;
                int iM2418b = dx2.m2418b(contextM3841R);
                int iM2417a = dx2.m2417a(contextM3841R);
                boolean zIsEmpty = arrayList2.isEmpty();
                bx2 bx2Var = bx2.f1481b;
                if (zIsEmpty) {
                    i = 0;
                } else {
                    int size = arrayList2.size();
                    i = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        if (((h01) obj2).f4768c == bx2Var && (i = i + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                boolean z4 = i > 0;
                if (i01Var.f5312i0) {
                    C0463il c0463il3 = i01Var.f5308e0;
                    c0463il3.getClass();
                    LinearLayout linearLayout = (LinearLayout) c0463il3.f5648f;
                    LinearLayout linearLayout2 = new LinearLayout(i01Var.m3841R());
                    linearLayout2.setOrientation(1);
                    linearLayout2.setBackgroundResource(R.drawable.bg_hero);
                    linearLayout2.setPadding(do0.m2312o(i01Var.m3841R(), 18), do0.m2312o(i01Var.m3841R(), 16), do0.m2312o(i01Var.m3841R(), 18), do0.m2312o(i01Var.m3841R(), 16));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = do0.m2312o(i01Var.m3841R(), 14);
                    linearLayout2.setLayoutParams(layoutParams);
                    TextView textView = new TextView(linearLayout2.getContext());
                    textView.setText("Google services update available");
                    textView.setTextSize(16.0f);
                    textView.setTypeface(textView.getTypeface(), 1);
                    textView.setTextColor(textView.getContext().getColor(R.color.white));
                    linearLayout2.addView(textView);
                    TextView textView2 = new TextView(linearLayout2.getContext());
                    textView2.setText("A newer version is ready. Updating keeps your accounts signed in.");
                    textView2.setTextSize(13.0f);
                    textView2.setTextColor(textView2.getContext().getColor(R.color.light_blue));
                    textView2.setPadding(0, do0.m2312o(i01Var.m3841R(), 4), 0, 0);
                    linearLayout2.addView(textView2);
                    MaterialButton materialButtonM3923b0 = i01Var.m3923b0("Update now", new wz0(3, i01Var));
                    materialButtonM3923b0.setBackgroundTintList(ColorStateList.valueOf(materialButtonM3923b0.getContext().getColor(R.color.light_blue)));
                    materialButtonM3923b0.setTextColor(materialButtonM3923b0.getContext().getColor(R.color.dark_blue));
                    linearLayout2.addView(materialButtonM3923b0, i01Var.m3924c0(12));
                    linearLayout.addView(linearLayout2);
                }
                int size2 = arrayList2.size();
                int i4 = 0;
                bx2 bx2Var2 = null;
                while (i4 < size2) {
                    Object obj3 = arrayList2.get(i4);
                    int i5 = i4 + 1;
                    h01 h01Var = (h01) obj3;
                    cx2 cx2Var = h01Var.f4766a;
                    List list = h01Var.f4771f;
                    ArrayList arrayList3 = h01Var.f4769d;
                    bx2 bx2Var3 = h01Var.f4768c;
                    fu2 fu2Var2 = fu2Var;
                    boolean z5 = bx2Var3 == bx2Var;
                    if (z5) {
                        arrayList = arrayList2;
                        if (cx2Var.f2749a == iM2417a) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        arrayList = arrayList2;
                        if (cx2Var.f2749a == iM2418b) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (!z4 || bx2Var3 == bx2Var2) {
                        z2 = false;
                    } else {
                        C0463il c0463il4 = i01Var.f5308e0;
                        c0463il4.getClass();
                        LinearLayout linearLayout3 = (LinearLayout) c0463il4.f5648f;
                        String str = z5 ? "DEVELOPER SLOTS" : "NORMAL SLOTS";
                        TextView textView3 = new TextView(i01Var.m3841R());
                        textView3.setText(str);
                        textView3.setTextSize(12.0f);
                        textView3.setTypeface(textView3.getTypeface(), 1);
                        textView3.setLetterSpacing(0.06f);
                        textView3.setTextColor(textView3.getContext().getColor(R.color.text_color4));
                        z2 = false;
                        textView3.setPadding(do0.m2312o(i01Var.m3841R(), 4), 0, 0, do0.m2312o(i01Var.m3841R(), 8));
                        linearLayout3.addView(textView3);
                    }
                    LayoutInflater layoutInflaterM3855p = i01Var.m3855p();
                    C0463il c0463il5 = i01Var.f5308e0;
                    c0463il5.getClass();
                    View viewInflate = layoutInflaterM3855p.inflate(R.layout.item_gms_slot, (LinearLayout) c0463il5.f5648f, z2);
                    int i6 = R.id.accounts;
                    LinearLayout linearLayout4 = (LinearLayout) zx0.m9291g(viewInflate, R.id.accounts);
                    if (linearLayout4 != null) {
                        i6 = R.id.actions;
                        LinearLayout linearLayout5 = (LinearLayout) zx0.m9291g(viewInflate, R.id.actions);
                        if (linearLayout5 != null) {
                            i6 = R.id.tvBadge;
                            TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvBadge);
                            if (textView4 != null) {
                                TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.tvIcon);
                                if (textView5 != null) {
                                    TextView textView6 = (TextView) zx0.m9291g(viewInflate, R.id.tvSub);
                                    if (textView6 != null) {
                                        boolean z6 = z4;
                                        TextView textView7 = (TextView) zx0.m9291g(viewInflate, R.id.tvTitle);
                                        if (textView7 != null) {
                                            LinearLayout linearLayout6 = (LinearLayout) viewInflate;
                                            textView5.setText(z5 ? "code" : "smartphone");
                                            textView7.setText(h01Var.f4767b);
                                            textView6.setText("Slot " + cx2Var.f2749a);
                                            textView4.setVisibility(z != 0 ? 0 : 8);
                                            textView4.setText(z5 ? "DEVELOPER MODE" : "USED BY MODS");
                                            if (!arrayList3.isEmpty()) {
                                                linearLayout4.addView(i01Var.m3925d0("Google services are not added to this slot yet"));
                                            } else if (list.isEmpty()) {
                                                linearLayout4.addView(i01Var.m3925d0("Google services added, no Google account yet"));
                                            } else {
                                                Iterator it = list.iterator();
                                                while (it.hasNext()) {
                                                    String str2 = (String) it.next();
                                                    LinearLayout linearLayout7 = new LinearLayout(i01Var.m3841R());
                                                    linearLayout7.setOrientation(0);
                                                    linearLayout7.setGravity(16);
                                                    Iterator it2 = it;
                                                    linearLayout7.setPadding(0, do0.m2312o(i01Var.m3841R(), 4), 0, do0.m2312o(i01Var.m3841R(), 4));
                                                    TextView textView8 = new TextView(linearLayout7.getContext());
                                                    str2.getClass();
                                                    Character chValueOf = str2.length() == 0 ? null : Character.valueOf(str2.charAt(0));
                                                    if (chValueOf == null || (strValueOf = String.valueOf(Character.toUpperCase(chValueOf.charValue()))) == null) {
                                                        strValueOf = "?";
                                                    }
                                                    textView8.setText(strValueOf);
                                                    textView8.setGravity(17);
                                                    textView8.setTextSize(15.0f);
                                                    textView8.setTypeface(textView8.getTypeface(), 1);
                                                    textView8.setTextColor(textView8.getContext().getColor(R.color.white));
                                                    textView8.setBackgroundResource(R.drawable.bg_avatar_initial);
                                                    LinearLayout linearLayout8 = linearLayout6;
                                                    textView8.setLayoutParams(new LinearLayout.LayoutParams(do0.m2312o(i01Var.m3841R(), 36), do0.m2312o(i01Var.m3841R(), 36)));
                                                    linearLayout7.addView(textView8);
                                                    TextView textView9 = new TextView(linearLayout7.getContext());
                                                    textView9.setText(str2);
                                                    textView9.setMaxLines(1);
                                                    textView9.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                                    textView9.setTextColor(textView9.getContext().getColor(R.color.text_color));
                                                    textView9.setTextSize(14.0f);
                                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                                    layoutParams2.setMarginStart(do0.m2312o(i01Var.m3841R(), 12));
                                                    textView9.setLayoutParams(layoutParams2);
                                                    linearLayout7.addView(textView9);
                                                    linearLayout4.addView(linearLayout7);
                                                    it = it2;
                                                    arrayList3 = arrayList3;
                                                    linearLayout6 = linearLayout8;
                                                }
                                            }
                                            LinearLayout linearLayout9 = linearLayout6;
                                            ArrayList arrayList4 = arrayList3;
                                            linearLayout5.addView(!arrayList4.isEmpty() ? i01Var.m3923b0("Add Google services", new yz0(i01Var, cx2Var, 0)) : i01Var.m3923b0("Add account", new yz0(i01Var, cx2Var, 1)), i01Var.m3924c0(6));
                                            ArrayList arrayList5 = new ArrayList();
                                            if (!z) {
                                                arrayList5.add(i01Var.m3927f0("Use this account", new xz0(z5, i01Var, cx2Var)));
                                            }
                                            arrayList5.add(i01Var.m3927f0("Restart services", new yz0(i01Var, cx2Var, 2)));
                                            if (arrayList4.isEmpty()) {
                                                arrayList5.add(i01Var.m3927f0("Clean reinstall", new yz0(i01Var, cx2Var, 3)));
                                            }
                                            ArrayList arrayListM5446f0 = AbstractC0617ms.m5446f0(arrayList5, 2, 2);
                                            int size3 = arrayListM5446f0.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj4 = arrayListM5446f0.get(i7);
                                                i7++;
                                                List list2 = (List) obj4;
                                                LinearLayout linearLayout10 = new LinearLayout(i01Var.m3841R());
                                                linearLayout10.setOrientation(0);
                                                linearLayout10.setBaselineAligned(false);
                                                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                                                layoutParams3.topMargin = do0.m2312o(i01Var.m3841R(), 8);
                                                linearLayout10.setLayoutParams(layoutParams3);
                                                int i8 = 0;
                                                for (Object obj5 : list2) {
                                                    int i9 = i8 + 1;
                                                    if (i8 < 0) {
                                                        AbstractC0654ns.m5684G();
                                                        throw null;
                                                    }
                                                    MaterialButton materialButton = (MaterialButton) obj5;
                                                    ArrayList arrayList6 = arrayListM5446f0;
                                                    int i10 = size3;
                                                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, do0.m2312o(i01Var.m3841R(), 48), 1.0f);
                                                    if (list2.size() > 1) {
                                                        if (i8 == 0) {
                                                            layoutParams4.setMarginEnd(do0.m2312o(i01Var.m3841R(), 4));
                                                        } else {
                                                            layoutParams4.setMarginStart(do0.m2312o(i01Var.m3841R(), 4));
                                                        }
                                                    }
                                                    linearLayout10.addView(materialButton, layoutParams4);
                                                    i8 = i9;
                                                    size3 = i10;
                                                    arrayListM5446f0 = arrayList6;
                                                }
                                                linearLayout5.addView(linearLayout10);
                                                size3 = size3;
                                            }
                                            int i11 = h01Var.f4766a.f2749a;
                                            boolean z7 = bx2Var3 == bx2Var;
                                            if (!list.isEmpty()) {
                                                viewM3920Y = i01Var.m3920Y("Remove account", new b01(i01Var, i11, 0, h01Var));
                                            } else if (h01Var.f4770e) {
                                                viewM3920Y = i01Var.m3920Y("Remove Google services", new zz0(i01Var, i11, 1));
                                            } else {
                                                viewM3920Y = (i11 == 0 || (z7 && i <= 1)) ? null : i01Var.m3920Y("Remove slot", new zz0(i01Var, i11, 2));
                                            }
                                            if (viewM3920Y != null) {
                                                linearLayout5.addView(viewM3920Y, i01Var.m3924c0(8));
                                            }
                                            C0463il c0463il6 = i01Var.f5308e0;
                                            c0463il6.getClass();
                                            ((LinearLayout) c0463il6.f5648f).addView(linearLayout9);
                                            bx2Var2 = bx2Var3;
                                            fu2Var = fu2Var2;
                                            arrayList2 = arrayList;
                                            iM2417a = iM2417a;
                                            iM2418b = iM2418b;
                                            size2 = size2;
                                            i4 = i5;
                                            z4 = z6;
                                        } else {
                                            i6 = R.id.tvTitle;
                                        }
                                    } else {
                                        i6 = R.id.tvSub;
                                    }
                                } else {
                                    i6 = R.id.tvIcon;
                                }
                            }
                        }
                    }
                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i6)));
                    return null;
                }
                i01Var.f5311h0 = true;
                return fu2Var;
            default:
                cx2 cx2Var2 = (cx2) obj;
                if (z3) {
                    dx2 dx2Var2 = dx2.f3223a;
                    Context context = i01Var.f5309f0;
                    if (context == null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    dx2.m2435t(context, cx2Var2.f2749a);
                } else {
                    dx2 dx2Var3 = dx2.f3223a;
                    Context context2 = i01Var.f5309f0;
                    if (context2 == null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    context2.getApplicationContext().getSharedPreferences("va_prefs", 0).edit().putInt("active_slot", cx2Var2.f2749a).apply();
                }
                i01Var.m3928g0(false);
                return fu2Var;
        }
    }

    public /* synthetic */ xz0(boolean z, i01 i01Var, cx2 cx2Var) {
        this.f14635b = z;
        this.f14636c = i01Var;
        this.f14637d = cx2Var;
    }
}
