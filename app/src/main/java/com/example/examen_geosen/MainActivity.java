package com.example.examen_geosen;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.io.File;

public class MainActivity extends AppCompatActivity {
    private MapView map;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Configuración de osmdroid
        Configuration.getInstance().setUserAgentValue(getPackageName());
        Configuration.getInstance().setOsmdroidBasePath(new File(getCacheDir(), "osmdroid"));
        Configuration.getInstance().setOsmdroidTileCache(new File(getCacheDir(), "tile"));

        setContentView(R.layout.activity_main);

        map = findViewById(R.id.map);
        map.setTileSource(TileSourceFactory.MAPNIK);
        map.setMultiTouchControls(true);

        // Centrar mapa en Santa Cruz
        GeoPoint startPoint = new GeoPoint(-17.7833, -63.1821);
        map.getController().setZoom(13.0);
        map.getController().setCenter(startPoint);

        // 1 ubicaciones

        addMarker(-17.668624997572323, -62.789811588261315, "Vivo Aqui",R.drawable.yoel);

    }

    private void addMarker(double lat, double lon, String title, int iconRes) {
        Marker marker = new Marker(map);
        marker.setPosition(new GeoPoint(lat, lon));
        marker.setTitle(title);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

        // Convertir Drawable a Bitmap y escalarlo
        Drawable drawable = getResources().getDrawable(iconRes);
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        Bitmap smallBitmap = Bitmap.createScaledBitmap(bitmap, 24, 24, false); // tamaño reducido

        marker.setIcon(new BitmapDrawable(getResources(), smallBitmap));

        map.getOverlays().add(marker);
    }
}