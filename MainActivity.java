package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;

public class MainActivity extends AppCompatActivity {

    private static final int KROK_PROCENTOWY = 10;
    private static final int MAX_PROCENT = 100;
    private static final int MIN_PROCENT = 0;

    private int poziomKwadratu = MAX_PROCENT;
    private int barwaTlaPanelu;
    private int barwaTekstuPanelu;

    private View widokKwadratu;
    private TextView etykietaKwadratu;
    private LinearLayout kontenerPanelu;
    private TextView etykietaPanelu;
    private RadioGroup wyborTrybuPanelu;
    private SeekBar suwakPanelu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        barwaTlaPanelu = Color.parseColor("#4CAF50");
        barwaTekstuPanelu = Color.WHITE;

        inicjalizujZadaniePierwsze();
        inicjalizujZadanieDrugie();
        inicjalizujZadanieTrzecie();
    }

    private void inicjalizujZadaniePierwsze() {
        TextView etykietaGlowna = findViewById(R.id.napiszad1);
        TextView etykietaWartosci = findViewById(R.id.procentyzad1);
        SeekBar suwakAlphaTekstu = findViewById(R.id.suwak1);

        suwakAlphaTekstu.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int wartosc, boolean zRejestracjiUzytkownika) {
                etykietaWartosci.setText("Przezroczystosc: " + wartosc + "%");
                int kolorZAlfa = ColorUtils.setAlphaComponent(Color.BLACK, przeliczNaZakresBajtu(wartosc));
                etykietaGlowna.setTextColor(kolorZAlfa);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    private void inicjalizujZadanieDrugie() {
        widokKwadratu = findViewById(R.id.kwadrat);
        etykietaKwadratu = findViewById(R.id.procentyzad2);
        Button przyciskZmniejsz = findViewById(R.id.przyciskminus);
        Button przyciskZwieksz = findViewById(R.id.przyciskplus);

        przyciskZmniejsz.setOnClickListener(v -> aktualizujKwadrat(-KROK_PROCENTOWY));
        przyciskZwieksz.setOnClickListener(v -> aktualizujKwadrat(KROK_PROCENTOWY));
    }

    private void aktualizujKwadrat(int zmiana) {
        int nowaWartosc = poziomKwadratu + zmiana;
        if (nowaWartosc >= MIN_PROCENT && nowaWartosc <= MAX_PROCENT) {
            poziomKwadratu = nowaWartosc;
            widokKwadratu.setAlpha(poziomKwadratu / 100f);
            etykietaKwadratu.setText("Wartosc: " + poziomKwadratu + "%");
        }
    }

    private void inicjalizujZadanieTrzecie() {
        kontenerPanelu = findViewById(R.id.mojpanel);
        etykietaPanelu = findViewById(R.id.tekstwpanelu);
        wyborTrybuPanelu = findViewById(R.id.gruparadio);
        suwakPanelu = findViewById(R.id.suwak3);

        wyborTrybuPanelu.setOnCheckedChangeListener((grupa, zaznaczoneId) -> odswiezWygladPanelu());

        suwakPanelu.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int postep, boolean odUzytkownika) {
                odswiezWygladPanelu();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    private void odswiezWygladPanelu() {
        kontenerPanelu.setAlpha(1f);
        kontenerPanelu.setBackgroundColor(barwaTlaPanelu);
        etykietaPanelu.setTextColor(barwaTekstuPanelu);

        int postep = suwakPanelu.getProgress();
        int alfa = przeliczNaZakresBajtu(postep);
        int aktywnyWybor = wyborTrybuPanelu.getCheckedRadioButtonId();

        if (aktywnyWybor == R.id.radiotlo) {
            kontenerPanelu.setBackgroundColor(ColorUtils.setAlphaComponent(barwaTlaPanelu, alfa));
        } else if (aktywnyWybor == R.id.radiotekst) {
            etykietaPanelu.setTextColor(ColorUtils.setAlphaComponent(barwaTekstuPanelu, alfa));
        } else if (aktywnyWybor == R.id.radiocaly) {
            kontenerPanelu.setAlpha(postep / 100f);
        }
    }

    private int przeliczNaZakresBajtu(int procent) {
        return (procent * 255) / MAX_PROCENT;
    }
}