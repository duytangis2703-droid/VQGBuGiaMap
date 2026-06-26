package com.example.vqgbugiamap.learning;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import org.osmdroid.tileprovider.tilesource.BitmapTileSourceBase;
import org.osmdroid.util.MapTileIndex;
import java.io.File;

public class CustomMBTilesTileSource extends BitmapTileSourceBase {
    private final SQLiteDatabase database;

    // ĐÂY CHÍNH LÀ CÁI CONSTRUCTOR MÀ MÁY ĐANG ĐÒI NÈ BẠN
    public CustomMBTilesTileSource(File file) {
        // Tên, zoom min, zoom max, size ảnh, đuôi file
        super("MBTiles", 0, 20, 256, ".png");
        database = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, SQLiteDatabase.OPEN_READONLY);
    }

    // Hàm lấy dữ liệu ảnh từ file SQLite
    public byte[] getTileBytes(long pMapTileIndex) {
        int z = MapTileIndex.getZoom(pMapTileIndex);
        int x = MapTileIndex.getX(pMapTileIndex);
        int y = MapTileIndex.getY(pMapTileIndex);

        // Đảo ngược trục Y cho chuẩn MBTiles
        int reversedY = (int) (Math.pow(2, z) - 1 - y);

        Cursor cursor = database.rawQuery("SELECT tile_data FROM tiles WHERE zoom_level = ? AND tile_column = ? AND tile_row = ?",
                new String[]{String.valueOf(z), String.valueOf(x), String.valueOf(reversedY)});

        try {
            if (cursor != null && cursor.moveToFirst()) {
                return cursor.getBlob(0); // Trả về cục byte ảnh
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
        }
        return null;
    }
}