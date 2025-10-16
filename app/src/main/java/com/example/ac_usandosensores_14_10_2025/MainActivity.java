package com.example.ac_usandosensores_14_10_2025;

import androidx.appcompat.app.AppCompatActivity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor acelerometro, giroscopio, magnetometro;

    private TextView tvAcelerometro, tvGiroscopio, tvMagnetometro;
    private ImageView imgAcelerometro, imgGiroscopio, imgMagnetometro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        giroscopio = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
        magnetometro = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

        tvAcelerometro = findViewById(R.id.cardAcelerometro).findViewById(R.id.tvSensorValues);
        tvGiroscopio = findViewById(R.id.cardGiroscopio).findViewById(R.id.tvSensorValues);
        tvMagnetometro = findViewById(R.id.cardMagnetometro).findViewById(R.id.tvSensorValues);

        setCard("Acelerómetro", R.drawable.ic_acelerometro, R.id.cardAcelerometro);
        setCard("Giroscopio", R.drawable.ic_giroscopio, R.id.cardGiroscopio);
        setCard("Magnetómetro", R.drawable.ic_magnetometro, R.id.cardMagnetometro);

        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        findViewById(R.id.cardAcelerometro).startAnimation(fadeIn);
        findViewById(R.id.cardGiroscopio).startAnimation(fadeIn);
        findViewById(R.id.cardMagnetometro).startAnimation(fadeIn);
    }

    private void setCard(String nombre, int icono, int cardId) {
        TextView nombreSensor = findViewById(cardId).findViewById(R.id.tvSensorName);
        ImageView iconoSensor = findViewById(cardId).findViewById(R.id.imgSensorIcon);
        nombreSensor.setText(nombre);
        iconoSensor.setImageResource(icono);
    }

    @Override
    protected void onResume() {
        super.onResume();
        sensorManager.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_NORMAL);
        sensorManager.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL);
        sensorManager.registerListener(this, magnetometro, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        String valores = String.format("X: %.2f | Y: %.2f | Z: %.2f",
                event.values[0], event.values[1], event.values[2]);

        switch (event.sensor.getType()) {
            case Sensor.TYPE_ACCELEROMETER:
                tvAcelerometro.setText(valores);
                break;
            case Sensor.TYPE_GYROSCOPE:
                tvGiroscopio.setText(valores);
                break;
            case Sensor.TYPE_MAGNETIC_FIELD:
                tvMagnetometro.setText(valores);
                break;
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
