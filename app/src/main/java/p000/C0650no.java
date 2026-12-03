package p000;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: no */
/* JADX INFO: loaded from: classes.dex */
public final class C0650no extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public ur2 f8599e0;

    /* JADX INFO: renamed from: f0 */
    public final C0393go f8600f0 = new C0393go();

    /* JADX INFO: renamed from: g0 */
    public int f8601g0;

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        layoutInflater.getClass();
        final int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_chat, viewGroup, false);
        int i2 = R.id.btnBack;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnBack);
        String str = null;
        if (textView != null) {
            i2 = R.id.btnSend;
            FrameLayout frameLayout = (FrameLayout) zx0.m9291g(viewInflate, R.id.btnSend);
            if (frameLayout != null) {
                i2 = R.id.chips;
                LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.chips);
                if (linearLayout != null) {
                    i2 = R.id.chipsScroll;
                    HorizontalScrollView horizontalScrollView = (HorizontalScrollView) zx0.m9291g(viewInflate, R.id.chipsScroll);
                    if (horizontalScrollView != null) {
                        i2 = R.id.etMessage;
                        EditText editText = (EditText) zx0.m9291g(viewInflate, R.id.etMessage);
                        if (editText != null) {
                            i2 = R.id.inputBar;
                            LinearLayout linearLayout2 = (LinearLayout) zx0.m9291g(viewInflate, R.id.inputBar);
                            if (linearLayout2 != null) {
                                i2 = R.id.ivBot;
                                ImageView imageView = (ImageView) zx0.m9291g(viewInflate, R.id.ivBot);
                                if (imageView != null) {
                                    i2 = R.id.rvChat;
                                    RecyclerView recyclerView = (RecyclerView) zx0.m9291g(viewInflate, R.id.rvChat);
                                    if (recyclerView != null) {
                                        i2 = R.id.tvStatus;
                                        TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvStatus);
                                        if (textView2 != null) {
                                            LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                                            this.f8599e0 = new ur2(linearLayout3, textView, frameLayout, linearLayout, horizontalScrollView, editText, linearLayout2, imageView, recyclerView, textView2);
                                            C0933v1 c0933v1 = new C0933v1(5);
                                            WeakHashMap weakHashMap = fz2.f4305a;
                                            xy2.m8701c(linearLayout3, c0933v1);
                                            textView.setOnClickListener(new View.OnClickListener(this) { // from class: ko

                                                /* JADX INFO: renamed from: b */
                                                public final /* synthetic */ C0650no f6865b;

                                                {
                                                    this.f6865b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    LinearLayout linearLayout4;
                                                    int i3 = i;
                                                    C0650no c0650no = this.f6865b;
                                                    switch (i3) {
                                                        case 0:
                                                            ur2 ur2Var = c0650no.f8599e0;
                                                            if (ur2Var != null && (linearLayout4 = (LinearLayout) ur2Var.f12958a) != null) {
                                                                Object systemService = c0650no.m3841R().getSystemService("input_method");
                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                if (inputMethodManager != null) {
                                                                    inputMethodManager.hideSoftInputFromWindow(linearLayout4.getWindowToken(), 0);
                                                                }
                                                            }
                                                            c0650no.m3857r().m681N();
                                                            break;
                                                        default:
                                                            ur2 ur2Var2 = c0650no.f8599e0;
                                                            if (ur2Var2 != null) {
                                                                EditText editText2 = (EditText) ur2Var2.f12962e;
                                                                String string2 = al2.m275d0(editText2.getText().toString()).toString();
                                                                if (string2.length() != 0) {
                                                                    editText2.setText("");
                                                                    c0650no.m5659Y(string2);
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            imageView.setImageResource(R.mipmap.ic_launcher_round);
                                            m3841R();
                                            final int i3 = 1;
                                            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
                                            linearLayoutManager.mo426c1(true);
                                            recyclerView.setLayoutManager(linearLayoutManager);
                                            C0393go c0393go = this.f8600f0;
                                            recyclerView.setAdapter(c0393go);
                                            recyclerView.setItemAnimator(null);
                                            recyclerView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0730pm(this, i3));
                                            frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ko

                                                /* JADX INFO: renamed from: b */
                                                public final /* synthetic */ C0650no f6865b;

                                                {
                                                    this.f6865b = this;
                                                }

                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    LinearLayout linearLayout4;
                                                    int i4 = i3;
                                                    C0650no c0650no = this.f6865b;
                                                    switch (i4) {
                                                        case 0:
                                                            ur2 ur2Var = c0650no.f8599e0;
                                                            if (ur2Var != null && (linearLayout4 = (LinearLayout) ur2Var.f12958a) != null) {
                                                                Object systemService = c0650no.m3841R().getSystemService("input_method");
                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                if (inputMethodManager != null) {
                                                                    inputMethodManager.hideSoftInputFromWindow(linearLayout4.getWindowToken(), 0);
                                                                }
                                                            }
                                                            c0650no.m3857r().m681N();
                                                            break;
                                                        default:
                                                            ur2 ur2Var2 = c0650no.f8599e0;
                                                            if (ur2Var2 != null) {
                                                                EditText editText2 = (EditText) ur2Var2.f12962e;
                                                                String string2 = al2.m275d0(editText2.getText().toString()).toString();
                                                                if (string2.length() != 0) {
                                                                    editText2.setText("");
                                                                    c0650no.m5659Y(string2);
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i3 = FirebaseAuth.getInstance().m1721e() == null ? 0 : 1;
                                            linearLayout2.setVisibility(i3 != 0 ? 0 : 8);
                                            if (bundle == null) {
                                                Bundle bundle2 = this.f5190m;
                                                if (bundle2 != null && (string = bundle2.getString("message")) != null && !al2.m260O(string)) {
                                                    str = string;
                                                }
                                                if (i3 == 0) {
                                                    C0732po.INSTANCE.getClass();
                                                    if (C0732po.m6527a().isEmpty()) {
                                                        m5657W(new C0695oo(12, "Please sign in to chat with the assistant.", false));
                                                    }
                                                } else if (str != null) {
                                                    C0732po.INSTANCE.getClass();
                                                    C0732po.m6529c();
                                                    c0393go.f11826a.m7417a();
                                                    m5659Y(str);
                                                } else {
                                                    C0732po.INSTANCE.getClass();
                                                    if (C0732po.m6527a().isEmpty()) {
                                                        m5657W(new C0695oo(12, "Hi! 👋 I'm the Aadil assistant.\nAsk me about VIP plans, payments, or help with the app.", false));
                                                    }
                                                }
                                            }
                                            m5660Z();
                                            m5661a0();
                                            m5658X();
                                            linearLayout3.getClass();
                                            return linearLayout3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        this.f8599e0 = null;
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: W */
    public final void m5657W(C0695oo c0695oo) {
        C0732po.INSTANCE.getClass();
        C0732po.m6527a().add(c0695oo);
        if (this.f8599e0 != null) {
            this.f8600f0.f11826a.m7420d(AbstractC0654ns.m5681D(C0732po.m6527a()), 1);
            m5658X();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m5658X() {
        ur2 ur2Var = this.f8599e0;
        if (ur2Var == null) {
            return;
        }
        C0732po.INSTANCE.getClass();
        int iM5681D = AbstractC0654ns.m5681D(C0732po.m6527a());
        if (iM5681D >= 0) {
            ((RecyclerView) ur2Var.f12964m).post(new RunnableC0867t9(iM5681D, this, 1));
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m5659Y(String str) {
        m5657W(new C0695oo(12, str, true));
        int i = 0;
        C0695oo c0695oo = new C0695oo(4, "", false);
        m5657W(c0695oo);
        this.f8601g0++;
        m5661a0();
        m5660Z();
        C0732po.INSTANCE.getClass();
        String strM6528b = C0732po.m6528b();
        C0502jo c0502jo = C0502jo.INSTANCE;
        Context applicationContext = m3841R().getApplicationContext();
        applicationContext.getClass();
        C0613mo c0613mo = new C0613mo(this, strM6528b, c0695oo, i);
        c0502jo.getClass();
        strM6528b.getClass();
        applicationContext.getApplicationContext();
        by0.m1226A("chatbot-send", new C0430ho(strM6528b, str, c0613mo, i), 23);
    }

    /* JADX INFO: renamed from: Z */
    public final void m5660Z() {
        int i;
        ur2 ur2Var = this.f8599e0;
        if (ur2Var == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) ur2Var.f12959b;
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) ur2Var.f12961d;
        C0598m9.INSTANCE.getClass();
        List<String> chatSuggestions = C0598m9.m5275g().getChatSuggestions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : chatSuggestions) {
            if (!al2.m260O((String) obj)) {
                arrayList.add(obj);
            }
        }
        C0732po.INSTANCE.getClass();
        List listM6527a = C0732po.m6527a();
        int i2 = 0;
        if (listM6527a == null || !listM6527a.isEmpty()) {
            Iterator it = listM6527a.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((C0695oo) it.next()).m6271a()) {
                    }
                } else if (arrayList.isEmpty() && ((LinearLayout) ur2Var.f12963f).getVisibility() == 0) {
                    i = 0;
                }
            }
        } else {
            i = arrayList.isEmpty() ? 8 : 8;
        }
        horizontalScrollView.setVisibility(i);
        if (horizontalScrollView.getVisibility() == 0) {
            linearLayout.removeAllViews();
            Context contextM3841R = m3841R();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                String str = (String) obj2;
                TextView textView = new TextView(contextM3841R);
                textView.setText(str);
                textView.setTextSize(14.0f);
                textView.setTextColor(contextM3841R.getColor(R.color.accent_text));
                textView.setBackgroundResource(R.drawable.bg_chip);
                textView.setPadding(do0.m2312o(m3841R(), 14), do0.m2312o(m3841R(), 8), do0.m2312o(m3841R(), 14), do0.m2312o(m3841R(), 8));
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.setMarginEnd(do0.m2312o(m3841R(), 8));
                textView.setLayoutParams(marginLayoutParams);
                textView.setOnClickListener(new ViewOnClickListenerC0576lo(i2, this, str));
                linearLayout.addView(textView);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m5661a0() {
        ur2 ur2Var = this.f8599e0;
        if (ur2Var != null) {
            ((TextView) ur2Var.f12960c).setText(this.f8601g0 > 0 ? "Typing..." : "Online");
        }
    }
}
